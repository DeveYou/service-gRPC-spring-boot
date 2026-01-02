package ma.project.servicegrpc.services;

import ma.project.servicegrpc.entities.Compte;
import ma.project.servicegrpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompteService {

  private final CompteRepository compteRepository;

  public CompteService(CompteRepository compteRepository) {
    this.compteRepository = compteRepository;
  }

  public List<Compte> findAllComptes() {
    return compteRepository.findAll();
  }

  public Compte findCompteById(String id) {
    return compteRepository.findById(id).orElse(null);
  }

  public Compte saveCompte(Compte compte) {
    return compteRepository.save(compte);
  }
}
