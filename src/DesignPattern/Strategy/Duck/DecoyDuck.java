package DesignPattern.Strategy.Duck;

import DesignPattern.Strategy.Fly.FlyNoWay;
import DesignPattern.Strategy.Quack.MuteQuack;

public class DecoyDuck extends Duck {
    public DecoyDuck() {
        setFlyBehavior(new FlyNoWay());
        setQuackBehavior(new MuteQuack());
    }
    public void display() {
        System.out.println("I'm a duck Decoy");
    }
}