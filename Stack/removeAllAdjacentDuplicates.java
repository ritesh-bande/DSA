  Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            
            
            if(!st.isEmpty() && st.peek()==ch){
                st.pop();
                
            }
            else{
                st.push(ch);
            }
            
            
        }
        Stack<Character> st2=new Stack<>();
        while(st.size()>0){
            st2.push(st.pop());
        }
        while(st2.size()>0){
            char s2=st2.pop();
            st.push(s2);
            sb.append(s2);
        }
        return sb.toString();
