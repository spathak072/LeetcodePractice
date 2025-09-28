package Easy;

public class TwoSum
{
    int[]  twoSum(int[] numbs, int target)
    {
        int [] result = new int[2];
        for (int i = 0; i < numbs.length; i++) {
            int j = i + 1;
            while ( j < numbs.length) {
                if (numbs[i] + numbs[j] == target) {
                   result[0] = i;
                   result[1] = j;
                }
                j++;
            }
        }
        return result;
    }
}
