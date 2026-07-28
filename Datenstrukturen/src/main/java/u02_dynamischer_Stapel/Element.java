package u02_dynamischer_Stapel;

public class Element {

    private int value;
    private Element next;

    public Element(int value)
    {
        this.value = value;
    }

    public Element getNext()
    {
        return next;
    }

    public void setNext(Element next)
    {
        this.next = next;
    }

    public int getValue()
    {
        return value;
    }

    public void setValue(int value)
    {
        this.value = value;
    }

    public String toString()
    {
        return String.valueOf(value);
    }
}
