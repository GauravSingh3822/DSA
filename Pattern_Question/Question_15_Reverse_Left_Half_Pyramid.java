package Pattern_Question;

public class Question_15_Reverse_Left_Half_Pyramid {
    static void Reverse_Left_Half_Pyramid(int n){
        for(int row =1;row<=n;row++){
            for(int space =1;space<=row;space++){
                System.out.print(" ");
            }
            for(int col=1;col<=n-row+1;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Reverse_Left_Half_Pyramid(6);

    }
}
