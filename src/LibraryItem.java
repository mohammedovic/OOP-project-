public abstract class LibraryItem {

    private String title;
    private int publishYear , ID;
    private boolean available;


    public LibraryItem(String title , int publishYear , int ID)
    {
        this.title = title;
        this.publishYear = publishYear;
        this.available = true;
        this.ID = ID;
    }

    public void setTitle(String t)
    {

        title = t;
    }
    public void setPublishYear(int py)
    {
        publishYear = py;
    }
    public void setAvailable(boolean a)
    {
        available = a;
    }
    public void setID(int id)
    {
        if(id <= 0) System.out.println("Invalid ID");
        else{
            ID = id;
        }
    }

    public String getTitle()
    {
        return title;
    }
    public int getPublishYear()
    {
        return publishYear;
    }
    public boolean getAvailable()
    {
        return available;
    }

    public int getID()
    {
        return ID;
    }

    public abstract boolean isBorrow();
    public abstract String  getDetails();

    public abstract double calcFee(int dayslate);
}
