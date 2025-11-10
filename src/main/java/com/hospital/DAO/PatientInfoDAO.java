package com.hospital.DAO;

import com.hospital.DO.PatientInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

//该mapper仅用于和patient_info_basic相关的查询
@Mapper
public interface PatientInfoDAO {
    //插入一条患者信息
    int insert(PatientInfo patient);
    //更新参数内指定患者ID的患者信息
    int update(PatientInfo patient);
    //删除指定患者ID对应的数据
    int delete(@Param("patientId") String patientId);
    //根据患者ID获取患者信息
    PatientInfo selectById(@Param("patientId") String patientId);
    //获取所有患者信息
    List<PatientInfo> selectAll();


    // 条件查询获取患者信息
    List<PatientInfo> selectByCondition(PatientInfo condition);

    // 分页查询获取患者信息
    List<PatientInfo> selectByPage(@Param("offset") int offset,
                               @Param("pageSize") int pageSize,
                               @Param("condition") PatientInfo condition);

    // 根据查询条件查询总数
    int selectCount(@Param("condition") PatientInfo condition);

    //根据患者ID获取他的首次检查流水号
    String selectFirstExamIdByPatientId(@Param("patientId") String patientId);

    //根据患者ID获取发病到首次影像检查时间间隔
    Float selectGapByPatientId(@Param("patientId") String patientId); // 改为包装类型

}
