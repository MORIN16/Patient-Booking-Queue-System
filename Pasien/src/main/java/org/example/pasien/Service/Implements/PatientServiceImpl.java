package org.example.pasien.Service.Implements;

import org.example.pasien.Entity.FetchPatients;
import org.example.pasien.Mapper.PatientMapper;
import org.example.pasien.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientMapper patientMapper;

    @Override
    public FetchPatients findById(String id) {
        return patientMapper.getFetchPatientById(id);
    }

    @Override
    public FetchPatients findByIdAndName(String id, String name) {
        return patientMapper.getFetchPatientByIdAndName(id, name);
    }

    @Override
    public List<FetchPatients> findByNameOrId(String query) {
        return patientMapper.findByNameOrId(query);
    }

    @Override
    public List<FetchPatients> findAll() {
        return patientMapper.getAll();
    }

    @Override
    public void register(FetchPatients patient) {
        patientMapper.addPatient(patient);
    }

    @Override
    public void update(FetchPatients patient) {
        patientMapper.updateFetchPatient(patient);
    }

    @Override
    public void deleteById(String id) {
        patientMapper.delById(id);
    }
}
