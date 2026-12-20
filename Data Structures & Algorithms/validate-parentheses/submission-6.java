class Solution {
    public boolean isValid(String str) {
        Stack<Character> s = new Stack<>();

        for(char c : str.toCharArray()){
            if(c == ')'){
                if(s.empty() || s.pop() != '(') return false;
            }else if(c == '}'){
                if(s.empty() || s.pop() != '{') return false;
            }else if(c == ']'){
                if(s.empty() || s.pop() != '[') return false;
            }else s.push(c);
        }

        return s.isEmpty();
    }
}
