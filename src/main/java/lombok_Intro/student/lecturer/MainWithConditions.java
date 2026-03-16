package lombok_Intro.student.lecturer;

public class MainWithConditions {
    public static void main(String[] args) {


        String email = "gmail.com";
        var temp = Lecturer.builder().id(2).name("gmail.com"); //mandatory

        if(email != null || email.isEmpty()) temp.email("gmail.com");
        System.out.println(temp);
        Lecturer l = temp.build();

    }
}
