
package model;

public class vetelkedoModell {
    private String eleres;
    private int id;
    private int prize;

    public vetelkedoModell(String eleres, int id, int prize) {
        this.eleres = eleres;
        this.id = id;
        this.prize = prize;
    }
    
    public void setEleres(String eleres) {
        this.eleres = eleres;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPrize(int prize) {
        this.prize = prize;
    }

    public String getEleres() {
        return eleres;
    }

    public int getId() {
        return id;
    }

    public int getPrize() {
        return prize;
    }
}
