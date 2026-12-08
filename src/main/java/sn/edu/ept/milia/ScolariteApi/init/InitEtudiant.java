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

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;

@Slf4j
@Order(4)
@Profile({"dev", "test"})
@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {

    @Value("${tests.nbEtudiants}")
    private Integer nbEtudiantsToCreate;

    @Value("${tests.tauxHomme}")
    private Double tauxHomme;

    @Value("${tests.tauxSN}")
    private Double tauxSN;

    private final EtudiantRepository etudiantRepository;

    private final Random random = new Random();

    private static final String CARACTERES =
            "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz123456789";

    @Override
    public void run(String... args) {
        log.debug("Début initialisation des étudiants");

        long nbEtudiants = etudiantRepository.count();
        log.info("le nombre d'etudiants en base est : {}", nbEtudiants);
        if (nbEtudiants == 0) {
            log.warn("Pas d'étudiant en base de données");
            log.warn("Début creation automatique de {} étudiants", nbEtudiantsToCreate);
            for (int i = 0; i < nbEtudiantsToCreate; i++) {
                Etudiant e = generateEtudiant();
                e = etudiantRepository.save(e);
                e.setEmail(genererEmail(e));
                e = etudiantRepository.save(e);
                log.info("etudiant genere : {}", e);
            }
        } else {
            log.warn("Il existe deja des etudiant en base, pas d'initialisation");
        }
    }

    private Etudiant generateEtudiant() {
        log.debug("Creation aleatoire d'un etudiant");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;

        if (random.nextDouble() < tauxSN) {
            e.setIsSenegalais(true);
            nomsTab = DataGenUtils.NOMS_SN;
            if (random.nextDouble() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOMS_H_SN;
                genre = Genre.MASCULIN;
            } else {
                prenomsTab = DataGenUtils.PRENOMS_F_SN;
                genre = Genre.FEMININ;
            }
        } else {
            e.setIsSenegalais(false);
            nomsTab = DataGenUtils.NOMS_AFR;
            if (random.nextDouble() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOMS_H_AFR;
                genre = Genre.MASCULIN;
            } else {
                prenomsTab = DataGenUtils.PRENOMS_F_AFR;
                genre = Genre.FEMININ;
            }
        }

        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomsTab));
        e.setGenre(genre);
        e.setDateNaissance(dateNaissanceAleatoire(22, 35));
        e.setDateModification(LocalDateTime.now());
        e.setMotDePasse(motDePasse(5));
        return e;
    }


    private String genererEmail(Etudiant e) {
        return nettoyer(e.getNom()).charAt(0) + "." + nettoyer(e.getPrenom())
                + "." + e.getId() + "@ept.edu.sn";
    }


    private String nettoyer(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^A-Za-z]", "")
                .toLowerCase();
    }

    private String motDePasse(int longueur) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longueur; i++) {
            sb.append(CARACTERES.charAt(random.nextInt(CARACTERES.length())));
        }
        return sb.toString();
    }


    private LocalDate dateNaissanceAleatoire(int ageMin, int ageMax) {
        LocalDate plusRecent = LocalDate.now().minusYears(ageMin);
        LocalDate plusAncien = LocalDate.now().minusYears(ageMax);
        long jours = ChronoUnit.DAYS.between(plusAncien, plusRecent);
        return plusAncien.plusDays(random.nextLong(jours + 1));
    }

    private String randomValue(String[] tab) {
        return tab[random.nextInt(tab.length)];
    }
}