int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) 
{
    int min1=targetSeconds/60;
    int sec1=targetSeconds%60;
    int min2=min1-1;
    int sec2=sec1+60;
    int min_total_cost=INT_MAX;
    int strategy[2][4]={
        {min1/10,min1%10,sec1/10,sec1%10},{min2/10,min2%10,sec2/10,sec2%10}
    };
    int valid[2]={
        min1>=0 && min1<=99 && sec1>=0 && sec1<=99,min2>=0 && min2<=99 && sec2>=0 && sec2<=99
    };
    for(int s=0;s<2;s++)
    {
        if(!valid[s]) continue;
        int cost=0;
        int current_digit=startAt;
        int started_typing=0;
        for(int i=0;i<4;i++)
        {
            int target_digit=strategy[s][i];
            if(!started_typing && target_digit==0 && i<3)
                    continue;
            started_typing=1;
            if(current_digit!=target_digit)
            {
                cost+=moveCost;
                current_digit=target_digit;
            }
            cost+=pushCost;  
        }  
        if(cost<min_total_cost) min_total_cost=cost;
    }
    return min_total_cost;
}