class exercise04 {
    public static void main(String[] args) {
        int i=10;
        while (i!=1){
            if (i%2==0) {
                i=i/2;
                System.out.println(i + " ");
            }
            else {
                i=3*i+1;
                System.out.println(i + " ");
            }
        }
    }
}
