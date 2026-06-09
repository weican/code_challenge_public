package DesignPattern.Strategy.Duck;

import DesignPattern.Strategy.Fly.FlyNoWay;
import DesignPattern.Strategy.Quack.Quack;

public class ModelDuck extends Duck {
    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    public void display() {
        System.out.println("I'm a model duck");
    }
}