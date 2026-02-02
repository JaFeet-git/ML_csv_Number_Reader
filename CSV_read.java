import java.util.*;
import java.io.*; //this is only used for CSV files so i hope it ok

/*--------------------------------------------------John Feet----------------------------------------------------------------*/
/*--------------------------------------------------10-21-25----------------------------------------------------------------*/
/*-------------------------------------------------------------------------------------------------------------------------*/
/*----------------------This file is for the submission to Assignment 2 part 2--------------------------------------------*/
/*----------------------The user will specify some settings to run the code, and will then-------------------------------*/
/*----------------------identify csv files (hopefully with acceptable accuracy)-----------------------------------------*/
/*---------------------------------------------------------------------------------------------------------------------*/

public class CSV_read {
	
	//variables for debugs and options
	boolean DEBUG = false, DEBUG2 = false, DEBUG3 = false, DEBUG_STEPS = false; 
	boolean Train = false, LoadSaved = false, TrainAccuracy = false, TestAccuracy = false, showImg = false, showWrong = false;
	double e = 2.71828;
	
	//func to print the image
	void printImg(double matrix[], int imgWidth, int testCase, double correct, int guess){
		System.out.println("");
		System.out.print("Testing Case: " + testCase + " Correct Classification: " + (int)correct + " Network Output: " + guess);
		if ((int)correct == guess) System.out.println(" Correct");
		else System.out.println(" Incorrect");
		
		int rows = matrix.length / imgWidth;
		
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < imgWidth; j++) {
                // Print gives a character based on darkness value
				if (matrix[(rows*i)+j] <= 0.2) System.out.print(" ");
				else if (matrix[(rows*i)+j] > 0.90) System.out.print("H");
				else if (matrix[(rows*i)+j] > 0.80) System.out.print("X");
				else if (matrix[(rows*i)+j] > 0.60) System.out.print("O");
				else if (matrix[(rows*i)+j] > 0.40) System.out.print("o");
				else if (matrix[(rows*i)+j] > 0.20) System.out.print(".");
            }
            System.out.println(); // Move to the next line
        }
	}
	
	//func to print matrix
	void printMatrix(double matrix[][]){
		//System.out.println("Resultant Matrix:");
		int rows = matrix.length;
        int cols = matrix[0].length;
		
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
              
                // Print element on line
                System.out.print(matrix[i][j] + " ");
            }
            // Move to the next line
            System.out.println();
        }
	}
	
	//func to print matrix
	void printVector(double matrix[]){
		int rows = matrix.length;
		
        for (int i = 0; i < rows; i++) {
            
            // Print element on line
            System.out.print(matrix[i] + " ");
        }
		System.out.println("");
	}

	int hotGuess(double matrix[][]){ //convert final array to final value (int)
		int rows = matrix.length, guess = 0;
		//printMatrix(matrix);
        for (int i=1; i<(rows); i++) {
			if (matrix[i][0] > matrix[guess][0]) guess = i; //highest value is the guess
		}
		//System.out.println("Guess: " + guess);
		return(guess);
	}
	
	double[][] makeExpected(double val){ //converts the expected value to a matrix Y
		double outMatrix[][] = {{0.0}, {0.0}, {0.0}, {0.0}, {0.0}, {0.0}, {0.0}, {0.0}, {0.0}, {0.0}};
		outMatrix[(int)val][0] = 1.0;
		return outMatrix;
	}
	
	double[][] VectorToMatrix(double matrix[]){ //convert any vector to matrix

		int rows = matrix.length;
		
		double[][] Result = new double[rows][1];
		
		for (int i = 0; i < rows; i++) Result[i][0] = matrix[i];	
		return Result;
	}
	
	public static void saveMatrixToCsv(double[][] matrix1, double[][] matrix2, double[][] matrix3, double[][] matrix4) { //function to save a CSV
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("saved_WB.csv"))) { //All of the try, catch lines (and only the lines) are from 'https://www.baeldung.com/java-csv-file-array'
			String rowAsString = "";
			
			//convert matrix to vector
			for (int i=0; i<matrix1.length; i++){
				for (int j=0; j<matrix1[0].length; j++){
					rowAsString += matrix1[i][j];
					if ((i != (matrix1.length-1)) || (j != (matrix1[0].length-1))) rowAsString += ","; //add comma if not last input
				}					
            }
			bw.write(rowAsString); //write vector to file
            bw.newLine(); // Move to the next line for the next row
			
			//repeat the same as above for 2, 3, and 4. bc I know there will only be these 4 values
			rowAsString = "";
			for (int i=0; i<matrix2.length; i++){
				for (int j=0; j<matrix2[0].length; j++){
					rowAsString += matrix2[i][j];
					if ((i != (matrix2.length-1)) || (j != (matrix2[0].length-1))) rowAsString += ","; //add comma if not last input
				}					
            }
			
			bw.write(rowAsString);
            bw.newLine(); // Move to the next line for the next row
			
			rowAsString = "";
			for (int i=0; i<matrix3.length; i++){
				for (int j=0; j<matrix3[0].length; j++){
					rowAsString += matrix3[i][j];
					if (i != (matrix3.length-1)) rowAsString += ",";
				}					
            }
			
			bw.write(rowAsString);
            bw.newLine(); // Move to the next line for the next row

			rowAsString = "";
			for (int i=0; i<matrix4.length; i++){
				for (int j=0; j<matrix4[0].length; j++){
					rowAsString += matrix4[i][j];
					if (i != (matrix4.length-1)) rowAsString += ",";
				}					
            }
			
			bw.write(rowAsString);
			
        } catch (IOException e) {
            System.err.println("Error writing matrix to CSV: " + e.getMessage());
            e.printStackTrace();
        }
	}
	
	//func to add digit to matrix
	double[][] addToMatrix(double Num, double matrix[][]){
		if(DEBUG3) System.out.println("addToMatrix");
		
		int rows = matrix.length;
        int cols = matrix[0].length;
		
		//make result matrix
		double Result[][] = new double[rows][cols];
		
		//add every num together
		for (int i = 0; i < rows; i++){
			for (int j = 0; j < cols; j++){
				Result[i][j] = matrix[i][j] + Num;
			}
		}
		
		return Result;
	}
	
	//func to multiply digit to matrix
	double[][] mulToMatrix(double Num, double matrix[][]){
		if(DEBUG3) System.out.println("mulToMatrix");
		
		int rows = matrix.length;
        int cols = matrix[0].length;
		
		//make result matrix
		double Result[][] = new double[rows][cols];
		
		//add every num together
		for (int i = 0; i < rows; i++){
			for (int j = 0; j < cols; j++){
				Result[i][j] = matrix[i][j] * Num;
			}
		}
		
		return Result;
	}
		
	//func to add matrix to equal matrix
	double[][] addMatrix(double M1[][], double M2[][]){
		if(DEBUG3) System.out.println("addMatrix");
		//check if identical size
		int r1 = M1.length;
		int c1 = M1[0].length;
		int r2 = M2.length;
		int c2 = M2[0].length;
		
		//make result matrix
		double Result[][] = new double[r1][c1];
		
		if (DEBUG2){
			System.out.println("r1: " + r1);
			System.out.println("c1: " + c1);
			System.out.println("r2: " + r2);
			System.out.println("c2: " + c2);
		}
		
		if (r1 == r2 && c1 == c2){
			if (DEBUG2) System.out.println("Even Matrix");
			
			//add every num together
			for (int i = 0; i < r1; i++){
				for (int j = 0; j < c1; j++){
					Result[i][j] = M1[i][j] + M2[i][j];
				}
			}
			
		} else { if (DEBUG2) System.out.println("Not even Matrix");}
		
		if (DEBUG) {
			System.out.println("------------");
			System.out.println("Original Matrix1: ");
			printMatrix(M1);
			System.out.println("Original Matrix2: ");
			printMatrix(M2);
			System.out.println("M1 + M2 Matrix: ");
			printMatrix(Result);
			System.out.println("------------");
		}
		
		return Result;
	}
	
	//func to multiply matrix
	double[][] mulMatrix(double M1[][], double M2[][]){
		if(DEBUG3) System.out.println("mulMatrix");
		//get sizes
		int r1 = M1.length;
		int c1 = M1[0].length;
		int r2 = M2.length;
		int c2 = M2[0].length;
		
		double Result[][] = new double[r1][c2];
		
		if (r2 == c1){
			if (DEBUG2) System.out.println("Can Mul Matrix");
			// Multiply the two matrices
			for (int i = 0; i < r1; i++) {
				for (int j = 0; j < c2; j++) {
					for (int k = 0; k < r2; k++)
						Result[i][j] += M1[i][k] * M2[k][j];
				}
			}

			
		} else { if (DEBUG2) System.out.println("Not able to multiply Matrix");}
		
		if (DEBUG) {
			System.out.println("------------");
			System.out.println("Original Matrix1: ");
			printMatrix(M1);
			System.out.println("Original Matrix2: ");
			printMatrix(M2);
			System.out.println("M1 * M2 Matrix: ");
			printMatrix(Result);
			System.out.println("------------");
		}
		
		return Result;
	}
	
	//func to Transpose Matrix
	double[][] transpose(double matrix[][]){

		if (DEBUG3) System.out.println("Transpose");
		
		//get rows and cols to switch them
		int rows = matrix.length;
		int cols = matrix[0].length;
		
		if (DEBUG3) System.out.println(rows);
		if (DEBUG3) System.out.println(cols);
		
		double[][] Result = new double[cols][rows]; //new matrix with rows and columns swapped
		
		for (int i = 0; i < rows; i++){
				for (int j = 0; j < cols; j++){
					Result[j][i] = matrix[i][j]; //fill in new matrix
				}
			}
		
		if (DEBUG) {
			System.out.println("------------");
			System.out.println("Original Matrix: ");
			printMatrix(matrix);
			System.out.println("Transposed Matrix: ");
			printMatrix(Result);
			System.out.println("------------");
		}
		
		return Result;
	}
	
	//Hadmard EQ
	double[][] hadamard (double M1[][], double M2[][]){
		//check if identical size
		int r1 = M1.length;
		int c1 = M1[0].length;
		int r2 = M2.length;
		int c2 = M2[0].length;
		
		//make result matrix
		double Result[][] = new double[r1][c1];
		
		if (DEBUG){
			System.out.println("r1: " + r1);
			System.out.println("c1: " + c1);
			System.out.println("r2: " + r2);
			System.out.println("c2: " + c2);
		}
		
		if (r1 == r2 && c1 == c2){
			if (DEBUG) System.out.println("Even Matrix");
			
			//multiply every num together (not same as Mul matrix)
			for (int i = 0; i < r1; i++){
				for (int j = 0; j < c1; j++){
					Result[i][j] = M1[i][j] * M2[i][j];
				}
			}
			
		} else {System.out.println("Not even Matrix");}
		
		if (DEBUG) {
			System.out.println("------------");
			System.out.println("Original Matrix1: ");
			printMatrix(M1);
			System.out.println("Original Matrix2: ");
			printMatrix(M2);
			System.out.println("M1 'Hadamard' M2 Matrix: ");
			printMatrix(Result);
			System.out.println("------------");
		}
		
		return Result;
	}
	
	//func to Sigmoid Matrix
	double[][] sigmoid(double matrix[][]){
		int rows = matrix.length;
		int cols = matrix[0].length;
		
		double[][] Result = new double[rows][cols];
		
		for (int i = 0; i < rows; i++){ //this uses math.pow bc i couldnt figure out how to make exponents with decimals
				for (int j = 0; j < cols; j++){
					Result[i][j] = (1.0 / (1.0 + (Math.pow(e, (-1.0 * matrix[i][j])))));
				}
			}
		
		if (DEBUG) {
			System.out.println("------------");
			System.out.println("Original Matrix: ");
			printMatrix(matrix);
			System.out.println("Sigmoided Matrix: ");
			printMatrix(Result);
			System.out.println("------------");
		}
		
		return Result;
	}
	
	//func for a simple forward pass
	double[][] passForward(double W[][], double X[][], double B[][]){
		return (addMatrix(mulMatrix(W,X),B)); //given formula
	}
	
	double[][] errorHidden(double W[][], double A[][], double E[][]){
		return (hadamard(hadamard(mulMatrix(transpose(W),E), A),addToMatrix(1.0, mulToMatrix(-1.0, A)))); //given formula
	}
	
	double[][] errorFinal(double A[][], double Y[][]){
		return (hadamard(hadamard(addMatrix(A,mulToMatrix(-1, Y)),A), addToMatrix(1,mulToMatrix(-1, A)))); //given formula
	}
	
	double[][] gradWeight(double A[][], double E[][]){
		return(mulMatrix(E, transpose(A))); //given formula
	}
	
	void printAccuracy(double A[][][], double Y_Vals[][]){
		int totalSize = A.length, Yval = 10, Guess = 10; //some num to prevent inaccuracy 
		int correctSize = 0;
		int CorrectCount[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TotalCount[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}; //array to count all values
		
		for (int p=0; p<totalSize; p++){ //iterate through every value
			Yval = (int)Y_Vals[p][0];
			Guess = hotGuess(A[p]);
			if ((Guess) == (Yval)) {
				CorrectCount[Guess] += 1;
				correctSize += 1;
			}
			TotalCount[Yval] += 1;
		}
		
		for (int i=0; i<10; i++){ //print results for each number
			System.out.println("Value [" + i + "]: " + CorrectCount[i] + "/" + TotalCount[i]);
		}
		
		 double decimal = (double) correctSize/totalSize; //get percent
		 String decFormated = String.format("%.2f", decimal*100); //format to 2nd decimal ('https://www.baeldung.com/java-number-formatting')
		 System.out.println("Total Accuracy " + correctSize + "/" + totalSize + " = " + decFormated + "%");
	}
	
    public void main(String[] args) {
        String filePath = "mnist_test.csv", line, wbPath = "wb_test.csv"; // Replace with your CSV file path and create a string for each Line
		
		//values for expected inputs
		int setSize = 10000, imgSize = 784, imgWidth = 28, hiddenLayerSize = 15, finalLayerSize = 10;
		int epoch = 1, max_epoch = 60, lr = 20, mb_size = 10, mb_spot = 0, layers = 3; //everything that deals with mini batches
		int mb_start = 0, mb_stop = mb_size, mb_count = setSize/mb_size; //more mini batches
		
		//GET first round of INPUTS HERE
		Scanner s = new Scanner(System.in);
		
		System.out.println("(1) Train network? (y/n) "); //ask to train data
		String s1 = s.nextLine();
		
		if (s1.equals("exit")) System.exit(0);
		if (s1.equals("y")) Train = true;
		if (Train){ //settings for training
			setSize = 60000;
			filePath = "mnist_train.csv";
		}
		
		System.out.println("(2) Load saved weights and biases? (y/n) "); //ask to load weights data
		s1 = s.nextLine();
		if (s1.equals("exit")) System.exit(0);
		if (s1.equals("y")) LoadSaved = true;
		if (LoadSaved){
			wbPath = "saved_WB.csv";
		}
		
		if (Train || LoadSaved){
			System.out.println("(3) Test Training Accuracy? (y/n) "); //ask to run training file once
			s1 = s.nextLine();
			if (s1.equals("exit")) System.exit(0);
			if (s1.equals("y")) TrainAccuracy = true;
			if (TrainAccuracy){
				setSize = 60000;
				filePath = "mnist_train.csv";
				max_epoch = 1;
			}
			
			if (!TrainAccuracy){
				System.out.println("(4) Test Testing Accuracy? (y/n) "); //ask to run testing file once
				s1 = s.nextLine();
				if (s1.equals("exit")) System.exit(0);
				if (s1.equals("y")) TestAccuracy = true;
				if (TestAccuracy){
					setSize = 10000;
					filePath = "mnist_test.csv";
					max_epoch = 1;
				}
			}
			
			System.out.println("(5) Show all images? (y/n) "); //ask to show all images
			s1 = s.nextLine();
			if (s1.equals("exit")) System.exit(0);
			if (s1.equals("y")) showImg = true;
			
			if (!showImg){
				System.out.println("(6) Show wrong images? (y/n) "); //ask show wrong images
				s1 = s.nextLine();
				if (s1.equals("exit")) System.exit(0);
				if (s1.equals("y")) showWrong = true;
			}
		}			
		
		//values for expected matricies that will be used
		double Y_Vals[][] = new double[setSize][1], Y_Expected[][][] = new double[setSize][finalLayerSize][1]; //Vals are actual number, Expected are vectors
		double A0[][][] = new double[setSize][imgSize][1], A1[][][] = new double[setSize][hiddenLayerSize][1], A2[][][] = new double[setSize][finalLayerSize][1];//make empty activation layers (use A2 as last Final result for end of epoch)
		double originalA[][] = new double[setSize][imgSize]; // save original values for images
		double W1[][] = new double[imgSize][hiddenLayerSize], W2[][] = new double[hiddenLayerSize][finalLayerSize]; //make empty weights
		double B1[][] = new double[hiddenLayerSize][1], B2[][] = new double[finalLayerSize][1]; //make empty biases
		double biasGrad1[][][] = new double[mb_size][hiddenLayerSize][1], biasGrad2[][][] = new double[mb_size][finalLayerSize][1];
		double weightGrad1[][][] = new double[mb_size][hiddenLayerSize][imgSize], weightGrad2[][][] = new double[mb_size][finalLayerSize][hiddenLayerSize];
		double weights[][][] = {W1, W2}, bias[][][] = {B1, B2};
		
		int CorrectCount[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TotalCount[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}; //make a count of each correct and total value
		int currentGuess = 0;
		
		//inputs for using new or saved weights, and test or train (if test: max_epoch=1)
		try (BufferedReader br = new BufferedReader(new FileReader(wbPath))) { //try to get csv of weights and biases
			int spot = 1;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(","); // Make each line a string
				
				//first line is W1
				if (spot == 1){
					int csvIndex = 0;
					for (int i=0; i<imgSize; i++){
						for (int j=0; j<hiddenLayerSize; j++){
							W1[i][j] = (Double.valueOf(values[csvIndex])); //conversion is from 'https://www.geeksforgeeks.org/java/convert-string-to-double-in-java'
							csvIndex++;
						}
					}
				}
				
				//second line is W2
				else if (spot == 2){
					int csvIndex = 0;
					for (int i=0; i<hiddenLayerSize; i++){
						for (int j=0; j<finalLayerSize; j++){
							W2[i][j] = (Double.valueOf(values[csvIndex]));
							csvIndex++;
						}
					}
				}
				
				//thrid line is B1
				else if (spot == 3){
					for (int i=0; i<hiddenLayerSize; i++){
						B1[i][0] = (Double.valueOf(values[i]));
					}
				}
					
				//fourth line is B2
				else if (spot == 4){
					for (int i=0; i<finalLayerSize; i++){
						B2[i][0] = (Double.valueOf(values[i]));
					}
				}
				
				spot++; //keep track of which line we are on
            }			

        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            e.printStackTrace();
        }
		
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) { //try to get csv A0 data
			int spot = 0;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(","); // Split by comma
				Y_Vals[spot][0] = Double.valueOf(values[0]);	//get original value
				for (int i=0; i<imgSize; i++){
					A0[spot][i][0] = (Double.valueOf(values[i+1])/255.0); //get input matrix in terms of 255
					originalA[spot][i] = (Double.valueOf(values[i+1])/255.0);
				}
				Y_Expected[spot] = makeExpected(Y_Vals[spot][0]); //get expected matrix
				spot++;
            }			

        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            e.printStackTrace();
        }

		while (epoch <= max_epoch){ //iterate up to max epoch
			for (int q=0; q<mb_count; q++){ //iterate through each mini batch
				for (int u=mb_start; u < mb_stop; u++){ //iterate through each input in a mini batch
					int batch_spot = 0; //use batchspot bc we only need to remember 'mb_size' biases and weights at a time. only for W/B
					
					/*----------------------- Forwards Passes -----------------------*/
					//get Z value of layer 1
					double Z[][] = passForward(transpose(W1), A0[u], B1); //transpose W1 bc im dumb and dont want to rebuild it
					if (DEBUG2) System.out.println("-------------------Zu["+ u + "]-------------------");
					if (DEBUG2) printMatrix(Z);
					A1[u] = sigmoid(Z); //set activation layer 1
					if (DEBUG2) System.out.println("-------------------Au["+ u + "]-------------------");
					if (DEBUG2) printMatrix(A1[u]);
					Z = passForward(transpose(W2), A1[u], B2); //i am manually tracking the layers rn
					A2[u] = sigmoid(Z); //set activation layer 2
					
					/*----------------------- Backwards Passes -----------------------*/
					biasGrad2[batch_spot] = errorFinal(A2[u], Y_Expected[u]);
					biasGrad1[batch_spot] = errorHidden(transpose(W2), A1[u], biasGrad2[batch_spot]);
					
					weightGrad1[batch_spot] = gradWeight(A0[u], biasGrad1[batch_spot]);
					weightGrad2[batch_spot] = gradWeight(A1[u], biasGrad2[batch_spot]);
					
					batch_spot++;
				}
				
				/*----------------------- Update Weight 2 -----------------------*/
				for (int rows=0; rows<W2.length; rows++){ // every row of W2
					for (int cols=0; cols<W2[0].length; cols++){ //every column of W2
					double sumWeight = 0.0;
						for (int batch_spot=0; batch_spot<mb_size; batch_spot++){ //every value in the mb to get sum of weights
									sumWeight += weightGrad2[batch_spot][cols][rows]; //invert rows and cols bc i was being dumb
						}
								
						W2[rows][cols] = W2[rows][cols] - ((lr/mb_size)*sumWeight); //update each value of W2
					}
				}
				
				/*----------------------- Update Weight 1 -----------------------*/
				for (int rows=0; rows<W1.length; rows++){ // every row of W2
					for (int cols=0; cols<W1[0].length; cols++){ //every column of W2
					double sumWeight = 0.0;
						for (int batch_spot=0; batch_spot<mb_size; batch_spot++){ //every value in the mb to get sum of weights
									sumWeight += weightGrad1[batch_spot][cols][rows]; //invert rows and cols bc i was being dumb
						}
								
						W1[rows][cols] = W1[rows][cols] - ((lr/mb_size)*sumWeight); //update each value of W2
					}
				}
				
				/*----------------------- Update Biases 2 -----------------------*/
				for (int rows=0; rows<B2.length; rows++){ // every row of B2
					for (int cols=0; cols<B2[0].length; cols++){ //every column of B2
					double sumBias = 0.0;
						for (int batch_spot=0; batch_spot<mb_size; batch_spot++){ //every value in the mb to get sum of weights
									sumBias += biasGrad2[batch_spot][rows][cols];
						}
								
						B2[rows][cols] = B2[rows][cols] - ((lr/mb_size)*sumBias); //update each value of B2
					}
				}
				
				/*----------------------- Update Biases 1 -----------------------*/
				for (int rows=0; rows<B1.length; rows++){ // every row of B1
					for (int cols=0; cols<B1[0].length; cols++){ //every column of B1
					double sumBias = 0.0;
						for (int batch_spot=0; batch_spot<mb_size; batch_spot++){ //every value in the mb to get sum of weights
									sumBias += biasGrad1[batch_spot][rows][cols];
						}
								
						B1[rows][cols] = B1[rows][cols] - ((lr/mb_size)*sumBias); //update each value of B1
					}
				}
				
				
				mb_start += mb_size; //move by the size of the mini batch
				mb_stop += mb_size;
			}
				
			mb_start = 0; //reset mini batch position
			mb_stop = mb_size;
			
			
			if (Train){ //possibly report data at current epoch
				System.out.println("Epoch: " + epoch);
				printAccuracy(A2, Y_Vals);
			}
			
			epoch++;
		}
		
		//show final results for images
		if (showImg){
			for (int i=0; i<setSize; i++) {
				printImg(originalA[i], imgWidth, i+1, Y_Vals[i][0], hotGuess(A2[i])); //show all images
				System.out.println("(5) Enter 1 to continue, anything else to end img analysis"); //ask to save weights and bias
				s1 = s.nextLine();
				if (s1.equals("exit")) System.exit(0);
				if (s1.equals("1")) i=i;
				else break;
			}
		}
		
		if (showWrong) { //show all wrong images
			for (int i=0; i<setSize; i++){
				if ((int)Y_Vals[i][0] != hotGuess(A2[i])) {
					printImg(originalA[i], imgWidth, i+1, Y_Vals[i][0], hotGuess(A2[i]));
					System.out.println("(6) Enter 1 to continue, anything else to end img analysis"); //ask to save weights and bias
					s1 = s.nextLine();
					if (s1.equals("exit")) System.exit(0);
					if (s1.equals("1")) i=i;
					else break;
				}
			}
		}
		
		//after all of this, we should have the values
		if (TrainAccuracy || TestAccuracy){
			printAccuracy(A2, Y_Vals);
		}
		
		System.out.println("(7) Save network? (y/n) "); //ask to save weights and bias
		s1 = s.nextLine();
		if (s1.equals("exit")) System.exit(0);
		if (s1.equals("y")) saveMatrixToCsv(W1, W2, B1, B2);
		
		/* Test some stuff
		int mark = 310; //stops working at exactly 100
		//System.out.println("");
		//System.out.println("Expected");
		//printMatrix(Y_Expected[501]);
		//System.out.println("-------------------A1-------------------");
		//printMatrix(A1[501]);
		//System.out.println("-------------------A2-------------------");
		//printMatrix(A2[501]);
		//System.out.println("Hotguess:");
		//System.out.println(hotGuess(A2[501]));
		//System.out.println(Y_finals.get(0).get(0));
		//System.out.println(Y_Vals[mark][0]);
		//printImg(originalA[mark], imgWidth, mark, Y_Vals[mark][0], hotGuess(A2[mark]));
		//printVector(A0[mark]);
		//printMatrix(VectorToMatrix(A0[70]));
		//printVector(Y_Expected[mark]);
		//printMatrix(VectorToMatrix(Y_Expected[mark]));
		//printMatrix(W2);
		*/
		
		System.out.println("Done");
    }
}