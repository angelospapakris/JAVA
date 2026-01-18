class Main{
    public static void main(String[] args) {
        BankAccount b=new BankAccount("Agg Pap", "AB120938124", 0, 5);
        b.print();

        b.setFullname("Angelos Papachristos");
        b.print();

        b.setActive(10);
        b.print();
    }

}