class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0) return new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i = 0 ; i < strs.length;i++){
              char[] chars = strs[i].toCharArray();
              Arrays.sort(chars);
              String key = new String(chars);
              if(!map.containsKey(key)){
                 map.put(key, new ArrayList<>());
              }
              map.get(key).add(strs[i]);
        }
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<String, List<String>> e : map.entrySet()){
            String key = e.getKey();
            List<String> list = e.getValue();
            res.add(list);
        }

        return res; 
    }
}