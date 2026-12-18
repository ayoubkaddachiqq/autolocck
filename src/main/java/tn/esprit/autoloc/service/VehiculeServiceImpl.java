package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
//    @Scheduled(initialDelay = 5000, fixedRate = 60000)
//    public void actualiserEtatVehicules() {
//        List<Vehicule> vehicules = vehiculeRepository.findAll();
//        log.info("[Actualisation] Nombre total de véhicules enregistrés : {}", vehicules.size());
//        log.info("[Actualisation] Date et heure : {}", LocalDateTime.now().format(FORMAT));
//    }
//    @Scheduled(cron = ":0 0 9 * * MON")
//    public void genererRapportVehicules() {
//        List<Vehicule> vehicules = vehiculeRepository.findAll();
//        int total = vehicules.size();
//        log.info("===== RAPPORT HEBDOMADAIRE DES VÉHICULES =====");
//        log.info("Nombre total de véhicules : {}", total);
//        log.info("Rapport généré le : {}", LocalDateTime.now().format(FORMAT));
//        log.info("==============================================");
//    }


    public List<Vehicule> findAll() { return vehiculeRepository.findAll(); }

    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + id));
    }

    public Vehicule save(Vehicule v) { return vehiculeRepository.save(v); }

    public Vehicule update(Long id, Vehicule v) {
        Vehicule existing = findById(id);
        existing.setImmatriculation(v.getImmatriculation());
        existing.setMarque(v.getMarque());
        existing.setModele(v.getModele());
        existing.setCategorie(v.getCategorie());
        existing.setTarifJournalier(v.getTarifJournalier());
        existing.setStatut(v.getStatut());
        return vehiculeRepository.save(existing);
    }

    public void delete(Long id) { vehiculeRepository.deleteById(id); }

    public List<Vehicule> findByStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = findById(idVehicule);
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));
        if (!v.getEquipements().contains(e)) {
            v.getEquipements().add(e);
            e.getVehicules().add(v);
        }
        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = findById(idVehicule);
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));
        v.getEquipements().remove(e);
        e.getVehicules().remove(v);
        return vehiculeRepository.save(v);
    }
}