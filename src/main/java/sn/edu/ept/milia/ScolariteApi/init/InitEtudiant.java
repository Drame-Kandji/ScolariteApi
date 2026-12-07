package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;

@Slf4j //permet d'avore un logger
@Profile({"dev", "test"})
@Order(4)
@RequiredArgsConstructor()
@Component
public class InitEtudiant  implements CommandLineRunner {

    @Value("${tests.nbEtudiant}")
    private Integer nbEtudiantsToCreate;

    @Value("${tests.tauxHomme}")
    private double tauxHomme;

    @Value("${tests.tauxSenegalais}")
    private double tauxSenegalais;

    private final EtudiantRepository etudiantRepository;
    private final Random random = new Random();
    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    public void run(String... args) throws Exception {
        log.debug("Debut initialisation des etudiants");

        if (nbEtudiantsToCreate < 0) {
            throw new IllegalArgumentException("NB_ETUDIANTS ne peut pas être négatif");
        }
        validatePercentage("TAUX_HOMME", tauxHomme);
        validatePercentage("TAUX_SENEGALAIS", tauxSenegalais);

        long nbEtudiants = etudiantRepository.count();
        log.debug("le nombre d'etudiants est : {}", nbEtudiants);

        if (nbEtudiants == 0) {
            log.warn("pas d'etudiants");
            log.warn("Debut creation automatique de {} etudiants", nbEtudiantsToCreate);
            Set<String> emails = new HashSet<>();
            for (int i =0; i< nbEtudiantsToCreate; i++){
                Etudiant e = generateEtudiant(emails);
                log.info("etudiant généré : {}",e);
                etudiantRepository.save(e);
            }

        } else{
            log.warn("il existe deja des etudiants en base, pas d'initialisation");
        }
    }

    private Etudiant generateEtudiant(Set<String> emails) {
        log.debug("Création aleatoire de l'etudiant ");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;
        boolean senegalais = random.nextDouble(100) < tauxSenegalais;
        if(senegalais){
            nomsTab = DataGenUtils.NOMS_SN;
            if (random.nextDouble(100) < tauxHomme){
                prenomsTab = DataGenUtils.PRENOM_M_SN;
                genre = Genre.MASCULAIN;
            }else {
                prenomsTab = DataGenUtils.PRENOM_F_SN;
                genre = Genre.FEMININ;
            }
        }else {
            e.setIsSenegalais(false);
            nomsTab = DataGenUtils.NOMS_AFR;
            if (random.nextDouble(100) < tauxHomme){
                prenomsTab = DataGenUtils.PRENOM_M_AFR;
                genre = Genre.MASCULAIN;
            }else {
                prenomsTab = DataGenUtils.PRENOM_F_AFR;
                genre = Genre.FEMININ;
            }
        }
        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomsTab));
        e.setGenre(genre);
        e.setIsSenegalais(senegalais);
        e.setEmail(generateEmail(e, emails));
        e.setPassword(generatePassword());
        e.setDateNaissance(generateDateNaissance());

        return e;
    }

    private  String randomValue(String[] tab){
        int pos = random.nextInt(tab.length);
        return tab[pos];
    }

    private String generateEmail(Etudiant etudiant, Set<String> emails) {
        String prenom = normalize(etudiant.getPrenom());
        String nom = normalize(etudiant.getNom());
        if (prenom.isEmpty() || nom.isEmpty()) {
            throw new IllegalStateException("Le prénom et le nom doivent contenir des caractères pour générer l'email");
        }

        String base = prenom.substring(0, 1) + nom;
        String candidate = base;
        int suffix = 1;
        while (!emails.add(candidate + "@ept.edu.sn")) {
            candidate = base + suffix++;
        }
        return candidate + "@ept.edu.sn";
    }

    private String normalize(String value) {
        return Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]", "");
    }

    private String generatePassword() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder password = new StringBuilder(5);
        for (int i = 0; i < 5; i++) {
            password.append(characters.charAt(secureRandom.nextInt(characters.length())));
        }
        return password.toString();
    }

    private LocalDate generateDateNaissance() {
        LocalDate aujourdhui = LocalDate.now();
        LocalDate dateMin = aujourdhui.minusYears(35);
        LocalDate dateMax = aujourdhui.minusYears(22);
        long joursEntreDates = ChronoUnit.DAYS.between(dateMin, dateMax);
        return dateMin.plusDays(random.nextLong(joursEntreDates + 1));
    }

    private void validatePercentage(String propertyName, double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(propertyName + " doit être compris entre 0 et 100");
        }
    }

}
