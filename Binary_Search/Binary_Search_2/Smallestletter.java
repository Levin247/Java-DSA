public class Smallestletter {
    // https://leetcode.com/problems/find-smallest-letter-greater-than-target/
    public static void main(String[] args) {
        char[] arr = {'c', 'f', 'j'};
        char target = 'j';
        char ans = nextGreatestLetter(arr, target);
        System.out.println(ans);  // Output should be 'c'
    }

    static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (letters[mid] <= target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        // If no letter is greater than target, wrap around to the first letter
        return letters[start % letters.length];
    }
}