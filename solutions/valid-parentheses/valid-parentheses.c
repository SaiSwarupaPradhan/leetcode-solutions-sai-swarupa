int top=-1;
char stack[10000];
void push(char elm)
{
    if(top<=9999)
    {
        top++;
        stack[top]=elm;
    }
}
void pop()
{
    top--;
}
bool isValid(char* s) 
{
    top=-1;
    for(int i=0;s[i]!='\0';i++)
    {
        if(s[i]=='(' || s[i]=='{' || s[i]=='[')
            push(s[i]);
        else if(s[i]==')')
        {
            if(top==-1 || stack[top]!='(')
                return false;
            pop();
        }
         else if(s[i]=='}')
        {
            if(top==-1 || stack[top]!='{')
                return false;
            pop();
        }
         else if(s[i]==']')
        {
            if(top==-1 || stack[top]!='[')
                return false;
            pop();
        }
    }
    return (top==-1);
}