class Cycle {
    private double c;
    private String metric;
    static final double PI=3.145;

    Cycle(double c, String metric){
        this.c=c;
        this.metric=metric;
    }
    public double getC(){

        return c;
    }
    public void setC(double c){
        this.c=c;
    }
   static double intoCm(double in){
        return in*2.54;
   }
   static double cmtoIN(double cm){
        return cm/2.54;
   }
   double perimeterCm(){
        if (metric.equals("cm"))
            return 2*PI*c;
        else
            return 2*PI*intoCm(c);
   }
    double perimeterIn() {
        if (metric.equals("in"))
            return 2 * PI * c;
        else
            return 2 * PI * cmtoIN(c);
    }

}
