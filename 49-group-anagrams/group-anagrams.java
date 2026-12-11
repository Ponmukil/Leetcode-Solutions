class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(String str : strs){

            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String strS = new String(ch);

            if(!map.containsKey(strS)) 
            {
                ArrayList<String> a=new ArrayList<>();
                map.put(strS, a);
            }
            map.get(strS).add(str);

        }

        return new ArrayList<>(map.values());


    }
}