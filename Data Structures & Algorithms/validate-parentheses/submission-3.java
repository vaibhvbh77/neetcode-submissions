class Solution {
    public boolean isValid(String s) {
        Stack<Character>stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            // open brackets push 
            char current=s.charAt(i);
            if(current=='[' || current=='{' || current=='('){
                stack.push(current);
            }
            // closing brackets pop
            else{
                if(stack.isEmpty()) return false;
                else{
                    char top=stack.pop();
                if(!isMatching(top,current)) return false;

                }
            }
        }

        if(stack.isEmpty()==false) return false;

        return true;
        
    }
    public boolean isMatching(char a,char b){
        if((a=='{' &&b=='}') || (a=='[' &&b==']') || (a=='(' &&b==')')){
            return true;
        }
        return false;
    }
}
