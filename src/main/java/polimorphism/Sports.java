package polimorphism;

class Sports {
    void play() {
        System.out.println("Playing a generic sport");
    }
}

class Football extends Sports {
    public void play() {
        System.out.println("Playing Football with 11 players on each team");
    }
}

class Basketball extends Sports {
    public void play() {
        System.out.println("Playing Basketball with 5 players on each team");
    }
}

class Rugby extends Sports {
    public void play() {
        System.out.println("Playing Rugby with 15 players on each team");
    }
}
