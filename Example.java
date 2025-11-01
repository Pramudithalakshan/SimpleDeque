class Example{
	public static void main(String args[]){
	 Deque deque = new Deque();
	 deque.addFront(100);
	 deque.addLast(200);
	 deque.addLast(300);
	 deque.printDeque();
	 deque.removeFront();
	 deque.printDeque();	
	 deque.removeLast();
	 deque.printDeque();
	 deque.removeLast();
	 deque.printDeque();
	}
}

class Deque{
   private Node front;
   private Node rear;
   
   private class Node{
	   private Node next;
	   private int data;
	   
	   Node(int data){
		   this.data = data;
		   }
   }
   
   public void addFront(int data){
	   Node node = new Node(data);
	   if(rear==null){
		   front=node;
	   }else{
		  Node temp = front;
		  front=node;
		  node.next=temp;
	   }
   }
   
   public void addLast(int data){
	Node node = new Node(data);
	Node temp = front;
	
	if(front==null){
	  front=node;
	}else{
     while (temp.next!=null){ 
		 temp=temp.next;		 
	 }
	 temp.next=node;
	 
	}
   }
   
   public void printDeque(){
	Node temp = front;
	if(front==null){
	System.out.print("[]");
	}else{
	System.out.print("[");
	while (temp!=null){
	    System.out.print(temp.data+", ");
		temp = temp.next;
	}   
		System.out.println("\b\b]");
	}

   }
   
   public void removeFront(){
	Node temp = front;
	front = temp.next;
   }
   
   public void removeLast(){
	 Node temp = front;
	 if(temp.next==null){
	  front = null;
	 }else{
	 while (temp.next.next!=null){
		temp = temp.next; 
	 }
   }	 
	 temp.next=null;
   }
}
