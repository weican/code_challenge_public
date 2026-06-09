// Java Program Demonstrate DelayQueueDemo

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

// The DelayObject for DelayQueueDemo
// It must implement Delayed and
// its getDelay() and compareTo() method
class DelayObject implements Delayed {
    private String name;
    private long time;

    // Contructor of DelayObject
    public DelayObject(String name, long delayTime)
    {
        this.name = name;
        this.time = System.currentTimeMillis()
                + delayTime;
    }

    // Implementing getDelay() method of Delayed
    @Override
    public long getDelay(TimeUnit unit)
    {
        long diff = time - System.currentTimeMillis();
        return unit.convert(diff, TimeUnit.MILLISECONDS);
    }

    // Implementing compareTo() method of Delayed
    @Override
    public int compareTo(Delayed obj)
    {
        if (this.time < ((DelayObject)obj).time) {
            return -1;
        }
        if (this.time > ((DelayObject)obj).time) {
            return 1;
        }
        return 0;
    }

    // Implementing toString() method of Delayed
    @Override
    public String toString()
    {
        return "\n{"
                + "name=" + name
                + ", time=" + time
                + "}";
    }
}

// Driver Class
public class DelayQueueDemo {
    public static void main(String[] args)
            throws InterruptedException
    {

        // create object of DelayQueueDemo
        // using DelayQueueDemo() constructor
        BlockingQueue<DelayObject> DQ
                = new java.util.concurrent.DelayQueue<DelayObject>();

        // Add numbers to end of DelayQueueDemo
        // using add() method
        DQ.add(new DelayObject("A", 5000));
        DQ.add(new DelayObject("B", 2000));
        DQ.add(new DelayObject("C", 3000));
        DQ.add(new DelayObject("D", 4000));

        while(!DQ.isEmpty()) {
            var tmp = DQ.poll();
            if(tmp != null)
                System.out.println(tmp);
        }
    }
}