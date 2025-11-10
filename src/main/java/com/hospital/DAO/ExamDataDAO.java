package com.hospital.DAO;

import com.hospital.DO.HemaTomaExamDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ExamDataDAO {

    //根据患者ID获取血肿数据List
    @Select("SELECT exam_id as examId, hm_volume as hmVolume, " +
            "hm_aca_r_ratio as hmAcaRRatio, hm_mca_r_ratio as hmMcaRRatio, " +
            "hm_pca_r_ratio as hmPcaRRatio, hm_pons_medulla_r_ratio as hmPonsMedullaRRatio, " +
            "hm_cerebellum_r_ratio as hmCerebellumRRatio, hm_aca_l_ratio as hmAcaLRatio, " +
            "hm_mca_l_ratio as hmMcaLRatio, hm_pca_l_ratio as hmPcaLRatio, " +
            "hm_pons_medulla_l_ratio as hmPonsMedullaLRatio, hm_cerebellum_l_ratio as hmCerebellumLRatio " +
            "FROM Hematoma_Edema_Volume " +
            "WHERE patient_id = #{patientId} " +
            "ORDER BY exam_id DESC")
    List<HemaTomaExamDTO> findHematomaDataByPatientId(@Param("patientId") String patientId);

    //根据检查流水号获取检查时间
    @Select("SELECT exam_timestamp FROM Exam_Times WHERE exam_id = #{examId}")
    LocalDateTime selectExamTimeByExamId(@Param("examId") String examId);

    //根据首次检查流水号获取首次检查时间
    @Select("SELECT exam_timestamp FROM Total_Exam_Times WHERE first_exam_id = #{examId}")
    LocalDateTime selectExamTimeByFirstExamId(@Param("examId") String examId);

    //根据检查流水号获取血肿体积
    @Select("SELECT hm_volume FROM hematoma_edema_volume WHERE exam_id = #{examId}")
    Float selectHematomaVolumeByExamId(@Param("examId") String examId);

    //根据首次检查流水号获取该病人后续所有检查流水号
    @Select("SELECT exam_id FROM Exam_Times WHERE first_exam_id = #{firstExamId}")
    List<String> selectExamIdListByFirstExamId(@Param("firstExamId") String firstExamId);

}
