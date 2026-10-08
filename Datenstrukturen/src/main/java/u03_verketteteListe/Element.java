package u03_verketteteListe;

public class Element
{
    private String value;
    private Element next;

    public Element(String value)
    {
        this.value = value;
        this.next = null;
    }

    public Element()
    {
    }

    public Element getNext()
    {
        return next;
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    public void setNext(Element next)
    {
        this.next = next;
    }

    public String toString()
    {
        return value;
    }
}
