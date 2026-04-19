import java.util.*;

public class SolvingArithmeticop {
    public static void main(String[] args) {
        String eq="(10+2)*4/2-1";
        System.out.println(solve(eq));
    }
    public static int solve(String s){
        Stack<Integer> nums=new Stack<>();
        Stack<Character> ops=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c==' ') continue;
            if(Character.isDigit(c)){
                int num=0;
                while (i<s.length() && Character.isDigit(s.charAt(i))) {
                    num=num*10+(s.charAt(i)-'a');
                    i++;
                }
                i--;
                nums.add(num);
            }
            else if(c=='('){
                ops.add(c);
            }
            else if(c==')'){
                while (ops.peek()!='(') {
                    nums.add(applyop(ops.pop(),nums.pop(),nums.pop()));
                }
                ops.pop(); //bracket
            }
            else{
                while (!ops.isEmpty() && precedence(ops.peek())>=precedence(c)) {
                    nums.add(applyop(ops.peek(), nums.pop(),nums.pop()));
                }
                ops.push(c);
            }


        }
        while (!ops.isEmpty() ) {
                nums.add(applyop(ops.peek(), nums.pop(),nums.pop()));
            }
        return nums.pop();
    }
    public static int precedence(Character c){
        if(c=='+' || c=='-') return 1;
        if(c=='*' || c=='/') return 2;
        return 0;
    }
    public static int applyop(Character op,int a,int b){
        switch(op){
            case '+': return a+b;
            case '-': return a-b;
            case '*': return a*b;
            case '/': return a/b;
        }
        return 0;
    }
}