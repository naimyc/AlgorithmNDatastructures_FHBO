package datatypes.practice;

public interface QueueADT<T> {
	T enqueue(T el);
	T dequeue();
	T fronT();
	boolean isEmpty();
}
