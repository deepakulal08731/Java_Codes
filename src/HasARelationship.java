package com.gqt.AdvanceJava.ioprgs;

class Heart {
    double weight;
    double valves;

    public Heart(double weight, double valves) {
        super();
        this.weight = weight;
        this.valves = valves;
    }

    public double getWeight() {
        return weight;
    }

    public double getValves() {
        return valves;
    }
}

class Brain {
    double weight;
    int division;

    public Brain(double weight, int division) {
        super();
        this.weight = weight;
        this.division = division;
    }

    public double getWeight() {
        return weight;
    }

    public int getDivision() {
        return division;
    }
}

class Book {
    String author;
    int cost;

    public Book(String author, int cost) {
        super();
        this.author = author;
        this.cost = cost;
    }

    public String getAuthor() {
        return author;
    }

    public int getCost() {
        return cost;
    }
}

class Mobile {
    String name;
    int cost;

    public Mobile(String name, int cost) {
        super();
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }
}

class Student {

    // Composition (Student owns Heart & Brain)
    Heart ht = new Heart(2.5, 3.6);
    Brain bn = new Brain(3.5, 4);

    // Aggregation
    void hasBook(Book b) {
        System.out.println(b.getAuthor());
        System.out.println(b.getCost());
    }

    void hasMobile(Mobile m) {
        System.out.println(m.getName());
        System.out.println(m.getCost());
    }
}

public class HasARelationship {

    public static void main(String[] args) {

        Student s = new Student();

        Book b = new Book("ABC", 6000);
        Mobile m = new Mobile("Vivo", 10000);

        // Composition objects
        System.out.println("---- Heart ----");
        System.out.println(s.ht.getWeight());
        System.out.println(s.ht.getValves());

        System.out.println("---- Brain ----");
        System.out.println(s.bn.getWeight());
        System.out.println(s.bn.getDivision());

        // Aggregation objects
        System.out.println("---- Book ----");
        s.hasBook(b);

        System.out.println("---- Mobile ----");
        s.hasMobile(m);

        // NullPointer example
        s.ht = null;

        // This will throw NullPointerException
        // System.out.println(s.ht.getWeight());
    }
}

