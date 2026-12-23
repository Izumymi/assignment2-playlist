public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Zet", "pop", 2018);

        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 90);

        Playlist list = new Playlist("Mix", 3);

        System.out.println("NORMAL CASES");

        check("Artist and duration",
                a.getArtist() == artist && a.duration().equals("3:05"));

        list.add(a);
        list.add(b);
        list.add(c);

        list.playAll();
        list.playAll();

        check("Plays and likes",
                a.like() && a.likeRate() == 0.5);

        check("Move up",
                list.moveUp(2) && list.get(1) == c);

        check("Remove song",
                list.remove(1) == c && list.get(1) == b);

        System.out.println("BOUNDARY CASES");

        check("Debut year",
                artist.isActiveIn(2018) && !artist.isActiveIn(2017));

        check("Empty playlist",
                new Playlist("Empty", 1).mostPlayed() == null);

        check("First song wins tie",
                list.mostPlayed() == a);

        check("Capacity limits",
                new Playlist("Test", 0).getCapacity() == 1
                        && new Playlist("Test", 101).getCapacity() == 100);

        System.out.println("INVALID CASES");

        Song bad = new Song("", null, -5);

        check("Invalid song",
                bad.getTitle().equals("Untitled")
                        && bad.duration().equals("-:--"));

        check("Duplicate and null",
                !list.add(a) && !list.add(null));

        check("Invalid index",
                list.get(-1) == null && list.remove(5) == null);

        System.out.println("ARRAY COPY");

        Song[] copy = list.getSongs();
        copy[0] = null;

        check("Array copy",
                list.get(0) == a && copy.length == 2);

        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}