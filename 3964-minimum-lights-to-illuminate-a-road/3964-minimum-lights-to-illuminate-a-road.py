class Solution:
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        for i, v in enumerate(lights):
            if v > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)
                diff[l] += 1
                diff[r + 1] -= 1

        coverage = 0
        dark_run = 0
        ans = 0

        for i in range(n):
            coverage += diff[i]
            if coverage == 0:
                dark_run += 1
            else:
                ans += (dark_run + 2) // 3
                dark_run = 0

        ans += (dark_run + 2) // 3
        return ans
