class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101]; // 0 = off, 1 = on; bulbs are 1..100
        for (int bulb : bulbs) {
            state[bulb] ^= 1;
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < state.length; i++) {
            if (state[i] == 1) {
                result.add(i);
            }
        }
        return result;
    }
}