
import java.math.BigInteger;
import java.util.*;

public class PolynomialFromRoots {
    static BigInteger toDecimal(String s, int base) {
        return new BigInteger(s, base);
    }
    static List<BigInteger> multiply(List<BigInteger> A, List<BigInteger> B) {
        List<BigInteger> C = new ArrayList<>(Collections.nCopies(A.size() + B.size() - 1, BigInteger.ZERO));

        for (int i = 0; i < A.size(); i++) {
            for (int j = 0; j < B.size(); j++) {
                C.set(i + j, C.get(i + j).add(A.get(i).multiply(B.get(j))));
            }
        }
        return C;
    }

    static List<BigInteger> buildPolynomial(List<BigInteger> roots, int k) {
        List<BigInteger> chosen = roots.subList(0, k);

        List<BigInteger> poly = new ArrayList<>();
        poly.add(BigInteger.ONE); 

        for (BigInteger root : chosen) {
            List<BigInteger> factor = new ArrayList<>();
            factor.add(BigInteger.ONE);
            factor.add(root.negate());
            poly = multiply(poly, factor);
        }
        return poly;
    }

    static void printPoly(List<BigInteger> poly) {
        for (BigInteger coeff : poly) {
            System.out.print(coeff + " ");
        }
        System.out.println("\n");
    }

    public static void main(String[] args) {
        
        int n1 = 4, k1 = 3;
        int[] bases1 = {10, 2, 10, 4};
        String[] values1 = {"4", "111", "12", "213"};

        List<BigInteger> roots1 = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            roots1.add(toDecimal(values1[i], bases1[i]));
        }

        System.out.println("Test Case 1 Polynomial Coefficients:");
        List<BigInteger> poly1 = buildPolynomial(roots1, k1);
        printPoly(poly1); 

        int n2 = 10, k2 = 7;
        int[] bases2 = {6, 15, 15, 16, 8, 3, 3, 6, 12, 7};
        String[] values2 = {
            "13444211440455345511",
            "aed7015a346d635",
            "6aeeb69631c227c",
            "e1b5e05623d881f",
            "316034514573652620673",
            "2122212201122002221120200210011020220200",
            "20120221122211000100210021102001201112121",
            "20220554335330240002224253",
            "45153788322a1255483",
            "1101613130313526312514143"
        };

        List<BigInteger> roots2 = new ArrayList<>();
        for (int i = 0; i < n2; i++) {
            roots2.add(toDecimal(values2[i], bases2[i]));
        }

        System.out.println("Test Case 2 Polynomial Coefficients:");
        List<BigInteger> poly2 = buildPolynomial(roots2, k2);
        printPoly(poly2); 
    }
}
