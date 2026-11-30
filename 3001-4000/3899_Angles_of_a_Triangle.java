import java.util.*;

class Solution {
    public double[] internalAngles(int[] s) {
        if (s.length != 3)
            return new double[0];

        int[] n = s;

        int a = n[0], b = n[1], c = n[2];

        if (a + b <= c || b + c <= a || a + c <= b)
            return new double[0];

        double A = Math.toDegrees(Math.acos((b * b + c * c - a * a) / (2.0 * b * c)));
        double B = Math.toDegrees(Math.acos((a * a + c * c - b * b) / (2.0 * a * c)));
        double C = Math.toDegrees(Math.acos((a * a + b * b - c * c) / (2.0 * a * b)));

        double[] r = new double[] {
                A, B, C
        };
        Arrays.sort(r);

        return r;
    }
}