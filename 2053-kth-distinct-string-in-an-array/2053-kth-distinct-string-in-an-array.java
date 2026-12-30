class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        List<String> distinct = new ArrayList<>();

        for(String s : arr) 
            map.put(s, map.getOrDefault(s, 0) + 1);

        for(String s : arr) {
            if(map.get(s) == 1) 
                distinct.add(s);
        }

        return (distinct.size() >= k) ? distinct.get(k - 1) : "";
    }
}