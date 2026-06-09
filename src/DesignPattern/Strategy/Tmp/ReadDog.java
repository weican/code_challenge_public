package DesignPattern.Strategy.Tmp;

public class ReadDog extends Dog{

    public ReadDog() {
        runBehavior = new RunBehaviorImpl();
    }
}
