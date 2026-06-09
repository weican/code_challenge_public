package DesignPattern.Strategy.Duck;

import DesignPattern.Strategy.Fly.FlyBehavior;
import DesignPattern.Strategy.Fly.FlyNoWay;
import DesignPattern.Strategy.Quack.QuackBehavior;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        //quackBehavior = new Squeak();
        quackBehavior = () -> System.out.println("Squeak");
    }

    public RubberDuck(FlyBehavior flyBehavior, QuackBehavior quackBehavior) {
        this.flyBehavior = flyBehavior;
        this.quackBehavior = quackBehavior;
    }

}