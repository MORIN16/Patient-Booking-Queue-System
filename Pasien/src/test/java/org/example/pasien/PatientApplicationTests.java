package org.example.pasien;

import org.example.pasien.Entity.FetchPatients;
import org.example.pasien.Mapper.PatientMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.List;

@SpringBootTest
class PatientApplicationTests {

    @Autowired
    private PatientMapper patientMapper;

    private static final Logger logger = LoggerFactory.getLogger(PatientApplicationTests.class);

    @Test
    void contextLoads() {
    }

    @Test
    void insertPatient() {
        FetchPatients patient = new FetchPatients();
        patient.setPatientName("Greg");
        patient.setPatientPhoneNum("081567123");
        patient.setPatientAddress("ABC Street");
        patient.setPatientHeight(176);
        patient.setPatientWeight(73);
        patient.setPatientAge(20);
        patientMapper.addPatient(patient);
        logger.info("Inserted patient: {}", patient);
    }

    @Test
    void selectPatientById() {
        FetchPatients patient = patientMapper.getFetchPatientById("PN001");
        logger.info("Selected patient by ID: {}", patient);
    }

    @Test
    void selectPatientsByName() {
        String name = "g";
        List<FetchPatients> patients = patientMapper.getByName(name);
        logger.info("Selected patients by name '{}': {}", name, patients);
    }

    @Test
    void showAllPatients() {
        List<FetchPatients> patients = patientMapper.getAll();
        for (FetchPatients patient : patients) {
            logger.info("Patient: {}", patient);
        }
    }

    @Test
    void deleteFirstPatientByIdOrder() {
        List<FetchPatients> patients = patientMapper.getAll();

        if (patients.isEmpty()) {
            logger.warn("No patients found to delete.");
            return;
        }

        // Sort patients by their IDs
        patients.sort(Comparator.comparing(FetchPatients::getPatientId));

        // Get the first patient with the smallest ID
        FetchPatients firstPatient = patients.get(0);
        String patientId = firstPatient.getPatientId();

        // Delete the first patient
        patientMapper.delById(patientId);

        // Verify the deletion
        FetchPatients deletedPatient = patientMapper.getFetchPatientById(patientId);
        assert deletedPatient == null : "Patient was not deleted";
        logger.info("Deleted patient with ID {} and name {}.", patientId, firstPatient.getPatientName());
    }

    @Test
    void updatePatient() {
        String id = "PN004";
        FetchPatients patient = patientMapper.getFetchPatientById(id);
        if (patient != null) {
            patient.setPatientName("Tom");
            patient.setPatientPhoneNum("08976172");
            patient.setPatientAddress("DEF Street");
            patient.setPatientHeight(182);
            patient.setPatientWeight(86);
            patient.setPatientAge(24);

            patientMapper.updateFetchPatient(patient);

            FetchPatients updatedPatient = patientMapper.getFetchPatientById(id);
            logger.info("Updated patient: {}", updatedPatient);
        } else {
            logger.warn("Patient with ID {} not found.", id);
        }
    }
}
 