public class H6 {
    public static void main(String[] args){
       int max = 5;
       int fix = 2;
       int wartend = 2;
       boolean istVoll;
       
       if(fix < max && wartend > 0){
        fix = fix + wartend;
        if(fix > max){
            fix = fix - max;
            wartend = fix;
            fix = max;
            istVoll = true;
        }
        else if(fix == max){
            istVoll = true;
        }
        else{
            istVoll = false;
        }
       }
       else if(fix < max && wartend <= 0){
        istVoll = false;
       }
       else{
        istVoll = true;
       }
       System.out.println(fix);
       System.out.println(wartend);
       System.out.println(istVoll);
    }
}
