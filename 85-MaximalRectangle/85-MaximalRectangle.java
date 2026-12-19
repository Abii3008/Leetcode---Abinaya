// Last updated: 19/12/2026, 22:17:51
import java.util.*;
class Solution{
    public int maximalRectangle(char[][] matrix){
        if(matrix.length==0)return 0;
        int[] h=new int[matrix[0].length];
        int max=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++)
                h[j]=matrix[i][j]=='1'?h[j]+1:0;
            max=Math.max(max,largest(h));
        }
        return max;
    }
    int largest(int[] h){
        Stack<Integer>s=new Stack<>();
        int max=0;
        for(int i=0;i<=h.length;i++){
            int x=i==h.length?0:h[i];
            while(!s.empty()&&h[s.peek()]>x){
                int ht=h[s.pop()];
                int w=s.empty()?i:i-s.peek()-1;
                max=Math.max(max,ht*w);
            }
            s.push(i);
        }
        return max;
    }
}