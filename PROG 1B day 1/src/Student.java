import javax.swing.*;

public class Student {
    String Name;
    String StudentNo;
    int Mark1;
    int Mark2;
    int AssignmentMark;
    int ExamMark;
    double DpMark;
    double FinalMark;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getStudentNo() {
        return StudentNo;
    }

    public void setStudentNo(String studentNo) {
        StudentNo = studentNo;
    }

    public int getMark1() {
        return Mark1;
    }

    public void setMark1(int mark1) {
        Mark1 = mark1;
    }

    public int getMark2() {
        return Mark2;
    }

    public void setMark2(int mark2) {
        Mark2 = mark2;
    }

    //calculations


    public int getAssignmentMark() {
        return AssignmentMark;
    }

    public void setAssignmentMark(int assignmentMark) {
        AssignmentMark = assignmentMark;
    }

    public int getExamMark() {
        return ExamMark;
    }

    public void setExamMark(int examMark) {
        ExamMark = examMark;
    }
    //calculations
    public void calculateDpMark(int Mark1, int Mark2, int AssignmentMark) {
        double DpMark = (Mark1 + Mark2 + AssignmentMark);

    }

    public void calculateFinalMark(int ExamMark, double DpMark) {
        double FinalMark = (ExamMark + DpMark);
    }


    public void calculateFinalMark() {
        if (FinalMark >= 0 && FinalMark <= 45) {
            JOptionPane.showMessageDialog(null, "Failed");
        } else if (FinalMark >= 46 && FinalMark <= 49) {
            JOptionPane.showMessageDialog(null, "Exam supp");
        } else if (FinalMark >= 50 && FinalMark <= 74) {
            JOptionPane.showMessageDialog(null, "Pass");
        } else if (FinalMark >= 75) {
            JOptionPane.showMessageDialog(null, "Passed with distinction");
        }

    }

}