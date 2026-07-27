package amrita_sem2;

import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PostFix {
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in); // read input from terminal
		//use stack class in java
		Stack<Integer> Stk = new Stack<Integer>();
		String expr = sc.nextLine(); //reads entire line
		
		//traverse through each character of the expr
		
		StringTokenizer s = new StringTokenizer(expr); 
		
		String characters;
		Pattern p = Pattern.compile("[0-9]+");//regex to check operand
		Matcher m;
		while(s.hasMoreTokens()) { //it iterates through whole words or groups of characters (called tokens) separated by spaces.
			characters=s.nextToken(); //it grabs the next token from s and assigns it to the characters variable
			m = p.matcher(characters);
			
			//check current character is an operand
			if (m.matches()) {
				Stk.push(Integer.valueOf(characters)); //character is in string form , need to convert into numerical value
			
				
			}else {
				//if character is operator
				Integer op2=Stk.pop();
				Integer op1=Stk.pop();
				Integer result;
				
				switch(characters) {
				
				case "+":
					result = op1.intValue()+ op2.intValue();
					Stk.push(result);break;
				case "-":
					result = op1.intValue()- op2.intValue();
					Stk.push(result);break;
				case "*":
					result = op1.intValue()* op2.intValue();
					Stk.push(result);break;
				case "/":
					result = op1.intValue()/ op2.intValue();
					Stk.push(result);break;
				
				}
				
				}
			}
		
		System.out.println(Stk.pop().intValue());
		}
		

}
