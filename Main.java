package org.roehampton.sd3.examples;
public class Main
{
    public static void main (String [] args)
    {
        //Constructing dog objects
        org.roehampton.sd3.examples.Dog d1 = new org.roehampton.sd3.examples.Dog( "German Shephard", " Fido", "Black");
        org.roehampton.sd3.examples.Dog d2 = new org.roehampton.sd3.examples.Dog("Poodie", "Curly", "White");
        org.roehampton.sd3.examples.Dog d3 = new org.roehampton.sd3.examples.Dog("Whippet", "Speedy", "Brown");

        //Print the bark
        System.out.println(d1.bark());
        System.out.println(d2.bark());
        System.out.println(d3.bark());

        //Print the size
        System.out.println(d1.size());
        System.out.println(d2.size());
        System.out.println(d3.size());

        //Print the nickname
        System.out.println(d1.nickname());
        System.out.println(d2.nickname());
        System.out.println(d3.nickname());
    }
}
