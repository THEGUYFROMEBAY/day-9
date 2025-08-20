public class SumPairwise {
    // 91 sumPairwise - Write: static int[] sumPairwise(int[] x,int[] y) same length. Example: [1,3]+[2,4]→[3,7]

    public static void main(String[] args) {
        int[] x = {1,3};
        int[] y = {2,4};
        int[] z = sumPairwise(x,y);
        for(int val : z) System.out.print(val + " ");
    }

    public static int[] sumPairwise(int[] x,int[] y){
        int[] res = new int[x.length];
        for(int i=0;i<x.length;i++) res[i]=x[i]+y[i];
        return res;
    }
}
