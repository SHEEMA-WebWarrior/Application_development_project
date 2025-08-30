package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Appointment;
import com.example.demo.repository.AppointmentRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository ar;

    public AppointmentService(AppointmentRepository ar)
    {
        this.ar=ar;
    }

    public Appointment save(Appointment a)
    {
        return ar.save(a);
    }

    public List<Appointment> findAll()
    {
        return ar.findAll();
    }

    public Optional<Appointment> findById(Long id)
    {
        return ar.findById(id);
    }

    public List<Appointment> findByDoctorId(Long id)
    {
        return ar.findByDoctorId(id);
    }

    public List<Appointment> findByPatientId(Long id)
    {
        return ar.findByPatientId(id);
    }

    public List<Appointment> findByStatus(Appointment.Status status)
    {
        return ar.findByStatus(status);
    }

    public String deleteAll() {
    ar.deleteAll();
    return "All records have been deleted!";
}


    public String deleteById(Long id) {
    if(ar.existsById(id)) {
        ar.deleteById(id);
        return "Deleted id : " + id;
    } else {
        return "User with id " + id + " not found!";
    }
}


}   
