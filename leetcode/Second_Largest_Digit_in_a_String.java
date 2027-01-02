class Solution {
    public int secondHighest(String s) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if (Character.isDigit(ch)){
                int digit = ch - '0';
                map.put(digit, map.getOrDefault(digit, 0) + 1);
            }
        }
        ArrayList<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);
        if (list.size() >= 2) {
            return list.get(list.size() - 2);
        }
        return -1;

    }
}