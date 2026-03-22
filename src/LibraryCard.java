public class LibraryCard extends Book implements Comparable<LibraryCard>{
int copies;
    LibraryCard(String name, String author, String publisher, int copies) {
        super(name, author, publisher);
        this.copies=copies;
    }

    @Override
    public int compareTo(LibraryCard o) {
        return Integer.compare(this.copies,o.copies);
    }
    @Override
    public String toString(){
        return " Numele: "+name+
                " Autor: "+author+
                " Publisher: "+publisher+
                " Nr exemplare: "+copies;
    }
}
