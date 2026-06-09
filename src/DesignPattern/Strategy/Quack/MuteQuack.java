package DesignPattern.Strategy.Quack;

import DesignPattern.Strategy.Quack.QuackBehavior;

public class MuteQuack implements QuackBehavior {
    public void quack() {
        System.out.println("<< Silence >>");
    }
}