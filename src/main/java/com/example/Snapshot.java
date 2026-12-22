package com.example;

public final class Snapshot {
    private final char[] data;
    private final int length;

    Snapshot(char[] data, int length) {
        this.data = data;
        this.length = length;
    }


    char[] getData() {
        return data;
    }

    int getLength() {
        return length;
    }
}
