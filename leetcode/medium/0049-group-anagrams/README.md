# Group Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of strings `strs`, group the anagrams together. You can return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

 **Input:**  strs = ["eat","tea","tan","ate","nat","bat"]

 **Output:**  [["bat"],["nat","tan"],["ate","eat","tea"]]

 **Explanation:** 

- There is no string in strs that can be rearranged to form "bat".
- The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
- The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.

 **Example 2:** 

 **Input:**  strs = [""]

 **Output:**  [[""]]

 **Example 3:** 

 **Input:**  strs = ["a"]

 **Output:**  [["a"]]

 

 **Constraints:** 

- 1 <= strs.length <= 104
- 0 <= strs[i].length <= 100
- strs[i] consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 85.84%)  
**Memory:** 49.2 MB (beats 66.21%)  
**Submitted:** 2026-12-10T05:30:29.156Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/group-anagrams/)