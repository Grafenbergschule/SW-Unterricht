package u02_dynamischer_Stapel;

import util.Eingabe;

public class StapelTest
{
    public static void main(String[] args)
    {
        DynamischerStapel myStapel = new DynamischerStapel();
        int groesse = Eingabe.readInt("Stapelgroeße?:");

        System.out.print("Ist der Stapel leer? ");
        System.out.println(myStapel.empty());

        System.out.println("Elemente einlesen:");
        for (int i=0; i<groesse; i++)
        {
            myStapel.push(Eingabe.readInt(""));
        }

        System.out.println("Ausgabe Stapel:");
        System.out.print("oben->" + myStapel);

        System.out.print("Ist der Stapel leer? ");
        System.out.println(myStapel.empty());

        int zaehler = 1;
        while(myStapel.empty() != true)
        {
            System.out.println(zaehler + ") oben -> " + myStapel);
            myStapel.pop();
            zaehler++;
        }

        System.out.print("Ist der Stapel leer? ");
        System.out.println(myStapel.empty());


    }
}
