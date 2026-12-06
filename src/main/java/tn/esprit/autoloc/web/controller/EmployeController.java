package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {
    private final IEmployeService service;

    @GetMapping
    public ResponseEntity<List<Employe>> getAll() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Employe> getById(@PathVariable Long id) { return ResponseEntity.ok(service.findById(id)); }

    @PostMapping
    public ResponseEntity<Employe> create(@RequestBody Employe e) { return ResponseEntity.ok(service.save(e)); }

    @PutMapping("/{id}")
    public ResponseEntity<Employe> update(@PathVariable Long id, @RequestBody Employe e) {
        return ResponseEntity.ok(service.update(id, e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Employe supprimé");
    }

    @PutMapping("/{idEmploye}/desaffecter")
    public ResponseEntity<Employe> desaffecter(@PathVariable Long idEmploye) {
        return ResponseEntity.ok(service.desaffecterEmploye(idEmploye));
    }

    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public ResponseEntity<Employe> affecter(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return ResponseEntity.ok(service.affecterEmploye(idEmploye, idAgence));
    }
}
