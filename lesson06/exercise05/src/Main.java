import java.util.Random;

class Main{
    public static void main(String[] args) {
        Random r=new Random(); // PROSOXI EDW THELEI ()
            Point point = new Point(r.nextInt(11), r.nextInt(11)); // AUTI I GRAMMI KAI TO point.set KANOUN AKRIVWS TO IDIOO!!!

            point.set(r.nextInt(11), r.nextInt(11)); //PROSOXI, THELEI NA DILWSOUME MESA TO BOUND KATHWS MAS ZITAEI APO 0 EWS 10!!!
            point.print();
            double l=point.lenght(r.nextInt(11), r.nextInt(11)); //prepei prwta na orisw mia metavliti gia na tin ypologisw!!!
            System.out.println(l);

    }

}