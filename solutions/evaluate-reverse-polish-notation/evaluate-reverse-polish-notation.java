class Solution 
{
    public int[] stack;
    public int top=-1,max;
    public void push(int elm)
    {
        if(top+1<max)
            stack[++top]=elm; 
    }
    public int pop()
    {
            return stack[top--];
    }
    public int calculate(int op1, int op2, String ch)
    {
        switch(ch)
        {
            case "+":return (op1+op2);
            case "-":return (op1-op2);
            case "*":return (op1*op2);
            case "/":return (op1/op2);
        }
        return 0;
    }
    public int evalRPN(String[] tokens) 
    {
        max=tokens.length;
        stack=new int[max];
        for(int i=0;i<tokens.length;i++)
        {
            String token=tokens[i];
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/"))
            {
                int op2=pop();
                int op1=pop();
                int result=calculate(op1,op2,token);
                push(result);
            }    
            else
            {
                push(Integer.parseInt(token));
            }
        }
        return pop();
    }
}