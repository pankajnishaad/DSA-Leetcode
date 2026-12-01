class Solution {
    public int uniqueXorTriplets(int[] nums) {
        boolean[] pairXor = new boolean[2048];
        boolean[] tripletXor = new boolean[2048];

        // Generate all possible XOR values of two elements
        for (int a : nums) {
            for (int b : nums) {
                pairXor[a ^ b] = true;
            }
        }

        // Combine each pair XOR with a third element
        for (int xor = 0; xor < 2048; xor++) {
            if (pairXor[xor]) {
                for (int num : nums) {
                    tripletXor[xor ^ num] = true;
                }
            }
        }

        // Count unique XOR triplet results
        int count = 0;
        for (boolean found : tripletXor) {
            if (found) {
                count++;
            }
        }

        return count;
    }
}