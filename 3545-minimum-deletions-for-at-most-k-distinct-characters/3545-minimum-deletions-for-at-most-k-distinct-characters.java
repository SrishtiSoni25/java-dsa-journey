class Solution {
    public int minDeletion(String s, int k) {
        // HashMap<Character, Integer> mp = new HashMap<>();
        // for (char c : s.toCharArray())
        //     mp.put(c, mp.getOrDefault(c, 0) + 1);
        int num = 0;
        // mp.forEach((key, value) -> {
        //     // System.out.println(key + " = " + value);
        //     if(value >k){
                // num+=value-k;

        //     }
        // });
        // return num;
        int [] freq=new int[26];
        for(int i=0;i<s.length();i++){
           freq[((int) s.charAt(i))%97]++;
        }
        ArrayList<Integer>ar=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                ar.add(freq[i]);
            }

        }
        Collections.sort(ar);
        while(ar.size()>k){
            num+=ar.remove(0);
        }
return num;

    }
}