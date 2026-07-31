double angleClock(int hour, int minutes) 
{
    double h=(hour%12)*30 + minutes*0.5;
    double min=minutes*6;
    double diff=h-min;
    if(diff<0) diff=-1*diff;
    if(diff>180) return 360.00-diff;
    return diff;
}