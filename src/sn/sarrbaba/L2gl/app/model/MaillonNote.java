package sn.sarrbaba.L2gl.app.model;

public class MaillonNote {
    private Note note;
    private MaillonNote suivant;
    
    public MaillonNote(Note note) {
        this.note = note;
        this.suivant = null;
    }
    
    public Note getNote() {
        return note;
    }
    
    public MaillonNote getSuivant() {
        return suivant;
    }
    
    public void setSuivant(MaillonNote suivant) {
        this.suivant = suivant;
    }
}