package umg.edu.gt;

import umg.edu.gt.data_structure.queue.manual.QueueLinked;

public class PriorityPlaylist {

    private QueueLinked<Song> highPriority;
    private QueueLinked<Song> normalPriority;

    private int totalSongsPlayed;
    private int totalTimePlayed;

    public PriorityPlaylist() {
        highPriority = new QueueLinked<>();
        normalPriority = new QueueLinked<>();
        totalSongsPlayed = 0;
        totalTimePlayed = 0;
    }

    public void enqueue(Song song) {

        if (song.getPriority() == 1) {
            highPriority.enqueue(song);
        } else {
            normalPriority.enqueue(song);
        }
    }

    public void addNext(Song song) {

        QueueLinked<Song> tempQueue = new QueueLinked<>();

        if (song.getPriority() == 1) {

            tempQueue.enqueue(song);

            while (!highPriority.isEmpty()) {
                tempQueue.enqueue(highPriority.dequeue());
            }

            highPriority = tempQueue;

        } else {

            tempQueue.enqueue(song);

            while (!normalPriority.isEmpty()) {
                tempQueue.enqueue(normalPriority.dequeue());
            }

            normalPriority = tempQueue;
        }
    }

    public Song dequeue() {

        Song song = null;

        if (!highPriority.isEmpty()) {
            song = highPriority.dequeue();
        } else if (!normalPriority.isEmpty()) {
            song = normalPriority.dequeue();
        }

        if (song != null) {
            totalSongsPlayed++;
            totalTimePlayed += song.getDuration();
        }

        return song;
    }

    public boolean isEmpty() {
        return highPriority.isEmpty() && normalPriority.isEmpty();
    }

    public int getTotalSongsPlayed() {
        return totalSongsPlayed;
    }

    public int getTotalTimePlayed() {
        return totalTimePlayed;
    }
}