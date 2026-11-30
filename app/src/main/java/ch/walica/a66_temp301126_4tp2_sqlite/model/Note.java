package ch.walica.a66_temp301126_4tp2_sqlite.model;

import java.time.Instant;

public class Note {

    private int id;
    private String content;
    private long createDate;

    public Note(String content) {
        this.id = -1;
        this.content = content;
        this.createDate = Instant.now().getEpochSecond();
    }

    public Note(int id, String content, long createDate) {
        this.id = id;
        this.content = content;
        this.createDate = createDate;
    }

    public int getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public long getCreateDate() {
        return createDate;
    }
}
