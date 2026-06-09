


from typing import Counter


def isPossibleDivide(nums, k: int) -> bool:
        if len(nums) % k != 0:
            return False
        
        count = Counter(nums)
        print(count)
        print(sorted(count))

        for num in sorted(count):
            print(num)
            if count[num] > 0:
                freq = count[num]

                for i in range(num, num+k):
                    if count[i] < freq:
                        return False
                    count[i] -= freq

        return True
    
isPossibleDivide([1,2,3,3,4,4,5,6], 4)