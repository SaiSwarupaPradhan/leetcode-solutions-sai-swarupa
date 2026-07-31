bool isReachableAtTime(int sx, int sy, int fx, int fy, int t)
{
    int dx=abs(fx-sx);
    int dy=abs(fy-sy);
    int minTime=(dx>dy)?dx:dy;
    if(minTime>t) 
        return false;
    if(sx==fx && sy==fy && t==1)
        return false;
    return true;
}