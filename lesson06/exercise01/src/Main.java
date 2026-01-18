class Main{
    public static void main(String[] args) {
        Dog piko=new Dog();
        piko.name="Piko";

        Dog lassie=new Dog();
        lassie.weight=30;
        lassie.name="Lassie";
        lassie.breed="Colley";

        System.out.println("Names: "+ piko.name +", "+ lassie.name + " weights: "+ piko.weight +", "+ lassie.weight + " breeds: "+ piko.breed + ", " + lassie.breed);


    }
}