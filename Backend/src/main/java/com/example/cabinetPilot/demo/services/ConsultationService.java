package com.example.cabinetPilot.demo.services;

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
    public ConsultationDTO creerConsultation(CreateConsultationDTO dto) {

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

        // 7. Ordonnances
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


        Consultation saved = consultationRepository.save(consultation);
        return new ConsultationDTO(saved);
    }

}
