package u03_verketteteListe;

public interface VerketteListe
{
    public void init();
    public void insertFirst(String value);
    public void insertLast(String value);
    public void insertAt(String value, int i);
    public String getFirst();
    public String getLast();
    public void removeFirst();
    public void removeLast();
    public int Size();
    public boolean isEmpty();
}
