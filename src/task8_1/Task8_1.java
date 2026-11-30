package task8_1;

import java.util.Arrays;

public class Task8_1 {

    public static void main(String[] args) {
        // Sukuriam studentų masyvą su jų vardais ir pažymiais.
        Student[] students = {
            new Student("Marta", 82),
            new Student("Jonas", 95),
            new Student("Ieva", 71),
            new Student("Tomas", 88)
        };

        // Surikiuojam studentus pagal vardą abėcėlės tvarka ir parodom rezultatą.
        Arrays.sort(students, (first, second) -> first.getName().compareTo(second.getName()));
        System.out.println("By name: " + Arrays.toString(students));

        // Surikiuojam studentus pagal pažymį nuo didžiausio iki mažiausio ir parodom rezultatą.
        Arrays.sort(students, (first, second) -> Integer.compare(second.getGrade(), first.getGrade()));
        System.out.println("By grade: " + Arrays.toString(students));
    }
}

// Saugom vieno studento vardą ir pažymį.
class Student {
    // Laukai nekintami po studento sukūrimo.
    private final String name;
    private final int grade;

    // Sukuriam studentą su nurodytu vardu ir pažymiu.
    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // Grąžinam studento vardą.
    public String getName() {
        return name;
    }

    // Grąžinam studento pažymį.
    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        // Apibrėžiam, kaip studento duomenys pateikiami kaip tekstas.
        return name + " (" + grade + ")";
    }
}
