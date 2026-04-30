public class Fish implements Prey, Predator{

    //Note how we are implementing both parent classes into 1 child class
    //We will now need to implement what is inside both parent classes

    @Override
    public void flee() {
        System.out.println("The fish is swimming away");
    }

    @Override
    public void hunt() {
        System.out.println("The fish is hunting");
    }

}
