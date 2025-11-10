package com.hospital.service;

import com.hospital.DAO.ExamDataDAO;
import com.hospital.DAO.PatientInfoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
public class AlgorithmService {
    @Autowired
    PatientInfoDAO patientInfoDAO;
    @Autowired
    ExamDataDAO examDataDAO;
    public LocalDateTime getDiseaseTimeByPatientId(String id)
    {
        String examId = patientInfoDAO.selectFirstExamIdByPatientId(id);
        LocalDateTime firstExamTime = examDataDAO.selectExamTimeByFirstExamId(examId);
        float gap = patientInfoDAO.selectGapByPatientId(id);

        int hours = (int) gap;
        int minutes = (int) ((gap - hours) * 60);

        return firstExamTime.plusHours(hours).plusMinutes(minutes);
    }

    public HashMap<String,Boolean> checkHematomaExpansion(String id)
    {
        //发病时间
        LocalDateTime diseaseTime = getDiseaseTimeByPatientId(id);
        //返回结果
        HashMap<String,Boolean> map = new HashMap<>();

        String firstExamId = patientInfoDAO.selectFirstExamIdByPatientId(id);
        float fVolume = examDataDAO.selectHematomaVolumeByExamId(firstExamId);


        List<String> examIds = examDataDAO.selectExamIdListByFirstExamId(firstExamId);

        for (String examId : examIds) {
            float eVolume = examDataDAO.selectHematomaVolumeByExamId(examId);
            float absoluteChange = eVolume - fVolume;
            float relativeChange = absoluteChange / fVolume;
            if(absoluteChange > 6000 || relativeChange >=0.33)
            {

               map.put("isHematoma",true);

               Duration duration = Duration.between(diseaseTime,examDataDAO.selectExamTimeByExamId(examId));
               if(duration.toHours()<48)
               {
                   map.put("HematomaLess48Hours",true);
               }
            }
        }
        map.putIfAbsent("HematomaLess48Hours", false);
        map.putIfAbsent("isHematoma", false);
        //System.out.println("血肿:"+map.get("isHematoma"));
        //System.out.println("超过48小时:"+map.get("HematomaLess48Hours"));
        return map;


    }
}
