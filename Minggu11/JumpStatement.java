public class JumpStatement {
    public static void main(String ags[]){
        // using for loop
        System.out.println("\nUsing For Loop");
        for (int i=1; i<=10; i++){
            System.out.println(i);
            
            if(i==5){
                System.out.println("HEYYY antek-antek aing");
                break;
            }
        }

        //Using While loop
        System.out.println("\nUsing While Loop");
        int i=1;
        while(i<=10){
            if(i==5){i++;break;}
            System.out.println(i);
            i++;
        }

        //Using Continue
        System.out.println("\nContinue Using For Loop");
        for (int x=1; x<=10; x++){
            if(x==5){
                continue;
            }
            System.out.println(x);
        }
    }
}
