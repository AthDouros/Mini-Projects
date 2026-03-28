public class Book {
    private String title;
    private int year;

    public Book(int y, String b){
        this.title = b;
        this.year = y;
    }

        public void setYear(int year){
            this.year = year;
        }

        public void setTitle(String book){
            this.title = book;
        }

        public int getYear(){
            return this.year;
        }
        public String getTitle(){
            return this.title;
        }

        public String toString(){
            return (this.title + "\n" + this.year + "\n");
        }



}
