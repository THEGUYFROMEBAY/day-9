public class MergeAlternating {
    // 90 mergeAlternating - Write: static int[] mergeAlternating(int[] x,int[] y) same length. Example: [1,2],[9,8]→[1,9,2,8]

    public static void main(String[] args) {
        int[] x = {1,2};
        int[] y = {9,8};
        int[] z = mergeAlternating(x,y);
        for(int val : z) System.out.print(val + " ");
    }

    public static int[] mergeAlternating(int[] x,int[] y){
        int[] res = new int[x.length*2];
        for(int i=0;i<x.length;i++){
            res[2*i] = x[i];
            res[2*i+1] = y[i];
        }
        return res;
    }
}
