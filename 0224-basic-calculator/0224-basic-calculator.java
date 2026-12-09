class Solution {
    public int calculate(String s) {
        Stack<Integer> stk = new Stack<>();
        int res = 0;
        int curr = 0;
        int sign = 1;

        for (char token : s.toCharArray()) {
            if(Character.isDigit(token)){
                curr = curr * 10 + (token - '0');
            }
            else if (token == '+') {
                res += curr * sign;
                sign = 1;
                curr = 0;
            } 
            else if (token == '-') {
                res += curr * sign;
                sign = -1;
                curr = 0;
            } 
            else if (token == '(') {
                stk.push(res);
                stk.push(sign);
                res = 0;
                sign = 1;
                curr = 0;
            } 
            else if (token == ')') {
                res += curr * sign;
                curr = 0;
                res *= stk.pop();
                res += stk.pop();
            }
        }
        res += sign * curr;
        return res;
    }
}