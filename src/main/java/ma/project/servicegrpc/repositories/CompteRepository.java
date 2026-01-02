package ma.project.servicegrpc.repositories;

import ma.project.servicegrpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CompteRepository extends JpaRepository<Compte, String> {
}
