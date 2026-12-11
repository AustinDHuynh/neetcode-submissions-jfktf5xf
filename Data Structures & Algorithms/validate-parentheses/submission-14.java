class Solution {
    public boolean isValid(String s) {
        Stack<String> list = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            String curr = s.substring(i, i+1);
            if(curr.equals("[") || curr.equals("{") || curr.equals("(")){
                list.push(curr);
            }
            if(curr.equals("}") || curr.equals("]") || curr.equals(")")){
                if(list.isEmpty()){
                    return false;
                }
            }
            if(curr.equals("}")){
                if(!list.peek().equals("{")){
                    return false;
                }
                list.pop();
            }
            if(curr.equals(")")){
                if(!list.peek().equals("(")){
                    return false;
                }
                list.pop();
            }
            if(curr.equals("]")){
                if(!list.peek().equals("[")){
                    return false;
                }
                list.pop();
            }
            
        }
        return list.isEmpty();
    }
}
