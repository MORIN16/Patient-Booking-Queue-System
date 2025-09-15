package org.example.pasien.Service;

import org.example.pasien.Entity.FetchPatients;

import java.util.List;

public interface PatientService {
    FetchPatients findById(String id);
    FetchPatients findByIdAndName(String id, String name);
    List<FetchPatients> findByNameOrId(String query);
    List<FetchPatients> findAll();
    void register(FetchPatients patient);
    void update(FetchPatients patient);
    void deleteById(String id);
}
