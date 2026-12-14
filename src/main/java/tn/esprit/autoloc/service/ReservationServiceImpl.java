package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.web.dto.ReservationMapper;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    private final IReservationRepository repo;
    private final ReservationMapper mapper;

    public List<Reservation> findAll() { return repo.findAll(); }
    public Reservation findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Reservation introuvable : " + id));
    }
    public Reservation save(Reservation r) { return repo.save(r); }
    public Reservation update(Long id, Reservation r) {
        Reservation x = findById(id);
        x.setDateDebut(r.getDateDebut());
        x.setDateFin(r.getDateFin());
        x.setStatut(r.getStatut());
        return repo.save(x);
    }
    public void delete(Long id) { repo.deleteById(id); }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> findAllDto() {
        return mapper.toDtoList(repo.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> findByClientDto(Long idClient) {
        return mapper.toDtoList(repo.findByClientIdClient(idClient));
    }
}
