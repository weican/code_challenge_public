package LeetCode.Stream;

import java.util.PriorityQueue;
import java.util.Queue;

public class MedianfromDataStream295 {

    //https://segmentfault.com/a/1190000038595283
    /*
    我们必然需要有序数据结构，本题的核心思路是使用两个优先级队列。

中位数是有序数组最中间的元素算出来的对吧，我们可以把「有序数组」抽象成一个倒三角形，
宽度可以视为元素的大小，那么这个倒三角的中部就是计算中位数的元素对吧：
然后我把这个大的倒三角形从正中间切成两半，变成一个小倒三角和一个梯形，
这个小倒三角形相当于一个从小到大的有序数组，这个梯形相当于一个从大到小的有序数组。

中位数就可以通过小倒三角和梯形顶部的元素算出来对吧？嗯，你联想到什么了没有？
它们能不能用优先级队列表示？小倒三角不就是个大顶堆嘛，梯形不就是个小顶堆嘛，
中位数可以通过它们的堆顶元素算出来。
梯形虽然是小顶堆，但其中的元素是较大的，我们称其为 large，倒三角虽然是大顶堆，
但是其中元素较小，我们称其为 small。

当然，这两个堆需要算法逻辑正确维护，才能保证堆顶元素是可以算出正确的中位数，
我们很容易看出来，两个堆中的元素之差不能超过 1。

因为我们要求中位数嘛，假设元素总数是 n，如果 n 是偶数，我们希望两个堆的元素个数是一样的，
这样把两个堆的堆顶元素拿出来求个平均数就是中位数；如果 n 是奇数，
那么我们希望两个堆的元素个数分别是 n/2 + 1 和 n/2，这样元素多的那个堆的堆顶元素就是中位数。

addNum(1)，现在两个堆元素数量相同，都是 0，所以默认把 1 添加进 large 堆。

addNum(2)，现在 large 的元素比 small 的元素多，所以把 2 添加进 small 堆中。

addNum(3)，现在两个堆都有一个元素，所以默认把 3 添加进 large 中。

调用 findMedian，预期的结果应该是 2，但是实际得到的结果是 1。

抽象点说，我们的梯形和小倒三角都是由原始的大倒三角从中间切开得到的，
那么梯形中的最小宽度要大于等于小倒三角的最大宽度，这样它俩才能拼成一个大的倒三角对吧？

也就是说，不仅要维护 large 和 small 的元素个数之差不超过 1，
还要维护 large 堆的堆顶元素要大于等于 small 堆的堆顶元素。

简单说，想要往 large 里添加元素，不能直接添加，
而是要先往 small 里添加，然后再把 small 的堆顶元素加到 large 中；向 small 中添加元素同理。

为什么呢，稍加思考可以想明白，假设我们准备向 large 中插入元素：

如果插入的 num 小于 small 的堆顶元素，那么 num 就会留在 small 堆里，
为了保证两个堆的元素数量之差不大于 1，作为交换，把 small 堆顶部的元素再插到 large 堆里。

如果插入的 num 大于 small 的堆顶元素，那么 num 就会成为 samll 的堆顶元素，
最后还是会被插入 large 堆中。

反之，向 small 中插入元素是一个道理，这样就巧妙地保证了 large 堆整体大于 small 堆，
且两个堆的元素之差不超过 1，那么中位数就可以通过两个堆的堆顶元素快速计算了。

至此，整个算法就结束了，addNum 方法时间复杂度 O(logN)，findMedian 方法时间复杂度 O(1)。
     */
    Queue<Integer> small;
    Queue<Integer> large;
    public MedianfromDataStream295() {
        large = new PriorityQueue<>();
        small = new PriorityQueue<>((a,b) -> {
            return b - a;
        });
    }

    public void addNum(int num) {
        if(small.size() > large.size()) {
            small.offer(num);
            large.offer(small.poll());
        } else  {
            large.offer(num);
            small.offer(large.poll());
        }
    }

    public double findMedian() {
        // 如果元素不一样多，多的那个堆的堆顶元素就是中位数
        if(large.size() < small.size()) {
            return small.peek();
        } else  if(large.size() > small.size()) {
            return large.peek();
        }
        // 如果元素一样多，两个堆堆顶元素的平均数是中位数
        return  (small.peek() + large.peek()) / 2.0;

    }
}
