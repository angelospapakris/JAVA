class switchh {
    public static void main(String[] args) {
        int x=4;
        String s;
        switch (x) { //vazoume se parenthesi to x!! kai meta {}
            case 1:
                s = "one";
                break;
            case 2:
                s = "two";
                break;
            case 3:
                s = "three";
                break;
            default:
                s = "invalid value";
        }
        System.out.println("Value in text: " +s);
        //poli kali askisi. prosekse oti dipla apo to case pigaini i timi pou tha pairnei to x kai meta :
        //apo katw pigainei i timi pou tha pairnei to s se auti tin periptwsi kai meta break;
        //telos sto default pigainei mia periptwsi gia tin opoia den exoume auto to endexomeno timis!!
    }
}
