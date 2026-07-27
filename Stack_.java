package amrita_sem2;

class Stack_info{
	int Stk[]; //declare an array
	int top;
	int size;
	
	// constructor
	 
	Stack_info(int s){ //s is the size of stack
		Stk = new int[s];
		size = s;
		top = -1;
		
	}
	
	// push is the method used to add new items to the top
	void push(int num) { // noting to return 
		if (top == size-1) {
			System.out.println("Stack over flow"); 
		}else {
			Stk[++top] = num; //increment the top by 1 and add new item to the top
		}
	}
	
	//pop used to remove an item from stack , LIFO ie item in with index of top
	
	int pop() { //will return new top or -1 
		
		if (top == -1) {
			System.out.println("Stack is empty");
			return -1;
		}else {
			return Stk[top--];
		}
	}
	
	//peek to view the item at top
	
	int peek() {
		
		if(top == -1) {
			System.out.println("No Peek! Stack is Empty....");
			return -1;
		}else {
			return Stk[top];
		}
	}
	
	// Check whether the stack is empty or not
	
	boolean IsEmpty(){
		return top == -1;
		
	}
	
}


public class Stack_ {
	public static void main(String[] args) {
		Stack_info s1 = new Stack_info(5); //5 is the size we pass in constructor
		s1.push(0);
		s1.push(2);
		s1.push(10);
		s1.push(11);
		s1.push(0);
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		System.out.println(s1.pop());
		
	}

}
