import javax.swing.*;
public class Main {
   public static void main(String[] args) {

      String Name;
      String StudentNo;
      int Mark1;
      int Mark2;
      int AssignmentMark;
      int ExamMark;
      double DpMark;
      double FinalMark = 0.4;

      JOptionPane.showMessageDialog(null, "Please enter Name");
      Name = JOptionPane.showInputDialog(null);
      JOptionPane.showMessageDialog(null, "Please enter StudentNo");
      StudentNo = JOptionPane.showInputDialog(null);
      JOptionPane.showMessageDialog(null, "Please enter Mark1");
      Mark1 = Integer.parseInt(JOptionPane.showInputDialog(null));
      JOptionPane.showMessageDialog(null, "Please enter Mark2");
      Mark2 = Integer.parseInt(JOptionPane.showInputDialog(null));
      JOptionPane.showMessageDialog(null, "Please enter AssignmentMark");
      AssignmentMark = Integer.parseInt(JOptionPane.showInputDialog(null));
      JOptionPane.showMessageDialog(null, "Please enter ExamMark");
      ExamMark = Integer.parseInt(JOptionPane.showInputDialog(null));
      DpMark = ((Mark1 + Mark2 + AssignmentMark) * 0.4);
      JOptionPane.showMessageDialog(null, "DpMark:" + DpMark);
      FinalMark = ((Mark1 + Mark2 + FinalMark) * 0.6);
      JOptionPane.showMessageDialog(null, "FinalMark:" + FinalMark);

      FullTimeStudent fullTimeStudent = new FullTimeStudent();
      fullTimeStudent.getName();
      fullTimeStudent.getStudentNo();
      fullTimeStudent.getAttendanceHours();
      fullTimeStudent.getMark1();
      fullTimeStudent.getMark2();
      fullTimeStudent.getAssignmentMark();
      fullTimeStudent.getExamMark();


      PartTimeStudent partTimeStudent = new PartTimeStudent();
      partTimeStudent.getName();
      partTimeStudent.getStudentNo();
      partTimeStudent.getAttendancePercentage();
      partTimeStudent.getMark1();
      partTimeStudent.getMark2();
      partTimeStudent.getAssignmentMark();
      partTimeStudent.getExamMark();


   }

}