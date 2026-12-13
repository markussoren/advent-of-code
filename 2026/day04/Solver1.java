package day04;

import java.util.List;

public class Solver1 {
    List<String> barcodes;

    public Solver1(List<String> barcodes) {
        this.barcodes = barcodes;
    }

    public void solve() {
        int totalInstr = 0;

        int iteration = 1;
        for (String bc : barcodes) {

            //System.out.println("Barcode #: " + iteration);
            totalInstr += shortestInstructions(bc);

            iteration++;
        }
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
                //System.out.println("lilla vektor char " + j + ": " + instructions[j]);
            }

            success = matchSequence(br, instructions, arraySize);

            if (success) {
                //System.out.println("\nSUCCESS!!");
                return minInstr;
            } else {
                //System.out.println("\n-no success-");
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
        // System.out.println("--------------------");
        // System.out.println("br[k] = " + br[k]);
        // System.out.println("instructions[k % arraySize] = " + instructions[k % arraySize]);
        // System.out.println("k % arraySize = " + k % arraySize);
        // System.out.println("--------------------");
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
