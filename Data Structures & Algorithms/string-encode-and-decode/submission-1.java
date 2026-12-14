class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs)
        {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res=new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int delimitter=str.indexOf('#',i);
            String sub_str=str.substring(i,delimitter);
            int length=Integer.parseInt(sub_str);
            int start=1+delimitter;
            String word=str.substring(start,start+length);
            res.add(word);
            i=start+length;
        }
        return res;
    }
}
