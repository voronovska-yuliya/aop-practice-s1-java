package homework.h13;

// LeetCode: https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
class T2 {

  public int maximumCount(int[] nums) {

    int positive = 0;

    int negative = 0;

    for (int num : nums) {

      if (num > 0) {

        positive++;

      } else if (num < 0) {

        negative++;
      }
    }

    return Math.max(positive, negative);
  }
}
