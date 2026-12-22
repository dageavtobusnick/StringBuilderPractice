package com.example;

import java.util.Objects;

public class MyStringBuilder {
    private char[] buffer;
    private int length;
    private final SnapshotHolder history = new SnapshotHolder();

    public static final int DEFAULT_CAPACITY = 16;

    public MyStringBuilder() {
        this.buffer = new char[16];
        this.length = 0;
    }

    public MyStringBuilder(String initial) {
        Objects.requireNonNull(initial);
        this.length = initial.length();
        this.buffer = new char[Math.max(DEFAULT_CAPACITY, length * 2)];
        initial.getChars(0, length, buffer, 0);
    }

    public MyStringBuilder append(String s) {
        Objects.requireNonNull(s);
        saveSnapshot();
        ensureCapacity(length + s.length());
        s.getChars(0, s.length(), buffer, length);
        length += s.length();
        return this;
    }

    public MyStringBuilder append(char c) {
        saveSnapshot();
        ensureCapacity(length + 1);
        buffer[length++] = c;
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        checkRange(start, end);
        saveSnapshot();
        var len = end - start;
        System.arraycopy(buffer, end, buffer, start, length - end);
        length -= len;
        return this;
    }

    public MyStringBuilder insert(int offset, String s) {
        Objects.requireNonNull(s);
        checkOffset(offset);
        saveSnapshot();
        ensureCapacity(length + s.length());
        System.arraycopy(buffer, offset, buffer, offset + s.length(), length - offset);
        s.getChars(0, s.length(), buffer, offset);
        length += s.length();
        return this;
    }

    public MyStringBuilder reverse() {
        saveSnapshot();
        for (int i = 0, j = length - 1; i < j; i++, j--) {
            var t = buffer[i];
            buffer[i] = buffer[j];
            buffer[j] = t;
        }
        return this;
    }

    public MyStringBuilder undo() {
        Snapshot s = history.pop();
        if (s != null) {
            restore(s);
        }
        return this;
    }

    private void checkRange(int start, int end) {
        if (start < 0) {
            throw new StringIndexOutOfBoundsException("start < 0: " + start);
        }
        if (end > length) {
            throw new StringIndexOutOfBoundsException("end > length: " + end + " > " + length);
        }
        if (start > end) {
            throw new StringIndexOutOfBoundsException("start > end: " + start + " > " + end);
        }
    }

    private void checkOffset(int offset) {
        if (offset < 0 || offset > length) {
            throw new StringIndexOutOfBoundsException("offset out of bounds: " + offset);
        }
    }

    private void saveSnapshot() {
        var copy = new char[length];
        System.arraycopy(buffer, 0, copy, 0, length);
        history.push(new Snapshot(copy, length));
    }

    private void restore(Snapshot s) {
        this.length = s.getLength();
        this.buffer = new char[Math.max(DEFAULT_CAPACITY, length * 2)];
        System.arraycopy(s.getData(), 0, this.buffer, 0, length);
    }

    private void ensureCapacity(int needed) {
        if (needed > buffer.length) {
            int newCap = Math.max(needed, buffer.length * 2);
            char[] nb = new char[newCap];
            System.arraycopy(buffer, 0, nb, 0, length);
            buffer = nb;
        }
    }

    @Override
    public String toString() {
        return new String(buffer, 0, length);
    }
}