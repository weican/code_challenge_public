class Solution:
    def canCompleteCircuit(self, gas: List[int], cost: List[int]) -> int:
        if sum(gas) - sum(cost) < 0:
            return -1
        # 找到總油量才是重點，不要去一步一步算
        
        total = 0
        curr = 0
        start = 0
        for i in range(len(gas)):
            balance = gas[i] - cost[i]
            total += balance
            curr += balance

            if curr < 0:
                curr = 0
                start = i + 1
            
        return start if total >= 0 else -1

# 1. 如果 total_tank < 0，一定無解
# 假設 total_tank 是負數，說明整個環線上的油量總和 不足以支撐旅程，無論從哪個站開始都沒用，所以直接回傳 -1。

# 2. current_tank < 0 時，代表必須換起點
# 如果我們從某個站開始，並且途中 current_tank 變負數，代表 不管我們在哪個之前的站點開始，這一段路都無法走完，所以我們要 直接從下一站重新開始。

# 3. 為什麼可以保證找到正確答案？
# 當 total_tank >= 0 時，至少有 一個起點能夠繞一圈。我們用 貪心法 來找到這個起點：

# 如果 current_tank 在某個站變負數，我們就知道這個站 以及它之前的站點都不可能是起點。
# 因此我們直接跳到 i+1，繼續嘗試，最終會找到 唯一可行的起點。