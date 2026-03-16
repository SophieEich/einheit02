package lombok_Intro.student.student;

public class Main {

     static void main(String[] args) {

        Student student = new Student(1, "Sophie","Eichmann","gmail","646464",true,null);
        Student student1 = new Student("fgfgdk","sfbsb");
        student.getId();
        student.getEmail();
        System.out.println(student);

    }
}
