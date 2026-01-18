class Philosopher {
    String fullName;
    String era;
    String [] library;
    String school;

    Philosopher(){
        String [] library= new String[5]; /* o xwros desmeuetai mesa sthn methodo!! */
    }
    void print (){
        System.out.println("Name: "+ fullName);
        System.out.println("Era: "+ era);
        System.out.println("Library: "+ library);
        for(int i=0; i<5; i++)
           System.out.println(i + " ");
        System.out.println("School: "+ school);
    }
}
