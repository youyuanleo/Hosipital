package com.hospital.DAO;

import com.hospital.DO.Doctor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DoctorDAO {
    public Doctor getDoctorById(@Param("D_Id") String id);
}
