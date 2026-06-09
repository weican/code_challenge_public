package DesignPattern.Factory;

public class Archer implements Adventurer {

    @Override
    public String getType() {
        System.out.println("我是弓箭手");
        return  this.getClass().getSimpleName();
    }
}
