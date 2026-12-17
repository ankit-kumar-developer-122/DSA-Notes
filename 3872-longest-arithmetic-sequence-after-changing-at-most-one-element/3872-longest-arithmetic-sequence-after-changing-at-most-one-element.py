from typing import List

class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        n = len(nums)
        sivarnolqe = nums
        best = 2

        prev_no  = {}   # 0-rep AP ending at i-1: {diff: length}
        prev_one = {}   # 1-rep AP ending at i-1: {diff: length}
        pprev_no = {}   # 0-rep AP ending at i-2: {diff: length}

        for i in range(1, n):
            cur_no  = {}
            cur_one = {}
            d_real = nums[i] - nums[i - 1]

            # 0-rep: extend naturally
            cur_no[d_real] = prev_no.get(d_real, 1) + 1

            # 1-rep Case A: extend prev_one naturally
            cur_one[d_real] = max(
                cur_one.get(d_real, 0),
                prev_one.get(d_real, 1) + 1
            )

            # 1-rep Case B: replace nums[i-1] to bridge pprev → nums[i]
            if i >= 2:
                gap = nums[i] - nums[i - 2]
                if gap % 2 == 0:
                    d = gap // 2
                    base = pprev_no.get(d, 1)  # 0-rep chain ending at i-2
                    cur_one[d] = max(cur_one.get(d, 0), base + 2)

            # 1-rep Case C: replace element BEFORE the cur_no chain
            # Chain of length L ending at i starts at i-L+1
            # Need index i-L >= 0, i.e. L <= i  (so there's a prior element)
            for d, length in cur_no.items():
                if length <= i:   # i-L+1 > 0  ↔  L < i+1  ↔  L <= i
                    best = max(best, length + 1)

            # 1-rep Case D: replace nums[i] (terminal, can't extend further)
            for d, length in prev_no.items():
                best = max(best, length + 1)

            best = max(best,
                       max(cur_no.values(),  default=1),
                       max(cur_one.values(), default=1))

            pprev_no = prev_no
            prev_no  = cur_no
            prev_one = cur_one

        return best