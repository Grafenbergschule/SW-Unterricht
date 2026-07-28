package u02_dynamischer_Stapel;

public class DynamischerStapel implements Stapel{

    private Element tos;

    public DynamischerStapel()
    {
        tos = null;
    }

    public String toString() {
        Element zaehler = tos;
        String result = "";
        while (zaehler!=null)
        {
            result = result + String.valueOf(zaehler.getValue()) +  "  ";
            zaehler = zaehler.getNext();
        }
        return result;
    }

    @Override
    public void init()
    {

    }

    @Override
    public void push(int value)
    {
        Element el = new Element(value);
        el.setNext(tos);
        tos = el;
    }

    @Override
    public void pop()
    {
        tos = tos.getNext();
    }

    @Override
    public int top()
    {
        return tos.getValue();
    }

    @Override
    public boolean empty()
    {
        if (tos == null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
