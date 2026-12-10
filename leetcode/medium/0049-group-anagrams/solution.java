class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0) return new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        // for(int i = 0 ; i < strs.length;i++){
        //       char[] chars = strs[i].toCharArray();
        //       Arrays.sort(chars);
        //       String key = new String(chars);
        //       if(!map.containsKey(key)){
        //          map.put(key, new ArrayList<>());
        //       }
        //       map.get(key).add(strs[i]);
        // }
        // List<List<String>> res = new ArrayList<>();
        // for (Map.Entry<String, List<String>> e : map.entrySet()){
        //     String key = e.getKey();
        //     List<String> list = e.getValue();
        //     res.add(list);
        // }

        // return res; 

        for(int i = 0;i < strs.length;i++){
            int[] fq = new int[26];
            StringBuilder sb = new StringBuilder();
            for(int j = 0 ; j < strs[i].length();j++){
                char temp = strs[i].charAt(j);
                fq[temp-'a']++;
            }
            for(int j = 0 ; j < 26;j++){
                sb.append(fq[j]);
                sb.append('#');
            }
            if(!map.containsKey(sb.toString()))
            map.put(sb.toString(), new ArrayList<>());

            map.get(sb.toString()).add(strs[i]);

        }
    //    List<List<String>> res = new ArrayList<>();
    //     for (Map.Entry<String, List<String>> e : map.entrySet()){
    //         String key = e.getKey();
    //         List<String> list = e.getValue();
    //         res.add(list);
    //     }
        return new ArrayList(map.values());
    }
}