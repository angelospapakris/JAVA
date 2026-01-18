class Dog3 {
        String name;
        int weight;
        String breed;
        int mood;

        Dog3 (){
            weight=10;
            breed="Terrier";
            mood=5;
        }
        void eat(int quantity) {
            mood+=quantity;
        }

        void bark() {
            if (mood > 5)
                System.out.println("Woof woof woof");
            else
                System.out.println("Woof");
        }
        void walk(){
            mood++;

        }
}
