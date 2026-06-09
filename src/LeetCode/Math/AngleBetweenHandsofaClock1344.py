class Solution:
    def angleClock(self, hour: int, minutes: int) -> float:
        minAngle = minutes * 6
        hourAngle = (30 * hour) + (minutes * 0.5)

        res = abs(minAngle - hourAngle)

        return min(res, 360 - res)