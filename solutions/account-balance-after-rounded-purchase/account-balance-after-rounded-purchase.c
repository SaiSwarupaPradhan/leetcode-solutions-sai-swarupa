int accountBalanceAfterPurchase(int p_amt) 
{
    
    // if(p_amt%10==0) return 100-p_amt;
    if(p_amt%10>=5)
    {
        p_amt=p_amt+(10-p_amt%10);
    }
    else
    {
        p_amt=p_amt-p_amt%10;
    }
   return 100-p_amt;
}