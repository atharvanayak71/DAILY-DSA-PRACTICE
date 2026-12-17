class Solution:
    def findDisappearedNumbers(self, nums: list[int], lower: int, upper: int) -> list[list[int]]:
        result = []
        prev = lower - 1
        

        nums.sort()
        for i in range(len(nums)):

            if nums[i]<lower:
                continue

            if nums[i]>upper:
                break

            if nums[i] - prev > 1:
                temp = []
                temp.append(prev + 1)
                temp.append(nums[i]-1)
                result.append(temp)

            prev = nums[i]

        if prev<upper:
            temp = []
            temp.append(prev + 1)
            temp.append(upper)
            result.append(temp)

        return result
        
            