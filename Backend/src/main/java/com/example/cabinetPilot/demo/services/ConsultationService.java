package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.dtos.ConsultationDetailsDTO;
import com.example.cabinetPilot.demo.entities.dtos.CreateConsultationDTO;
import com.example.cabinetPilot.demo.entities.*;
import com.example.cabinetPilot.demo.enums.AppointmentStatus;
import com.example.cabinetPilot.demo.repositories.AppointmentRepository;
import com.example.cabinetPilot.demo.repositories.ConsultationRepository;
import com.example.cabinetPilot.demo.repositories.DossierMedicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultationService implements IConsultationService {
    @Autowired
    ConsultationRepository consultationRepository;

    @Autowired
    AppointmentRepository appointmentRepository;

    @Autowired
    DossierMedicalRepository dossierRepository;

    @Override
    public Consultation creerConsultation(CreateConsultationDTO dto) {

        Appointment appointment = appointmentRepository.findById(dto.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé"));


        if (consultationRepository.existsByAppointment_Id(dto.getAppointmentId()))
            throw new RuntimeException("Une consultation existe déjà pour ce rendez-vous");


        DossierMedical dossier = appointment.getPatient().getDossierMedical();
        if (dossier == null)
            throw new RuntimeException("Ce patient n'a pas de dossier médical");


        Consultation consultation = new Consultation();
        consultation.setMotif(dto.getMotif());
        consultation.setDate(LocalDate.now());
        consultation.setAppointment(appointment);
        consultation.setDoctor(appointment.getDoctor());
        consultation.setDossierMedical(dossier);

        if (dto.getNotes() != null) {
            List<Note> notes = dto.getNotes().stream().map(contenu -> {
                Note note = new Note();
                note.setContenu(contenu);
                note.setConsultation(consultation);
                return note;
            }).collect(Collectors.toList());
            consultation.setNotes(notes);
        }


        if (dto.getDiagnostics() != null) {
            List<Diagnostic> diagnostics = dto.getDiagnostics().stream().map(d -> {
                Diagnostic diag = new Diagnostic();
                diag.setDescription(d.getDescription());
                diag.setCode(d.getCode());
                diag.setConsultation(consultation);
                return diag;
            }).collect(Collectors.toList());
            consultation.setDiagnostics(diagnostics);
        }


        if (dto.getOrdonnances() != null) {
            List<Ordonnance> ordonnances = dto.getOrdonnances().stream().map(o -> {
                Ordonnance ord = new Ordonnance();
                ord.setMedicaments(o.getMedicaments());
                ord.setConsultation(consultation);
                return ord;
            }).collect(Collectors.toList());
            consultation.setOrdonnances(ordonnances);
        }


        if (dto.getTraitements() != null) {
            List<Traitement> traitements = dto.getTraitements().stream().map(t -> {
                Traitement tr = new Traitement();
                tr.setDescription(t.getDescription());
                tr.setDateDebut(t.getDateDebut());
                tr.setDateFin(t.getDateFin());
                tr.setStatut(t.getStatut());
                tr.setConsultation(consultation);
                return tr;
            }).collect(Collectors.toList());
            consultation.setTraitements(traitements);
        }


        appointment.setStatut(AppointmentStatus.EFFECTUE);
        appointmentRepository.save(appointment);


        return consultationRepository.save(consultation);


    }

    @Override
    public ConsultationDetailsDTO getConsultationById(int id) {
        Consultation c=consultationRepository.findById(id).orElseThrow(()->new RuntimeException("Consultation non trouvée"));
        return new ConsultationDetailsDTO(c);
    }

    @Override
    public Consultation updateConsultation(ConsultationDetailsDTO c) {
        Consultation consultation=consultationRepository.findById(c.getIdConsultation()).orElseThrow(()->
                new RuntimeException("Consultation introuvable"));
        consultation.setDate(c.getDate());
        consultation.setMotif(c.getMotif());
        if(c.getTraitements()!=null){
            consultation.getTraitements().clear();
            for (Traitement t:c.getTraitements()){
                t.setConsultation(consultation);
                consultation.getTraitements().add(t);
            }if (c.getNotes() != null) {
                consultation.getNotes().clear();
                for (Note n : c.getNotes()) {
                    n.setConsultation(consultation);
                    consultation.getNotes().add(n);
                }
            }

            if (c.getDiagnostics() != null) {
                consultation.getDiagnostics().clear();
                for (Diagnostic d : c.getDiagnostics()) {
                    d.setConsultation(consultation);
                    consultation.getDiagnostics().add(d);
                }
            }

            if (c.getOrdonnances() != null) {
                consultation.getOrdonnances().clear();
                for (Ordonnance o : c.getOrdonnances()) {
                    o.setConsultation(consultation);
                    consultation.getOrdonnances().add(o);
                }
            }
        }
        return consultationRepository.save(consultation);
    }
}
