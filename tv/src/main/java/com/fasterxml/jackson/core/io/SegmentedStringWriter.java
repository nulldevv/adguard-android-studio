package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.io.Writer;

public final class SegmentedStringWriter extends Writer {
    private final TextBuffer _buffer;

    public SegmentedStringWriter(BufferRecycler bufferRecycler) {
        this._buffer = new TextBuffer(bufferRecycler);
    }

    public Writer append(char character) {
        this.write(character);
        return this;
    }

    public Writer append(CharSequence charSequence) {
        String text = charSequence.toString();
        this._buffer.append(text, 0, text.length());
        return this;
    }

    public Writer append(CharSequence charSequence, int number, int number2) {
        String text = charSequence.subSequence(number, number2).toString();
        this._buffer.append(text, 0, text.length());
        return this;
    }

    public void close() {
    }

    public void flush() {
    }

    public String getAndClear() {
        String text = this._buffer.contentsAsString();
        this._buffer.releaseBuffers();
        return text;
    }

    public void write(int number) {
        this._buffer.append((char)number);
    }

    public void write(String text) {
        this._buffer.append(text, 0, text.length());
    }

    public void write(String text, int number, int number2) {
        this._buffer.append(text, number, number2);
    }

    public void write(char[] characters) {
        this._buffer.append(characters, 0, characters.length);
    }

    public void write(char[] characters, int number, int number2) {
        this._buffer.append(characters, number, number2);
    }
}
