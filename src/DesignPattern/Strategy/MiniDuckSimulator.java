package DesignPattern.Strategy;

import DesignPattern.Strategy.Duck.*;
import DesignPattern.Strategy.Fly.FlyBehavior;
import DesignPattern.Strategy.Fly.FlyRocketPowered;
import DesignPattern.Strategy.Quack.QuackBehavior;

public class MiniDuckSimulator {
    public static void main(String[] args) {

        FlyBehavior cantFly = () -> System.out.println("I can't fly");
        QuackBehavior squeak = () -> System.out.println("Squeak");

        MallardDuck mallard = new MallardDuck();
        mallard.performQuack();

        RubberDuck rubberDuckie = new RubberDuck(cantFly, squeak);
        rubberDuckie.performQuack();

        DecoyDuck decoy = new DecoyDuck();
        decoy.performQuack();

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
    }
}
