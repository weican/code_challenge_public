package LeetCode.ArrayAndString;


/*
用输入数组的形式就可以，再用一个指针 cur，指向当前数字对儿的次数即可。
那么在 next 函数中，我们首先来个 while 循环，判读假如 cur 没有越界，
且当n大于当前当次数了，则n减去当前次数，cur 自增2，移动到下一个数字对儿的次数上。
当 while 循环结束后，判断若此时 cur 已经越界了，则返回 -1，否则当前次数减去n，
并且返回当前数字即可
 */
class RLEIterator900 {
    int[] encoding;
    int index = 0;
    public RLEIterator900(int[] encoding) {
        this.encoding = encoding;
    }

    public int next(int n) {
        //直接計算 items
        while(index < encoding.length) {

            if(n <= encoding[index]) { // n 在encoding[index] 數量內可以處理完
                encoding[index] -= n;  // 紀錄當前數量
                return encoding[index+1];  // + 1 gets the value
            }

            n -= encoding[index]; // n减去当前次数

            index+=2; // move to next term.
        }

        return -1;
    }
}