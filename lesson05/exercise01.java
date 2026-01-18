class exercise01 {
    public static void main(String[] args) {
        int [] array={2,4,8,3,15,12,17,3,6,10};
        int x=12; //dilwnoume mia metavliti x
        boolean check=false;

        for(int i=0; i<10; i++) //AUTO GINETAI PANTA SE PINAKESS. AKOMA KAI AN EXOUME DWSEI TIMES STIN ARXII!!
            if (array[i]==x) {
                System.out.println("vrethike sti thesi: " + i);
                check = true;
                break; //PROSOXI break META TO CHECK!!
            }
        if (check==false);
        System.out.println("den vrethike");
    }
}
