package org.roehampton.sd3.examples;

public class Dog {
    // Properties
    private String breed;
    private String name;
    private String colour;

    //Constructor
    public Dog(String breed, String name, String colour) {
        this.breed = breed;
        this.name = name;
        this.colour = colour;
    }

    //Method
    public String bark() {
        if (this.breed == "German Shephard") {
            return "woof woof";
        }
        if (this.breed == "Poodie") {
            return "yap yap";
        } else return "arf arf";
    }

    public String size() {
        if (this.breed == "German Shephard")
        {
            return "big";
        }
        if (this.breed == "Poodie")
        {
            return "small";
        }
        else return "medium";
    }

    public String nickname()
    {
        if(this.colour == "Black")
        {
            return "Kalu";
        }
        if(this.colour == "Brown")
        {
            return "Brownie";
        }
        else return"Doggy";
    }
}
