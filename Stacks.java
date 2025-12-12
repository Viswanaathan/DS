package Test5;
import java.util.Scanner;
import java.util.Stack;
public class Stacks 
{
	static Stack<String> Doc=new Stack<>();
	static Stack<String> Undo=new Stack<>();
	static Stack<String> Redo=new Stack<>();
	static String op;
	static int operation=0;
	static void insert(String text)
	{
		Doc.push(text);
		Undo.push("Inserted the text : "+text);
		Redo.clear();
		operation++;
	}
	static void delete(int k)
	{
		int len=Doc.size();
		if(len<k) {
			System.out.println("Not enough elements in the doc to delete");
		}else {
			op=Doc.pop();
			Undo.push("Deleted the text : "+op);
		}
		operation++;
	}
	static void undo()
	{
		if(Undo.empty())
		{
			System.out.println("No operations already done do operations first and then undo");
		}else {
			System.out.println(op=Undo.pop());
			Redo.push(op);
		}
		operation--;
	}
	static void redo()
	{
		if(Redo.empty())
		{
			System.out.println("Redo operation can't be performed please undo first to use redo operation");
		}else {
			System.out.println(op=Redo.pop());
			Undo.push(op);
		}
		operation++;
	}
	public static void main(String[] args) 
	{
		insert("Hello");
		insert("World");
		System.out.println(Doc);
		delete(1);
		System.out.println(Doc);
		undo();
		redo();
		System.out.println("Operations performed : "+operation);
	}
}
