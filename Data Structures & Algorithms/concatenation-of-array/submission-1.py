class Solution:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        n = len(nums)
        arr = []
        for i in range(2*n):
            if i>=n:
                arr.append(nums[i-n])
            else:
                arr.append(nums[i])

        return arr
