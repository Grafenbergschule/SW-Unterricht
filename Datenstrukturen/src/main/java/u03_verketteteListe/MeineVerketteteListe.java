package u03_verketteteListe;

public class MeineVerketteteListe implements VerketteListe
{
    private int size;
    private Element head;
    private Element tail;

    public MeineVerketteteListe()
    {
        this.head = null;
        this.tail = null;
    }

    public void insertFirst(String value)
    {
        Element el = new Element(value);
        if (isEmpty() == true)
        {
            head = el;
            tail = el;
        }
        else
        {
            el.setNext(head.getNext());
            head.setNext(el);
        }
        size++;
    }

    public void insertLast(String value)
    {
        Element el = new Element(value);
        if (isEmpty() == true)
        {
            head = el;
            tail = el;
        }
        else
        {
            el.setNext(null);
            tail.setNext(el);
            tail = el;
        }
        size++;
    }

    public void insertAt(String value, int i)
    {
        Element el = new Element(value);
        if (isEmpty() == true)
        {
            head = el;
            tail = el;
        }
        else
        {
            Element insertAfterEl = head;
            for (int j=0; j<i; j++)
            {
                insertAfterEl=insertAfterEl.getNext();
            }
            el.setNext(insertAfterEl.getNext());
            insertAfterEl.setNext(el);
        }
        size++;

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
        size--;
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
        size--;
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
        this.size = size;
        return this.size;
    }

    public boolean isEmpty()
    {
        if (head == null)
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
        Element el = head;
        String output = "";
        while (el != null)
        {
            output = output + "\n" + el.getValue();
            el = el.getNext();
        }
        return output;
    }
}
