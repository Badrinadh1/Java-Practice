package fundamentals;

public class Library {
	
	static String libraryname="overlandpark";
	
	String bookTitle;
	String author;
	
	

	public static void main(String[] args) {
		Library l=new Library();
		l.bookTitle="notebookLLM";
		l.author="google";
		Library l1=new Library();
		l1.bookTitle=" applebook";
		l1.author="apple";
		System.out.println("The first library: "+libraryname+" booktitle: "+ l.bookTitle +" author: " +l.author);
		libraryname="kansas";
		System.out.println("The Second library: "+libraryname+" booktitle:  "+ l1.bookTitle +" author: " +l1.author);
		
		


	}

}
