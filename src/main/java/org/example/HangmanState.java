package org.example;

public enum HangmanState {

    STAGE_0("""
         +---+
         |   |
         |
         |
         |
        =========
        """),

    STAGE_1("""
         +---+
         |   |
         |   O
         |
         |
        =========
        """),

    STAGE_2("""
         +---+
         |   |
         |   O
         |   |
         |
        =========
        """),

    STAGE_3("""
         +---+
         |   |
         |   O
         |  /|
         |
        =========
        """),

    STAGE_4("""
         +---+
         |   |
         |   O
         |  /|\\
         |
        =========
        """),

    STAGE_5("""
         +---+
         |   |
         |   O
         |  /|\\
         |  /
        =========
        """),

    STAGE_6("""
         +---+
         |   |
         |   O
         |  /|\\
         |  / \\
        =========
        """);

    private final String picture;

    HangmanState(String picture) {
        this.picture = picture;
    }

    public String getPicture() {
        return picture;
    }
}
