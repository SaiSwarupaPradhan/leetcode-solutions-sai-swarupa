#include<math.h>
double largestTriangleArea(int** a, int pointsSize, int* pointsColSize) 
{
    int x1=0,y1=0,x2=0,y2=0,x3=0,y3=0;
    double area=0,ar;
    for(int i=0;i<pointsSize;i++)
    {
       for(int j=i+1;j<pointsSize;j++)
       {
        for(int k=j+1;k<pointsSize;k++)
        {
                x1=a[i][0];
                y1=a[i][1];
                x2=a[j][0];
                y2=a[j][1];
                x3=a[k][0];
                y3=a[k][1];
            ar = 0.5 * fabs(x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2));
            if(ar>area) area=ar;
        }
       }
    }
    return area;
}