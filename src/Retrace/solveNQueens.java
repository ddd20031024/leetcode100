package Retrace;


import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class solveNQueens {
    public static List<List<String>> solveNQueens(int n) {

        List<List<Integer>> res_num = new ArrayList<>();
        List<Integer> queens = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();

        int col=0;//列
        int index=0;//行
        backtrace(n,index,queens,res_num,res);

        return res;
    }

    public static void backtrace(int n,int index,List<Integer> queens,List<List<Integer>>res_num,List<List<String>> res){
        if(index==n) {
            res_num.add(new ArrayList<>(queens));
            for(List<Integer> qu:res_num){
                List<String> path = new ArrayList<>();
                for(int c:qu){
                    char[] row = new char[n];
                    Arrays.fill(row,'.');
                    row[c] = 'Q';
                    path.add(new String(row));
                }
                res.add(path);
            }
            return;
        }

        for(int i=0;i<n;i++){
            if(!canPlace(queens,index,i)){
                continue;
            }
            queens.add(i);
            backtrace(n,index+1,queens,res_num,res);
            queens.removeLast();
        }
    }
    public static boolean canPlace(List<Integer> queens,int row,int col){
        for(int i=0;i<row;i++){
            if(queens.get(i) ==col){
                return false;
            }
            if(Math.abs(i-row)==Math.abs(queens.get(i)-col)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        List<List<String>> lists = solveNQueens(4);
        System.out.println(lists);
    }
}
