#include <stdio.h>

void main(){
    float amount , ratio , dollers , cents , value  , temp;
    scanf("%f%f",&amount,&ratio);
    value = amount / ratio;
    dollers = (float)((int)value);
    cents = (float)((int)((value-dollers)*100));
    if(cents>=98){
        dollers++;
        cents = 0;
    }
    else{
        if((int)cents%5<3){
            cents-=(float)((int)cents%5);
        }else{
            cents+=(float)(5-((int)cents%5));
        }
    }
    printf("\nDollers : %.0f and %.0f cents\n",dollers,cents);
}