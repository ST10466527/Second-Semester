public class PartTimeStudent extends Student implements IInterface  {

    int AttendancePercentage;

    public int getAttendancePercentage() {
        return AttendancePercentage;
    }

    public void setAttendancePercentage(int attendancePercentage) {
        AttendancePercentage = attendancePercentage;
    }

    @Override
    public void calculateDpMark() {

    }

    @Override
    public void calculateFinalMark() {

    }
}
