package stud;

import java.util.ArrayList;

public class Student {
    public String name;
    public String surname;
    public ArrayList<Book> books;

    public String getName() {
        return name + " " + surname;
    }
    public ArrayList<Book> getBooks() {
        return books;
    }
    public String toString(){
        return name + " " + surname;
    }

}