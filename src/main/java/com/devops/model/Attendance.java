
package com.devops.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Attendance {

    private int id;
    private int memberId;
    private String memberName;
    private LocalDate attendanceDate;
    private LocalTime checkInTime;
    private String status;

    public Attendance(int id, int memberId, String memberName,
                      LocalDate attendanceDate,
                      LocalTime checkInTime, String status) {
        this.id = id;
        this.memberId = memberId;
        this.memberName = memberName;
        this.attendanceDate = attendanceDate;
        this.checkInTime = checkInTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public LocalTime getCheckInTime() {
        return checkInTime;
    }

    public String getStatus() {
        return status;
    }
}
