class Solution {
    public int numberOfSubstrings(String s) {
        int n =s.length();
        int count = 0;

        HashMap<Character, Integer> map = new HashMap<>();
        int l = 0, r = 0;

        while(r < n) {
            if(!map.containsKey(s.charAt(r))) {
                map.put(s.charAt(r), 1);
            } else {
                map.replace(s.charAt(r), map.get(s.charAt(r)) + 1);
            }

            while(r - l + 1 >= 3) {
                if (map.size() == 3 && map.get('a') >= 1 && map.get('b') >= 1 && map.get('c') >= 1) {
                    count += n - r;
                    map.replace(s.charAt(l), map.get(s.charAt(l)) - 1);
                    l++;
                } else {
                    break;
                }
            }
            r++;
        }
        return count;
    }

}
