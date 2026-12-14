package day04;

import java.util.List;

public class Solver2 {
    String giantBarcode1;
    StringBuilder sb = new StringBuilder();

    public Solver2(List<String> barcodes) {
        giantBarcode1 = String.join("", barcodes);

        // Alternative with StringBuilder
        // for (String s : barcodes) {
        //     sb.append(s);
        // }

        // giantBarcode1 = sb.toString();
    }

    public void solve() {
        int totalInstr = 0;

        totalInstr += shortestInstructions(giantBarcode1);

        System.out.println("total number of instructions required: " + totalInstr);
    }

    /*
    Figures out the fewest number of instructions required for each barcode, 
    by incrementing size of instructions array from 1 -> length of barcode.
    */
    public int shortestInstructions(String barcode) {
        char[] br = barcode.toCharArray();
        int minInstr = 1;

        boolean success = true;

        for (int i = 0; i < br.length; i++) {
            success = true;

            int arraySize = i+1;
            char[] instructions = new char[arraySize];

            for (int j = 0; j < arraySize; j++) {       // creates min instructions array 
                instructions[j] = br[j];
            }

            success = matchSequence(br, instructions, arraySize);

            if (success) {
                return minInstr;
            } else {
                minInstr++;
            }
            
        }
        return minInstr;
    }

    /*
    Tries to match every char in barcode sequence with chars in min instructions array, 
    by looping min instructions array and comparing with chars in barcode
    */
    private boolean matchSequence(char[] br, char[] instructions, int arraySize) {    
        for (int k = 0; k < br.length; k++) {
            if (br[k] != '?') {
                if (instructions[k % arraySize] == '?') {
                    instructions[k % arraySize] = br[k];
                } else if (br[k] != instructions[k % arraySize]) {
                    return false;
                }
            }
        }
        return true;
    }
}
