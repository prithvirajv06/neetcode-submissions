class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums: number[], k: number): number[] {
        const frequencyMap: Map<number, number> = new Map();
        for (const num of nums) {
            frequencyMap.set(num, (frequencyMap.get(num) || 0) + 1);
        }

        const sortedEntries = Array.from(frequencyMap.entries()).sort((a, b) => b[1] - a[1]);
        return sortedEntries.slice(0, k).map(entry => entry[0]);
    }
}
