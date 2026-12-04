interface Animal1 {
    void sound();
}

class Dog implements Animal1 {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {
        Animal1 a = new Dog();
        a.sound();
    }
}
