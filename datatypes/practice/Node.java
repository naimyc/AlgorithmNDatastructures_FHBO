package datatypes.practice;

public class Node<T> {

	private T element;
	private Node<T> next;
	
	
	public Node(T element, Node<T> next) {
		super();
		this.element = element;
		this.next = next;
	}


	public T getElement() {
		return element;
	}


	public Node<T> getNext() {
		return next;
	}

	

}
