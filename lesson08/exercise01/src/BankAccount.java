class BankAccount {
   private String fullname;
   private String bankaccount;
   private double money;
   private int active;

   BankAccount (String fullname, String bankaccount, double money, int active){
       this.fullname=fullname;
       this.bankaccount=bankaccount;
       this.money=money;
       this.active=active;
   }
   public String getFullname() {
       return fullname;
   }
   public void setFullname(String fullname){
       this.fullname=fullname;
   }
   public String getBankaccount(){
       return bankaccount;
   }
    public void setBankaccount(java.lang.String bankaccount) {
        this.bankaccount = bankaccount;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public int getActive() {
        return active;
    }

    public void setActive(int active) {
        this.active = active;
    }
    void print(){
       System.out.println("account is: "+ fullname + ", " + bankaccount + ", " + money +", " + active +" ");
    }
}
