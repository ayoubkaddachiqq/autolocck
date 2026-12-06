package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {
    private final IEmployeRepository repo;
    private final IAgenceRepository agenceRepository;

    public List<Employe> findAll() {
        return repo.findAll();
    }

    public Employe findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employe introuvable : " + id));
    }

    public Employe save(Employe e) {
        return repo.save(e);
    }

    public Employe update(Long id, Employe e) {
        Employe x = findById(id);
        x.setNom(e.getNom());
        x.setPrenom(e.getPrenom());
        x.setRole(e.getRole());
        return repo.save(x);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe e = findById(idEmploye);
        Agence a = e.getAgence();
        if (a != null) {
            a.getEmployes().remove(e);
        }
        e.setAgence(null);
        return repo.save(e);
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe e = findById(idEmploye);
        Agence a = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));
        e.setAgence(a);
        a.getEmployes().add(e);
        return repo.save(e);
    }
}
