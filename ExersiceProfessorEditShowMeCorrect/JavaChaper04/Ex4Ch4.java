public class Ex4Ch4 {
    public static void main(String[] args){
        int firstCount = 0;
        int secondCount = 0;
        int thirdCount = 0;
        int [][] firstArray = {{1,3},
                               {13,15,17}};
        int [][] secondArray = {{13,15,17},
                                {1,3}};
        int [][] thirdArray = {{15,17,13},
                               {1,3}};
        int [][] checkArray = {{1,3},
                               {5,7},
                               {9,11},
                               {13,15,17}};
        //loop through row of check array
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < checkArray[i].length; j++){//loop column of check array
                for(int k = 0; k < 2; k++){ //row of 2d array
                    //first array
                    for(int m = 0; m <firstArray[k].length; m++){ //loop column of first array
                        if(checkArray[i][j] == firstArray[k][m]){ //if firstarray has subset
                            firstCount++;//increase every found subset array
                            if(firstCount == 1){ //if it found at least 1 subset array
                                System.out.println(checkArray[i][j] == firstArray[k][m]);//display true
                                break;
                            }
                        }
                    }
                    //second array
                    for(int n = 0; n < secondArray[k].length; n++){//loop column of second array
                        if(checkArray[i][j] == secondArray[k][n]){ //if second array has subset
                            secondCount++;
                            if(secondCount ==1){
                                System.out.println(checkArray[i][j] == secondArray[k][n]);//display true
                                break;
                            }
                        }
                    }
                    //third array
                    for(int h =0; h < thirdArray[k].length; h++){//loop column of third array
                        if(checkArray[i][j] == thirdArray[k][h]){//if third array has subset array
                            thirdCount++;
                            if(thirdCount == 1){
                                System.out.println(checkArray[i][j] != thirdArray[k][h]);//display false
                                break;
                            }
                        }
                    }
                }
            }
        }
                            
    }
}

