package stud;

import java.util.ArrayList;
import java.util.Optional;

public class StreamWork {
   
    @SuppressWarnings("null")
    public static void main(String[] args) {
       ArrayList<Student> students = new ArrayList<Student>();
       for (int i = 0; i < 100; i++) {
            Student student = new Student();
            student.name = "Name" + i;
            student.surname = "Surname" + i;
            student.books = new ArrayList<Book>();
            for (int j = 1; j < 20; j++) {
                Book book = new Book();
                book.title = "Title" + j;
                book.author = "Author" + j;
                book.year = j + 1995 ;
                book.countpage = j * 100; 
                student.books.add(book);
           }
           students.add(student);
       }


      Optional opt = students.stream().peek(x -> System.out.println(x))
        .flatMap(student -> student.getBooks().stream())
        .sorted((book1, book2) -> book1.countpage - book2.countpage)
        .distinct()
        .filter(x -> x.year > 2000)
        .limit(3)
        .map(x -> x.year)
        .findFirst();


        
        System.err.println(opt.isEmpty() ? "Not found" : opt.get());
    
    }
    
}


