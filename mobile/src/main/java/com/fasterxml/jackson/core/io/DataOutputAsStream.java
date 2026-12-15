package com.fasterxml.jackson.core.io;

import java.io.DataOutput;
import java.io.OutputStream;

public class DataOutputAsStream extends OutputStream {
    protected final DataOutput _output;

    public DataOutputAsStream(DataOutput dataOutput) {
        this._output = dataOutput;
    }

    public void write(int number) throws java.io.IOException {
        this._output.write(number);
    }

    public void write(byte[] bytes) throws java.io.IOException {
        this._output.write(bytes, 0, bytes.length);
    }

    public void write(byte[] bytes, int number, int number2) throws java.io.IOException {
        this._output.write(bytes, number, number2);
    }
}
