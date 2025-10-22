package Pattern_Question;

public class Pascal {
    public static void Pascal_Pattern(int n){
        //1. Travel in row
        for(int i =1;i<=n;i++){
            // Print space
            for(int j=1;j<=n-i+1;j++){
                System.out.print(" ");

            }
            // Print Star
            for(int k =1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        int n = 5;
        Pascal_Pattern(n);

    }
}
