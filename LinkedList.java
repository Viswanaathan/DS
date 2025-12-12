package Test4;

class Song {
    String name;
    Song next;
    Song prev;
    Song(String name, Song next, Song prev) {
        this.name = name;
        this.next = next;
        this.prev = prev;
    }
}

public class LinkedList {
    Song head, tail, current;
    void addSong(String name) {
        if (contains(name)) {
            System.out.println("Duplicate song ignored: " + name);
            return;
        }
        Song newSong = new Song(name, null, null);
        if (head == null) {
            head = tail = current = newSong;
        } else {
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }
    }
    boolean contains(String uname) {
        Song temp = head;
        while (temp != null) {
            if (temp.name.equals(uname)) return true;
            temp = temp.next;
        }
        return false;
    }
    void removeSong(String name) {
        Song temp = head;
        while (temp != null) {
            if (temp.name.equals(name)) {
                if (temp.prev != null) temp.prev.next = temp.next;
                else head = temp.next;
                if (temp.next != null) temp.next.prev = temp.prev;
                else tail = temp.prev;
                if (current == temp) current = head;
                return;
            }
            temp = temp.next;
        }
        System.out.println("Playlist has no songs to remove, please add songs first");
    }
    void playNext() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.name);
        } else {
            System.out.println("No next song.");
        }
    }
    void playPrev() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.name);
        } else {
            System.out.println("No previous song.");
        }
    }
    public static void main(String[] args) {
        LinkedList playlist = new LinkedList();
        playlist.addSong("A");
        playlist.addSong("B");
        playlist.addSong("B");
        playlist.addSong("C");
        playlist.addSong("D");  
        playlist.playNext();
        playlist.playNext();
        playlist.playPrev();
        playlist.removeSong("B");
        playlist.playPrev();
    }
}