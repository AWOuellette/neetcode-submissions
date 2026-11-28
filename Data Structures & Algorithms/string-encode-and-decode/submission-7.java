class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        String remaining = str;
        int len;
        int offSet;
        while(!remaining.isEmpty()){
            len = Integer.parseInt(remaining.substring(0,remaining.indexOf('#')));
            offSet = Integer.toString(Math.abs(len)).length() + 1;
            ans.add(remaining.substring(remaining.indexOf('#')+1,len+offSet));
            remaining = remaining.substring(len+offSet);
        }
        return ans;
    }
}
