#include<math.h>
char* categorizeBox(int l, int w, int h, int mass) 
{
   long long vol=(long long)l*w*h;
   int bulky=0;
   int heavy=0;
    if(l>=pow(10,4) || w>=pow(10,4) || h>=pow(10,4) || vol>=pow(10,9))
        bulky=1;
    if(mass>=100)
        heavy=1;
    if(bulky && heavy) return "Both";
    else if(!bulky && !heavy) return "Neither";
    else if(bulky && !heavy) return "Bulky";
    else if(!bulky && heavy) return "Heavy";
    else return "";
}