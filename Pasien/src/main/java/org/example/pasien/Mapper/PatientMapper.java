package org.example.pasien.Mapper;

import org.apache.ibatis.annotations.*;
import org.example.pasien.Entity.FetchPatients;

import java.util.List;

@Mapper
public interface PatientMapper {

    @Select("SELECT * FROM patient WHERE patientId = #{patientId}")
    FetchPatients getFetchPatientById(String patientId);

    @Select("SELECT * FROM patient WHERE patientId = #{patientId} AND patientName = #{patientName}")
    FetchPatients getFetchPatientByIdAndName(@Param("patientId") String patientId, @Param("patientName") String patientName);

    @Select("SELECT * FROM patient WHERE patientName LIKE CONCAT('%', #{query}, '%') OR patientId = #{query}")
    List<FetchPatients> findByNameOrId(@Param("query") String query);

    @Select("SELECT * FROM patient")
    List<FetchPatients> getAll();

    @Select("SELECT * FROM patient WHERE patientName LIKE CONCAT('%', #{patientName}, '%')")
    List<FetchPatients> getByName(String patientName);

    @Delete("DELETE FROM patient WHERE patientId = #{patientId}")
    void delById(String patientId);

    @Update("UPDATE patient SET patientName=#{patientName}, patientPhoneNum=#{patientPhoneNum}, patientAddress=#{patientAddress}, patientHeight=#{patientHeight}, patientWeight=#{patientWeight}, patientAge=#{patientAge}, patientEmail=#{patientEmail} WHERE patientId=#{patientId}")
    void updateFetchPatient(FetchPatients patient);

    @Insert("INSERT INTO patient (patientId, patientName, patientPhoneNum, patientAddress, patientHeight, patientWeight, patientAge, patientEmail) VALUES (#{patientId}, #{patientName}, #{patientPhoneNum}, #{patientAddress}, #{patientHeight}, #{patientWeight}, #{patientAge}, #{patientEmail})")
    void addPatient(FetchPatients patient);

}
