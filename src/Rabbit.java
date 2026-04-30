public class Rabbit implements Prey{

    //we must implement what's inside the parent class Prey
    @Override
    public void flee(){
        System.out.println("**The rabbit is running away**");
    }

}
