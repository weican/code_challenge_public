package DesignPattern.Strategy.Tmp;

public abstract class Dog {

    RunBehavior runBehavior;
    public void setRunBehavior(RunBehavior runBehavior) {
        this.runBehavior = runBehavior;
    }
    public void performRun() { runBehavior.run();}

}
