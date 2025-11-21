package datatypes.practice;

public class StackNode<T> {
	private Node<T> topNode = null;
	private int size = 0;
	

		public T push(T el) {
		topNode = new Node<T>(el, topNode);
		size++;
		return el;
	}
	
	public T top() throws IllegalStateException {
		if(isEmpty())
			throw new IllegalStateException();
		else
			return topNode.getElement();
	}
	
	public T pop() {
		T el = topNode.getElement();
		
		topNode = topNode.getNext();
		return el;
	}
	
	public boolean isEmpty() {
		return size == 0;
	}

}
