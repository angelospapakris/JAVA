class Main{
    public static void main(String[] args) {
        Building b=new Building(3);
        b.addPeople(2,0);
        b.printPeople();
    }

}


//(for var elem: array)--> το elem ουσιαστικά το δηλώνουμε τωρα και είναι απλά μία νέα μεταβλητη που δείχνει ότι ειναι ενα στοιχειο απο τον πινακα array.
//πχ. Flat[] flat=new Flat[]
//flat[flats].addPeople(people, flats)--> ενα στοιχειο του πινακα καλει τη μεθοδο addPeople η οποια εχει σαν παραμετρους αυτες τις δυο.