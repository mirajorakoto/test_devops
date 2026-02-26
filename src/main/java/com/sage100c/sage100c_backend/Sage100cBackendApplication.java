package com.sage100c.sage100c_backend;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.http.converter.HttpMessageNotReadableException;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.Objects;

// =============================================================================
// MAIN APPLICATION
// =============================================================================

@SpringBootApplication
public class Sage100cBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(Sage100cBackendApplication.class, args);
    }
}

// =============================================================================
// CORS CONFIGURATION GLOBALE
// =============================================================================

@Configuration
class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}

// =============================================================================
// GLOBAL EXCEPTION HANDLER
// =============================================================================

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleParseError(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Corps de requête invalide ou manquant : " + ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Erreur interne : " + ex.getMessage()));
    }
}

// =============================================================================
// SECTION 1 — ENTITÉS JPA (schéma "sage")
// =============================================================================

// --- Dossier ---

@Entity
@Table(name = "P_DOSSIER", schema = "sage")
class Dossier {
    @Id
    @Column(name = "DO_Nom", length = 35)
    private String nom;
    @Column(name = "DO_Intitule", length = 69, nullable = false)
    private String intitule;
    @Column(name = "DO_SiretNIC", length = 14)
    private String siretNic;
    @Column(name = "DO_CodeAPE", length = 10)
    private String codeApe;
    @Column(name = "DO_Adresse", length = 35)
    private String adresse;
    @Column(name = "DO_Complement", length = 35)
    private String complement;
    @Column(name = "DO_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "DO_Ville", length = 35)
    private String ville;
    @Column(name = "DO_Pays", length = 35)
    private String pays;
    @Column(name = "DO_Telephone", length = 21)
    private String telephone;
    @Column(name = "DO_Telecopie", length = 21)
    private String telecopie;
    @Column(name = "DO_Email", length = 69)
    private String email;
    @Column(name = "DO_SiteWeb", length = 69)
    private String siteWeb;
    @Column(name = "DO_ExerciceCourant")
    private Integer exerciceCourant;
    @Column(name = "DO_PeriodeDe")
    private LocalDate periodeDe;
    @Column(name = "DO_PeriodeA")
    private LocalDate periodeA;
    @Column(name = "DO_DebutExercice")
    private LocalDate debutExercice;
    @Column(name = "DO_FinExercice")
    private LocalDate finExercice;
    @Column(name = "DO_NomSociete", length = 35)
    private String nomSociete;
    @Column(name = "DO_Capital", precision = 13, scale = 2)
    private BigDecimal capital;
    @Column(name = "DO_FormeJuridique", length = 35)
    private String formeJuridique;
    @Column(name = "DO_RCS", length = 35)
    private String rcs;
    @Column(name = "DO_NumeroTVA", length = 20)
    private String numeroTva;
    @Column(name = "DO_Devise", length = 3)
    private String devise = "EUR";
    @Column(name = "DO_TypeCompta")
    private Integer typeCompta = 1;
    @Column(name = "DO_NbDecimale")
    private Integer nbDecimale = 2;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getSiretNic() {
        return siretNic;
    }

    public void setSiretNic(String siretNic) {
        this.siretNic = siretNic;
    }

    public String getCodeApe() {
        return codeApe;
    }

    public void setCodeApe(String codeApe) {
        this.codeApe = codeApe;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelecopie() {
        return telecopie;
    }

    public void setTelecopie(String telecopie) {
        this.telecopie = telecopie;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSiteWeb() {
        return siteWeb;
    }

    public void setSiteWeb(String siteWeb) {
        this.siteWeb = siteWeb;
    }

    public Integer getExerciceCourant() {
        return exerciceCourant;
    }

    public void setExerciceCourant(Integer exerciceCourant) {
        this.exerciceCourant = exerciceCourant;
    }

    public LocalDate getPeriodeDe() {
        return periodeDe;
    }

    public void setPeriodeDe(LocalDate periodeDe) {
        this.periodeDe = periodeDe;
    }

    public LocalDate getPeriodeA() {
        return periodeA;
    }

    public void setPeriodeA(LocalDate periodeA) {
        this.periodeA = periodeA;
    }

    public LocalDate getDebutExercice() {
        return debutExercice;
    }

    public void setDebutExercice(LocalDate debutExercice) {
        this.debutExercice = debutExercice;
    }

    public LocalDate getFinExercice() {
        return finExercice;
    }

    public void setFinExercice(LocalDate finExercice) {
        this.finExercice = finExercice;
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public String getFormeJuridique() {
        return formeJuridique;
    }

    public void setFormeJuridique(String formeJuridique) {
        this.formeJuridique = formeJuridique;
    }

    public String getRcs() {
        return rcs;
    }

    public void setRcs(String rcs) {
        this.rcs = rcs;
    }

    public String getNumeroTva() {
        return numeroTva;
    }

    public void setNumeroTva(String numeroTva) {
        this.numeroTva = numeroTva;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public Integer getTypeCompta() {
        return typeCompta;
    }

    public void setTypeCompta(Integer typeCompta) {
        this.typeCompta = typeCompta;
    }

    public Integer getNbDecimale() {
        return nbDecimale;
    }

    public void setNbDecimale(Integer nbDecimale) {
        this.nbDecimale = nbDecimale;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Utilisateur ---

@Entity
@Table(name = "P_UTILISATEUR", schema = "sage")
class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UT_No")
    private Integer id;
    @Column(name = "UT_Login", length = 35, nullable = false, unique = true)
    private String login;
    @Column(name = "UT_Nom", length = 35)
    private String nom;
    @Column(name = "UT_Prenom", length = 35)
    private String prenom;
    @Column(name = "UT_Email", length = 69)
    private String email;
    @Column(name = "UT_Profil")
    private Integer profil = 0;
    @Column(name = "UT_Actif")
    private Integer actif = 1;
    @Column(name = "UT_DateCreate")
    private LocalDate dateCreate = LocalDate.now();
    @Column(name = "UT_DernierConnexion")
    private LocalDateTime dernierConnexion;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getProfil() {
        return profil;
    }

    public void setProfil(Integer profil) {
        this.profil = profil;
    }

    public Integer getActif() {
        return actif;
    }

    public void setActif(Integer actif) {
        this.actif = actif;
    }

    public LocalDate getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDate dateCreate) {
        this.dateCreate = dateCreate;
    }

    public LocalDateTime getDernierConnexion() {
        return dernierConnexion;
    }

    public void setDernierConnexion(LocalDateTime dernierConnexion) {
        this.dernierConnexion = dernierConnexion;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Parametre (clé composite) ---

class ParametreId implements Serializable {
    private String champ;
    private Integer module;

    public ParametreId() {
    }

    public ParametreId(String champ, Integer module) {
        this.champ = champ;
        this.module = module;
    }

    public String getChamp() {
        return champ;
    }

    public void setChamp(String champ) {
        this.champ = champ;
    }

    public Integer getModule() {
        return module;
    }

    public void setModule(Integer module) {
        this.module = module;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ParametreId p))
            return false;
        return Objects.equals(champ, p.champ) && Objects.equals(module, p.module);
    }

    @Override
    public int hashCode() {
        return Objects.hash(champ, module);
    }
}

@Entity
@Table(name = "P_PARAM", schema = "sage")
@IdClass(ParametreId.class)
class Parametre {
    @Id
    @Column(name = "PA_Champ", length = 35)
    private String champ;
    @Id
    @Column(name = "PA_Module")
    private Integer module;
    @Column(name = "PA_Valeur", length = 255)
    private String valeur;

    public String getChamp() {
        return champ;
    }

    public void setChamp(String champ) {
        this.champ = champ;
    }

    public Integer getModule() {
        return module;
    }

    public void setModule(Integer module) {
        this.module = module;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }
}

// --- Devise ---

@Entity
@Table(name = "P_DEVISE", schema = "sage")
class Devise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DE_No")
    private Integer id;
    @Column(name = "DE_Code", length = 3, nullable = false)
    private String code;
    @Column(name = "DE_Intitule", length = 35)
    private String intitule;
    @Column(name = "DE_NbDecimale")
    private Integer nbDecimale = 2;
    @Column(name = "DE_Unite", length = 35)
    private String unite;
    @Column(name = "DE_Centime", length = 35)
    private String centime;
    @Column(name = "DE_TauxChange", precision = 15, scale = 6)
    private BigDecimal tauxChange = BigDecimal.ONE;
    @Column(name = "DE_DateTaux")
    private LocalDate dateTaux;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public Integer getNbDecimale() {
        return nbDecimale;
    }

    public void setNbDecimale(Integer nbDecimale) {
        this.nbDecimale = nbDecimale;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public String getCentime() {
        return centime;
    }

    public void setCentime(String centime) {
        this.centime = centime;
    }

    public BigDecimal getTauxChange() {
        return tauxChange;
    }

    public void setTauxChange(BigDecimal tauxChange) {
        this.tauxChange = tauxChange;
    }

    public LocalDate getDateTaux() {
        return dateTaux;
    }

    public void setDateTaux(LocalDate dateTaux) {
        this.dateTaux = dateTaux;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- CompteGeneral ---

@Entity
@Table(name = "F_COMPTEG", schema = "sage")
class CompteGeneral {
    @Id
    @Column(name = "CG_Num", length = 13)
    private String numero;
    @Column(name = "CG_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "CG_Intitule", length = 69, nullable = false)
    private String intitule;
    @Column(name = "CG_Classement", length = 17)
    private String classement;
    @Column(name = "CG_Lettrage")
    private Integer lettrage = 0;
    @Column(name = "CG_Regroup", length = 13)
    private String regroup;
    @Column(name = "CG_Saut")
    private Integer saut = 0;
    @Column(name = "CG_Report")
    private Integer report = 0;
    @Column(name = "CG_DebitDev", precision = 13, scale = 2)
    private BigDecimal debitDev = BigDecimal.ZERO;
    @Column(name = "CG_CreditDev", precision = 13, scale = 2)
    private BigDecimal creditDev = BigDecimal.ZERO;
    @Column(name = "CG_Qualite")
    private Integer qualite = 0;
    @Column(name = "CG_Siren", length = 14)
    private String siren;
    @Column(name = "CG_Achat")
    private Integer achat = 0;
    @Column(name = "CG_Vente")
    private Integer vente = 0;
    @Column(name = "CG_TVA")
    private Integer tva = 0;
    @Column(name = "CG_CompAux")
    private Integer compAux = 0;
    @Column(name = "CG_Fiscal")
    private Integer fiscal = 0;
    @Column(name = "CG_Analytique")
    private Integer analytique = 0;
    @Column(name = "CG_Devise")
    private Integer devise = 0;
    @Column(name = "CG_Quantite")
    private Integer quantite = 0;
    @Column(name = "CG_Param")
    private Integer param = 0;
    @Column(name = "CG_TvaOpp")
    private Integer tvaOpp = 0;
    @Column(name = "CG_Report_C", length = 13)
    private String reportC;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public Integer getLettrage() {
        return lettrage;
    }

    public void setLettrage(Integer lettrage) {
        this.lettrage = lettrage;
    }

    public String getRegroup() {
        return regroup;
    }

    public void setRegroup(String regroup) {
        this.regroup = regroup;
    }

    public Integer getSaut() {
        return saut;
    }

    public void setSaut(Integer saut) {
        this.saut = saut;
    }

    public Integer getReport() {
        return report;
    }

    public void setReport(Integer report) {
        this.report = report;
    }

    public BigDecimal getDebitDev() {
        return debitDev;
    }

    public void setDebitDev(BigDecimal debitDev) {
        this.debitDev = debitDev;
    }

    public BigDecimal getCreditDev() {
        return creditDev;
    }

    public void setCreditDev(BigDecimal creditDev) {
        this.creditDev = creditDev;
    }

    public Integer getQualite() {
        return qualite;
    }

    public void setQualite(Integer qualite) {
        this.qualite = qualite;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public Integer getAchat() {
        return achat;
    }

    public void setAchat(Integer achat) {
        this.achat = achat;
    }

    public Integer getVente() {
        return vente;
    }

    public void setVente(Integer vente) {
        this.vente = vente;
    }

    public Integer getTva() {
        return tva;
    }

    public void setTva(Integer tva) {
        this.tva = tva;
    }

    public Integer getCompAux() {
        return compAux;
    }

    public void setCompAux(Integer compAux) {
        this.compAux = compAux;
    }

    public Integer getFiscal() {
        return fiscal;
    }

    public void setFiscal(Integer fiscal) {
        this.fiscal = fiscal;
    }

    public Integer getAnalytique() {
        return analytique;
    }

    public void setAnalytique(Integer analytique) {
        this.analytique = analytique;
    }

    public Integer getDevise() {
        return devise;
    }

    public void setDevise(Integer devise) {
        this.devise = devise;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Integer getParam() {
        return param;
    }

    public void setParam(Integer param) {
        this.param = param;
    }

    public Integer getTvaOpp() {
        return tvaOpp;
    }

    public void setTvaOpp(Integer tvaOpp) {
        this.tvaOpp = tvaOpp;
    }

    public String getReportC() {
        return reportC;
    }

    public void setReportC(String reportC) {
        this.reportC = reportC;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Journal ---

@Entity
@Table(name = "F_JOURNAL", schema = "sage")
class Journal {
    @Id
    @Column(name = "JO_Num", length = 6)
    private String numero;
    @Column(name = "JO_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "JO_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "JO_Sens")
    private Integer sens = 0;
    @Column(name = "JO_BMMO")
    private Integer bmmo = 0;
    @Column(name = "JO_Contrepartie")
    private Integer contrepartie = 0;
    @Column(name = "JO_NumContrepartie", length = 13)
    private String numContrepartie;
    @Column(name = "JO_NumPiece")
    private Integer numPiece = 0;
    @Column(name = "JO_Classement", length = 17)
    private String classement;
    @Column(name = "JO_Analytique")
    private Integer analytique = 0;
    @Column(name = "JO_Devise")
    private Integer devise = 0;
    @Column(name = "JO_TaxeEnc")
    private Integer taxeEnc = 0;
    @Column(name = "JO_TypeValidation")
    private Integer typeValidation = 0;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public Integer getSens() {
        return sens;
    }

    public void setSens(Integer sens) {
        this.sens = sens;
    }

    public Integer getBmmo() {
        return bmmo;
    }

    public void setBmmo(Integer bmmo) {
        this.bmmo = bmmo;
    }

    public Integer getContrepartie() {
        return contrepartie;
    }

    public void setContrepartie(Integer contrepartie) {
        this.contrepartie = contrepartie;
    }

    public String getNumContrepartie() {
        return numContrepartie;
    }

    public void setNumContrepartie(String numContrepartie) {
        this.numContrepartie = numContrepartie;
    }

    public Integer getNumPiece() {
        return numPiece;
    }

    public void setNumPiece(Integer numPiece) {
        this.numPiece = numPiece;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public Integer getAnalytique() {
        return analytique;
    }

    public void setAnalytique(Integer analytique) {
        this.analytique = analytique;
    }

    public Integer getDevise() {
        return devise;
    }

    public void setDevise(Integer devise) {
        this.devise = devise;
    }

    public Integer getTaxeEnc() {
        return taxeEnc;
    }

    public void setTaxeEnc(Integer taxeEnc) {
        this.taxeEnc = taxeEnc;
    }

    public Integer getTypeValidation() {
        return typeValidation;
    }

    public void setTypeValidation(Integer typeValidation) {
        this.typeValidation = typeValidation;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Taxe ---

@Entity
@Table(name = "F_TAXE", schema = "sage")
class Taxe {
    @Id
    @Column(name = "TA_Code", length = 4)
    private String code;
    @Column(name = "TA_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "TA_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "TA_Taux", precision = 6, scale = 4)
    private BigDecimal taux = BigDecimal.ZERO;
    @Column(name = "TA_Sens")
    private Integer sens = 0;
    @Column(name = "TA_CompteA", length = 13)
    private String compteA;
    @Column(name = "TA_CompteD", length = 13)
    private String compteD;
    @Column(name = "TA_CompteSE", length = 13)
    private String compteSE;
    @Column(name = "TA_Territorialite")
    private Integer territorialite = 0;
    @Column(name = "TA_TauxReduit", precision = 6, scale = 4)
    private BigDecimal tauxReduit = BigDecimal.ZERO;
    @Column(name = "TA_TypeTaux")
    private Integer typeTaux = 0;
    @Column(name = "TA_Regime")
    private Integer regime = 0;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        this.taux = taux;
    }

    public Integer getSens() {
        return sens;
    }

    public void setSens(Integer sens) {
        this.sens = sens;
    }

    public String getCompteA() {
        return compteA;
    }

    public void setCompteA(String compteA) {
        this.compteA = compteA;
    }

    public String getCompteD() {
        return compteD;
    }

    public void setCompteD(String compteD) {
        this.compteD = compteD;
    }

    public String getCompteSE() {
        return compteSE;
    }

    public void setCompteSE(String compteSE) {
        this.compteSE = compteSE;
    }

    public Integer getTerritorialite() {
        return territorialite;
    }

    public void setTerritorialite(Integer territorialite) {
        this.territorialite = territorialite;
    }

    public BigDecimal getTauxReduit() {
        return tauxReduit;
    }

    public void setTauxReduit(BigDecimal tauxReduit) {
        this.tauxReduit = tauxReduit;
    }

    public Integer getTypeTaux() {
        return typeTaux;
    }

    public void setTypeTaux(Integer typeTaux) {
        this.typeTaux = typeTaux;
    }

    public Integer getRegime() {
        return regime;
    }

    public void setRegime(Integer regime) {
        this.regime = regime;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Reglement (mode de règlement) ---

@Entity
@Table(name = "F_REGLEMENTT", schema = "sage")
class ModeReglement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RE_No")
    private Integer id;
    @Column(name = "RE_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "RE_TypeEch")
    private Integer typeEch = 0;
    @Column(name = "RE_NbJour")
    private Integer nbJour = 0;
    @Column(name = "RE_TypeJour")
    private Integer typeJour = 0;
    @Column(name = "RE_JourTb")
    private Integer jourTb = 0;
    @Column(name = "RE_FinMois")
    private Integer finMois = 0;
    @Column(name = "RE_NbMens")
    private Integer nbMens = 0;
    @Column(name = "RE_Paiement")
    private Integer paiement = 0;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public Integer getTypeEch() {
        return typeEch;
    }

    public void setTypeEch(Integer typeEch) {
        this.typeEch = typeEch;
    }

    public Integer getNbJour() {
        return nbJour;
    }

    public void setNbJour(Integer nbJour) {
        this.nbJour = nbJour;
    }

    public Integer getTypeJour() {
        return typeJour;
    }

    public void setTypeJour(Integer typeJour) {
        this.typeJour = typeJour;
    }

    public Integer getJourTb() {
        return jourTb;
    }

    public void setJourTb(Integer jourTb) {
        this.jourTb = jourTb;
    }

    public Integer getFinMois() {
        return finMois;
    }

    public void setFinMois(Integer finMois) {
        this.finMois = finMois;
    }

    public Integer getNbMens() {
        return nbMens;
    }

    public void setNbMens(Integer nbMens) {
        this.nbMens = nbMens;
    }

    public Integer getPaiement() {
        return paiement;
    }

    public void setPaiement(Integer paiement) {
        this.paiement = paiement;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Representant ---

@Entity
@Table(name = "F_REPRESENTANT", schema = "sage")
class Representant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CO_No")
    private Integer id;
    @Column(name = "CO_Nom", length = 35, nullable = false)
    private String nom;
    @Column(name = "CO_Prenom", length = 35)
    private String prenom;
    @Column(name = "CO_Abrege", length = 17)
    private String abrege;
    @Column(name = "CO_Telephone", length = 21)
    private String telephone;
    @Column(name = "CO_Telecopie", length = 21)
    private String telecopie;
    @Column(name = "CO_Email", length = 69)
    private String email;
    @Column(name = "CO_Portable", length = 21)
    private String portable;
    @Column(name = "CO_Civilite")
    private Integer civilite = 0;
    @Column(name = "CO_Statut")
    private Integer statut = 0;
    @Column(name = "CO_TauxCommission", precision = 7, scale = 4)
    private BigDecimal tauxCommission = BigDecimal.ZERO;
    @Column(name = "CO_CG_Num", length = 13)
    private String cgNum;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAbrege() {
        return abrege;
    }

    public void setAbrege(String abrege) {
        this.abrege = abrege;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelecopie() {
        return telecopie;
    }

    public void setTelecopie(String telecopie) {
        this.telecopie = telecopie;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPortable() {
        return portable;
    }

    public void setPortable(String portable) {
        this.portable = portable;
    }

    public Integer getCivilite() {
        return civilite;
    }

    public void setCivilite(Integer civilite) {
        this.civilite = civilite;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public BigDecimal getTauxCommission() {
        return tauxCommission;
    }

    public void setTauxCommission(BigDecimal tauxCommission) {
        this.tauxCommission = tauxCommission;
    }

    public String getCgNum() {
        return cgNum;
    }

    public void setCgNum(String cgNum) {
        this.cgNum = cgNum;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Categorie Tiers ---

@Entity
@Table(name = "F_CATEGORIE", schema = "sage")
class CategorieTiers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CAT_No")
    private Integer id;
    @Column(name = "CAT_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "CAT_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "CAT_Classement", length = 17)
    private String classement;
    @Column(name = "CG_NumPrinc", length = 13)
    private String cgNumPrinc;
    @Column(name = "RE_No")
    private Integer reglementId;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public String getCgNumPrinc() {
        return cgNumPrinc;
    }

    public void setCgNumPrinc(String cgNumPrinc) {
        this.cgNumPrinc = cgNumPrinc;
    }

    public Integer getReglementId() {
        return reglementId;
    }

    public void setReglementId(Integer reglementId) {
        this.reglementId = reglementId;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- CompteTiers ---

@Entity
@Table(name = "F_COMPTET", schema = "sage")
class CompteTiers {
    @Id
    @Column(name = "CT_Num", length = 17)
    private String numero;
    @Column(name = "CT_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "CT_Intitule", length = 69, nullable = false)
    private String intitule;
    @Column(name = "CT_Classement", length = 17)
    private String classement;
    @Column(name = "CT_Qualite")
    private Integer qualite = 0;
    @Column(name = "CT_Civilite")
    private Integer civilite = 0;
    @Column(name = "CT_Adresse", length = 35)
    private String adresse;
    @Column(name = "CT_Complement", length = 35)
    private String complement;
    @Column(name = "CT_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "CT_Ville", length = 35)
    private String ville;
    @Column(name = "CT_CodeRegion", length = 35)
    private String codeRegion;
    @Column(name = "CT_Pays", length = 35)
    private String pays;
    @Column(name = "CT_Telephone", length = 21)
    private String telephone;
    @Column(name = "CT_Telecopie", length = 21)
    private String telecopie;
    @Column(name = "CT_Email", length = 69)
    private String email;
    @Column(name = "CT_Site", length = 69)
    private String site;
    @Column(name = "CT_Siren", length = 14)
    private String siren;
    @Column(name = "CT_Nic", length = 5)
    private String nic;
    @Column(name = "CT_NumPayeur", length = 17)
    private String numPayeur;
    @Column(name = "CT_Ape", length = 10)
    private String ape;
    @Column(name = "CT_Tva")
    private Integer tva = 0;
    @Column(name = "CT_NumTva", length = 20)
    private String numTva;
    @Column(name = "CT_Assujetti")
    private Integer assujetti = 1;
    @Column(name = "CT_Contact", length = 35)
    private String contact;
    @Column(name = "CG_NumPrinc", length = 13)
    private String cgNumPrinc;
    @Column(name = "CG_NumAux", length = 13)
    private String cgNumAux;
    @Column(name = "N_CatCompta")
    private Integer catCompta = 0;
    @Column(name = "CAT_No")
    private Integer categorieId;
    @Column(name = "CO_No")
    private Integer representantId;
    @Column(name = "RE_No")
    private Integer reglementId;
    @Column(name = "DE_No")
    private Integer deviseId;
    @Column(name = "CT_DebitEnc", precision = 13, scale = 2)
    private BigDecimal debitEnc = BigDecimal.ZERO;
    @Column(name = "CT_CreditEnc", precision = 13, scale = 2)
    private BigDecimal creditEnc = BigDecimal.ZERO;
    @Column(name = "CT_Debit", precision = 13, scale = 2)
    private BigDecimal debit = BigDecimal.ZERO;
    @Column(name = "CT_Credit", precision = 13, scale = 2)
    private BigDecimal credit = BigDecimal.ZERO;
    @Column(name = "CT_Encours", precision = 13, scale = 2)
    private BigDecimal encours = BigDecimal.ZERO;
    @Column(name = "CT_Langue")
    private Integer langue = 0;
    @Column(name = "CT_Coface", length = 35)
    private String coface;
    @Column(name = "CT_CodeNAF", length = 10)
    private String codeNaf;
    @Column(name = "CT_Facture")
    private Integer facture = 1;
    @Column(name = "CT_DateCreate")
    private LocalDate dateCreate = LocalDate.now();
    @Column(name = "CT_DateModif")
    private LocalDate dateModif;
    @Column(name = "CT_Sommeil")
    private Integer sommeil = 0;
    @Column(name = "CT_BLFact")
    private Integer blFact = 0;
    @Column(name = "CT_SuiviEnc")
    private Integer suiviEnc = 0;
    @Column(name = "CT_TypeCrea")
    private Integer typeCrea = 0;
    @Column(name = "CT_FormeJuridique", length = 35)
    private String formeJuridique;
    @Column(name = "CT_RCS", length = 35)
    private String rcs;
    @Column(name = "CT_Capital", precision = 13, scale = 2)
    private BigDecimal capital = BigDecimal.ZERO;
    @Column(name = "CT_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "CT_NoteSaisie", columnDefinition = "TEXT")
    private String noteSaisie;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public Integer getQualite() {
        return qualite;
    }

    public void setQualite(Integer qualite) {
        this.qualite = qualite;
    }

    public Integer getCivilite() {
        return civilite;
    }

    public void setCivilite(Integer civilite) {
        this.civilite = civilite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelecopie() {
        return telecopie;
    }

    public void setTelecopie(String telecopie) {
        this.telecopie = telecopie;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public String getNumPayeur() {
        return numPayeur;
    }

    public void setNumPayeur(String numPayeur) {
        this.numPayeur = numPayeur;
    }

    public String getApe() {
        return ape;
    }

    public void setApe(String ape) {
        this.ape = ape;
    }

    public Integer getTva() {
        return tva;
    }

    public void setTva(Integer tva) {
        this.tva = tva;
    }

    public String getNumTva() {
        return numTva;
    }

    public void setNumTva(String numTva) {
        this.numTva = numTva;
    }

    public Integer getAssujetti() {
        return assujetti;
    }

    public void setAssujetti(Integer assujetti) {
        this.assujetti = assujetti;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getCgNumPrinc() {
        return cgNumPrinc;
    }

    public void setCgNumPrinc(String cgNumPrinc) {
        this.cgNumPrinc = cgNumPrinc;
    }

    public String getCgNumAux() {
        return cgNumAux;
    }

    public void setCgNumAux(String cgNumAux) {
        this.cgNumAux = cgNumAux;
    }

    public Integer getCatCompta() {
        return catCompta;
    }

    public void setCatCompta(Integer catCompta) {
        this.catCompta = catCompta;
    }

    public Integer getCategorieId() {
        return categorieId;
    }

    public void setCategorieId(Integer categorieId) {
        this.categorieId = categorieId;
    }

    public Integer getRepresentantId() {
        return representantId;
    }

    public void setRepresentantId(Integer representantId) {
        this.representantId = representantId;
    }

    public Integer getReglementId() {
        return reglementId;
    }

    public void setReglementId(Integer reglementId) {
        this.reglementId = reglementId;
    }

    public Integer getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Integer deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getDebitEnc() {
        return debitEnc;
    }

    public void setDebitEnc(BigDecimal debitEnc) {
        this.debitEnc = debitEnc;
    }

    public BigDecimal getCreditEnc() {
        return creditEnc;
    }

    public void setCreditEnc(BigDecimal creditEnc) {
        this.creditEnc = creditEnc;
    }

    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public BigDecimal getEncours() {
        return encours;
    }

    public void setEncours(BigDecimal encours) {
        this.encours = encours;
    }

    public Integer getLangue() {
        return langue;
    }

    public void setLangue(Integer langue) {
        this.langue = langue;
    }

    public String getCoface() {
        return coface;
    }

    public void setCoface(String coface) {
        this.coface = coface;
    }

    public String getCodeNaf() {
        return codeNaf;
    }

    public void setCodeNaf(String codeNaf) {
        this.codeNaf = codeNaf;
    }

    public Integer getFacture() {
        return facture;
    }

    public void setFacture(Integer facture) {
        this.facture = facture;
    }

    public LocalDate getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDate dateCreate) {
        this.dateCreate = dateCreate;
    }

    public LocalDate getDateModif() {
        return dateModif;
    }

    public void setDateModif(LocalDate dateModif) {
        this.dateModif = dateModif;
    }

    public Integer getSommeil() {
        return sommeil;
    }

    public void setSommeil(Integer sommeil) {
        this.sommeil = sommeil;
    }

    public Integer getBlFact() {
        return blFact;
    }

    public void setBlFact(Integer blFact) {
        this.blFact = blFact;
    }

    public Integer getSuiviEnc() {
        return suiviEnc;
    }

    public void setSuiviEnc(Integer suiviEnc) {
        this.suiviEnc = suiviEnc;
    }

    public Integer getTypeCrea() {
        return typeCrea;
    }

    public void setTypeCrea(Integer typeCrea) {
        this.typeCrea = typeCrea;
    }

    public String getFormeJuridique() {
        return formeJuridique;
    }

    public void setFormeJuridique(String formeJuridique) {
        this.formeJuridique = formeJuridique;
    }

    public String getRcs() {
        return rcs;
    }

    public void setRcs(String rcs) {
        this.rcs = rcs;
    }

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getNoteSaisie() {
        return noteSaisie;
    }

    public void setNoteSaisie(String noteSaisie) {
        this.noteSaisie = noteSaisie;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Famille Articles ---

@Entity
@Table(name = "F_FAMILLE", schema = "sage")
class Famille {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FA_No")
    private Integer id;
    @Column(name = "FA_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "FA_Classement", length = 17)
    private String classement;
    @Column(name = "FA_CodeFamille", length = 10)
    private String codeFamille;
    @Column(name = "FA_Type")
    private Integer type = 0;
    @Column(name = "FA_Suivi")
    private Integer suivi = 1;
    @Column(name = "FA_SuiviLot")
    private Integer suiviLot = 0;
    @Column(name = "FA_Contremarque")
    private Integer contremarque = 0;
    @Column(name = "FA_Transfert")
    private Integer transfert = 0;
    @Column(name = "FA_NbColis")
    private Integer nbColis = 1;
    @Column(name = "FA_Garantie")
    private Integer garantie = 0;
    @Column(name = "FA_DureeGarantie")
    private Integer dureeGarantie = 0;
    @Column(name = "CG_NumCpt", length = 13)
    private String cgNumCpt;
    @Column(name = "CG_NumVte", length = 13)
    private String cgNumVte;
    @Column(name = "CG_NumAch", length = 13)
    private String cgNumAch;
    @Column(name = "TA_TvaCode", length = 4)
    private String tvaCode;
    @Column(name = "FA_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public String getCodeFamille() {
        return codeFamille;
    }

    public void setCodeFamille(String codeFamille) {
        this.codeFamille = codeFamille;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getSuivi() {
        return suivi;
    }

    public void setSuivi(Integer suivi) {
        this.suivi = suivi;
    }

    public Integer getSuiviLot() {
        return suiviLot;
    }

    public void setSuiviLot(Integer suiviLot) {
        this.suiviLot = suiviLot;
    }

    public Integer getContremarque() {
        return contremarque;
    }

    public void setContremarque(Integer contremarque) {
        this.contremarque = contremarque;
    }

    public Integer getTransfert() {
        return transfert;
    }

    public void setTransfert(Integer transfert) {
        this.transfert = transfert;
    }

    public Integer getNbColis() {
        return nbColis;
    }

    public void setNbColis(Integer nbColis) {
        this.nbColis = nbColis;
    }

    public Integer getGarantie() {
        return garantie;
    }

    public void setGarantie(Integer garantie) {
        this.garantie = garantie;
    }

    public Integer getDureeGarantie() {
        return dureeGarantie;
    }

    public void setDureeGarantie(Integer dureeGarantie) {
        this.dureeGarantie = dureeGarantie;
    }

    public String getCgNumCpt() {
        return cgNumCpt;
    }

    public void setCgNumCpt(String cgNumCpt) {
        this.cgNumCpt = cgNumCpt;
    }

    public String getCgNumVte() {
        return cgNumVte;
    }

    public void setCgNumVte(String cgNumVte) {
        this.cgNumVte = cgNumVte;
    }

    public String getCgNumAch() {
        return cgNumAch;
    }

    public void setCgNumAch(String cgNumAch) {
        this.cgNumAch = cgNumAch;
    }

    public String getTvaCode() {
        return tvaCode;
    }

    public void setTvaCode(String tvaCode) {
        this.tvaCode = tvaCode;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Depot ---

@Entity
@Table(name = "F_DEPOT", schema = "sage")
class Depot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DE_No")
    private Integer id;
    @Column(name = "DE_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "DE_Adresse", length = 35)
    private String adresse;
    @Column(name = "DE_Complement", length = 35)
    private String complement;
    @Column(name = "DE_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "DE_Ville", length = 35)
    private String ville;
    @Column(name = "DE_Pays", length = 35)
    private String pays;
    @Column(name = "DE_Telephone", length = 21)
    private String telephone;
    @Column(name = "DE_Principal")
    private Integer principal = 0;
    @Column(name = "DE_Type")
    private Integer type = 0;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Integer getPrincipal() {
        return principal;
    }

    public void setPrincipal(Integer principal) {
        this.principal = principal;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Article ---

@Entity
@Table(name = "F_ARTICLE", schema = "sage")
class Article {
    @Id
    @Column(name = "AR_Ref", length = 19)
    private String reference;
    @Column(name = "FA_No")
    private Integer familleId;
    @Column(name = "AR_Type", nullable = false)
    private Integer type = 0;
    @Column(name = "AR_Intitule", length = 69, nullable = false)
    private String intitule;
    @Column(name = "AR_Classement", length = 17)
    private String classement;
    @Column(name = "AR_SousRef", length = 19)
    private String sousRef;
    @Column(name = "AR_Raccourci", length = 9)
    private String raccourci;
    @Column(name = "AR_CodeBarre", length = 18)
    private String codeBarre;
    @Column(name = "AR_Gamme1")
    private Integer gamme1 = 0;
    @Column(name = "AR_Gamme2")
    private Integer gamme2 = 0;
    @Column(name = "AR_Suivi")
    private Integer suivi = 0;
    @Column(name = "AR_Contremarque")
    private Integer contremarque = 0;
    @Column(name = "AR_PAMP", precision = 19, scale = 8)
    private BigDecimal pamp = BigDecimal.ZERO;
    @Column(name = "AR_PoidsNet", precision = 13, scale = 6)
    private BigDecimal poidsNet = BigDecimal.ZERO;
    @Column(name = "AR_PoidsBrut", precision = 13, scale = 6)
    private BigDecimal poidsBrut = BigDecimal.ZERO;
    @Column(name = "AR_Volume", precision = 13, scale = 6)
    private BigDecimal volume = BigDecimal.ZERO;
    @Column(name = "UN_No")
    private Integer uniteId;
    @Column(name = "AR_UniteVen")
    private Integer uniteVenId;
    @Column(name = "AR_UnitAch")
    private Integer uniteAchId;
    @Column(name = "AR_Coef", precision = 13, scale = 6)
    private BigDecimal coef = BigDecimal.ONE;
    @Column(name = "AR_PxVen", precision = 13, scale = 6)
    private BigDecimal pxVen = BigDecimal.ZERO;
    @Column(name = "AR_PxAch", precision = 13, scale = 6)
    private BigDecimal pxAch = BigDecimal.ZERO;
    @Column(name = "AR_PxRev", precision = 13, scale = 6)
    private BigDecimal pxRev = BigDecimal.ZERO;
    @Column(name = "AR_Remise", precision = 7, scale = 4)
    private BigDecimal remise = BigDecimal.ZERO;
    @Column(name = "TA_TvaCode", length = 4)
    private String tvaCode;
    @Column(name = "TA_TvaDep", length = 4)
    private String tvaDep;
    @Column(name = "CG_NumCpt", length = 13)
    private String cgNumCpt;
    @Column(name = "CG_NumVte", length = 13)
    private String cgNumVte;
    @Column(name = "CG_NumAch", length = 13)
    private String cgNumAch;
    @Column(name = "AR_StockMini", precision = 13, scale = 6)
    private BigDecimal stockMini = BigDecimal.ZERO;
    @Column(name = "AR_StockMaxi", precision = 13, scale = 6)
    private BigDecimal stockMaxi = BigDecimal.ZERO;
    @Column(name = "AR_QteReappro", precision = 13, scale = 6)
    private BigDecimal qteReappro = BigDecimal.ZERO;
    @Column(name = "AR_Delai")
    private Integer delai = 0;
    @Column(name = "AR_SuiviLot")
    private Integer suiviLot = 0;
    @Column(name = "AR_SuiviSN")
    private Integer suiviSN = 0;
    @Column(name = "AR_PrefixeSN", length = 4)
    private String prefixeSN;
    @Column(name = "AR_Nomenclature")
    private Integer nomenclature = 0;
    @Column(name = "AR_BL")
    private Integer bl = 1;
    @Column(name = "AR_Sommeil")
    private Integer sommeil = 0;
    @Column(name = "AR_RefFourniss", length = 19)
    private String refFourniss;
    @Column(name = "AR_Garantie")
    private Integer garantie = 0;
    @Column(name = "AR_DureeGarantie")
    private Integer dureeGarantie = 0;
    @Column(name = "AR_DateCreate")
    private LocalDate dateCreate = LocalDate.now();
    @Column(name = "AR_Description", columnDefinition = "TEXT")
    private String description;
    @Column(name = "AR_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "AR_NoteSaisie", columnDefinition = "TEXT")
    private String noteSaisie;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Integer getFamilleId() {
        return familleId;
    }

    public void setFamilleId(Integer familleId) {
        this.familleId = familleId;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getClassement() {
        return classement;
    }

    public void setClassement(String classement) {
        this.classement = classement;
    }

    public String getSousRef() {
        return sousRef;
    }

    public void setSousRef(String sousRef) {
        this.sousRef = sousRef;
    }

    public String getRaccourci() {
        return raccourci;
    }

    public void setRaccourci(String raccourci) {
        this.raccourci = raccourci;
    }

    public String getCodeBarre() {
        return codeBarre;
    }

    public void setCodeBarre(String codeBarre) {
        this.codeBarre = codeBarre;
    }

    public Integer getGamme1() {
        return gamme1;
    }

    public void setGamme1(Integer gamme1) {
        this.gamme1 = gamme1;
    }

    public Integer getGamme2() {
        return gamme2;
    }

    public void setGamme2(Integer gamme2) {
        this.gamme2 = gamme2;
    }

    public Integer getSuivi() {
        return suivi;
    }

    public void setSuivi(Integer suivi) {
        this.suivi = suivi;
    }

    public Integer getContremarque() {
        return contremarque;
    }

    public void setContremarque(Integer contremarque) {
        this.contremarque = contremarque;
    }

    public BigDecimal getPamp() {
        return pamp;
    }

    public void setPamp(BigDecimal pamp) {
        this.pamp = pamp;
    }

    public BigDecimal getPoidsNet() {
        return poidsNet;
    }

    public void setPoidsNet(BigDecimal poidsNet) {
        this.poidsNet = poidsNet;
    }

    public BigDecimal getPoidsBrut() {
        return poidsBrut;
    }

    public void setPoidsBrut(BigDecimal poidsBrut) {
        this.poidsBrut = poidsBrut;
    }

    public BigDecimal getVolume() {
        return volume;
    }

    public void setVolume(BigDecimal volume) {
        this.volume = volume;
    }

    public Integer getUniteId() {
        return uniteId;
    }

    public void setUniteId(Integer uniteId) {
        this.uniteId = uniteId;
    }

    public Integer getUniteVenId() {
        return uniteVenId;
    }

    public void setUniteVenId(Integer uniteVenId) {
        this.uniteVenId = uniteVenId;
    }

    public Integer getUniteAchId() {
        return uniteAchId;
    }

    public void setUniteAchId(Integer uniteAchId) {
        this.uniteAchId = uniteAchId;
    }

    public BigDecimal getCoef() {
        return coef;
    }

    public void setCoef(BigDecimal coef) {
        this.coef = coef;
    }

    public BigDecimal getPxVen() {
        return pxVen;
    }

    public void setPxVen(BigDecimal pxVen) {
        this.pxVen = pxVen;
    }

    public BigDecimal getPxAch() {
        return pxAch;
    }

    public void setPxAch(BigDecimal pxAch) {
        this.pxAch = pxAch;
    }

    public BigDecimal getPxRev() {
        return pxRev;
    }

    public void setPxRev(BigDecimal pxRev) {
        this.pxRev = pxRev;
    }

    public BigDecimal getRemise() {
        return remise;
    }

    public void setRemise(BigDecimal remise) {
        this.remise = remise;
    }

    public String getTvaCode() {
        return tvaCode;
    }

    public void setTvaCode(String tvaCode) {
        this.tvaCode = tvaCode;
    }

    public String getTvaDep() {
        return tvaDep;
    }

    public void setTvaDep(String tvaDep) {
        this.tvaDep = tvaDep;
    }

    public String getCgNumCpt() {
        return cgNumCpt;
    }

    public void setCgNumCpt(String cgNumCpt) {
        this.cgNumCpt = cgNumCpt;
    }

    public String getCgNumVte() {
        return cgNumVte;
    }

    public void setCgNumVte(String cgNumVte) {
        this.cgNumVte = cgNumVte;
    }

    public String getCgNumAch() {
        return cgNumAch;
    }

    public void setCgNumAch(String cgNumAch) {
        this.cgNumAch = cgNumAch;
    }

    public BigDecimal getStockMini() {
        return stockMini;
    }

    public void setStockMini(BigDecimal stockMini) {
        this.stockMini = stockMini;
    }

    public BigDecimal getStockMaxi() {
        return stockMaxi;
    }

    public void setStockMaxi(BigDecimal stockMaxi) {
        this.stockMaxi = stockMaxi;
    }

    public BigDecimal getQteReappro() {
        return qteReappro;
    }

    public void setQteReappro(BigDecimal qteReappro) {
        this.qteReappro = qteReappro;
    }

    public Integer getDelai() {
        return delai;
    }

    public void setDelai(Integer delai) {
        this.delai = delai;
    }

    public Integer getSuiviLot() {
        return suiviLot;
    }

    public void setSuiviLot(Integer suiviLot) {
        this.suiviLot = suiviLot;
    }

    public Integer getSuiviSN() {
        return suiviSN;
    }

    public void setSuiviSN(Integer suiviSN) {
        this.suiviSN = suiviSN;
    }

    public String getPrefixeSN() {
        return prefixeSN;
    }

    public void setPrefixeSN(String prefixeSN) {
        this.prefixeSN = prefixeSN;
    }

    public Integer getNomenclature() {
        return nomenclature;
    }

    public void setNomenclature(Integer nomenclature) {
        this.nomenclature = nomenclature;
    }

    public Integer getBl() {
        return bl;
    }

    public void setBl(Integer bl) {
        this.bl = bl;
    }

    public Integer getSommeil() {
        return sommeil;
    }

    public void setSommeil(Integer sommeil) {
        this.sommeil = sommeil;
    }

    public String getRefFourniss() {
        return refFourniss;
    }

    public void setRefFourniss(String refFourniss) {
        this.refFourniss = refFourniss;
    }

    public Integer getGarantie() {
        return garantie;
    }

    public void setGarantie(Integer garantie) {
        this.garantie = garantie;
    }

    public Integer getDureeGarantie() {
        return dureeGarantie;
    }

    public void setDureeGarantie(Integer dureeGarantie) {
        this.dureeGarantie = dureeGarantie;
    }

    public LocalDate getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDate dateCreate) {
        this.dateCreate = dateCreate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getNoteSaisie() {
        return noteSaisie;
    }

    public void setNoteSaisie(String noteSaisie) {
        this.noteSaisie = noteSaisie;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- ArtStock ---

@Entity
@Table(name = "F_ARTSTOCK", schema = "sage")
class ArtStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AS_No")
    private Long id;
    @Column(name = "AR_Ref", length = 19, nullable = false)
    private String articleRef;
    @Column(name = "DE_No", nullable = false)
    private Integer depotId;
    @Column(name = "AS_QteStock", precision = 13, scale = 6)
    private BigDecimal qteStock = BigDecimal.ZERO;
    @Column(name = "AS_QteReserv", precision = 13, scale = 6)
    private BigDecimal qteReserv = BigDecimal.ZERO;
    @Column(name = "AS_QteCommande", precision = 13, scale = 6)
    private BigDecimal qteCommande = BigDecimal.ZERO;
    @Column(name = "AS_PAMP", precision = 19, scale = 8)
    private BigDecimal pamp = BigDecimal.ZERO;
    @Column(name = "AS_MontantStock", precision = 13, scale = 2)
    private BigDecimal montantStock = BigDecimal.ZERO;
    @Column(name = "AS_StockMini", precision = 13, scale = 6)
    private BigDecimal stockMini = BigDecimal.ZERO;
    @Column(name = "AS_StockMaxi", precision = 13, scale = 6)
    private BigDecimal stockMaxi = BigDecimal.ZERO;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArticleRef() {
        return articleRef;
    }

    public void setArticleRef(String articleRef) {
        this.articleRef = articleRef;
    }

    public Integer getDepotId() {
        return depotId;
    }

    public void setDepotId(Integer depotId) {
        this.depotId = depotId;
    }

    public BigDecimal getQteStock() {
        return qteStock;
    }

    public void setQteStock(BigDecimal qteStock) {
        this.qteStock = qteStock;
    }

    public BigDecimal getQteReserv() {
        return qteReserv;
    }

    public void setQteReserv(BigDecimal qteReserv) {
        this.qteReserv = qteReserv;
    }

    public BigDecimal getQteCommande() {
        return qteCommande;
    }

    public void setQteCommande(BigDecimal qteCommande) {
        this.qteCommande = qteCommande;
    }

    public BigDecimal getPamp() {
        return pamp;
    }

    public void setPamp(BigDecimal pamp) {
        this.pamp = pamp;
    }

    public BigDecimal getMontantStock() {
        return montantStock;
    }

    public void setMontantStock(BigDecimal montantStock) {
        this.montantStock = montantStock;
    }

    public BigDecimal getStockMini() {
        return stockMini;
    }

    public void setStockMini(BigDecimal stockMini) {
        this.stockMini = stockMini;
    }

    public BigDecimal getStockMaxi() {
        return stockMaxi;
    }

    public void setStockMaxi(BigDecimal stockMaxi) {
        this.stockMaxi = stockMaxi;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- DocEntete (clé composite) ---

class DocEnteteId implements Serializable {
    private String piece;
    private Integer type;

    public DocEnteteId() {
    }

    public DocEnteteId(String piece, Integer type) {
        this.piece = piece;
        this.type = type;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof DocEnteteId d))
            return false;
        return Objects.equals(piece, d.piece) && Objects.equals(type, d.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(piece, type);
    }
}

@Entity
@Table(name = "F_DOCENTETE", schema = "sage")
@IdClass(DocEnteteId.class)
class DocEntete {
    @Id
    @Column(name = "DO_Piece", length = 13)
    private String piece;
    @Id
    @Column(name = "DO_Type")
    private Integer type;
    @Column(name = "DO_Date", nullable = false)
    private LocalDate date;
    @Column(name = "CT_Num", length = 17, nullable = false)
    private String tiersNumero;
    @Column(name = "DO_Ref", length = 17)
    private String ref;
    @Column(name = "DO_Tiers", length = 35)
    private String tiers;
    @Column(name = "DO_Intitule", length = 69)
    private String intitule;
    @Column(name = "DO_Adresse", length = 35)
    private String adresse;
    @Column(name = "DO_Complement", length = 35)
    private String complement;
    @Column(name = "DO_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "DO_Ville", length = 35)
    private String ville;
    @Column(name = "DO_CodeRegion", length = 35)
    private String codeRegion;
    @Column(name = "DO_Pays", length = 35)
    private String pays;
    @Column(name = "DO_Langue")
    private Integer langue = 0;
    @Column(name = "CO_No")
    private Integer representantId;
    @Column(name = "DO_Period")
    private LocalDate period;
    @Column(name = "DO_Devise", length = 3)
    private String devise = "EUR";
    @Column(name = "DE_No")
    private Integer depotId;
    @Column(name = "LI_No")
    private Integer livraisonId;
    @Column(name = "DO_Coord01", length = 35)
    private String coord01;
    @Column(name = "DO_Coord02", length = 35)
    private String coord02;
    @Column(name = "DO_Coord03", length = 35)
    private String coord03;
    @Column(name = "DO_Coord04", length = 35)
    private String coord04;
    @Column(name = "DO_TotalHT", precision = 13, scale = 2)
    private BigDecimal totalHt = BigDecimal.ZERO;
    @Column(name = "DO_TotalTTC", precision = 13, scale = 2)
    private BigDecimal totalTtc = BigDecimal.ZERO;
    @Column(name = "DO_TotalTVA", precision = 13, scale = 2)
    private BigDecimal totalTva = BigDecimal.ZERO;
    @Column(name = "DO_TotalHTDev", precision = 13, scale = 2)
    private BigDecimal totalHtDev = BigDecimal.ZERO;
    @Column(name = "DO_TotalTTCDev", precision = 13, scale = 2)
    private BigDecimal totalTtcDev = BigDecimal.ZERO;
    @Column(name = "DO_Escompte", precision = 7, scale = 4)
    private BigDecimal escompte = BigDecimal.ZERO;
    @Column(name = "DO_MontantEscompte", precision = 13, scale = 2)
    private BigDecimal montantEscompte = BigDecimal.ZERO;
    @Column(name = "DO_Taxe1", precision = 13, scale = 2)
    private BigDecimal taxe1 = BigDecimal.ZERO;
    @Column(name = "DO_Taxe2", precision = 13, scale = 2)
    private BigDecimal taxe2 = BigDecimal.ZERO;
    @Column(name = "DO_Taxe3", precision = 13, scale = 2)
    private BigDecimal taxe3 = BigDecimal.ZERO;
    @Column(name = "RE_No")
    private Integer reglementId;
    @Column(name = "DO_Echeance")
    private LocalDate echeance;
    @Column(name = "DO_Poids", precision = 13, scale = 6)
    private BigDecimal poids = BigDecimal.ZERO;
    @Column(name = "DO_NbColis")
    private Integer nbColis = 0;
    @Column(name = "DO_Expediteur", length = 35)
    private String expediteur;
    @Column(name = "DO_Transporteur", length = 35)
    private String transporteur;
    @Column(name = "DO_BLFact")
    private Integer blFact = 0;
    @Column(name = "DO_Statut")
    private Integer statut = 0;
    @Column(name = "DO_Imprime")
    private Integer imprime = 0;
    @Column(name = "DO_NbImpr")
    private Integer nbImpr = 0;
    @Column(name = "DO_Attente")
    private Integer attente = 0;
    @Column(name = "DO_Souche")
    private Integer souche = 0;
    @Column(name = "DO_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "DO_NoteSaisie", columnDefinition = "TEXT")
    private String noteSaisie;
    @Column(name = "CA_No")
    private Integer campagneId;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTiersNumero() {
        return tiersNumero;
    }

    public void setTiersNumero(String tiersNumero) {
        this.tiersNumero = tiersNumero;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getTiers() {
        return tiers;
    }

    public void setTiers(String tiers) {
        this.tiers = tiers;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public Integer getLangue() {
        return langue;
    }

    public void setLangue(Integer langue) {
        this.langue = langue;
    }

    public Integer getRepresentantId() {
        return representantId;
    }

    public void setRepresentantId(Integer representantId) {
        this.representantId = representantId;
    }

    public LocalDate getPeriod() {
        return period;
    }

    public void setPeriod(LocalDate period) {
        this.period = period;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public Integer getDepotId() {
        return depotId;
    }

    public void setDepotId(Integer depotId) {
        this.depotId = depotId;
    }

    public Integer getLivraisonId() {
        return livraisonId;
    }

    public void setLivraisonId(Integer livraisonId) {
        this.livraisonId = livraisonId;
    }

    public String getCoord01() {
        return coord01;
    }

    public void setCoord01(String coord01) {
        this.coord01 = coord01;
    }

    public String getCoord02() {
        return coord02;
    }

    public void setCoord02(String coord02) {
        this.coord02 = coord02;
    }

    public String getCoord03() {
        return coord03;
    }

    public void setCoord03(String coord03) {
        this.coord03 = coord03;
    }

    public String getCoord04() {
        return coord04;
    }

    public void setCoord04(String coord04) {
        this.coord04 = coord04;
    }

    public BigDecimal getTotalHt() {
        return totalHt;
    }

    public void setTotalHt(BigDecimal totalHt) {
        this.totalHt = totalHt;
    }

    public BigDecimal getTotalTtc() {
        return totalTtc;
    }

    public void setTotalTtc(BigDecimal totalTtc) {
        this.totalTtc = totalTtc;
    }

    public BigDecimal getTotalTva() {
        return totalTva;
    }

    public void setTotalTva(BigDecimal totalTva) {
        this.totalTva = totalTva;
    }

    public BigDecimal getTotalHtDev() {
        return totalHtDev;
    }

    public void setTotalHtDev(BigDecimal totalHtDev) {
        this.totalHtDev = totalHtDev;
    }

    public BigDecimal getTotalTtcDev() {
        return totalTtcDev;
    }

    public void setTotalTtcDev(BigDecimal totalTtcDev) {
        this.totalTtcDev = totalTtcDev;
    }

    public BigDecimal getEscompte() {
        return escompte;
    }

    public void setEscompte(BigDecimal escompte) {
        this.escompte = escompte;
    }

    public BigDecimal getMontantEscompte() {
        return montantEscompte;
    }

    public void setMontantEscompte(BigDecimal montantEscompte) {
        this.montantEscompte = montantEscompte;
    }

    public BigDecimal getTaxe1() {
        return taxe1;
    }

    public void setTaxe1(BigDecimal taxe1) {
        this.taxe1 = taxe1;
    }

    public BigDecimal getTaxe2() {
        return taxe2;
    }

    public void setTaxe2(BigDecimal taxe2) {
        this.taxe2 = taxe2;
    }

    public BigDecimal getTaxe3() {
        return taxe3;
    }

    public void setTaxe3(BigDecimal taxe3) {
        this.taxe3 = taxe3;
    }

    public Integer getReglementId() {
        return reglementId;
    }

    public void setReglementId(Integer reglementId) {
        this.reglementId = reglementId;
    }

    public LocalDate getEcheance() {
        return echeance;
    }

    public void setEcheance(LocalDate echeance) {
        this.echeance = echeance;
    }

    public BigDecimal getPoids() {
        return poids;
    }

    public void setPoids(BigDecimal poids) {
        this.poids = poids;
    }

    public Integer getNbColis() {
        return nbColis;
    }

    public void setNbColis(Integer nbColis) {
        this.nbColis = nbColis;
    }

    public String getExpediteur() {
        return expediteur;
    }

    public void setExpediteur(String expediteur) {
        this.expediteur = expediteur;
    }

    public String getTransporteur() {
        return transporteur;
    }

    public void setTransporteur(String transporteur) {
        this.transporteur = transporteur;
    }

    public Integer getBlFact() {
        return blFact;
    }

    public void setBlFact(Integer blFact) {
        this.blFact = blFact;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public Integer getImprime() {
        return imprime;
    }

    public void setImprime(Integer imprime) {
        this.imprime = imprime;
    }

    public Integer getNbImpr() {
        return nbImpr;
    }

    public void setNbImpr(Integer nbImpr) {
        this.nbImpr = nbImpr;
    }

    public Integer getAttente() {
        return attente;
    }

    public void setAttente(Integer attente) {
        this.attente = attente;
    }

    public Integer getSouche() {
        return souche;
    }

    public void setSouche(Integer souche) {
        this.souche = souche;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getNoteSaisie() {
        return noteSaisie;
    }

    public void setNoteSaisie(String noteSaisie) {
        this.noteSaisie = noteSaisie;
    }

    public Integer getCampagneId() {
        return campagneId;
    }

    public void setCampagneId(Integer campagneId) {
        this.campagneId = campagneId;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- DocLigne ---

@Entity
@Table(name = "F_DOCLIGNE", schema = "sage")
class DocLigne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DL_No")
    private Long id;
    @Column(name = "DO_Piece", length = 13, nullable = false)
    private String docPiece;
    @Column(name = "DO_Type", nullable = false)
    private Integer docType;
    @Column(name = "DO_Date")
    private LocalDate date;
    @Column(name = "DL_Ligne", nullable = false)
    private Integer ligne = 0;
    @Column(name = "DL_CodeTaxe1", length = 4)
    private String codeTaxe1;
    @Column(name = "DL_CodeTaxe2", length = 4)
    private String codeTaxe2;
    @Column(name = "DL_CodeTaxe3", length = 4)
    private String codeTaxe3;
    @Column(name = "DL_PoidsBrut", precision = 13, scale = 6)
    private BigDecimal poidsBrut = BigDecimal.ZERO;
    @Column(name = "DL_PoidsNet", precision = 13, scale = 6)
    private BigDecimal poidsNet = BigDecimal.ZERO;
    @Column(name = "DL_Qte", precision = 13, scale = 6)
    private BigDecimal qte = BigDecimal.ZERO;
    @Column(name = "DL_QteBC", precision = 13, scale = 6)
    private BigDecimal qteBC = BigDecimal.ZERO;
    @Column(name = "DL_QteBL", precision = 13, scale = 6)
    private BigDecimal qteBL = BigDecimal.ZERO;
    @Column(name = "DL_QteFA", precision = 13, scale = 6)
    private BigDecimal qteFA = BigDecimal.ZERO;
    @Column(name = "DL_Valorise")
    private Integer valorise = 1;
    @Column(name = "AR_Ref", length = 19)
    private String articleRef;
    @Column(name = "DL_Design", length = 69)
    private String design;
    @Column(name = "AR_RefCompose", length = 19)
    private String articleRefCompose;
    @Column(name = "DL_TypeAR")
    private Integer typeArticle = 0;
    @Column(name = "DE_No")
    private Integer depotId;
    @Column(name = "DL_PrixUnitaire", precision = 13, scale = 6)
    private BigDecimal prixUnitaire = BigDecimal.ZERO;
    @Column(name = "DL_PrixUnitaireDev", precision = 13, scale = 6)
    private BigDecimal prixUnitaireDev = BigDecimal.ZERO;
    @Column(name = "DL_Remise", precision = 7, scale = 4)
    private BigDecimal remise = BigDecimal.ZERO;
    @Column(name = "DL_PUTTC", precision = 13, scale = 6)
    private BigDecimal puTTC = BigDecimal.ZERO;
    @Column(name = "DL_Montant", precision = 13, scale = 2)
    private BigDecimal montant = BigDecimal.ZERO;
    @Column(name = "DL_MontantTTC", precision = 13, scale = 2)
    private BigDecimal montantTTC = BigDecimal.ZERO;
    @Column(name = "DL_MontantDev", precision = 13, scale = 2)
    private BigDecimal montantDev = BigDecimal.ZERO;
    @Column(name = "DL_Escompte", precision = 7, scale = 4)
    private BigDecimal escompte = BigDecimal.ZERO;
    @Column(name = "DL_Taxe1", precision = 13, scale = 2)
    private BigDecimal taxe1 = BigDecimal.ZERO;
    @Column(name = "DL_Taxe2", precision = 13, scale = 2)
    private BigDecimal taxe2 = BigDecimal.ZERO;
    @Column(name = "DL_Taxe3", precision = 13, scale = 2)
    private BigDecimal taxe3 = BigDecimal.ZERO;
    @Column(name = "DL_PAMP", precision = 19, scale = 8)
    private BigDecimal pamp = BigDecimal.ZERO;
    @Column(name = "DL_PrixRevient", precision = 13, scale = 6)
    private BigDecimal prixRevient = BigDecimal.ZERO;
    @Column(name = "DL_MargeHT", precision = 13, scale = 2)
    private BigDecimal margeHT = BigDecimal.ZERO;
    @Column(name = "GA_Analytique", length = 6)
    private String analytique;
    @Column(name = "GA_Num", length = 13)
    private String analytiqueNum;
    @Column(name = "DL_TypeLigne")
    private Integer typeLigne = 0;
    @Column(name = "DL_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "DL_Piece", length = 13)
    private String piece;
    @Column(name = "DL_PieceType")
    private Integer pieceType;
    @Column(name = "CO_No")
    private Integer representantId;
    @Column(name = "DL_No_CDE")
    private Long noCde;
    @Column(name = "DL_DateLivPrev")
    private LocalDate dateLivPrev;
    @Column(name = "DL_Expedie")
    private Integer expedie = 0;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocPiece() {
        return docPiece;
    }

    public void setDocPiece(String docPiece) {
        this.docPiece = docPiece;
    }

    public Integer getDocType() {
        return docType;
    }

    public void setDocType(Integer docType) {
        this.docType = docType;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getLigne() {
        return ligne;
    }

    public void setLigne(Integer ligne) {
        this.ligne = ligne;
    }

    public String getCodeTaxe1() {
        return codeTaxe1;
    }

    public void setCodeTaxe1(String codeTaxe1) {
        this.codeTaxe1 = codeTaxe1;
    }

    public String getCodeTaxe2() {
        return codeTaxe2;
    }

    public void setCodeTaxe2(String codeTaxe2) {
        this.codeTaxe2 = codeTaxe2;
    }

    public String getCodeTaxe3() {
        return codeTaxe3;
    }

    public void setCodeTaxe3(String codeTaxe3) {
        this.codeTaxe3 = codeTaxe3;
    }

    public BigDecimal getPoidsBrut() {
        return poidsBrut;
    }

    public void setPoidsBrut(BigDecimal poidsBrut) {
        this.poidsBrut = poidsBrut;
    }

    public BigDecimal getPoidsNet() {
        return poidsNet;
    }

    public void setPoidsNet(BigDecimal poidsNet) {
        this.poidsNet = poidsNet;
    }

    public BigDecimal getQte() {
        return qte;
    }

    public void setQte(BigDecimal qte) {
        this.qte = qte;
    }

    public BigDecimal getQteBC() {
        return qteBC;
    }

    public void setQteBC(BigDecimal qteBC) {
        this.qteBC = qteBC;
    }

    public BigDecimal getQteBL() {
        return qteBL;
    }

    public void setQteBL(BigDecimal qteBL) {
        this.qteBL = qteBL;
    }

    public BigDecimal getQteFA() {
        return qteFA;
    }

    public void setQteFA(BigDecimal qteFA) {
        this.qteFA = qteFA;
    }

    public Integer getValorise() {
        return valorise;
    }

    public void setValorise(Integer valorise) {
        this.valorise = valorise;
    }

    public String getArticleRef() {
        return articleRef;
    }

    public void setArticleRef(String articleRef) {
        this.articleRef = articleRef;
    }

    public String getDesign() {
        return design;
    }

    public void setDesign(String design) {
        this.design = design;
    }

    public String getArticleRefCompose() {
        return articleRefCompose;
    }

    public void setArticleRefCompose(String articleRefCompose) {
        this.articleRefCompose = articleRefCompose;
    }

    public Integer getTypeArticle() {
        return typeArticle;
    }

    public void setTypeArticle(Integer typeArticle) {
        this.typeArticle = typeArticle;
    }

    public Integer getDepotId() {
        return depotId;
    }

    public void setDepotId(Integer depotId) {
        this.depotId = depotId;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public BigDecimal getPrixUnitaireDev() {
        return prixUnitaireDev;
    }

    public void setPrixUnitaireDev(BigDecimal prixUnitaireDev) {
        this.prixUnitaireDev = prixUnitaireDev;
    }

    public BigDecimal getRemise() {
        return remise;
    }

    public void setRemise(BigDecimal remise) {
        this.remise = remise;
    }

    public BigDecimal getPuTTC() {
        return puTTC;
    }

    public void setPuTTC(BigDecimal puTTC) {
        this.puTTC = puTTC;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public BigDecimal getMontantTTC() {
        return montantTTC;
    }

    public void setMontantTTC(BigDecimal montantTTC) {
        this.montantTTC = montantTTC;
    }

    public BigDecimal getMontantDev() {
        return montantDev;
    }

    public void setMontantDev(BigDecimal montantDev) {
        this.montantDev = montantDev;
    }

    public BigDecimal getEscompte() {
        return escompte;
    }

    public void setEscompte(BigDecimal escompte) {
        this.escompte = escompte;
    }

    public BigDecimal getTaxe1() {
        return taxe1;
    }

    public void setTaxe1(BigDecimal taxe1) {
        this.taxe1 = taxe1;
    }

    public BigDecimal getTaxe2() {
        return taxe2;
    }

    public void setTaxe2(BigDecimal taxe2) {
        this.taxe2 = taxe2;
    }

    public BigDecimal getTaxe3() {
        return taxe3;
    }

    public void setTaxe3(BigDecimal taxe3) {
        this.taxe3 = taxe3;
    }

    public BigDecimal getPamp() {
        return pamp;
    }

    public void setPamp(BigDecimal pamp) {
        this.pamp = pamp;
    }

    public BigDecimal getPrixRevient() {
        return prixRevient;
    }

    public void setPrixRevient(BigDecimal prixRevient) {
        this.prixRevient = prixRevient;
    }

    public BigDecimal getMargeHT() {
        return margeHT;
    }

    public void setMargeHT(BigDecimal margeHT) {
        this.margeHT = margeHT;
    }

    public String getAnalytique() {
        return analytique;
    }

    public void setAnalytique(String analytique) {
        this.analytique = analytique;
    }

    public String getAnalytiqueNum() {
        return analytiqueNum;
    }

    public void setAnalytiqueNum(String analytiqueNum) {
        this.analytiqueNum = analytiqueNum;
    }

    public Integer getTypeLigne() {
        return typeLigne;
    }

    public void setTypeLigne(Integer typeLigne) {
        this.typeLigne = typeLigne;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public Integer getPieceType() {
        return pieceType;
    }

    public void setPieceType(Integer pieceType) {
        this.pieceType = pieceType;
    }

    public Integer getRepresentantId() {
        return representantId;
    }

    public void setRepresentantId(Integer representantId) {
        this.representantId = representantId;
    }

    public Long getNoCde() {
        return noCde;
    }

    public void setNoCde(Long noCde) {
        this.noCde = noCde;
    }

    public LocalDate getDateLivPrev() {
        return dateLivPrev;
    }

    public void setDateLivPrev(LocalDate dateLivPrev) {
        this.dateLivPrev = dateLivPrev;
    }

    public Integer getExpedie() {
        return expedie;
    }

    public void setExpedie(Integer expedie) {
        this.expedie = expedie;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- EcritureComptable ---

@Entity
@Table(name = "F_ECRITUREC", schema = "sage")
class EcritureComptable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EC_No")
    private Long id;
    @Column(name = "JO_Num", length = 6, nullable = false)
    private String journalNum;
    @Column(name = "EC_Piece", length = 13)
    private String piece;
    @Column(name = "EC_Date", nullable = false)
    private LocalDate date;
    @Column(name = "EC_DateEcheance")
    private LocalDate dateEcheance;
    @Column(name = "CG_Num", length = 13, nullable = false)
    private String compteNum;
    @Column(name = "CT_Num", length = 17)
    private String tiersNum;
    @Column(name = "EC_Intitule", length = 69)
    private String intitule;
    @Column(name = "EC_Montant", precision = 13, scale = 2, nullable = false)
    private BigDecimal montant = BigDecimal.ZERO;
    @Column(name = "EC_Sens", nullable = false)
    private Integer sens = 0;
    @Column(name = "EC_RefPiece", length = 13)
    private String refPiece;
    @Column(name = "EC_Lettrage", length = 3)
    private String lettrage;
    @Column(name = "EC_DateLettrage")
    private LocalDate dateLettrage;
    @Column(name = "EC_Quantite", precision = 13, scale = 6)
    private BigDecimal quantite = BigDecimal.ZERO;
    @Column(name = "EC_MontantDev", precision = 13, scale = 2)
    private BigDecimal montantDev = BigDecimal.ZERO;
    @Column(name = "DE_No")
    private Integer deviseId;
    @Column(name = "EC_TauxDev", precision = 15, scale = 6)
    private BigDecimal tauxDev = BigDecimal.ONE;
    @Column(name = "EC_TaxeBase", precision = 13, scale = 2)
    private BigDecimal taxeBase = BigDecimal.ZERO;
    @Column(name = "TA_Code", length = 4)
    private String taxeCode;
    @Column(name = "EC_Pointage")
    private Integer pointage = 0;
    @Column(name = "EC_DatePointage")
    private LocalDate datePointage;
    @Column(name = "EC_Reference", length = 17)
    private String reference;
    @Column(name = "EC_Exercice")
    private Integer exercice;
    @Column(name = "EC_Periode")
    private Integer periode;
    @Column(name = "EC_Validee")
    private Integer validee = 0;
    @Column(name = "EC_SourceRegle")
    private Integer sourceRegle = 0;
    @Column(name = "EC_NoRegle")
    private Long noRegle;
    @Column(name = "EC_NoEcheancier")
    private Long noEcheancier;
    @Column(name = "EC_Import")
    private Integer ecImport = 0;
    @Column(name = "EC_TRegle")
    private Integer tRegle = 0;
    @Column(name = "EC_NoPiece")
    private Integer noPiece;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJournalNum() {
        return journalNum;
    }

    public void setJournalNum(String journalNum) {
        this.journalNum = journalNum;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getCompteNum() {
        return compteNum;
    }

    public void setCompteNum(String compteNum) {
        this.compteNum = compteNum;
    }

    public String getTiersNum() {
        return tiersNum;
    }

    public void setTiersNum(String tiersNum) {
        this.tiersNum = tiersNum;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Integer getSens() {
        return sens;
    }

    public void setSens(Integer sens) {
        this.sens = sens;
    }

    public String getRefPiece() {
        return refPiece;
    }

    public void setRefPiece(String refPiece) {
        this.refPiece = refPiece;
    }

    public String getLettrage() {
        return lettrage;
    }

    public void setLettrage(String lettrage) {
        this.lettrage = lettrage;
    }

    public LocalDate getDateLettrage() {
        return dateLettrage;
    }

    public void setDateLettrage(LocalDate dateLettrage) {
        this.dateLettrage = dateLettrage;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getMontantDev() {
        return montantDev;
    }

    public void setMontantDev(BigDecimal montantDev) {
        this.montantDev = montantDev;
    }

    public Integer getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Integer deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getTauxDev() {
        return tauxDev;
    }

    public void setTauxDev(BigDecimal tauxDev) {
        this.tauxDev = tauxDev;
    }

    public BigDecimal getTaxeBase() {
        return taxeBase;
    }

    public void setTaxeBase(BigDecimal taxeBase) {
        this.taxeBase = taxeBase;
    }

    public String getTaxeCode() {
        return taxeCode;
    }

    public void setTaxeCode(String taxeCode) {
        this.taxeCode = taxeCode;
    }

    public Integer getPointage() {
        return pointage;
    }

    public void setPointage(Integer pointage) {
        this.pointage = pointage;
    }

    public LocalDate getDatePointage() {
        return datePointage;
    }

    public void setDatePointage(LocalDate datePointage) {
        this.datePointage = datePointage;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Integer getExercice() {
        return exercice;
    }

    public void setExercice(Integer exercice) {
        this.exercice = exercice;
    }

    public Integer getPeriode() {
        return periode;
    }

    public void setPeriode(Integer periode) {
        this.periode = periode;
    }

    public Integer getValidee() {
        return validee;
    }

    public void setValidee(Integer validee) {
        this.validee = validee;
    }

    public Integer getSourceRegle() {
        return sourceRegle;
    }

    public void setSourceRegle(Integer sourceRegle) {
        this.sourceRegle = sourceRegle;
    }

    public Long getNoRegle() {
        return noRegle;
    }

    public void setNoRegle(Long noRegle) {
        this.noRegle = noRegle;
    }

    public Long getNoEcheancier() {
        return noEcheancier;
    }

    public void setNoEcheancier(Long noEcheancier) {
        this.noEcheancier = noEcheancier;
    }

    public Integer getEcImport() {
        return ecImport;
    }

    public void setEcImport(Integer ecImport) {
        this.ecImport = ecImport;
    }

    public Integer getTRegle() {
        return tRegle;
    }

    public void setTRegle(Integer tRegle) {
        this.tRegle = tRegle;
    }

    public Integer getNoPiece() {
        return noPiece;
    }

    public void setNoPiece(Integer noPiece) {
        this.noPiece = noPiece;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Banque ---

@Entity
@Table(name = "F_BANQUE", schema = "sage")
class Banque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BQ_No")
    private Integer id;
    @Column(name = "BQ_Intitule", length = 35, nullable = false)
    private String intitule;
    @Column(name = "BQ_Type")
    private Integer type = 0;
    @Column(name = "BQ_Dom")
    private Integer dom = 0;
    @Column(name = "BQ_CodeBanque", length = 5)
    private String codeBanque;
    @Column(name = "BQ_CodeGuichet", length = 5)
    private String codeGuichet;
    @Column(name = "BQ_IBAN", length = 34)
    private String iban;
    @Column(name = "BQ_BIC", length = 11)
    private String bic;
    @Column(name = "BQ_NumCompte", length = 11)
    private String numCompte;
    @Column(name = "BQ_Cle", length = 2)
    private String cle;
    @Column(name = "CG_Num", length = 13)
    private String cgNum;
    @Column(name = "JO_Num", length = 6)
    private String joNum;
    @Column(name = "BQ_Solde", precision = 13, scale = 2)
    private BigDecimal solde = BigDecimal.ZERO;
    @Column(name = "BQ_SoldeReel", precision = 13, scale = 2)
    private BigDecimal soldeReel = BigDecimal.ZERO;
    @Column(name = "BQ_Adresse", length = 35)
    private String adresse;
    @Column(name = "BQ_Complement", length = 35)
    private String complement;
    @Column(name = "BQ_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "BQ_Ville", length = 35)
    private String ville;
    @Column(name = "BQ_Telephone", length = 21)
    private String telephone;
    @Column(name = "BQ_Telecopie", length = 21)
    private String telecopie;
    @Column(name = "BQ_Contact", length = 35)
    private String contact;
    @Column(name = "BQ_Devise", length = 3)
    private String devise = "EUR";
    @Column(name = "BQ_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getDom() {
        return dom;
    }

    public void setDom(Integer dom) {
        this.dom = dom;
    }

    public String getCodeBanque() {
        return codeBanque;
    }

    public void setCodeBanque(String codeBanque) {
        this.codeBanque = codeBanque;
    }

    public String getCodeGuichet() {
        return codeGuichet;
    }

    public void setCodeGuichet(String codeGuichet) {
        this.codeGuichet = codeGuichet;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getBic() {
        return bic;
    }

    public void setBic(String bic) {
        this.bic = bic;
    }

    public String getNumCompte() {
        return numCompte;
    }

    public void setNumCompte(String numCompte) {
        this.numCompte = numCompte;
    }

    public String getCle() {
        return cle;
    }

    public void setCle(String cle) {
        this.cle = cle;
    }

    public String getCgNum() {
        return cgNum;
    }

    public void setCgNum(String cgNum) {
        this.cgNum = cgNum;
    }

    public String getJoNum() {
        return joNum;
    }

    public void setJoNum(String joNum) {
        this.joNum = joNum;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public BigDecimal getSoldeReel() {
        return soldeReel;
    }

    public void setSoldeReel(BigDecimal soldeReel) {
        this.soldeReel = soldeReel;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelecopie() {
        return telecopie;
    }

    public void setTelecopie(String telecopie) {
        this.telecopie = telecopie;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- Salarie ---

@Entity
@Table(name = "F_SALARIE", schema = "sage")
class Salarie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SR_No")
    private Integer id;
    @Column(name = "ET_No")
    private Integer etablissementId;
    @Column(name = "SR_Matricule", length = 17, nullable = false, unique = true)
    private String matricule;
    @Column(name = "SR_Nom", length = 35, nullable = false)
    private String nom;
    @Column(name = "SR_Prenom", length = 35)
    private String prenom;
    @Column(name = "SR_Civilite")
    private Integer civilite = 0;
    @Column(name = "SR_NIR", length = 15)
    private String nir;
    @Column(name = "SR_DateNaiss")
    private LocalDate dateNaiss;
    @Column(name = "SR_LieuNaiss", length = 35)
    private String lieuNaiss;
    @Column(name = "SR_Nationalite", length = 35)
    private String nationalite;
    @Column(name = "SR_Adresse", length = 35)
    private String adresse;
    @Column(name = "SR_Complement", length = 35)
    private String complement;
    @Column(name = "SR_CodePostal", length = 9)
    private String codePostal;
    @Column(name = "SR_Ville", length = 35)
    private String ville;
    @Column(name = "SR_CodeRegion", length = 35)
    private String codeRegion;
    @Column(name = "SR_Pays", length = 35)
    private String pays;
    @Column(name = "SR_Telephone", length = 21)
    private String telephone;
    @Column(name = "SR_Portable", length = 21)
    private String portable;
    @Column(name = "SR_Email", length = 69)
    private String email;
    @Column(name = "SR_DateEntree")
    private LocalDate dateEntree;
    @Column(name = "SR_DateSortie")
    private LocalDate dateSortie;
    @Column(name = "SR_MotifSortie", length = 4)
    private String motifSortie;
    @Column(name = "SR_Statut")
    private Integer statut = 0;
    @Column(name = "SR_Categorie")
    private Integer categorie = 0;
    @Column(name = "SE_No")
    private Integer serviceId;
    @Column(name = "PO_No")
    private Integer posteId;
    @Column(name = "SR_TypeContrat", length = 4)
    private String typeContrat;
    @Column(name = "SR_DateContrat")
    private LocalDate dateContrat;
    @Column(name = "SR_DateFinContrat")
    private LocalDate dateFinContrat;
    @Column(name = "SR_TempsTravail", precision = 7, scale = 4)
    private BigDecimal tempsTravail = BigDecimal.valueOf(100);
    @Column(name = "SR_NbHeuresMois", precision = 7, scale = 2)
    private BigDecimal nbHeuresMois = BigDecimal.valueOf(151.67);
    @Column(name = "SR_SalBrut", precision = 13, scale = 2)
    private BigDecimal salBrut = BigDecimal.ZERO;
    @Column(name = "SR_TauxHoraire", precision = 13, scale = 6)
    private BigDecimal tauxHoraire = BigDecimal.ZERO;
    @Column(name = "SR_Convention", length = 10)
    private String convention;
    @Column(name = "SR_Coefficient", precision = 9, scale = 4)
    private BigDecimal coefficient = BigDecimal.ZERO;
    @Column(name = "SR_NiveauClasse", length = 10)
    private String niveauClasse;
    @Column(name = "SR_Qualification", length = 35)
    private String qualification;
    @Column(name = "BQ_No")
    private Integer banqueId;
    @Column(name = "SR_TypePaiement")
    private Integer typePaiement = 0;
    @Column(name = "CG_NumSalaire", length = 13)
    private String cgNumSalaire;
    @Column(name = "GA_Analytique", length = 6)
    private String analytique;
    @Column(name = "GA_Num", length = 13)
    private String analytiqueNum;
    @Column(name = "SR_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEtablissementId() {
        return etablissementId;
    }

    public void setEtablissementId(Integer etablissementId) {
        this.etablissementId = etablissementId;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Integer getCivilite() {
        return civilite;
    }

    public void setCivilite(Integer civilite) {
        this.civilite = civilite;
    }

    public String getNir() {
        return nir;
    }

    public void setNir(String nir) {
        this.nir = nir;
    }

    public LocalDate getDateNaiss() {
        return dateNaiss;
    }

    public void setDateNaiss(LocalDate dateNaiss) {
        this.dateNaiss = dateNaiss;
    }

    public String getLieuNaiss() {
        return lieuNaiss;
    }

    public void setLieuNaiss(String lieuNaiss) {
        this.lieuNaiss = lieuNaiss;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodeRegion() {
        return codeRegion;
    }

    public void setCodeRegion(String codeRegion) {
        this.codeRegion = codeRegion;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPortable() {
        return portable;
    }

    public void setPortable(String portable) {
        this.portable = portable;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateEntree() {
        return dateEntree;
    }

    public void setDateEntree(LocalDate dateEntree) {
        this.dateEntree = dateEntree;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getMotifSortie() {
        return motifSortie;
    }

    public void setMotifSortie(String motifSortie) {
        this.motifSortie = motifSortie;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public Integer getCategorie() {
        return categorie;
    }

    public void setCategorie(Integer categorie) {
        this.categorie = categorie;
    }

    public Integer getServiceId() {
        return serviceId;
    }

    public void setServiceId(Integer serviceId) {
        this.serviceId = serviceId;
    }

    public Integer getPosteId() {
        return posteId;
    }

    public void setPosteId(Integer posteId) {
        this.posteId = posteId;
    }

    public String getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(String typeContrat) {
        this.typeContrat = typeContrat;
    }

    public LocalDate getDateContrat() {
        return dateContrat;
    }

    public void setDateContrat(LocalDate dateContrat) {
        this.dateContrat = dateContrat;
    }

    public LocalDate getDateFinContrat() {
        return dateFinContrat;
    }

    public void setDateFinContrat(LocalDate dateFinContrat) {
        this.dateFinContrat = dateFinContrat;
    }

    public BigDecimal getTempsTravail() {
        return tempsTravail;
    }

    public void setTempsTravail(BigDecimal tempsTravail) {
        this.tempsTravail = tempsTravail;
    }

    public BigDecimal getNbHeuresMois() {
        return nbHeuresMois;
    }

    public void setNbHeuresMois(BigDecimal nbHeuresMois) {
        this.nbHeuresMois = nbHeuresMois;
    }

    public BigDecimal getSalBrut() {
        return salBrut;
    }

    public void setSalBrut(BigDecimal salBrut) {
        this.salBrut = salBrut;
    }

    public BigDecimal getTauxHoraire() {
        return tauxHoraire;
    }

    public void setTauxHoraire(BigDecimal tauxHoraire) {
        this.tauxHoraire = tauxHoraire;
    }

    public String getConvention() {
        return convention;
    }

    public void setConvention(String convention) {
        this.convention = convention;
    }

    public BigDecimal getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(BigDecimal coefficient) {
        this.coefficient = coefficient;
    }

    public String getNiveauClasse() {
        return niveauClasse;
    }

    public void setNiveauClasse(String niveauClasse) {
        this.niveauClasse = niveauClasse;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public Integer getBanqueId() {
        return banqueId;
    }

    public void setBanqueId(Integer banqueId) {
        this.banqueId = banqueId;
    }

    public Integer getTypePaiement() {
        return typePaiement;
    }

    public void setTypePaiement(Integer typePaiement) {
        this.typePaiement = typePaiement;
    }

    public String getCgNumSalaire() {
        return cgNumSalaire;
    }

    public void setCgNumSalaire(String cgNumSalaire) {
        this.cgNumSalaire = cgNumSalaire;
    }

    public String getAnalytique() {
        return analytique;
    }

    public void setAnalytique(String analytique) {
        this.analytique = analytique;
    }

    public String getAnalytiqueNum() {
        return analytiqueNum;
    }

    public void setAnalytiqueNum(String analytiqueNum) {
        this.analytiqueNum = analytiqueNum;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// --- BulletinPaie ---

@Entity
@Table(name = "F_BULLETINP", schema = "sage")
class BulletinPaie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BP_No")
    private Long id;
    @Column(name = "PP_No", nullable = false)
    private Long periodeId;
    @Column(name = "SR_No", nullable = false)
    private Integer salarieId;
    @Column(name = "ET_No")
    private Integer etablissementId;
    @Column(name = "BP_Exercice")
    private Integer exercice;
    @Column(name = "BP_Mois")
    private Integer mois;
    @Column(name = "BP_DatePaiement")
    private LocalDate datePaiement;
    @Column(name = "BP_SalBrut", precision = 13, scale = 2)
    private BigDecimal salBrut = BigDecimal.ZERO;
    @Column(name = "BP_SalNet", precision = 13, scale = 2)
    private BigDecimal salNet = BigDecimal.ZERO;
    @Column(name = "BP_SalNetFiscal", precision = 13, scale = 2)
    private BigDecimal salNetFiscal = BigDecimal.ZERO;
    @Column(name = "BP_CotisationSal", precision = 13, scale = 2)
    private BigDecimal cotisationSal = BigDecimal.ZERO;
    @Column(name = "BP_CotisationPat", precision = 13, scale = 2)
    private BigDecimal cotisationPat = BigDecimal.ZERO;
    @Column(name = "BP_NetAPayer", precision = 13, scale = 2)
    private BigDecimal netAPayer = BigDecimal.ZERO;
    @Column(name = "BP_NetImposable", precision = 13, scale = 2)
    private BigDecimal netImposable = BigDecimal.ZERO;
    @Column(name = "BP_CSGRDS", precision = 13, scale = 2)
    private BigDecimal csgrds = BigDecimal.ZERO;
    @Column(name = "BP_Avantages", precision = 13, scale = 2)
    private BigDecimal avantages = BigDecimal.ZERO;
    @Column(name = "BP_NbHeures", precision = 7, scale = 2)
    private BigDecimal nbHeures = BigDecimal.ZERO;
    @Column(name = "BP_NbHeuresSup", precision = 7, scale = 2)
    private BigDecimal nbHeuresSup = BigDecimal.ZERO;
    @Column(name = "BP_TauxHoraire", precision = 13, scale = 6)
    private BigDecimal tauxHoraire = BigDecimal.ZERO;
    @Column(name = "BP_Statut")
    private Integer statut = 0;
    @Column(name = "BP_Commentaire", columnDefinition = "TEXT")
    private String commentaire;
    @Column(name = "cbCreateur", length = 35)
    private String createur;
    @Column(name = "cbModification")
    private LocalDateTime modification = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPeriodeId() {
        return periodeId;
    }

    public void setPeriodeId(Long periodeId) {
        this.periodeId = periodeId;
    }

    public Integer getSalarieId() {
        return salarieId;
    }

    public void setSalarieId(Integer salarieId) {
        this.salarieId = salarieId;
    }

    public Integer getEtablissementId() {
        return etablissementId;
    }

    public void setEtablissementId(Integer etablissementId) {
        this.etablissementId = etablissementId;
    }

    public Integer getExercice() {
        return exercice;
    }

    public void setExercice(Integer exercice) {
        this.exercice = exercice;
    }

    public Integer getMois() {
        return mois;
    }

    public void setMois(Integer mois) {
        this.mois = mois;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public BigDecimal getSalBrut() {
        return salBrut;
    }

    public void setSalBrut(BigDecimal salBrut) {
        this.salBrut = salBrut;
    }

    public BigDecimal getSalNet() {
        return salNet;
    }

    public void setSalNet(BigDecimal salNet) {
        this.salNet = salNet;
    }

    public BigDecimal getSalNetFiscal() {
        return salNetFiscal;
    }

    public void setSalNetFiscal(BigDecimal salNetFiscal) {
        this.salNetFiscal = salNetFiscal;
    }

    public BigDecimal getCotisationSal() {
        return cotisationSal;
    }

    public void setCotisationSal(BigDecimal cotisationSal) {
        this.cotisationSal = cotisationSal;
    }

    public BigDecimal getCotisationPat() {
        return cotisationPat;
    }

    public void setCotisationPat(BigDecimal cotisationPat) {
        this.cotisationPat = cotisationPat;
    }

    public BigDecimal getNetAPayer() {
        return netAPayer;
    }

    public void setNetAPayer(BigDecimal netAPayer) {
        this.netAPayer = netAPayer;
    }

    public BigDecimal getNetImposable() {
        return netImposable;
    }

    public void setNetImposable(BigDecimal netImposable) {
        this.netImposable = netImposable;
    }

    public BigDecimal getCsgrds() {
        return csgrds;
    }

    public void setCsgrds(BigDecimal csgrds) {
        this.csgrds = csgrds;
    }

    public BigDecimal getAvantages() {
        return avantages;
    }

    public void setAvantages(BigDecimal avantages) {
        this.avantages = avantages;
    }

    public BigDecimal getNbHeures() {
        return nbHeures;
    }

    public void setNbHeures(BigDecimal nbHeures) {
        this.nbHeures = nbHeures;
    }

    public BigDecimal getNbHeuresSup() {
        return nbHeuresSup;
    }

    public void setNbHeuresSup(BigDecimal nbHeuresSup) {
        this.nbHeuresSup = nbHeuresSup;
    }

    public BigDecimal getTauxHoraire() {
        return tauxHoraire;
    }

    public void setTauxHoraire(BigDecimal tauxHoraire) {
        this.tauxHoraire = tauxHoraire;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getCreateur() {
        return createur;
    }

    public void setCreateur(String createur) {
        this.createur = createur;
    }

    public LocalDateTime getModification() {
        return modification;
    }

    public void setModification(LocalDateTime modification) {
        this.modification = modification;
    }
}

// =============================================================================
// SECTION 2 — REPOSITORIES
// =============================================================================

interface DossierRepository extends JpaRepository<Dossier, String> {
    List<Dossier> findByNomSocieteContainingIgnoreCase(String nom);

    List<Dossier> findByVille(String ville);
}

interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByLogin(String login);

    List<Utilisateur> findByActif(Integer actif);

    @Query("SELECT u FROM Utilisateur u WHERE LOWER(u.nom) LIKE LOWER(CONCAT('%', :terme, '%')) OR LOWER(u.prenom) LIKE LOWER(CONCAT('%', :terme, '%'))")
    List<Utilisateur> rechercherParNom(@Param("terme") String terme);
}

interface ParametreRepository extends JpaRepository<Parametre, ParametreId> {
    List<Parametre> findByModule(Integer module);
}

interface DeviseRepository extends JpaRepository<Devise, Integer> {
    Optional<Devise> findByCode(String code);
}

interface CompteGeneralRepository extends JpaRepository<CompteGeneral, String> {
    List<CompteGeneral> findByType(Integer type);

    List<CompteGeneral> findByIntituleContainingIgnoreCase(String intitule);

    List<CompteGeneral> findByNumeroStartingWith(String prefix);
}

interface JournalRepository extends JpaRepository<Journal, String> {
    List<Journal> findByType(Integer type);
}

interface TaxeRepository extends JpaRepository<Taxe, String> {
    List<Taxe> findByType(Integer type);
}

interface ModeReglementRepository extends JpaRepository<ModeReglement, Integer> {
    List<ModeReglement> findByPaiement(Integer paiement);
}

interface RepresentantRepository extends JpaRepository<Representant, Integer> {
    List<Representant> findByStatut(Integer statut);

    List<Representant> findByNomContainingIgnoreCase(String nom);
}

interface CategorieTiersRepository extends JpaRepository<CategorieTiers, Integer> {
    List<CategorieTiers> findByType(Integer type);
}

interface CompteTiersRepository extends JpaRepository<CompteTiers, String> {
    List<CompteTiers> findByType(Integer type);

    List<CompteTiers> findByVille(String ville);

    List<CompteTiers> findBySommeil(Integer sommeil);

    List<CompteTiers> findByIntituleContainingIgnoreCase(String intitule);

    Optional<CompteTiers> findBySiren(String siren);

    List<CompteTiers> findByTypeAndSommeil(Integer type, Integer sommeil);

    @Query("SELECT c FROM CompteTiers c WHERE c.codePostal LIKE :cp%")
    List<CompteTiers> findByCodePostalStartingWith(@Param("cp") String cp);
}

interface FamilleRepository extends JpaRepository<Famille, Integer> {
    List<Famille> findByType(Integer type);

    List<Famille> findByIntituleContainingIgnoreCase(String intitule);
}

interface DepotRepository extends JpaRepository<Depot, Integer> {
    List<Depot> findByPrincipal(Integer principal);

    List<Depot> findByType(Integer type);
}

interface ArticleRepository extends JpaRepository<Article, String> {
    List<Article> findByFamilleId(Integer familleId);

    List<Article> findByType(Integer type);

    List<Article> findBySommeil(Integer sommeil);

    List<Article> findByIntituleContainingIgnoreCase(String intitule);

    Optional<Article> findByCodeBarre(String codeBarre);

    List<Article> findByFamilleIdAndSommeil(Integer familleId, Integer sommeil);

    @Query("SELECT a FROM Article a WHERE a.pxVen BETWEEN :min AND :max")
    List<Article> findByPrixVenteBetween(@Param("min") BigDecimal min, @Param("max") BigDecimal max);
}

interface ArtStockRepository extends JpaRepository<ArtStock, Long> {
    List<ArtStock> findByArticleRef(String articleRef);

    List<ArtStock> findByDepotId(Integer depotId);

    Optional<ArtStock> findByArticleRefAndDepotId(String articleRef, Integer depotId);

    @Query("SELECT s FROM ArtStock s WHERE s.qteStock < s.stockMini AND s.stockMini > 0")
    List<ArtStock> findStockSousSeuil();
}

interface DocEnteteRepository extends JpaRepository<DocEntete, DocEnteteId> {
    List<DocEntete> findByType(Integer type);

    List<DocEntete> findByTiersNumero(String tiersNumero);

    List<DocEntete> findByDateBetween(LocalDate debut, LocalDate fin);

    List<DocEntete> findByStatut(Integer statut);

    List<DocEntete> findByTiersNumeroAndType(String tiersNumero, Integer type);

    List<DocEntete> findByTypeAndDateBetween(Integer type, LocalDate debut, LocalDate fin);

    @Query("SELECT d FROM DocEntete d WHERE d.piece LIKE CONCAT('%', :piece, '%')")
    List<DocEntete> findByPieceContaining(@Param("piece") String piece);
}

interface DocLigneRepository extends JpaRepository<DocLigne, Long> {
    List<DocLigne> findByDocPieceAndDocType(String docPiece, Integer docType);

    List<DocLigne> findByArticleRef(String articleRef);

    @Query("SELECT COALESCE(SUM(d.montant), 0) FROM DocLigne d WHERE d.docPiece = :piece AND d.docType = :type")
    BigDecimal calculerTotalDocument(@Param("piece") String piece, @Param("type") Integer type);
}

interface EcritureComptableRepository extends JpaRepository<EcritureComptable, Long> {
    List<EcritureComptable> findByCompteNum(String compteNum);

    List<EcritureComptable> findByJournalNum(String journalNum);

    List<EcritureComptable> findByDateBetween(LocalDate debut, LocalDate fin);

    List<EcritureComptable> findByTiersNum(String tiersNum);

    List<EcritureComptable> findByLettrageIsNull();

    List<EcritureComptable> findByPiece(String piece);

    List<EcritureComptable> findByExerciceAndPeriode(Integer exercice, Integer periode);

    @Query("SELECT COALESCE(SUM(CASE WHEN e.sens = 0 THEN e.montant ELSE -e.montant END), 0) FROM EcritureComptable e WHERE e.compteNum = :cg")
    BigDecimal calculerSoldeCompte(@Param("cg") String cgNum);
}

interface BanqueRepository extends JpaRepository<Banque, Integer> {
    List<Banque> findByType(Integer type);

    Optional<Banque> findByIban(String iban);
}

interface SalarieRepository extends JpaRepository<Salarie, Integer> {
    Optional<Salarie> findByMatricule(String matricule);

    List<Salarie> findByStatut(Integer statut);

    List<Salarie> findByEtablissementId(Integer etablissementId);

    List<Salarie> findByNomContainingIgnoreCase(String nom);

    List<Salarie> findByServiceId(Integer serviceId);
}

interface BulletinPaieRepository extends JpaRepository<BulletinPaie, Long> {
    List<BulletinPaie> findBySalarieId(Integer salarieId);

    List<BulletinPaie> findByPeriodeId(Long periodeId);

    List<BulletinPaie> findByExerciceAndMois(Integer exercice, Integer mois);

    List<BulletinPaie> findByStatut(Integer statut);
}

// =============================================================================
// SECTION 3 — SERVICES
// =============================================================================

// ---- Dossier Service ----

@Service
class DossierService {
    @Autowired
    private DossierRepository repo;

    public List<Dossier> findAll() {
        return repo.findAll();
    }

    public Dossier findById(String nom) {
        return repo.findById(nom).orElseThrow(() -> new EntityNotFoundException("Dossier introuvable : " + nom));
    }

    @Transactional
    public Dossier create(Dossier d) {
        d.setModification(LocalDateTime.now());
        return repo.save(d);
    }

    @Transactional
    public Dossier update(String nom, Dossier d) {
        Dossier e = findById(nom);
        e.setIntitule(d.getIntitule());
        e.setSiretNic(d.getSiretNic());
        e.setCodeApe(d.getCodeApe());
        e.setAdresse(d.getAdresse());
        e.setComplement(d.getComplement());
        e.setCodePostal(d.getCodePostal());
        e.setVille(d.getVille());
        e.setPays(d.getPays());
        e.setTelephone(d.getTelephone());
        e.setTelecopie(d.getTelecopie());
        e.setEmail(d.getEmail());
        e.setSiteWeb(d.getSiteWeb());
        e.setExerciceCourant(d.getExerciceCourant());
        e.setPeriodeDe(d.getPeriodeDe());
        e.setPeriodeA(d.getPeriodeA());
        e.setDebutExercice(d.getDebutExercice());
        e.setFinExercice(d.getFinExercice());
        e.setNomSociete(d.getNomSociete());
        e.setCapital(d.getCapital());
        e.setFormeJuridique(d.getFormeJuridique());
        e.setRcs(d.getRcs());
        e.setNumeroTva(d.getNumeroTva());
        e.setDevise(d.getDevise());
        e.setTypeCompta(d.getTypeCompta());
        e.setNbDecimale(d.getNbDecimale());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(String nom) {
        findById(nom);
        repo.deleteById(nom);
    }

    public List<Dossier> rechercherParNom(String nom) {
        return repo.findByNomSocieteContainingIgnoreCase(nom);
    }
}

// ---- Utilisateur Service ----

@Service
class UtilisateurService {
    @Autowired
    private UtilisateurRepository repo;

    public List<Utilisateur> findAll() {
        return repo.findAll();
    }

    public Utilisateur findById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable : " + id));
    }

    public Utilisateur findByLogin(String login) {
        return repo.findByLogin(login)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable : " + login));
    }

    @Transactional
    public Utilisateur create(Utilisateur u) {
        u.setModification(LocalDateTime.now());
        return repo.save(u);
    }

    @Transactional
    public Utilisateur update(Integer id, Utilisateur u) {
        Utilisateur e = findById(id);
        e.setLogin(u.getLogin());
        e.setNom(u.getNom());
        e.setPrenom(u.getPrenom());
        e.setEmail(u.getEmail());
        e.setProfil(u.getProfil());
        e.setActif(u.getActif());
        e.setDernierConnexion(u.getDernierConnexion());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(Integer id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<Utilisateur> findActifs() {
        return repo.findByActif(1);
    }

    public List<Utilisateur> rechercher(String terme) {
        return repo.rechercherParNom(terme);
    }
}

// ---- CompteGeneral Service ----

@Service
class CompteGeneralService {
    @Autowired
    private CompteGeneralRepository repo;
    @Autowired
    private EcritureComptableRepository ecritureRepo;

    public List<CompteGeneral> findAll() {
        return repo.findAll();
    }

    public CompteGeneral findById(String num) {
        return repo.findById(num).orElseThrow(() -> new EntityNotFoundException("Compte introuvable : " + num));
    }

    @Transactional
    public CompteGeneral create(CompteGeneral c) {
        c.setModification(LocalDateTime.now());
        return repo.save(c);
    }

    @Transactional
    public CompteGeneral update(String num, CompteGeneral c) {
        CompteGeneral e = findById(num);
        e.setType(c.getType());
        e.setIntitule(c.getIntitule());
        e.setClassement(c.getClassement());
        e.setLettrage(c.getLettrage());
        e.setRegroup(c.getRegroup());
        e.setSaut(c.getSaut());
        e.setReport(c.getReport());
        e.setDebitDev(c.getDebitDev());
        e.setCreditDev(c.getCreditDev());
        e.setQualite(c.getQualite());
        e.setSiren(c.getSiren());
        e.setAchat(c.getAchat());
        e.setVente(c.getVente());
        e.setTva(c.getTva());
        e.setCompAux(c.getCompAux());
        e.setFiscal(c.getFiscal());
        e.setAnalytique(c.getAnalytique());
        e.setDevise(c.getDevise());
        e.setQuantite(c.getQuantite());
        e.setParam(c.getParam());
        e.setTvaOpp(c.getTvaOpp());
        e.setReportC(c.getReportC());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(String num) {
        findById(num);
        repo.deleteById(num);
    }

    public List<CompteGeneral> findByType(Integer type) {
        return repo.findByType(type);
    }

    public List<CompteGeneral> rechercher(String intitule) {
        return repo.findByIntituleContainingIgnoreCase(intitule);
    }

    public BigDecimal getSolde(String cgNum) {
        return ecritureRepo.calculerSoldeCompte(cgNum);
    }
}

// ---- CompteTiers Service ----

@Service
class CompteTiersService {
    @Autowired
    private CompteTiersRepository repo;

    public List<CompteTiers> findAll() {
        return repo.findAll();
    }

    public CompteTiers findById(String num) {
        return repo.findById(num).orElseThrow(() -> new EntityNotFoundException("Tiers introuvable : " + num));
    }

    @Transactional
    public CompteTiers create(CompteTiers t) {
        t.setModification(LocalDateTime.now());
        return repo.save(t);
    }

    @Transactional
    public CompteTiers update(String num, CompteTiers t) {
        CompteTiers e = findById(num);
        e.setType(t.getType());
        e.setIntitule(t.getIntitule());
        e.setClassement(t.getClassement());
        e.setQualite(t.getQualite());
        e.setCivilite(t.getCivilite());
        e.setAdresse(t.getAdresse());
        e.setComplement(t.getComplement());
        e.setCodePostal(t.getCodePostal());
        e.setVille(t.getVille());
        e.setCodeRegion(t.getCodeRegion());
        e.setPays(t.getPays());
        e.setTelephone(t.getTelephone());
        e.setTelecopie(t.getTelecopie());
        e.setEmail(t.getEmail());
        e.setSite(t.getSite());
        e.setSiren(t.getSiren());
        e.setNic(t.getNic());
        e.setNumPayeur(t.getNumPayeur());
        e.setApe(t.getApe());
        e.setTva(t.getTva());
        e.setNumTva(t.getNumTva());
        e.setAssujetti(t.getAssujetti());
        e.setContact(t.getContact());
        e.setCgNumPrinc(t.getCgNumPrinc());
        e.setCgNumAux(t.getCgNumAux());
        e.setCatCompta(t.getCatCompta());
        e.setCategorieId(t.getCategorieId());
        e.setRepresentantId(t.getRepresentantId());
        e.setReglementId(t.getReglementId());
        e.setDeviseId(t.getDeviseId());
        e.setDebitEnc(t.getDebitEnc());
        e.setCreditEnc(t.getCreditEnc());
        e.setDebit(t.getDebit());
        e.setCredit(t.getCredit());
        e.setEncours(t.getEncours());
        e.setLangue(t.getLangue());
        e.setCoface(t.getCoface());
        e.setCodeNaf(t.getCodeNaf());
        e.setFacture(t.getFacture());
        e.setDateModif(LocalDate.now());
        e.setSommeil(t.getSommeil());
        e.setBlFact(t.getBlFact());
        e.setSuiviEnc(t.getSuiviEnc());
        e.setTypeCrea(t.getTypeCrea());
        e.setFormeJuridique(t.getFormeJuridique());
        e.setRcs(t.getRcs());
        e.setCapital(t.getCapital());
        e.setCommentaire(t.getCommentaire());
        e.setNoteSaisie(t.getNoteSaisie());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(String num) {
        findById(num);
        repo.deleteById(num);
    }

    public List<CompteTiers> findByType(Integer type) {
        return repo.findByType(type);
    }

    public List<CompteTiers> findClients() {
        return repo.findByTypeAndSommeil(1, 0);
    }

    public List<CompteTiers> findFournisseurs() {
        return repo.findByTypeAndSommeil(0, 0);
    }

    public List<CompteTiers> rechercher(String terme) {
        return repo.findByIntituleContainingIgnoreCase(terme);
    }
}

// ---- Article Service ----

@Service
class ArticleService {
    @Autowired
    private ArticleRepository repo;

    public List<Article> findAll() {
        return repo.findAll();
    }

    public Article findById(String ref) {
        return repo.findById(ref).orElseThrow(() -> new EntityNotFoundException("Article introuvable : " + ref));
    }

    @Transactional
    public Article create(Article a) {
        a.setModification(LocalDateTime.now());
        return repo.save(a);
    }

    @Transactional
    public Article update(String ref, Article a) {
        Article e = findById(ref);
        e.setFamilleId(a.getFamilleId());
        e.setType(a.getType());
        e.setIntitule(a.getIntitule());
        e.setClassement(a.getClassement());
        e.setSousRef(a.getSousRef());
        e.setRaccourci(a.getRaccourci());
        e.setCodeBarre(a.getCodeBarre());
        e.setGamme1(a.getGamme1());
        e.setGamme2(a.getGamme2());
        e.setSuivi(a.getSuivi());
        e.setContremarque(a.getContremarque());
        e.setPamp(a.getPamp());
        e.setPoidsNet(a.getPoidsNet());
        e.setPoidsBrut(a.getPoidsBrut());
        e.setVolume(a.getVolume());
        e.setUniteId(a.getUniteId());
        e.setUniteVenId(a.getUniteVenId());
        e.setUniteAchId(a.getUniteAchId());
        e.setCoef(a.getCoef());
        e.setPxVen(a.getPxVen());
        e.setPxAch(a.getPxAch());
        e.setPxRev(a.getPxRev());
        e.setRemise(a.getRemise());
        e.setTvaCode(a.getTvaCode());
        e.setTvaDep(a.getTvaDep());
        e.setCgNumCpt(a.getCgNumCpt());
        e.setCgNumVte(a.getCgNumVte());
        e.setCgNumAch(a.getCgNumAch());
        e.setStockMini(a.getStockMini());
        e.setStockMaxi(a.getStockMaxi());
        e.setQteReappro(a.getQteReappro());
        e.setDelai(a.getDelai());
        e.setSuiviLot(a.getSuiviLot());
        e.setSuiviSN(a.getSuiviSN());
        e.setPrefixeSN(a.getPrefixeSN());
        e.setNomenclature(a.getNomenclature());
        e.setBl(a.getBl());
        e.setSommeil(a.getSommeil());
        e.setRefFourniss(a.getRefFourniss());
        e.setGarantie(a.getGarantie());
        e.setDureeGarantie(a.getDureeGarantie());
        e.setDescription(a.getDescription());
        e.setCommentaire(a.getCommentaire());
        e.setNoteSaisie(a.getNoteSaisie());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(String ref) {
        findById(ref);
        repo.deleteById(ref);
    }

    public List<Article> findByFamille(Integer familleId) {
        return repo.findByFamilleId(familleId);
    }

    public List<Article> findActifs() {
        return repo.findBySommeil(0);
    }

    public Article findByCodeBarre(String cb) {
        return repo.findByCodeBarre(cb)
                .orElseThrow(() -> new EntityNotFoundException("Article introuvable par code barre : " + cb));
    }

    public List<Article> rechercher(String terme) {
        return repo.findByIntituleContainingIgnoreCase(terme);
    }
}

// ---- DocEntete Service ----

@Service
class DocEnteteService {
    @Autowired
    private DocEnteteRepository repo;

    public List<DocEntete> findAll() {
        return repo.findAll();
    }

    public DocEntete findById(String piece, Integer type) {
        return repo.findById(new DocEnteteId(piece, type))
                .orElseThrow(() -> new EntityNotFoundException("Document introuvable : " + piece + "/" + type));
    }

    @Transactional
    public DocEntete create(DocEntete d) {
        d.setModification(LocalDateTime.now());
        return repo.save(d);
    }

    @Transactional
    public DocEntete update(String piece, Integer type, DocEntete d) {
        DocEntete e = findById(piece, type);
        e.setDate(d.getDate());
        e.setTiersNumero(d.getTiersNumero());
        e.setRef(d.getRef());
        e.setTiers(d.getTiers());
        e.setIntitule(d.getIntitule());
        e.setAdresse(d.getAdresse());
        e.setComplement(d.getComplement());
        e.setCodePostal(d.getCodePostal());
        e.setVille(d.getVille());
        e.setCodeRegion(d.getCodeRegion());
        e.setPays(d.getPays());
        e.setLangue(d.getLangue());
        e.setRepresentantId(d.getRepresentantId());
        e.setPeriod(d.getPeriod());
        e.setDevise(d.getDevise());
        e.setDepotId(d.getDepotId());
        e.setLivraisonId(d.getLivraisonId());
        e.setCoord01(d.getCoord01());
        e.setCoord02(d.getCoord02());
        e.setCoord03(d.getCoord03());
        e.setCoord04(d.getCoord04());
        e.setTotalHt(d.getTotalHt());
        e.setTotalTtc(d.getTotalTtc());
        e.setTotalTva(d.getTotalTva());
        e.setTotalHtDev(d.getTotalHtDev());
        e.setTotalTtcDev(d.getTotalTtcDev());
        e.setEscompte(d.getEscompte());
        e.setMontantEscompte(d.getMontantEscompte());
        e.setTaxe1(d.getTaxe1());
        e.setTaxe2(d.getTaxe2());
        e.setTaxe3(d.getTaxe3());
        e.setReglementId(d.getReglementId());
        e.setEcheance(d.getEcheance());
        e.setPoids(d.getPoids());
        e.setNbColis(d.getNbColis());
        e.setExpediteur(d.getExpediteur());
        e.setTransporteur(d.getTransporteur());
        e.setBlFact(d.getBlFact());
        e.setStatut(d.getStatut());
        e.setImprime(d.getImprime());
        e.setNbImpr(d.getNbImpr());
        e.setAttente(d.getAttente());
        e.setSouche(d.getSouche());
        e.setCommentaire(d.getCommentaire());
        e.setNoteSaisie(d.getNoteSaisie());
        e.setCampagneId(d.getCampagneId());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(String piece, Integer type) {
        findById(piece, type);
        repo.deleteById(new DocEnteteId(piece, type));
    }

    public List<DocEntete> findByType(Integer type) {
        return repo.findByType(type);
    }

    public List<DocEntete> findByTiers(String ct) {
        return repo.findByTiersNumero(ct);
    }

    public List<DocEntete> findByPeriode(LocalDate debut, LocalDate fin) {
        return repo.findByDateBetween(debut, fin);
    }

    public List<DocEntete> findByStatut(Integer statut) {
        return repo.findByStatut(statut);
    }

    public List<DocEntete> findByTiersAndType(String ct, Integer type) {
        return repo.findByTiersNumeroAndType(ct, type);
    }
}

// ---- DocLigne Service ----

@Service
class DocLigneService {
    @Autowired
    private DocLigneRepository repo;

    public List<DocLigne> findAll() {
        return repo.findAll();
    }

    public DocLigne findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Ligne introuvable : " + id));
    }

    @Transactional
    public DocLigne create(DocLigne l) {
        l.setModification(LocalDateTime.now());
        return repo.save(l);
    }

    @Transactional
    public DocLigne update(Long id, DocLigne l) {
        DocLigne e = findById(id);
        e.setDocPiece(l.getDocPiece());
        e.setDocType(l.getDocType());
        e.setDate(l.getDate());
        e.setLigne(l.getLigne());
        e.setCodeTaxe1(l.getCodeTaxe1());
        e.setCodeTaxe2(l.getCodeTaxe2());
        e.setCodeTaxe3(l.getCodeTaxe3());
        e.setPoidsBrut(l.getPoidsBrut());
        e.setPoidsNet(l.getPoidsNet());
        e.setQte(l.getQte());
        e.setQteBC(l.getQteBC());
        e.setQteBL(l.getQteBL());
        e.setQteFA(l.getQteFA());
        e.setValorise(l.getValorise());
        e.setArticleRef(l.getArticleRef());
        e.setDesign(l.getDesign());
        e.setArticleRefCompose(l.getArticleRefCompose());
        e.setTypeArticle(l.getTypeArticle());
        e.setDepotId(l.getDepotId());
        e.setPrixUnitaire(l.getPrixUnitaire());
        e.setPrixUnitaireDev(l.getPrixUnitaireDev());
        e.setRemise(l.getRemise());
        e.setPuTTC(l.getPuTTC());
        e.setMontant(l.getMontant());
        e.setMontantTTC(l.getMontantTTC());
        e.setMontantDev(l.getMontantDev());
        e.setEscompte(l.getEscompte());
        e.setTaxe1(l.getTaxe1());
        e.setTaxe2(l.getTaxe2());
        e.setTaxe3(l.getTaxe3());
        e.setPamp(l.getPamp());
        e.setPrixRevient(l.getPrixRevient());
        e.setMargeHT(l.getMargeHT());
        e.setAnalytique(l.getAnalytique());
        e.setAnalytiqueNum(l.getAnalytiqueNum());
        e.setTypeLigne(l.getTypeLigne());
        e.setCommentaire(l.getCommentaire());
        e.setPiece(l.getPiece());
        e.setPieceType(l.getPieceType());
        e.setRepresentantId(l.getRepresentantId());
        e.setNoCde(l.getNoCde());
        e.setDateLivPrev(l.getDateLivPrev());
        e.setExpedie(l.getExpedie());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<DocLigne> findByDocument(String piece, Integer type) {
        return repo.findByDocPieceAndDocType(piece, type);
    }

    public List<DocLigne> findByArticle(String ref) {
        return repo.findByArticleRef(ref);
    }

    public BigDecimal calculerTotal(String piece, Integer type) {
        return repo.calculerTotalDocument(piece, type);
    }
}

// ---- EcritureComptable Service ----

@Service
class EcritureComptableService {
    @Autowired
    private EcritureComptableRepository repo;

    public List<EcritureComptable> findAll() {
        return repo.findAll();
    }

    public EcritureComptable findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Écriture introuvable : " + id));
    }

    @Transactional
    public EcritureComptable create(EcritureComptable e) {
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public EcritureComptable update(Long id, EcritureComptable e) {
        EcritureComptable ex = findById(id);
        ex.setJournalNum(e.getJournalNum());
        ex.setPiece(e.getPiece());
        ex.setDate(e.getDate());
        ex.setDateEcheance(e.getDateEcheance());
        ex.setCompteNum(e.getCompteNum());
        ex.setTiersNum(e.getTiersNum());
        ex.setIntitule(e.getIntitule());
        ex.setMontant(e.getMontant());
        ex.setSens(e.getSens());
        ex.setRefPiece(e.getRefPiece());
        ex.setLettrage(e.getLettrage());
        ex.setDateLettrage(e.getDateLettrage());
        ex.setQuantite(e.getQuantite());
        ex.setMontantDev(e.getMontantDev());
        ex.setDeviseId(e.getDeviseId());
        ex.setTauxDev(e.getTauxDev());
        ex.setTaxeBase(e.getTaxeBase());
        ex.setTaxeCode(e.getTaxeCode());
        ex.setPointage(e.getPointage());
        ex.setDatePointage(e.getDatePointage());
        ex.setReference(e.getReference());
        ex.setExercice(e.getExercice());
        ex.setPeriode(e.getPeriode());
        ex.setValidee(e.getValidee());
        ex.setSourceRegle(e.getSourceRegle());
        ex.setNoRegle(e.getNoRegle());
        ex.setNoEcheancier(e.getNoEcheancier());
        ex.setEcImport(e.getEcImport());
        ex.setTRegle(e.getTRegle());
        ex.setNoPiece(e.getNoPiece());
        ex.setModification(LocalDateTime.now());
        return repo.save(ex);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<EcritureComptable> findByCompte(String cgNum) {
        return repo.findByCompteNum(cgNum);
    }

    public List<EcritureComptable> findByJournal(String joNum) {
        return repo.findByJournalNum(joNum);
    }

    public List<EcritureComptable> findByPeriode(LocalDate debut, LocalDate fin) {
        return repo.findByDateBetween(debut, fin);
    }

    public List<EcritureComptable> findByTiers(String ctNum) {
        return repo.findByTiersNum(ctNum);
    }

    public List<EcritureComptable> findNonLettrees() {
        return repo.findByLettrageIsNull();
    }

    public BigDecimal getSoldeCompte(String cgNum) {
        return repo.calculerSoldeCompte(cgNum);
    }
}

// ---- Salarie Service ----

@Service
class SalarieService {
    @Autowired
    private SalarieRepository repo;

    public List<Salarie> findAll() {
        return repo.findAll();
    }

    public Salarie findById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Salarié introuvable : " + id));
    }

    @Transactional
    public Salarie create(Salarie s) {
        s.setModification(LocalDateTime.now());
        return repo.save(s);
    }

    @Transactional
    public Salarie update(Integer id, Salarie s) {
        Salarie e = findById(id);
        e.setEtablissementId(s.getEtablissementId());
        e.setMatricule(s.getMatricule());
        e.setNom(s.getNom());
        e.setPrenom(s.getPrenom());
        e.setCivilite(s.getCivilite());
        e.setNir(s.getNir());
        e.setDateNaiss(s.getDateNaiss());
        e.setLieuNaiss(s.getLieuNaiss());
        e.setNationalite(s.getNationalite());
        e.setAdresse(s.getAdresse());
        e.setComplement(s.getComplement());
        e.setCodePostal(s.getCodePostal());
        e.setVille(s.getVille());
        e.setPays(s.getPays());
        e.setTelephone(s.getTelephone());
        e.setPortable(s.getPortable());
        e.setEmail(s.getEmail());
        e.setDateEntree(s.getDateEntree());
        e.setDateSortie(s.getDateSortie());
        e.setMotifSortie(s.getMotifSortie());
        e.setStatut(s.getStatut());
        e.setCategorie(s.getCategorie());
        e.setServiceId(s.getServiceId());
        e.setPosteId(s.getPosteId());
        e.setTypeContrat(s.getTypeContrat());
        e.setDateContrat(s.getDateContrat());
        e.setDateFinContrat(s.getDateFinContrat());
        e.setTempsTravail(s.getTempsTravail());
        e.setNbHeuresMois(s.getNbHeuresMois());
        e.setSalBrut(s.getSalBrut());
        e.setTauxHoraire(s.getTauxHoraire());
        e.setConvention(s.getConvention());
        e.setCoefficient(s.getCoefficient());
        e.setNiveauClasse(s.getNiveauClasse());
        e.setQualification(s.getQualification());
        e.setBanqueId(s.getBanqueId());
        e.setTypePaiement(s.getTypePaiement());
        e.setCgNumSalaire(s.getCgNumSalaire());
        e.setAnalytique(s.getAnalytique());
        e.setAnalytiqueNum(s.getAnalytiqueNum());
        e.setCommentaire(s.getCommentaire());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(Integer id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<Salarie> findActifs() {
        return repo.findByStatut(0);
    }

    public List<Salarie> rechercher(String nom) {
        return repo.findByNomContainingIgnoreCase(nom);
    }

    public Optional<Salarie> findByMatricule(String mat) {
        return repo.findByMatricule(mat);
    }
}

// ---- BulletinPaie Service ----

@Service
class BulletinPaieService {
    @Autowired
    private BulletinPaieRepository repo;

    public List<BulletinPaie> findAll() {
        return repo.findAll();
    }

    public BulletinPaie findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Bulletin introuvable : " + id));
    }

    @Transactional
    public BulletinPaie create(BulletinPaie b) {
        b.setModification(LocalDateTime.now());
        return repo.save(b);
    }

    @Transactional
    public BulletinPaie update(Long id, BulletinPaie b) {
        BulletinPaie e = findById(id);
        e.setPeriodeId(b.getPeriodeId());
        e.setSalarieId(b.getSalarieId());
        e.setEtablissementId(b.getEtablissementId());
        e.setExercice(b.getExercice());
        e.setMois(b.getMois());
        e.setDatePaiement(b.getDatePaiement());
        e.setSalBrut(b.getSalBrut());
        e.setSalNet(b.getSalNet());
        e.setSalNetFiscal(b.getSalNetFiscal());
        e.setCotisationSal(b.getCotisationSal());
        e.setCotisationPat(b.getCotisationPat());
        e.setNetAPayer(b.getNetAPayer());
        e.setNetImposable(b.getNetImposable());
        e.setCsgrds(b.getCsgrds());
        e.setAvantages(b.getAvantages());
        e.setNbHeures(b.getNbHeures());
        e.setNbHeuresSup(b.getNbHeuresSup());
        e.setTauxHoraire(b.getTauxHoraire());
        e.setStatut(b.getStatut());
        e.setCommentaire(b.getCommentaire());
        e.setModification(LocalDateTime.now());
        return repo.save(e);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<BulletinPaie> findBySalarie(Integer salarieId) {
        return repo.findBySalarieId(salarieId);
    }

    public List<BulletinPaie> findByMois(Integer exercice, Integer mois) {
        return repo.findByExerciceAndMois(exercice, mois);
    }
}

// =============================================================================
// SECTION 4 — CONTROLLERS REST
// =============================================================================

// ---- Dossier Controller ----

@RestController
@RequestMapping("/api/dossiers")
class DossierController {
    @Autowired
    private DossierService svc;

    @GetMapping
    public List<Dossier> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{nom}")
    public Dossier getById(@PathVariable String nom) {
        return svc.findById(nom);
    }

    @PostMapping
    public ResponseEntity<Dossier> create(@RequestBody Dossier d) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(d));
    }

    @PutMapping("/{nom}")
    public Dossier update(@PathVariable String nom, @RequestBody Dossier d) {
        return svc.update(nom, d);
    }

    @DeleteMapping("/{nom}")
    public ResponseEntity<Void> delete(@PathVariable String nom) {
        svc.delete(nom);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Dossier> rechercher(@RequestParam String nom) {
        return svc.rechercherParNom(nom);
    }
}

// ---- Utilisateur Controller ----

@RestController
@RequestMapping("/api/utilisateurs")
class UtilisateurController {
    @Autowired
    private UtilisateurService svc;

    @GetMapping
    public List<Utilisateur> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Integer id) {
        return svc.findById(id);
    }

    @GetMapping("/login/{login}")
    public Utilisateur getByLogin(@PathVariable String login) {
        return svc.findByLogin(login);
    }

    @GetMapping("/actifs")
    public List<Utilisateur> getActifs() {
        return svc.findActifs();
    }

    @PostMapping
    public ResponseEntity<Utilisateur> create(@RequestBody Utilisateur u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(u));
    }

    @PutMapping("/{id}")
    public Utilisateur update(@PathVariable Integer id, @RequestBody Utilisateur u) {
        return svc.update(id, u);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Utilisateur> rechercher(@RequestParam String terme) {
        return svc.rechercher(terme);
    }
}

// ---- Parametre Controller ----

@RestController
@RequestMapping("/api/parametres")
class ParametreController {
    @Autowired
    private ParametreRepository repo;

    @GetMapping
    public List<Parametre> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{champ}/{module}")
    public ResponseEntity<Parametre> getById(
            @PathVariable String champ, @PathVariable Integer module) {
        return repo.findById(new ParametreId(champ, module))
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/module/{module}")
    public List<Parametre> getByModule(@PathVariable Integer module) {
        return repo.findByModule(module);
    }

    @PostMapping
    public ResponseEntity<Parametre> create(@RequestBody Parametre p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
    }

    @PutMapping("/{champ}/{module}")
    public ResponseEntity<Parametre> update(
            @PathVariable String champ, @PathVariable Integer module, @RequestBody Parametre p) {
        return repo.findById(new ParametreId(champ, module)).map(e -> {
            e.setValeur(p.getValeur());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{champ}/{module}")
    public ResponseEntity<Void> delete(
            @PathVariable String champ, @PathVariable Integer module) {
        repo.deleteById(new ParametreId(champ, module));
        return ResponseEntity.noContent().build();
    }
}

// ---- Devise Controller ----

@RestController
@RequestMapping("/api/devises")
class DeviseController {
    @Autowired
    private DeviseRepository repo;

    @GetMapping
    public List<Devise> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Devise> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Devise> getByCode(@PathVariable String code) {
        return repo.findByCode(code).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Devise> create(@RequestBody Devise d) {
        d.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(d));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Devise> update(@PathVariable Integer id, @RequestBody Devise d) {
        return repo.findById(id).map(e -> {
            e.setCode(d.getCode());
            e.setIntitule(d.getIntitule());
            e.setNbDecimale(d.getNbDecimale());
            e.setUnite(d.getUnite());
            e.setCentime(d.getCentime());
            e.setTauxChange(d.getTauxChange());
            e.setDateTaux(d.getDateTaux());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- CompteGeneral Controller ----

@RestController
@RequestMapping("/api/comptes-generaux")
class CompteGeneralController {
    @Autowired
    private CompteGeneralService svc;

    @GetMapping
    public List<CompteGeneral> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{numero}")
    public CompteGeneral getById(@PathVariable String numero) {
        return svc.findById(numero);
    }

    @GetMapping("/type/{type}")
    public List<CompteGeneral> getByType(@PathVariable Integer type) {
        return svc.findByType(type);
    }

    @GetMapping("/solde/{numero}")
    public ResponseEntity<BigDecimal> getSolde(@PathVariable String numero) {
        return ResponseEntity.ok(svc.getSolde(numero));
    }

    @PostMapping
    public ResponseEntity<CompteGeneral> create(@RequestBody CompteGeneral c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(c));
    }

    @PutMapping("/{numero}")
    public CompteGeneral update(@PathVariable String numero, @RequestBody CompteGeneral c) {
        return svc.update(numero, c);
    }

    @DeleteMapping("/{numero}")
    public ResponseEntity<Void> delete(@PathVariable String numero) {
        svc.delete(numero);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<CompteGeneral> rechercher(@RequestParam String intitule) {
        return svc.rechercher(intitule);
    }
}

// ---- Journal Controller ----

@RestController
@RequestMapping("/api/journaux")
class JournalController {
    @Autowired
    private JournalRepository repo;

    @GetMapping
    public List<Journal> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{numero}")
    public ResponseEntity<Journal> getById(@PathVariable String numero) {
        return repo.findById(numero).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<Journal> getByType(@PathVariable Integer type) {
        return repo.findByType(type);
    }

    @PostMapping
    public ResponseEntity<Journal> create(@RequestBody Journal j) {
        j.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(j));
    }

    @PutMapping("/{numero}")
    public ResponseEntity<Journal> update(@PathVariable String numero, @RequestBody Journal j) {
        return repo.findById(numero).map(e -> {
            e.setType(j.getType());
            e.setIntitule(j.getIntitule());
            e.setSens(j.getSens());
            e.setBmmo(j.getBmmo());
            e.setContrepartie(j.getContrepartie());
            e.setNumContrepartie(j.getNumContrepartie());
            e.setNumPiece(j.getNumPiece());
            e.setClassement(j.getClassement());
            e.setAnalytique(j.getAnalytique());
            e.setDevise(j.getDevise());
            e.setTaxeEnc(j.getTaxeEnc());
            e.setTypeValidation(j.getTypeValidation());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{numero}")
    public ResponseEntity<Void> delete(@PathVariable String numero) {
        repo.deleteById(numero);
        return ResponseEntity.noContent().build();
    }
}

// ---- Taxe Controller ----

@RestController
@RequestMapping("/api/taxes")
class TaxeController {
    @Autowired
    private TaxeRepository repo;

    @GetMapping
    public List<Taxe> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{code}")
    public ResponseEntity<Taxe> getById(@PathVariable String code) {
        return repo.findById(code).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<Taxe> getByType(@PathVariable Integer type) {
        return repo.findByType(type);
    }

    @PostMapping
    public ResponseEntity<Taxe> create(@RequestBody Taxe t) {
        t.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(t));
    }

    @PutMapping("/{code}")
    public ResponseEntity<Taxe> update(@PathVariable String code, @RequestBody Taxe t) {
        return repo.findById(code).map(e -> {
            e.setType(t.getType());
            e.setIntitule(t.getIntitule());
            e.setTaux(t.getTaux());
            e.setSens(t.getSens());
            e.setCompteA(t.getCompteA());
            e.setCompteD(t.getCompteD());
            e.setCompteSE(t.getCompteSE());
            e.setTerritorialite(t.getTerritorialite());
            e.setTauxReduit(t.getTauxReduit());
            e.setTypeTaux(t.getTypeTaux());
            e.setRegime(t.getRegime());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        repo.deleteById(code);
        return ResponseEntity.noContent().build();
    }
}

// ---- ModeReglement Controller ----

@RestController
@RequestMapping("/api/modes-reglement")
class ModeReglementController {
    @Autowired
    private ModeReglementRepository repo;

    @GetMapping
    public List<ModeReglement> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModeReglement> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ModeReglement> create(@RequestBody ModeReglement r) {
        r.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModeReglement> update(@PathVariable Integer id, @RequestBody ModeReglement r) {
        return repo.findById(id).map(e -> {
            e.setIntitule(r.getIntitule());
            e.setTypeEch(r.getTypeEch());
            e.setNbJour(r.getNbJour());
            e.setTypeJour(r.getTypeJour());
            e.setJourTb(r.getJourTb());
            e.setFinMois(r.getFinMois());
            e.setNbMens(r.getNbMens());
            e.setPaiement(r.getPaiement());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Representant Controller ----

@RestController
@RequestMapping("/api/representants")
class RepresentantController {
    @Autowired
    private RepresentantRepository repo;

    @GetMapping
    public List<Representant> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Representant> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/actifs")
    public List<Representant> getActifs() {
        return repo.findByStatut(0);
    }

    @PostMapping
    public ResponseEntity<Representant> create(@RequestBody Representant r) {
        r.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Representant> update(@PathVariable Integer id, @RequestBody Representant r) {
        return repo.findById(id).map(e -> {
            e.setNom(r.getNom());
            e.setPrenom(r.getPrenom());
            e.setAbrege(r.getAbrege());
            e.setTelephone(r.getTelephone());
            e.setTelecopie(r.getTelecopie());
            e.setEmail(r.getEmail());
            e.setPortable(r.getPortable());
            e.setCivilite(r.getCivilite());
            e.setStatut(r.getStatut());
            e.setTauxCommission(r.getTauxCommission());
            e.setCgNum(r.getCgNum());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Representant> rechercher(@RequestParam String nom) {
        return repo.findByNomContainingIgnoreCase(nom);
    }
}

// ---- CategorieTiers Controller ----

@RestController
@RequestMapping("/api/categories-tiers")
class CategorieTiersController {
    @Autowired
    private CategorieTiersRepository repo;

    @GetMapping
    public List<CategorieTiers> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategorieTiers> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<CategorieTiers> getByType(@PathVariable Integer type) {
        return repo.findByType(type);
    }

    @PostMapping
    public ResponseEntity<CategorieTiers> create(@RequestBody CategorieTiers c) {
        c.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategorieTiers> update(@PathVariable Integer id, @RequestBody CategorieTiers c) {
        return repo.findById(id).map(e -> {
            e.setType(c.getType());
            e.setIntitule(c.getIntitule());
            e.setClassement(c.getClassement());
            e.setCgNumPrinc(c.getCgNumPrinc());
            e.setReglementId(c.getReglementId());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- CompteTiers Controller ----

@RestController
@RequestMapping("/api/tiers")
class CompteTiersController {
    @Autowired
    private CompteTiersService svc;

    @GetMapping
    public List<CompteTiers> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{numero}")
    public CompteTiers getById(@PathVariable String numero) {
        return svc.findById(numero);
    }

    @GetMapping("/clients")
    public List<CompteTiers> getClients() {
        return svc.findClients();
    }

    @GetMapping("/fournisseurs")
    public List<CompteTiers> getFournisseurs() {
        return svc.findFournisseurs();
    }

    @GetMapping("/type/{type}")
    public List<CompteTiers> getByType(@PathVariable Integer type) {
        return svc.findByType(type);
    }

    @PostMapping
    public ResponseEntity<CompteTiers> create(@RequestBody CompteTiers t) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(t));
    }

    @PutMapping("/{numero}")
    public CompteTiers update(@PathVariable String numero, @RequestBody CompteTiers t) {
        return svc.update(numero, t);
    }

    @DeleteMapping("/{numero}")
    public ResponseEntity<Void> delete(@PathVariable String numero) {
        svc.delete(numero);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<CompteTiers> rechercher(@RequestParam String terme) {
        return svc.rechercher(terme);
    }
}

// ---- Famille Controller ----

@RestController
@RequestMapping("/api/familles")
class FamilleController {
    @Autowired
    private FamilleRepository repo;

    @GetMapping
    public List<Famille> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Famille> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<Famille> getByType(@PathVariable Integer type) {
        return repo.findByType(type);
    }

    @PostMapping
    public ResponseEntity<Famille> create(@RequestBody Famille f) {
        f.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(f));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Famille> update(@PathVariable Integer id, @RequestBody Famille f) {
        return repo.findById(id).map(e -> {
            e.setIntitule(f.getIntitule());
            e.setClassement(f.getClassement());
            e.setCodeFamille(f.getCodeFamille());
            e.setType(f.getType());
            e.setSuivi(f.getSuivi());
            e.setSuiviLot(f.getSuiviLot());
            e.setContremarque(f.getContremarque());
            e.setTransfert(f.getTransfert());
            e.setNbColis(f.getNbColis());
            e.setGarantie(f.getGarantie());
            e.setDureeGarantie(f.getDureeGarantie());
            e.setCgNumCpt(f.getCgNumCpt());
            e.setCgNumVte(f.getCgNumVte());
            e.setCgNumAch(f.getCgNumAch());
            e.setTvaCode(f.getTvaCode());
            e.setCommentaire(f.getCommentaire());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Famille> rechercher(@RequestParam String intitule) {
        return repo.findByIntituleContainingIgnoreCase(intitule);
    }
}

// ---- Depot Controller ----

@RestController
@RequestMapping("/api/depots")
class DepotController {
    @Autowired
    private DepotRepository repo;

    @GetMapping
    public List<Depot> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Depot> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/principal")
    public List<Depot> getPrincipaux() {
        return repo.findByPrincipal(1);
    }

    @PostMapping
    public ResponseEntity<Depot> create(@RequestBody Depot d) {
        d.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(d));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Depot> update(@PathVariable Integer id, @RequestBody Depot d) {
        return repo.findById(id).map(e -> {
            e.setIntitule(d.getIntitule());
            e.setAdresse(d.getAdresse());
            e.setComplement(d.getComplement());
            e.setCodePostal(d.getCodePostal());
            e.setVille(d.getVille());
            e.setPays(d.getPays());
            e.setTelephone(d.getTelephone());
            e.setPrincipal(d.getPrincipal());
            e.setType(d.getType());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Article Controller ----

@RestController
@RequestMapping("/api/articles")
class ArticleController {
    @Autowired
    private ArticleService svc;

    @GetMapping
    public List<Article> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{reference}")
    public Article getById(@PathVariable String reference) {
        return svc.findById(reference);
    }

    @GetMapping("/actifs")
    public List<Article> getActifs() {
        return svc.findActifs();
    }

    @GetMapping("/famille/{familleId}")
    public List<Article> getByFamille(@PathVariable Integer familleId) {
        return svc.findByFamille(familleId);
    }

    @GetMapping("/code-barre/{codeBarre}")
    public Article getByCodeBarre(@PathVariable String codeBarre) {
        return svc.findByCodeBarre(codeBarre);
    }

    @PostMapping
    public ResponseEntity<Article> create(@RequestBody Article a) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(a));
    }

    @PutMapping("/{reference}")
    public Article update(@PathVariable String reference, @RequestBody Article a) {
        return svc.update(reference, a);
    }

    @DeleteMapping("/{reference}")
    public ResponseEntity<Void> delete(@PathVariable String reference) {
        svc.delete(reference);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Article> rechercher(@RequestParam String intitule) {
        return svc.rechercher(intitule);
    }
}

// ---- ArtStock Controller ----

@RestController
@RequestMapping("/api/stocks")
class ArtStockController {
    @Autowired
    private ArtStockRepository repo;

    @GetMapping
    public List<ArtStock> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArtStock> getById(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/article/{ref}")
    public List<ArtStock> getByArticle(@PathVariable String ref) {
        return repo.findByArticleRef(ref);
    }

    @GetMapping("/depot/{id}")
    public List<ArtStock> getByDepot(@PathVariable Integer id) {
        return repo.findByDepotId(id);
    }

    @GetMapping("/alerte")
    public List<ArtStock> getAlertes() {
        return repo.findStockSousSeuil();
    }

    @GetMapping("/article/{ref}/depot/{depotId}")
    public ResponseEntity<ArtStock> getByArticleEtDepot(
            @PathVariable String ref, @PathVariable Integer depotId) {
        return repo.findByArticleRefAndDepotId(ref, depotId).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ArtStock> create(@RequestBody ArtStock s) {
        s.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(s));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtStock> update(@PathVariable Long id, @RequestBody ArtStock s) {
        return repo.findById(id).map(e -> {
            e.setArticleRef(s.getArticleRef());
            e.setDepotId(s.getDepotId());
            e.setQteStock(s.getQteStock());
            e.setQteReserv(s.getQteReserv());
            e.setQteCommande(s.getQteCommande());
            e.setPamp(s.getPamp());
            e.setMontantStock(s.getMontantStock());
            e.setStockMini(s.getStockMini());
            e.setStockMaxi(s.getStockMaxi());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- DocEntete Controller ----

@RestController
@RequestMapping("/api/documents")
class DocEnteteController {
    @Autowired
    private DocEnteteService svc;

    @GetMapping
    public List<DocEntete> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{piece}/{type}")
    public DocEntete getById(@PathVariable String piece, @PathVariable Integer type) {
        return svc.findById(piece, type);
    }

    @GetMapping("/type/{type}")
    public List<DocEntete> getByType(@PathVariable Integer type) {
        return svc.findByType(type);
    }

    @GetMapping("/tiers/{ct}")
    public List<DocEntete> getByTiers(@PathVariable String ct) {
        return svc.findByTiers(ct);
    }

    @GetMapping("/tiers/{ct}/type/{type}")
    public List<DocEntete> getByTiersAndType(
            @PathVariable String ct, @PathVariable Integer type) {
        return svc.findByTiersAndType(ct, type);
    }

    @GetMapping("/statut/{statut}")
    public List<DocEntete> getByStatut(@PathVariable Integer statut) {
        return svc.findByStatut(statut);
    }

    @GetMapping("/periode")
    public List<DocEntete> getByPeriode(@RequestParam LocalDate debut, @RequestParam LocalDate fin) {
        return svc.findByPeriode(debut, fin);
    }

    @PostMapping
    public ResponseEntity<DocEntete> create(@RequestBody DocEntete d) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(d));
    }

    @PutMapping("/{piece}/{type}")
    public DocEntete update(
            @PathVariable String piece, @PathVariable Integer type, @RequestBody DocEntete d) {
        return svc.update(piece, type, d);
    }

    @DeleteMapping("/{piece}/{type}")
    public ResponseEntity<Void> delete(
            @PathVariable String piece, @PathVariable Integer type) {
        svc.delete(piece, type);
        return ResponseEntity.noContent().build();
    }
}

// ---- DocLigne Controller ----

@RestController
@RequestMapping("/api/lignes-document")
class DocLigneController {
    @Autowired
    private DocLigneService svc;

    @GetMapping
    public List<DocLigne> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public DocLigne getById(@PathVariable Long id) {
        return svc.findById(id);
    }

    @GetMapping("/document/{piece}/{type}")
    public List<DocLigne> getByDocument(
            @PathVariable String piece, @PathVariable Integer type) {
        return svc.findByDocument(piece, type);
    }

    @GetMapping("/article/{ref}")
    public List<DocLigne> getByArticle(@PathVariable String ref) {
        return svc.findByArticle(ref);
    }

    @GetMapping("/total/{piece}/{type}")
    public ResponseEntity<BigDecimal> getTotal(
            @PathVariable String piece, @PathVariable Integer type) {
        return ResponseEntity.ok(svc.calculerTotal(piece, type));
    }

    @PostMapping
    public ResponseEntity<DocLigne> create(@RequestBody DocLigne l) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(l));
    }

    @PutMapping("/{id}")
    public DocLigne update(@PathVariable Long id, @RequestBody DocLigne l) {
        return svc.update(id, l);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- EcritureComptable Controller ----

@RestController
@RequestMapping("/api/ecritures")
class EcritureComptableController {
    @Autowired
    private EcritureComptableService svc;

    @GetMapping
    public List<EcritureComptable> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public EcritureComptable getById(@PathVariable Long id) {
        return svc.findById(id);
    }

    @GetMapping("/compte/{cgNum}")
    public List<EcritureComptable> getByCompte(@PathVariable String cgNum) {
        return svc.findByCompte(cgNum);
    }

    @GetMapping("/journal/{joNum}")
    public List<EcritureComptable> getByJournal(@PathVariable String joNum) {
        return svc.findByJournal(joNum);
    }

    @GetMapping("/tiers/{ctNum}")
    public List<EcritureComptable> getByTiers(@PathVariable String ctNum) {
        return svc.findByTiers(ctNum);
    }

    @GetMapping("/non-lettrees")
    public List<EcritureComptable> getNonLettrees() {
        return svc.findNonLettrees();
    }

    @GetMapping("/solde/{cgNum}")
    public ResponseEntity<BigDecimal> getSolde(@PathVariable String cgNum) {
        return ResponseEntity.ok(svc.getSoldeCompte(cgNum));
    }

    @GetMapping("/periode")
    public List<EcritureComptable> getByPeriode(
            @RequestParam LocalDate debut, @RequestParam LocalDate fin) {
        return svc.findByPeriode(debut, fin);
    }

    @PostMapping
    public ResponseEntity<EcritureComptable> create(@RequestBody EcritureComptable e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(e));
    }

    @PutMapping("/{id}")
    public EcritureComptable update(@PathVariable Long id, @RequestBody EcritureComptable e) {
        return svc.update(id, e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Banque Controller ----

@RestController
@RequestMapping("/api/banques")
class BanqueController {
    @Autowired
    private BanqueRepository repo;

    @GetMapping
    public List<Banque> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Banque> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<Banque> getByType(@PathVariable Integer type) {
        return repo.findByType(type);
    }

    @PostMapping
    public ResponseEntity<Banque> create(@RequestBody Banque b) {
        b.setModification(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(b));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Banque> update(@PathVariable Integer id, @RequestBody Banque b) {
        return repo.findById(id).map(e -> {
            e.setIntitule(b.getIntitule());
            e.setType(b.getType());
            e.setDom(b.getDom());
            e.setCodeBanque(b.getCodeBanque());
            e.setCodeGuichet(b.getCodeGuichet());
            e.setIban(b.getIban());
            e.setBic(b.getBic());
            e.setNumCompte(b.getNumCompte());
            e.setCle(b.getCle());
            e.setCgNum(b.getCgNum());
            e.setJoNum(b.getJoNum());
            e.setSolde(b.getSolde());
            e.setSoldeReel(b.getSoldeReel());
            e.setAdresse(b.getAdresse());
            e.setComplement(b.getComplement());
            e.setCodePostal(b.getCodePostal());
            e.setVille(b.getVille());
            e.setTelephone(b.getTelephone());
            e.setTelecopie(b.getTelecopie());
            e.setContact(b.getContact());
            e.setDevise(b.getDevise());
            e.setCommentaire(b.getCommentaire());
            e.setModification(LocalDateTime.now());
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Salarie Controller ----

@RestController
@RequestMapping("/api/salaries")
class SalarieController {
    @Autowired
    private SalarieService svc;

    @GetMapping
    public List<Salarie> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public Salarie getById(@PathVariable Integer id) {
        return svc.findById(id);
    }

    @GetMapping("/actifs")
    public List<Salarie> getActifs() {
        return svc.findActifs();
    }

    @GetMapping("/matricule/{matricule}")
    public ResponseEntity<Salarie> getByMatricule(@PathVariable String matricule) {
        return svc.findByMatricule(matricule).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Salarie> create(@RequestBody Salarie s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(s));
    }

    @PutMapping("/{id}")
    public Salarie update(@PathVariable Integer id, @RequestBody Salarie s) {
        return svc.update(id, s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche")
    public List<Salarie> rechercher(@RequestParam String nom) {
        return svc.rechercher(nom);
    }
}

// ---- BulletinPaie Controller ----

@RestController
@RequestMapping("/api/bulletins-paie")
class BulletinPaieController {
    @Autowired
    private BulletinPaieService svc;

    @GetMapping
    public List<BulletinPaie> getAll() {
        return svc.findAll();
    }

    @GetMapping("/{id}")
    public BulletinPaie getById(@PathVariable Long id) {
        return svc.findById(id);
    }

    @GetMapping("/salarie/{id}")
    public List<BulletinPaie> getBySalarie(@PathVariable Integer id) {
        return svc.findBySalarie(id);
    }

    @GetMapping("/mois/{exercice}/{mois}")
    public List<BulletinPaie> getByMois(
            @PathVariable Integer exercice, @PathVariable Integer mois) {
        return svc.findByMois(exercice, mois);
    }

    @PostMapping
    public ResponseEntity<BulletinPaie> create(@RequestBody BulletinPaie b) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.create(b));
    }

    @PutMapping("/{id}")
    public BulletinPaie update(@PathVariable Long id, @RequestBody BulletinPaie b) {
        return svc.update(id, b);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Health / Info Controller ----

@RestController
@RequestMapping("/api")
class InfoController {
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getInfo() {
        return ResponseEntity.ok(Map.of(
                "application", "Sage 100c Backend",
                "version", "2.0",
                "timestamp", LocalDateTime.now().toString(),
                "status", "UP"));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}