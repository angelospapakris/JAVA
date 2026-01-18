class Main {
    public static void main(String[] args) {
        Philosopher plato=new Philosopher();
        Philosopher spinoza=new Philosopher();

        plato.fullName="Platon";
        plato.era="Ancient Greek";
        plato.library={"The Republic", "Phaedon"};
        plato.school="Platonism";

        spinoza.fullName="Baruch Spinoza";
        spinoza.era="Modern Netherlands";
        spinoza.library={"Ethics", "Political Triatise"};
        spinoza.school="Rationalism";

        plato.print();
        spinoza.print();
    }
}