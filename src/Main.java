import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //task 1
        int[] iArr = new int[] {1, 2, 3};
        float[] fArr = {1.57f, 7.654f, 9.986f};
        char[] cArr = new char[] {'a', 'b', 'c', 'd'};

        //task 2
        System.out.println("Task 2");
        for (int index = 0; index < iArr.length; index++) {
            if (index != iArr.length-1) {
                System.out.print(iArr[index] + ", ");
            } else {
                System.out.println(iArr[index]);
            }
        }

        for (int index = 0; index < fArr.length; index++) {
            if (index != fArr.length-1) {
                System.out.print(fArr[index] + ", ");
            } else {
                System.out.println(fArr[index]);
            }
        }

        for (int index = 0; index < cArr.length; index++) {
            if (index != cArr.length-1) {
                System.out.print(cArr[index] + ", ");
            } else {
                System.out.println(cArr[index]);
            }
        }

        //task 3
        System.out.println("Task 3");
        for (int index = (iArr.length - 1); index >= 0 ; index--) {
            if (index != 0) {
                System.out.print(iArr[index] + ", ");
            } else {
                System.out.println(iArr[index]);
            }
        }

        for (int index = (fArr.length - 1); index >= 0 ; index--) {
            if (index != 0) {
                System.out.print(fArr[index] + ", ");
            } else {
                System.out.println(fArr[index]);
            }
        }

        for (int index = (cArr.length - 1); index >= 0 ; index--) {
            if (index != 0) {
                System.out.print(cArr[index] + ", ");
            } else {
                System.out.println(cArr[index]);
            }
        }

        //task 4
        System.out.println("Task 4");
        int[] iArrTemp = new int[iArr.length];
        for (int index = 0; index < iArr.length; index++) {
            if (iArr[index] % 2 != 0) {
                iArrTemp[index] = iArr[index] + 1;
            }
            else {
                iArrTemp[index] = iArr[index];
            }
        }

        System.out.println(Arrays.toString(iArrTemp));
    }
}