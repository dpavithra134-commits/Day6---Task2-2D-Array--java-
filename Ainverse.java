public class Ainverse {
    public static void main(String[] args) {
        int[][] a = {
            {1,1},{2,1}
        };
        int det = (a[0][0] * a[1][1]) - (a[0][1] * a[1][0]);
        if (det == 0) {
            System.out.println("Inverse does not exist");
        } 
        else {
            double[][] inverse = new double[2][2];
            System.out.println("Inverse Matrix:");
            inverse[0][0] = (double) a[1][1] / det;
            inverse[0][1] = (double) -a[0][1] / det;
            inverse[1][0] = (double) -a[1][0] / det;
            inverse[1][1] = (double) a[0][0] / det;

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inverse[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
 
