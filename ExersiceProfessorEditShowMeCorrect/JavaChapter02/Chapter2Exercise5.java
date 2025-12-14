//How often does each type of these 20 amino acids: A, C, D, E, F, G, H, I, K, L, M, N,
// P, Q, R, S, T, V, W and Y occurs in the below protein sequence:
//GIVEQCCTSICSLYQLENYCNFVNQHLCGSHLVEALYLVCGERGFFYTPKTNQHERGFFYTPKSICSLYQL
//VCGEVEQCCTTSICSLYLCGSHRGFFYTLVECGEALYLHERGICSLYQLENYCNFVNQHLCGSHLVEALYLV
//GERGFFYTPKTNQHERGFFYTPKSICSLYQLVCGEVEQCCTTSICSLYLCGSQCCTTSICSLYLCGSHRGFFYTLVECGEALYLHERGICSLYQLENYCNFVNQHL
class Chapter2Exercise5 {        
    public static void main(String[] args) {

        String proteinSequence = "GIVEQCCTSICSLYQLENYCNFVNQHLCGSHLVEALYLVCGERGFFYTPKTNQHERGFFYTPKSICSLYQLVCGEVEQCCTTSICSLYLCGSHRGFFYTLVECGEALYLHERGICSLYQLENYCNFVNQHLCGSHLVEALYLVGERGFFYTPKTNQHERGFFYTPKSICSLYQLVCGEVEQCCTTSICSLYLCGSQCCTTSICSLYLCGSHRGFFYTLVECGEALYLHERGICSLYQLENYCNFVNQHL";
        String aminoAcids = "ACDEFGHIKLMNPQRSTVWY";

        // Loop through amino acids to count each amino acid
        for(int i = 0; i < aminoAcids.length(); i++){
            int count = 0;

            // Loop through each amino acid in the protein sequence
            for(int j = 0; j < proteinSequence.length(); j++){
                // Count the amino acid
                if(aminoAcids.charAt(i) == proteinSequence.charAt(j)){
                    count++;
                }
            }

            // Display the result
            System.out.println(aminoAcids.charAt(i) + " : " + count);
        }
    }
}
