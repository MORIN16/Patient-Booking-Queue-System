package org.example.pasien.Controller;

import jakarta.servlet.http.HttpSession;
import org.example.pasien.Entity.FetchPatients;
import org.example.pasien.Entity.Queue;
import org.example.pasien.Service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class QueueController {
    @Autowired
    private QueueService queueService;

    @GetMapping("/createQueue")
    public String createQueueForm(HttpSession session, Model model) {
        FetchPatients patient = (FetchPatients) session.getAttribute("patient");
        if (patient != null) {
            model.addAttribute("patient", patient);
            return "form";
        } else {
            return "redirect:/login";
        }
    }

    @PostMapping("/createQueue")
    public String createQueue(@RequestParam String patientId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate queueDate, @RequestParam String queueType, Model model) {
        // Check if the patient already has an active queue
        Queue existingQueue = queueService.getQueueByPatientId(patientId);
        if (existingQueue != null && "Waiting".equals(existingQueue.getStatus())) {
            model.addAttribute("error", "You already have an active queue!");

            queueService.processQueue(existingQueue); // Delegate processing to strategy

            return "redirect:/seeQueueOld?queueId=" + existingQueue.getQueueId() + "&queueType=" + queueType;
        }

        // Use the factory to create a new Queue instance
        Queue queue = queueService.createQueueFromFactory();
        queue.setPatientId(patientId);
        queue.setQueueDate(java.sql.Date.valueOf(queueDate));
        queue.setStatus("Waiting");
        queue.setQueueType(queueType);

        if ("emergency".equalsIgnoreCase(queueType)) {
            System.out.println("Emergency queue selected");
        } else {
            System.out.println("Basic queue selected");
        }

        queue = queueService.createQueue(queue);

        if(queue != null){
            queueService.processQueue(queue); // Delegate processing to strategy
        }

        return "redirect:/seeQueue?queueId=" + queue.getQueueId() + "&queueType=" + queueType;
    }

    @GetMapping("/seeQueue")
    public String seeQueue(HttpSession session, Model model, Integer queueId) {
        FetchPatients patient = (FetchPatients) session.getAttribute("patient");
        if (patient != null) {
            Queue queue = queueService.getQueueByQueueId(queueId);
            model.addAttribute("queue", queue);
            return "seeQueue";
        } else {
            return "redirect:/login";
        }
    }

    @GetMapping("/seeQueueOld")
    public String seeQueueOld(HttpSession session, Model model, Integer queueId) {
        FetchPatients patient = (FetchPatients) session.getAttribute("patient");
        if (patient != null) {
            Queue queue = queueService.getQueueByQueueId(queueId);
            model.addAttribute("queue", queue);
            return "seeQueueOld";
        } else {
            return "redirect:/login";
        }
    }

    @GetMapping("/seeQueueDirect")
    public String seeQueueDirect(HttpSession session, Model model) {
        FetchPatients patient = (FetchPatients) session.getAttribute("patient");
        if (patient != null) {
            Queue queue = queueService.getQueueByPatientId(patient.getPatientId());
            if (queue != null) {
                System.out.println("Queue found: " + queue.getQueueId());
            } else {
                System.out.println("No queue found for patient: " + patient.getPatientId());
            }
            model.addAttribute("queue", queue);
            return "seeQueue";
        } else {
            return "redirect:/login";
        }
    }

    @PostMapping("/changeStatusAndDelete")
    public String changeStatusAndDelete(@RequestParam Integer queueId, @RequestParam String status, Model model, HttpSession session) {
        Queue queue = queueService.getQueueByQueueId(queueId);
        if (queue != null) {
            queue.setStatus(status);
            queueService.updateQueue(queue);
            queueService.deleteQueue(queueId);

            FetchPatients patient = (FetchPatients) session.getAttribute("patient");
            model.addAttribute("patient", patient);

            return "home";
        }
//        return "redirect:/seeQueue?queueId=" + queueId;
        return "redirect:/seeQueueOld";
    }
}
