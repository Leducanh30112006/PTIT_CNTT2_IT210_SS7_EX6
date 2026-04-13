package com.ra.ptit_cntt2_it210_btvn_ss6.dto;

import com.ra.ptit_cntt2_it210_btvn_ss6.annotation.MedCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

public class BookingDto {

    @NotBlank(message = "Tên bệnh nhân không được để trống hoặc chỉ chứa khoảng trắng")
    private String patientName;

    @Min(value = 0, message = "Tuổi phải từ 0 trở lên")
    private int age;

    @NotNull(message = "Mã khoa không được để trống")
    @MedCode
    private String departmentCode;

    public BookingDto() {}

    public BookingDto(String patientName, int age, String departmentCode) {
        this.patientName = patientName;
        this.age = age;
        this.departmentCode = departmentCode;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

}
