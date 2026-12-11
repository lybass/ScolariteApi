package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Slf4j
@Order(4)
@Profile({"dev", "test"})
@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {
    @Value("${tests.nbEtudiants}")
    private Integer nbEtudiantsToCreate;

    private Double tauxHomme=0.45;

    private Double tauxSN=0.97;


    private final EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        log.debug("Début initialisation des étudiants");

        long nbEtudiants=etudiantRepository.count();
        log.info("le nombre d'etudiants en base est : {}", nbEtudiants);
        if(nbEtudiants==0) {
            log.warn("Pas d'étudiant en base de données");
            log.warn("Début creation automatique de {} étudiants",nbEtudiantsToCreate);
            for (int i = 0; i < nbEtudiantsToCreate; i++) {
                Etudiant e=generateEtudiant();
                etudiantRepository.save(e);
                log.info("etudiant genere : {}",e);
            }
        }else{
            log.warn("Il existe deja des etudiant en base, pas d'initialisation");
        }
    }

    private Etudiant generateEtudiant() {
        log.debug("Creation aleatoire d'un etudiant");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;
        if(Math.random()<tauxSN){
            e.setIsSenegalais(true);
            nomsTab=DataGenUtils.NOMS_SN;
            if(Math.random()<tauxHomme){
                prenomsTab=DataGenUtils.PRENOMS_H_SN;
                genre=Genre.MASCULIN;
            }else{
                prenomsTab=DataGenUtils.PRENOMS_F_SN;
                genre=Genre.FEMININ;
            }
        }else{
            e.setIsSenegalais(false);
            nomsTab=DataGenUtils.NOMS_AFR;
            if(Math.random()<tauxHomme){
                prenomsTab=DataGenUtils.PRENOMS_H_AFR;
                genre=Genre.MASCULIN;
            }else{
                prenomsTab=DataGenUtils.PRENOMS_F_AFR;
                genre=Genre.FEMININ;
            }
        }
        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomsTab));
        e.setGenre(genre);
        return e;
    }

    private String randomValue(String[] tab){
        Random random=new Random();
        int pos=random.nextInt(tab.length);
        return tab[pos];
    }
}
