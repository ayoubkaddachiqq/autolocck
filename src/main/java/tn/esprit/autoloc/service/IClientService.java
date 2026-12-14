package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    List<Client> findAll();
    Client findById(Long id);
    Client save(Client c);
    Client update(Long id, Client c);
    void delete(Long id);
    ClientResponseDto create(ClientRequestDto dto);
    ClientResponseDto getById(Long id);
}
