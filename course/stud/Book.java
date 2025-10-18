package stud;

public class Book {
    public String title;
    public int year;
    public int countpage;
    public String author;

    public int getcountpage(){
        return countpage;
    };

    

    @Override
    public int hashCode() {
        int result = title == null ? 0 : title.hashCode();
        result = 31 * result + (author == null ? 0 : author.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book other = (Book) obj;
        return 
        title.equals(other.title) &&
        author.equals(other.author);
    }

    

    public String toString() {
        return title + " " + year + " " + countpage + " " + author;
    }
}