package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Patient;
import com.example.cabinetPilot.demo.entities.Staff;
import com.example.cabinetPilot.demo.entities.User;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import com.example.cabinetPilot.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;

@Service
public class AuthService implements IAuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Override
    public User loginPatient(String login,String password){
        User user=userRepository.findByLogin(login)
                .orElseThrow(()->new RuntimeException("Utilisateur non trouvé "));
        if(!(user instanceof Patient))
            throw new RuntimeException("Login au mot de passe incorrect ");
        if(!user.getPassword().equals(password))
            throw new RuntimeException("Login au mot de passe incorrect");
        return user;


    }

    @Override
    public Patient registerPatient(Patient patient) {
        if(userRepository.existsByEmail(patient.getEmail()))
            throw new RuntimeException("Email existe déjà ");
        if(userRepository.existsByLogin(patient.getLogin()))
            throw new RuntimeException("Login existe déjà ");
        patient.setDoctor(doctorRepository.findAll().get(0));
        return userRepository.save(patient);

    }

    @Override
    public User loginDocStaff(String login, String password) {
        User user=userRepository.findByLogin(login).orElseThrow(()->
        new RuntimeException("Utilisateur non trouvé "));
        if(!(user instanceof Doctor || user instanceof Staff))
            throw new RuntimeException("Login au mot de passe incorrect");
        if(!user.getPassword().equals(password))
            throw new RuntimeException("Login au mot de passe incorrect");
        return user;

    }

    @Override
    public User findUserById(int id) {
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("Utilisateur non trouvé"));
    }
}
