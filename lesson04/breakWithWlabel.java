class breakWithWlabel {
    public static void main(String[] args) {

        outer:for (int i=0; i<=10; i++)
            for (int j=1; j<=10; j++)
                if(i*j==56){
                    System.out.println(i + "," + j);
                    break outer;
                }
    }
}
// onomasame ton vroxo outer epomenws me to break outer deixnoume akrivws poion vroxo theloume na diakopsei. diaforetika tha diekopte ton teleutaio vroxo kai ara oxi auton poy tha thelame