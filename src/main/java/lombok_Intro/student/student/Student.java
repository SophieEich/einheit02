package lombok_Intro.student.student;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Student {

    int id;
    @NonNull
    String first_name;
    @NonNull
    String last_name;
    String email;
    String phone_number;
    boolean isActive;
    ArrayList<String> lectures;

        /*
    public Student(int id, int first_name, int last_name, String email, String phone_number, boolean isActive) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.phone_number = phone_number;
        this.isActive = isActive;

    }
    */




}
