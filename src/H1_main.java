public class H4 {
    public static void main(String[] args){
        double guthaben = -100, monEingang = 200;
        int rating = -2;
        boolean warnhinweis = false, negativ = false;

        if(guthaben < 0){
            negativ = true;
            if(monEingang >= guthaben){
                rating = rating + 1;
            }
            else{
                rating = rating - 1;
                if(rating < 0){
                    warnhinweis = true;
                }
                else{
                    warnhinweis = false;
                }
            }
        }
        else if(guthaben > 0){
            rating = rating + 3;
        }
        else{
            rating = rating + 2;
        }
        System.out.print("Ist ihr konto Negativ?: ");
        System.out.println(negativ);
        System.out.print(" Ihr rating liegt bei: ");
        System.out.println(rating);
        System.out.print(" Haben sie eine Warnhinweis: " );
        System.out.println(warnhinweis);
    }
}