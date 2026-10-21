package Leetcode_Stack_Queues;


import java.util.Scanner;
import java.util.Stack;

public class CelebrityPromblem {
    static int celebrity(int mat[][]){
        int n= mat.length;
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<n;i++){
            st.push(i);
        }
        while(st.size()>1){
            int a=st.pop();
            int b=st.pop();
            if(mat[a][b]==1){
                st.push(b);
            }
            else {
                st.push(a);
            }
        }
        int candiate=st.pop();
        for(int i=0;i<n;i++){
            if(i !=candiate){
                if(mat[candiate][i]==1 || mat[i][candiate]==0){
                    return -1;
                }
            }
        }
            return candiate;



    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of peoples:");
        int n= sc.nextInt();
        int[][] mat= new int[n][n];
        System.out.println("Enter matrix values(0,1) only:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat[i][j]= sc.nextInt();
            }
        }
        int result=celebrity(mat);
        if(result == -1){
            System.out.println("No Celebrity");
        }
        else{
            System.out.println("celebrity is person:"+result);

        }
        sc.close();

    }

}
