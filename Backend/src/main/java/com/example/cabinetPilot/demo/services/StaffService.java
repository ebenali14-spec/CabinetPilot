package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Staff;
import com.example.cabinetPilot.demo.enums.UserRole;
import com.example.cabinetPilot.demo.repositories.DoctorRepository;
import com.example.cabinetPilot.demo.repositories.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService implements IStaffService {
    @Autowired
    private StaffRepository staffRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Staff createStaff(Staff staff, int doctorID) {
        if(staffRepository.existsByEmail(staff.getEmail())){
            throw new RuntimeException("L'email '" + staff.getEmail() + "' est déjà utilisé");
        }
        if(staffRepository.existsByLogin(staff.getLogin())) {
            throw new RuntimeException("Le login '" + staff.getLogin() + "' est déjà utilisé");
        }

        Doctor doctor=doctorRepository.findById(doctorID).orElseThrow(()->
                new RuntimeException("Docteur non trouvé"));
        staff.setDoctor(doctor);
        staff.setRole(UserRole.staff);
        return staffRepository.save(staff);
    }

    @Override
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    @Override
    public Staff getStaffById(int id) {
         return staffRepository.findById(id).orElse(null);
    }

    @Override
    public boolean updateStaff(Staff staff) {
        Staff currStaff=staffRepository.findById(staff.getIdUser()).orElse(null);
        if(currStaff==null)
            return false;
        currStaff.setNom(staff.getNom());
        currStaff.setPrenom(staff.getPrenom());
        currStaff.setEmail(staff.getEmail());
        currStaff.setLogin(staff.getLogin());
        currStaff.setTelephone(staff.getTelephone());
        currStaff.setPoste(staff.getPoste());
        return staffRepository.save(currStaff)!=null;
    }

    @Override
    public boolean deleteStaff(int id) {
        if(staffRepository.existsById(id)){
            staffRepository.deleteById(id);
            return true;}
        return false;

    }
}
