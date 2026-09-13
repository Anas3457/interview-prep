package dsa.arrays;

import java.util.HashMap;

public class isAnagram {
    public boolean isAnagrams(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> amount = new HashMap<>();
        for(int i =0; i< s.length(); i++){
            char sc = s.charAt(i);
            char tc = t.charAt(i);
            amount.put(sc, amount.getOrDefault(sc, 0)+1);
            amount.put(tc, amount.getOrDefault(tc, 0)-1);
        }

        for(int amounts: amount.values()){
            if(amounts != 0 ){
                return false;
            }
        }
        return true;
    }




}
