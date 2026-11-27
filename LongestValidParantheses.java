import java.util.*;
public class LongestValidParantheses{
    
    public int LongestValidParantheses(String ps){
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0;i<ps.length();i++){
            char currentChar = ps.charAt(i);
            switch(currentChar){
                case '(':
                    dq.push(i);
                    System.out.println("Operation (\t"+dq+"\tIndex:\t"+i);
                    break;
                case ')':
                    if(!dq.isEmpty()){
                        if(ps.charAt(dq.peek()) == '('){
                            dq.pop();
                        }else{
                            dq.push(i);
                        }
                    }else{
                        dq.push(i);
                    }
                    System.out.println("Operation )\t"+dq+"\tIndex:\t"+i);
                    break;
            }
        }
        int maxLen = 0;
        int length = ps.length() - 1;

        while (dq.size() > 0) {
            maxLen = Math.max(maxLen, length - dq.peekFirst());
            length = dq.pollFirst() - 1;
        }

        return Math.max(maxLen, length + 1);


    }
    
    public static void main(String... ar){
        Scanner sc = new Scanner(System.in);
        String paranthesesString = sc.nextLine();
        LongestValidParantheses ob = new LongestValidParantheses();
        
        System.out.println(ob.LongestValidParantheses(paranthesesString));
        
    }
}