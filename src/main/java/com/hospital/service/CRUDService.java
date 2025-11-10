package com.hospital.service;

import com.hospital.DAO.ExamDataDAO;
import com.hospital.DAO.PatientInfoDAO;
import com.hospital.DO.HemaTomaExamDTO;
import com.hospital.DO.PatientInfo;
import com.hospital.model.HemaTomaExamWithTimeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class CRUDService {

    @Autowired
    PatientInfoDAO patientInfoDAO;

    @Autowired
    ExamDataDAO examDataDAO;

    public boolean addPatient(PatientInfo patient)
    {
        return patientInfoDAO.insert(patient)!=0;
    }
    public boolean updatePatient(PatientInfo patient)
    {
        return patientInfoDAO.update(patient)!=0;
    }
    public boolean deletePatient(String patientId)
    {
        return patientInfoDAO.delete(patientId)!=0;
    }
    public PatientInfo getPatientById(String patientId)
    {
        return patientInfoDAO.selectById(patientId);
    }
    public List<PatientInfo> getAllPatients()
    {
        return patientInfoDAO.selectAll();
    }

    // 条件查询
    public List<PatientInfo> searchPatients(PatientInfo condition)
    {
        return patientInfoDAO.selectByCondition(condition);
    }

    // 分页查询
    public List<PatientInfo> getPatientsByPage(int pageNum, int pageSize, PatientInfo condition)
    {
        return patientInfoDAO.selectByPage(pageNum, pageSize, condition);
    }

    // 获取总数
    public int getPatientCount(PatientInfo condition)
    {
        return patientInfoDAO.selectCount(condition);
    }

    //查询血肿数据
    public List<HemaTomaExamWithTimeDTO> getHematomaExamDataByPatientId(String patientId) {
        // 1. 获取原始血肿数据
        List<HemaTomaExamDTO> hematomaData = examDataDAO.findHematomaDataByPatientId(patientId);

        // 2. 转换为带时间的新DTO列表
        List<HemaTomaExamWithTimeDTO> result = new ArrayList<>();
        for (HemaTomaExamDTO dto : hematomaData) {
            // 根据examId查询检查时间
            LocalDateTime examTime = examDataDAO.selectExamTimeByExamId(dto.getExamId());
            if(examTime == null)
                examTime = examDataDAO.selectExamTimeByFirstExamId(dto.getExamId());
            result.add(new HemaTomaExamWithTimeDTO(dto, examTime));
        }

        return result;
    }
}
