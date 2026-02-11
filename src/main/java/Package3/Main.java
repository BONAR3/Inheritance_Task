package Package3;

public class Main {

    public static void main(String[] args) {

        Student1 osimande = new Student1();
        osimande.name = "Okiki";
        osimande.course = "Biology";
        osimande.id = 382;

        osimande.takeCourse();
        System.out.println();

        Student2 ummi = new Student2();
        ummi.name = "Zainab";
        ummi.course = "Biology";
        ummi.id = 381;

        ummi.takeCourse();

    }
}
