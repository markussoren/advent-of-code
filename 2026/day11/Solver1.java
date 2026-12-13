package day11;

import java.math.BigInteger;
import java.util.List;

public class Solver1 {
    List<String> instructions;
    BigInteger acc = new BigInteger("2026");

    public Solver1(List<String> instructions) {
        this.instructions = instructions;
    }

    public void solve() {
        int i = 1;
        for (String instr : instructions) {
            //System.out.println("Instruction #: " + i);
            String[] splitInstr = instr.split(" ");

            if (splitInstr.length  == 5) {
                //System.out.println("No if condition!");
                doOperation(splitInstr);
            } else {
                //System.out.println("if condition!");
                BigInteger bigInt = new BigInteger(splitInstr[8]);
                if (splitInstr[7].equals(">") && acc.compareTo(bigInt) > 0) {
                    doOperation(splitInstr);
                } else if (splitInstr[7].equals("<") && acc.compareTo(bigInt) < 0) {
                    doOperation(splitInstr);
                }
            }
            i++;

            //System.out.println("acc = " + acc);
        }

        System.out.println("Final ID: " + acc);
    }

    public void doOperation(String[] splitInstr) {
        //System.out.println("splitInstr[2]: " + splitInstr[2]);
        doOP(splitInstr[2], splitInstr[3], splitInstr[4]);
    }

    private void doOP(String arg1, String sign, String arg2) {
        //System.out.println("arg1: " + arg1);
        if (arg1.equals("acc")) {
            //System.out.println("acc is first argument");
            BigInteger bigArg2 = new BigInteger(arg2);
            if (sign.equals("+")) {
                acc = acc.add(bigArg2);
            } else {
                acc = acc.subtract(bigArg2);
            }
        } else {
            //System.out.println("acc is second argument");
            BigInteger bigArg1 = new BigInteger(arg1);
            if (sign.equals("+")) {
                acc = bigArg1.add(acc);
            } else {
                acc = bigArg1.subtract(acc);
            }
        }
    }
}
