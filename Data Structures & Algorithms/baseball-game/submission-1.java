class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> stack = new Stack<>();
        int sum =0;
        for (int i=0;i<operations.length;i++) {
            String ch =  operations[i];
            if(Character.isDigit(ch.charAt(0)) || ch.charAt(0) == '-')  {
                int num = Integer.parseInt(ch);
                stack.push(num);
                sum += num;
            }
            else if(ch.equals("+")){
                int belowTop = stack.get(stack.size() - 2);
                int newScore = stack.peek() + belowTop;
                stack.push(newScore);
                sum += newScore;
            }

            else if(ch.equals("D")){
               int x = stack.peek() * 2;
               stack.push(x);
               sum += x;
            }
            else if(ch.equals("C")){
               sum -= stack.pop();
            }
        }
        return sum;
    }
}




