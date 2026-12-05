class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i =0;i<s.length();i++){
            char cur = s.charAt(i);
            if(!st.isEmpty()){
                char top = st.peek();
                int diff = Math.abs(cur - top);
                if(diff == 1 || diff == 25){
                    st.pop();
                }else{
                    st.push(cur);
                }
            }else{
                st.push(cur);
            }
        }
        StringBuilder result = new StringBuilder();
        for(char ch:st){
            result.append(ch);
        }
        return result.toString();
    }
}