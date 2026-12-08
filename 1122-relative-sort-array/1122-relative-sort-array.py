from collections import Counter
class Solution:
    def relativeSortArray(self, arr1: list[int], arr2: list[int]) -> list[int]:
        freq=Counter(arr1)
        res=[]
        for num in arr2:
            res.extend([num]*freq[num])
            freq[num]=0
        #reamining elements must be sorted 
        for num in sorted(freq):
            res.extend([num]*freq[num])
        return res
        