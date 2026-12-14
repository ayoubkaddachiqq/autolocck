package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

public interface IReservationService {
    List<Reservation> findAll();
    Reservation findById(Long id);
    Reservation save(Reservation r);
    Reservation update(Long id, Reservation r);
    void delete(Long id);
    List<ReservationResponseDto> findAllDto();
    List<ReservationResponseDto> findByClientDto(Long idClient);
}