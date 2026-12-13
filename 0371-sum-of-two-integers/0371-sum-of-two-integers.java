class Solution { //Pattern: 32 bit-Full Adder
    private static int[] halfAdder(int bit_1, int bit_2) {
        return new int[] { bit_1 ^ bit_2, bit_1 & bit_2 };
    }

    private static int[] fullAdder(int bit_1, int bit_2, int carryIn) { //sum,carryOut
        //HA(1)
        int phase1[] = halfAdder(bit_1, bit_2);

        //HA(2)
        int phase2[] = halfAdder(phase1[0], carryIn);

        return new int[] { phase2[0], phase1[1] | phase2[1] };
    }

    private static int toDecimal(String binary) {
        int result = 0;
        for (char ch : binary.toCharArray()) {
            int bit = ch & 1;
            result = (result << 1) | bit;
        }
        return result;
    }

    public int getSum(int a, int b) {
        StringBuilder sum = new StringBuilder();
        int carry = 0;
        for (int mask = 1; mask != 0; mask <<= 1) {
            int outputData[] = fullAdder(a & 1, b & 1, carry);
            sum.append(outputData[0]);
            a >>= 1;
            b >>= 1;
            carry = outputData[1];
        }

        return toDecimal(sum.reverse().toString());
    }
}