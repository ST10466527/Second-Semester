public class FullTimeStudent extends Student    implements  IInterface{

    int AttendanceHours;

    public int getAttendanceHours() {
        return AttendanceHours;
    }

    public void setAttendanceHours(int attendanceHours) {
        AttendanceHours = attendanceHours;
    }

    @Override
    public void calculateDpMark() {
        
    }

    @Override
    public void calculateFinalMark() {

    }
}
