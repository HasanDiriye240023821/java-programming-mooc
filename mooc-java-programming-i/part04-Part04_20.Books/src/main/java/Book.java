/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author hasan
 */
public class Book {
    private String name;
    private int pages;
    private int publicationYear;
    
    public Book(String name, int pages, int year) {
        this.name = name;
        this.pages = pages;
        this.publicationYear = year;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String toString() {
        return this.name + ", " + this.pages + " pages, " + this.publicationYear;
    }
}
