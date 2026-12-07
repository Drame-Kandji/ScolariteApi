package sn.edu.ept.milia.ScolariteApi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {
    private final EtudiantRepository etudiantRepository;
    public List<Etudiant>getAllEtudiants(){
        return  etudiantRepository.findAll();
    }

    public Optional<Etudiant> finById(Integer id){
        return etudiantRepository.findById(id);
    }
    public Etudiant addEtudiant(Etudiant etudiant){
        etudiantRepository.save(etudiant);
        return etudiant;
    }

    public void cretae(Etudiant etudiant) {
        etudiantRepository.save(etudiant);
    }

    public void edit(Etudiant etudiant) {
        etudiantRepository.save(etudiant);
    }

    public void update(Etudiant etudiant) {
        etudiantRepository.save(etudiant);
    }
    public void deleate(Integer id){
        
    }
}
