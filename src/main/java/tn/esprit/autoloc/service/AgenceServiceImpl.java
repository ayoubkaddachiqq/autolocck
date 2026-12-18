package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {
    private final IAgenceRepository repo;
    private final IVehiculeRepository vehiculeRepository;
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

//    @Scheduled(fixedDelay = 120000)
//    public void suivreNombreAgences() {
//        List<Agence> agences = repo.findAll();
//        log.info("[Suivi] Nombre total d'agences enregistrées : {}", agences.size());
//        log.info("[Suivi] Date et heure de la vérification : {}", LocalDateTime.now().format(FORMAT));
//    }
    public List<Agence> findAll() { return repo.findAll(); }
    public Agence findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Agence introuvable : " + id));
    }
    public Agence save(Agence a) { return repo.save(a); }
    public Agence update(Long id, Agence a) {
        Agence e = findById(id);
        e.setNom(a.getNom());
        e.setVille(a.getVille());
        e.setAdresse(a.getAdresse());
        e.setTelephone(a.getTelephone());
        return repo.save(e);
    }
    public void delete(Long id) { repo.deleteById(id); }
    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        List<Vehicule> vehicules = new ArrayList<>(agence.getVehicules());
        agence.setVehicules(new ArrayList<>());

        Agence saved = repo.save(agence);              // 1. enregistrer l'agence

        for (Vehicule v : vehicules) {
            Vehicule sv = vehiculeRepository.save(v);  // 2. enregistrer le véhicule
            sv.setAgence(saved);                       // 3. l'affecter à l'agence
            saved.getVehicules().add(sv);
            vehiculeRepository.save(sv);
        }
        return saved;
    }
}