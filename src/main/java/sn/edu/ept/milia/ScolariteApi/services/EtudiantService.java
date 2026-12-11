package sn.edu.ept.milia.ScolariteApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants(){
        return etudiantRepository.findAll();
    }

    public List<Etudiant> search(String txt){
        if(txt== null || txt.isBlank()){
            return getAllEtudiants();
        }
        return etudiantRepository.search(txt);
    }

    public Optional<Etudiant> findById(Integer id){
        return etudiantRepository.findById(id);
    }


    public void create(Etudiant e) {
        etudiantRepository.save(e);
    }

    public void update(Etudiant e) {
        etudiantRepository.save(e);
    }
}
