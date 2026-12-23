public class Main {
    public static void main(String[] args) {

        Artist luna = new Artist("Luna", "pop", 2018);
        Artist zet = new Artist("Zet", "electronic", 2021);

        Song shared = new Song("Sultan", luna, 185);
        Song snow = new Song("First Snow", luna, 140);
        Song lights = new Song("City Lights", zet, 201);
        Song metro = new Song("Last Train", zet, 179);

        Artist invalidArtist = new Artist("", null, 2030);
        Song invalidSong = new Song(null, null, -5);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist study = new Playlist("Study", 5);
        Playlist night = new Playlist("Night", 4);

        study.add(shared);
        study.add(snow);
        study.add(lights);

        night.add(metro);
        night.add(shared);

        study.playAll();
        night.playAll();
        study.playAll();

        shared.like();
        metro.like();

        System.out.println();
        study.printReport();
        night.printReport();

        System.out.println("Same song object: " +
                (study.get(0) == night.get(1)));

        System.out.println("Sultan plays in Study: " +
                study.get(0).getPlays());

        System.out.println("Sultan plays in Night: " +
                night.get(1).getPlays());

        System.out.println();
        System.out.println("Most played: " + study.mostPlayed());

        study.moveUp(2);
        System.out.println("Moved City Lights up one position");

        System.out.println("Removed: " + study.remove(0));
        study.printReport();

        System.out.println("Still in Night: " + night.get(1));

        Song[] copy = study.getSongs();
        copy[0] = null;

        System.out.println("First slot in copy: " + copy[0]);
        System.out.println("First song in Study: " + study.get(0));
    }
}