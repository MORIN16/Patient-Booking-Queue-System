package org.example.pasien.Controller;

import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.example.pasien.Entity.FetchPatients;
import org.example.pasien.Entity.Queue;
import org.example.pasien.Service.PatientService;
import org.example.pasien.Service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/patientList")
    public String patientList(@RequestParam(required = false) String query, Model model) {
        if (query != null && !query.isEmpty()) {
            model.addAttribute("patients", patientService.findByNameOrId(query));
        } else {
            model.addAttribute("patients", patientService.findAll());
        }
        return "patientList";
    }

    @GetMapping("/user-detail/{patientId}")
    public String patientDetail(@PathVariable("patientId") String patientId, Model model) {
        FetchPatients patient = patientService.findById(patientId);
        if (patient != null) {
            model.addAttribute("patient", patient);
            return "patientDetail";
        } else {
            model.addAttribute("error", "Patient not found!");
            return "error";
        }
    }

    @GetMapping("/updatePatient/{patientId}")
    public String updatePatientForm(@PathVariable("patientId") String patientId, Model model) {
        FetchPatients patient = patientService.findById(patientId);
        if (patient != null) {
            model.addAttribute("patient", patient);
            return "updatePatient";
        } else {
            model.addAttribute("error", "Patient not found!");
            return "error";
        }
    }

    //cek lagi
    @PostMapping("/updatePatient")
    public String updatePatient(@ModelAttribute FetchPatients patient, Model model) {
        model.addAttribute("patient", patient);
        patientService.update(patient);
        return "home";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("patient", new FetchPatients());
        return "/register";
    }

    @PostMapping("/register")
    public String registerPatient(@ModelAttribute FetchPatients patient, Model model) {
        if (patient.getPatientName().isEmpty() || patient.getPatientPhoneNum().isEmpty() ||
                patient.getPatientAddress().isEmpty() || patient.getPatientHeight() == null ||
                patient.getPatientWeight() == null || patient.getPatientAge() == null ||
                patient.getPatientEmail().isEmpty()) {
            model.addAttribute("error", "All fields must be filled!");
            return "/register";
        }
        patientService.register(patient);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginPatient(@RequestParam String patientId, @RequestParam String patientName, HttpSession session, Model model) {
        if (patientId.isEmpty() || patientName.isEmpty()) {
            model.addAttribute("error", "ID and Name must be filled!");
            return "login";
        }
        if ("12345".equals(patientId) && "12345".equals(patientName)) {
            session.setAttribute("admin", true);
            return "redirect:/patientList";
        }
        FetchPatients patient = patientService.findByIdAndName(patientId, patientName);
        if (patient != null) {
            session.setAttribute("patient", patient);
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Invalid ID or Name");
            return "login";
        }
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        FetchPatients patient = (FetchPatients) session.getAttribute("patient");
        if (patient != null) {
            model.addAttribute("patient", patient);
            return "home";
        } else {
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
