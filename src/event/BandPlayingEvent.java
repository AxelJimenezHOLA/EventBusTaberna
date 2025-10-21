package event;

public class BandPlayingEvent extends Event {
    private final String bandName;
    private final String songName;
    private final int duration;

    public BandPlayingEvent(String bandName, String songName, int duration) {
        this.bandName = bandName;
        this.songName = songName;
        this.duration = duration;
    }

    public String getBandName() { return bandName; }
    public String getSongName() { return songName; }
    public int getDuration() { return duration; }
}