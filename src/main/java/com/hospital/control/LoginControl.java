package com.hospital.control;

import com.hospital.DO.Doctor;
import com.hospital.service.AlgorithmService;
import com.hospital.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import javax.validation.constraints.Null;
import java.util.HashMap;
import java.util.List;

@Controller
public class LoginControl {

    @Autowired
    private LoginService loginService;
    @Autowired
    private AlgorithmService algorithmService;

    @RequestMapping("/UI")
    public String admin(@RequestParam String uid,@RequestParam String password, Model model,HttpSession session)
    {
        Doctor doctor = loginService.getDoctorByID(uid);
        if(doctor==null||!doctor.getPassword().equals(password))
        {
            return "LoginError" ;
        }
        else
        {
            model.addAttribute("doctor",doctor);
            session.setAttribute("doctor",doctor);
            return "Home" ;
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "index"; // 退出后重定向到登录页
    }

    //查看患者信息细节
    @GetMapping("/patient-detail")
    public String patientDetail(@RequestParam String id, HttpSession session, Model model) {
        // 检查登录状态

        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) {
            return "index";
        }
        // 将患者ID和医生信息添加到模型
        model.addAttribute("patientId", id);
        model.addAttribute("doctor", doctor);

        model.addAttribute("examTime",algorithmService.getDiseaseTimeByPatientId(id));
        HashMap<String, Boolean> HematomaMap = algorithmService.checkHematomaExpansion(id);
        model.addAttribute("isHematoma", HematomaMap.get("isHematoma"));
        model.addAttribute("HematomaLess48Hours", HematomaMap.get("HematomaLess48Hours"));
        //System.out.println("返回值:"+HematomaMap.get("isHematoma"));
        //System.out.println("返回值:"+HematomaMap.get("HematomaLess48Hours"));

        return "patient_detail";
    }
    @GetMapping("/patient_list")
    public String patientList(
            HttpSession session,
            Model model) {

        // 检查登录状态
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) {
            return "index";
        }

        model.addAttribute("doctor", doctor);
        return "Home";
    }
    @GetMapping("/exam-data")
    public String examData(@RequestParam("patientId") String id, HttpSession session, Model model) {
        // 检查登录状态

        Doctor doctor = (Doctor) session.getAttribute("doctor");
        //System.out.println("Doctor from session: " + doctor);
        if (doctor == null) {
            return "index";
        }

        // 将患者ID和医生信息添加到模型
        model.addAttribute("patientId", id);
        model.addAttribute("doctor", doctor);

        return "exam_data";
    }
}
