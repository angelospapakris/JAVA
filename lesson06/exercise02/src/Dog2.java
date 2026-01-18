public class Dog2 {
    String name;
    int weight;
    String breed;
    int mood;

    Dog2 (){
        weight=10;
        breed="Terrier";
        mood=5;
    }
    void eat() {
        mood++;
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
