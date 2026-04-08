import java.io.*;
import java.util.*;

public class NoteManager {
    private List<Note> notes = new ArrayList<>();
    private final String FILE_NAME = "notes.dat";


    public void addNote(String title, String content) {
        notes.add(new Note(title, content));
        System.out.println("Note added successfully!");
    }

    
    public void viewNotes() {
        if (notes.isEmpty()) {
            System.out.println("No notes available.");
            return;
        }

        for (int i = 0; i < notes.size(); i++) {
            System.out.println("\nNote #" + (i + 1));
            notes.get(i).display();
        }
    }


    public void searchNote(String keyword) {
        boolean found = false;

        for (Note note : notes) {
            if (note.getTitle().contains(keyword) || note.getContent().contains(keyword)) {
                note.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching notes found.");
        }
    }

    
    public void deleteNote(int index) {
        if (index < 0 || index >= notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }

        notes.remove(index);
        System.out.println("Note deleted successfully!");
    }

    
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(notes);
            System.out.println("Notes saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving notes.");
        }
    }

    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            notes = (List<Note>) ois.readObject();
            System.out.println("Notes loaded successfully.");
        } catch (Exception e) {
            System.out.println("No previous notes found.");
        }
    }
}
