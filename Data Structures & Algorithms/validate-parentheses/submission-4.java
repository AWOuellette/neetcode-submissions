class Solution {
    public boolean isValid(String str) {
        Stack<Character> s = new Stack<>();

        for(char c : str.toCharArray()){
            if(!s.empty() && c == ')'){
                if(s.pop() != '(') return false;
            }else if(!s.empty() && c == '}'){
                if(s.pop() != '{') return false;
            }else if(!s.empty() && c == ']'){
                if(s.pop() != '[') return false;
            }else s.push(c);
        }

        return (s.isEmpty()) ? true : false;
    }
}
