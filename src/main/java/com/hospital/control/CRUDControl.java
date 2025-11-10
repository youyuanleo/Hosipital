package com.hospital.control;

import com.hospital.DAO.ExamDataDAO;
import com.hospital.DAO.ProbabilityDAO;
import com.hospital.DO.HemaTomaExamDTO;
import com.hospital.DO.PatientInfo;
import com.hospital.model.HemaTomaExamWithTimeDTO;
import com.hospital.service.CRUDService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/patients")
public class CRUDControl {
    @Autowired
    private CRUDService patientService;
    @Autowired
    private CRUDService cRUDService;
    @Autowired
    private ProbabilityDAO probabilityDAO;

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody PatientInfo patient) {
        if (patientService.addPatient(patient)) {
            return ResponseEntity.ok("患者添加成功");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("患者添加失败");
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<String> updatePatient(@PathVariable String patientId,
                                                @RequestBody PatientInfo patient) {
        patient.setPatientId(patientId);
        System.out.println("test");
        if (patientService.updatePatient(patient)) {

            return ResponseEntity.ok("患者信息更新成功");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("更新失败");
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<String> deletePatient(@PathVariable String patientId) {
        if (patientService.deletePatient(patientId)) {
            return ResponseEntity.ok("患者删除成功");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("删除失败");
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<Map<String, Object>> getPatient(@PathVariable String patientId) {
        PatientInfo patient = patientService.getPatientById(patientId);
        System.out.println(probabilityDAO.selectProbability(patientId));
        Float probability = probabilityDAO.selectProbability(patientId);
        System.out.println("查到的概率"+probability);


        Map<String, Object> response = new HashMap<>();
        response.put("patient", patient);
        response.put("probability", probability);
        System.out.println(response.get("probability"));
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PatientInfo>> getAllPatients() {
        List<PatientInfo> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/search")
    public ResponseEntity<List<PatientInfo>> searchPatients(
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Boolean hypertensionHistory,
            @RequestParam(required = false) Boolean diabetesHistory,
            @RequestParam(required = false) Boolean smokingHistory,
            @RequestParam(required = false) Boolean afHistory,
            @RequestParam(required = false) Boolean chdHistory,
            @RequestParam(required = false) Boolean alcoholHistory) {

        PatientInfo condition = new PatientInfo();
        condition.setPatientId(patientId);
        condition.setAge(age);
        condition.setGender(gender);
        condition.setHypertensionHistory(hypertensionHistory);
        condition.setDiabetesHistory(diabetesHistory);
        condition.setSmokingHistory(smokingHistory);
        condition.setAlcoholHistory(alcoholHistory);
        condition.setChdHistory(chdHistory);
        condition.setAfHistory(afHistory);

        List<PatientInfo> patients = patientService.searchPatients(condition);
        return ResponseEntity.ok(patients);
    }


    @GetMapping("/page")
    public ResponseEntity<List<PatientInfo>> getPatientsByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Boolean hypertensionHistory,
            @RequestParam(required = false) Boolean diabetesHistory,
            @RequestParam(required = false) Boolean smokingHistory,
            @RequestParam(required = false) Boolean afHistory,
            @RequestParam(required = false) Boolean chdHistory,
            @RequestParam(required = false) Boolean alcoholHistory) {

        PatientInfo condition = new PatientInfo();
        condition.setPatientId(patientId);
        condition.setAge(age);
        condition.setGender(gender);
        condition.setHypertensionHistory(hypertensionHistory);
        condition.setDiabetesHistory(diabetesHistory);
        condition.setSmokingHistory(smokingHistory);
        condition.setAlcoholHistory(alcoholHistory);
        condition.setChdHistory(chdHistory);
        condition.setAfHistory(afHistory);
        List<PatientInfo> patients = patientService.getPatientsByPage(
                (pageNum - 1) * pageSize, pageSize, condition);
        return ResponseEntity.ok(patients);
    }


    @GetMapping("/count")
    public ResponseEntity<Integer> getPatientCount(
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Boolean hypertensionHistory,
            @RequestParam(required = false) Boolean diabetesHistory,
            @RequestParam(required = false) Boolean smokingHistory,
            @RequestParam(required = false) Boolean afHistory,
            @RequestParam(required = false) Boolean chdHistory,
            @RequestParam(required = false) Boolean alcoholHistory) {

        PatientInfo condition = new PatientInfo();
        condition.setPatientId(patientId);
        condition.setAge(age);
        condition.setGender(gender);
        condition.setHypertensionHistory(hypertensionHistory);
        condition.setDiabetesHistory(diabetesHistory);
        condition.setSmokingHistory(smokingHistory);
        condition.setAlcoholHistory(alcoholHistory);
        condition.setChdHistory(chdHistory);
        condition.setAfHistory(afHistory);

        int count = patientService.getPatientCount(condition);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/hematoma-exam-data")
    public ResponseEntity<List<HemaTomaExamWithTimeDTO>> getHematomaExamData(
            @RequestParam("patientId") String patientId) {
        List<HemaTomaExamWithTimeDTO> hematomaExamData = cRUDService.getHematomaExamDataByPatientId(patientId);
        //System.out.println(hematomaExamDataByPatientId.size());
        return ResponseEntity.ok(hematomaExamData);
    }
}
