import java.lang.Math;

class Point {
    int x,y;

    Point(int x,int y){
        this.x=x;
        this.y=y;
    }
    void set(int x,int y){ //PROSOXI MPOREI NA DILWSAME PANW ME INT TA X,Y ALLA THELEI KSANA EDW INT!!!!
        this.x=x;
        this.y=y;
    }
    double lenght(int x,int y){
        this.x=x;
        this.y=y;
        double len=Math.sqrt(x*x+y*y);
        return len;
    }

    void print(){
        System.out.println("("+x+","+y+")");
    }
}
