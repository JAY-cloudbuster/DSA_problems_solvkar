package codeforces;
import java.util.*;
public class Bitplusplus {
    public int main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int X = 0;
        for(int i = 0; i < n; i++){
            String input = sc.next();
            if(input == "X++"){
                X = X + 1;
            }
            else if(input == "--X"){
                X = X-1;
            }
        }
        sc.close();
        return X;
    }
}
