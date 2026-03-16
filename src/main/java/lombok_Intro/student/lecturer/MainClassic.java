package lombok_Intro.student.lecturer;

public class MainClassic {
    public static void main(String[] args) {

        Lecturer first = Lecturer.builder().id(1).name("Hilde").email("jhfsjvg").build();
        Lecturer second = Lecturer.builder().id(2).name("sjdgfjs").email("sdgfsj").build();
        System.out.println(first);
        System.out.println(second);
    }
}
