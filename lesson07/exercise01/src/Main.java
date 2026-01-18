class Main{
    public static void main(String[] args) {
        Student s=new Student("agg", "Pap");
        Professor p=new Professor();
        p.gradeStudent(s);
        System.out.println(s.finalGrade());
    }
}