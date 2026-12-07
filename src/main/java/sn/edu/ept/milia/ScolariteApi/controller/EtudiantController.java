package sn.edu.ept.milia.ScolariteApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.service.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    @Operation(summary = "Listes des etudiants", description = "Retourne la listes des etudiants")
    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public  Etudiant getById(@PathVariable Integer id){
        Optional <Etudiant> res = etudiantService.finById(id);
        if(res.isPresent()){
            Etudiant etudiant = res.get();
            return  etudiant;
        }
        return null;
    }

    @PostMapping
    public void createEtudiant(@RequestBody Etudiant etudiant){
        etudiantService.cretae(etudiant);

    }

    @PutMapping("/{id}")
    public void editEtudiant(@PathVariable("id") Etudiant etudiant){
        etudiantService.update(etudiant);

    }

}
