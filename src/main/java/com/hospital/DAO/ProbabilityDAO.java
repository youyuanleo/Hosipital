package com.hospital.DAO;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ProbabilityDAO {
    @Select("SELECT probability from prediction_list WHERE patient_id=#{id}")
    Float selectProbability(@Param("id") String id);
}
