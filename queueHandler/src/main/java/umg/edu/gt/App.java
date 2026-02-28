package umg.edu.gt;

public class App {

    public static void main(String[] args) {

        PriorityPlaylist playlist = new PriorityPlaylist();

        playlist.enqueue(new Song("N1", "Artist Normal", 4, 2));
        playlist.enqueue(new Song("N2", "Artist Normal", 4, 2));

        playlist.enqueue(new Song("A1", "Artist High", 5, 1));
        playlist.enqueue(new Song("A2", "Artist High", 5, 1));

        playlist.addNext(new Song("URGENT", "VIP Artist", 3, 1));

        System.out.println("[LOG] Starting priority playlist...\n");

        while (!playlist.isEmpty()) {

            Song current = playlist.dequeue();

            if (current == null) {
                break;
            }

            System.out.println("[LOG] Now playing: "
                    + current.getTitle()
                    + " - " + current.getArtist()
                    + " | Priority: " + current.getPriority()
                    + " (" + current.getDuration() + "s)");

            for (int i = 1; i <= current.getDuration(); i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("[LOG] Playing: "
                        + current.getTitle()
                        + " | " + i + "s / "
                        + current.getDuration() + "s");
            }

            System.out.println("[LOG] Finished: " + current.getTitle() + "\n");
        }

        System.out.println("===== PLAYLIST STATS =====");
        System.out.println("Total songs played: "
                + playlist.getTotalSongsPlayed());

        System.out.println("Total time played: "
                + playlist.getTotalTimePlayed() + " seconds");

        System.out.println("==========================");
    }
}