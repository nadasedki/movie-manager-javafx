package entities;

public class Note {

private int note;
private String id_note ;

public int getNotee() {
	return note;
}
public void setNote(int note) {
	this.note = note;
}
public String getId_note() {
	return id_note;
}
public void setId_note(String id_note) {
	this.id_note= id_note;
}
public Note(String id_utilisateur, int note, String id_note) {
	super();
	
	this.note = note;
	this.id_note= id_note;
}
public Note() {
	super();
}


}
