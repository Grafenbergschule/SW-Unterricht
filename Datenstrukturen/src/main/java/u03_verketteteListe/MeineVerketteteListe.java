package u03_verketteteListe;

public class MeineVerketteteListe implements VerketteListe
{
    private int size;
    private Element head;
    private Element tail;

    public void init()
    {
        Element head = new Element();
        head.setNext(null);
        tail = null;
        tail.setNext(null);
    }

    public void insertFirst(String value)
    {
        Element el = new Element(value);
        el.setNext(head.getNext());
        head.setNext(el);
    }

    public void insertLast(String value)
    {
        Element el = new Element(value);
        tail.setNext(el);
        tail = el;
        tail.setNext(null);
    }

    public void insertAt(String value, int i)
    {
        Element el = new Element(value);
        Element insertAfterEl = head;
        for (int j=0; j<i; j++)
        {
            insertAfterEl=insertAfterEl.getNext();
        }
        el.setNext(insertAfterEl.getNext());
        insertAfterEl.setNext(el);
    }

    public String getFirst()
    {
        return head.getValue();
    }

    public String getLast()
    {
        return tail.getValue();
    }

    public void removeFirst()
    {
        head.getNext().setNext(null);
        head.setNext(head.getNext().getNext());
    }

    public void removeLast()
    {
        Element removeAfterEl = head;
        for (int j=0; j<(Size()-1); j++)
        {
            removeAfterEl=removeAfterEl.getNext();
        }
        removeAfterEl.setNext(null);
        tail = removeAfterEl;
    }

    public int Size()
    {
        int size = 0;
        Element el = head;

        while(el.getNext() != null)
        {
            el = el.getNext();
            size++;
        }
        return size;
    }

    public boolean isEmpty()
    {
        if (head.getNext() == null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public String toString()
    {
        Element el = new Element(); 
        String output = "";
        for (int i=0; i<Size(); i++)
        {
            el = el.getNext(); 
            output = output + "\n" + el.getValue(); 
        }
        return output;
    }
}
