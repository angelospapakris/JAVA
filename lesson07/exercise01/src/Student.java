class Student {
    String name;
    String surname;
    int ex1;
    int ex2;
    int exam;

    Student(String name, String surname){
        this.name=name;
        this.surname=surname;
    }
    Student(String name, String surname, int ex1, int ex2){
        this(name, surname);
        this.ex1=ex1;
        this.ex2=ex2;
    }
    void gradeAssignment1 (int ex1){
        this.ex1=ex1;
    }
    void gradeAssignment2 (int ex2) {

        this.ex2 = ex2;
    }
    void finalExam(int exam){

        this.exam=exam;
    }
    double finalGrade(int ex1,int ex2, int exam, int sum, double average ){
        this(ex1, ex2, exam);
        sum=ex1+ex2+exam;
        average=sum/3.0;
        return average;
    } // prosoxi. theloume na epistreosei ton m.o ara vazoume double panw kai oxi void

}
