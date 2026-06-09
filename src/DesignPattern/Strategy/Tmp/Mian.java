package DesignPattern.Strategy.Tmp;

import java.util.HashMap;
import java.util.List;

public class Mian {
    public static void main(String[] args) {
        Dog dog = new ReadDog();

        dog.performRun();

        RunBehavior runBehavior = new RobotRunBehaviorImpl();
        Dog robotDOg = new RobotDog(runBehavior);
        robotDOg.performRun();
        RunBehavior runBehavior1 = () -> System.out.println("Rocket...");
        robotDOg.setRunBehavior(runBehavior1);
        robotDOg.performRun();

    }
}
