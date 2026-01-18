class Building {
    private Storey[] storeys;
    Building (int orofoi){
        Storey [] storeys= new Storey[orofoi];
        for(int i=0; i<orofoi; i++) {
            storeys[i] = new Storey();
        }
      public  void addPeople(int people, int storey){
            storey[storey].addPeople(people);
        }
        public void printPeople(){
            for(int i=0; i< storeys.length< i++)
                System.out.println("Storey"+ i + storeys[i].getPeople());
        }

    }

}
