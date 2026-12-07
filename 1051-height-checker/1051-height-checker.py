class Solution:
    def heightChecker(self, heights: list[int]) -> int:
        dabba=sorted(heights)
        c=0
        for i in range (len(heights)):
            if heights[i]!=dabba[i]:
                c+=1
        return c