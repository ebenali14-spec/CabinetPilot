package com.example.cabinetPilot.demo.services;

import com.example.cabinetPilot.demo.entities.Doctor;
import com.example.cabinetPilot.demo.entities.Staff;

import javax.print.Doc;
import java.util.List;

public interface IStaffService {
    public Staff createStaff(Staff staff, int doctorID);
    public List<Staff> getAllStaff();
    public Staff getStaffById(int id);
    public boolean updateStaff(Staff staff);
    public boolean deleteStaff(int id);

}
