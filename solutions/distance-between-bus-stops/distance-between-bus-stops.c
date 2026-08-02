

int distanceBetweenBusStops(int* distance, int distSize, int start, int dest)
{
    int path1=0,path2=0;
    int left=(start<dest)?start:dest;
    int right=(start>dest)?start:dest;
    for(int i=0;i<distSize;i++)
    {
        if(i>=left && i<right)
            path1+=distance[i];
        else
            path2+=distance[i];
    }
    return (path1>path2)?path2:path1;
}