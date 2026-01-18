import java.util.Random;

class Professor {
    Random r=new Random();

    int gradeStudent(Student s){
        s.gradeAssignment1(r.nextInt(11));
        s.gradeAssignment2(r.nextInt(11));
        s.finalExam(r.nextInt(11));
        s.finalGrade();
    }
}
