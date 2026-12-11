package sn.edu.ept.milia.ScolariteApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant,Integer> {

    Optional<Etudiant> findByEmail(String email);

    Optional<Etudiant> findByTelephone(String telephone);

    @Query("select e from Etudiant e " +
            "where e.email = :username or e.telephone=:username")
    Optional<Etudiant> login(@Param("username") String username);

    @Query("select e from Etudiant e" +
            " where e.prenom like %:txt%" +
            " or e.nom like %:txt%" +
            " or e.telephone like %:txt%" +
            " or cast(e.genre as string) = :txt")
    List<Etudiant> search(@Param("txt")String txt);
}
