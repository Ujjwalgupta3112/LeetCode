class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder repeat = new StringBuilder();
        int count = 0;
        while (repeat.length() < b.length()) {
            repeat.append(a);
            count++;
        }
        if (repeat.toString().contains(b)) {
            return count;
        }
        repeat.append(a);
        count++;
        if (repeat.toString().contains(b)) {
            return count;
        }
        return -1;
    }
}