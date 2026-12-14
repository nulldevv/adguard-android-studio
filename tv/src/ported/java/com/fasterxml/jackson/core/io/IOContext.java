package com.fasterxml.jackson.core.io;

/** IOContext.java */
public class IOContext {
    protected byte[] _base64Buffer;
    protected final com.fasterxml.jackson.core.util.BufferRecycler _bufferRecycler;
    protected char[] _concatCBuffer;
    protected com.fasterxml.jackson.core.JsonEncoding _encoding;
    protected final boolean _managedResource;
    protected char[] _nameCopyBuffer;
    protected byte[] _readIOBuffer;
    protected final Object _sourceRef;
    protected char[] _tokenCBuffer;
    protected byte[] _writeEncodingBuffer;

    public IOContext(com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler, Object object, boolean flag) {
        this._bufferRecycler = bufferRecycler;
        this._sourceRef = object;
        this._managedResource = flag;
    }

    private IllegalArgumentException wrongBuf() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }

    public final void _verifyAlloc(Object object) {
        if (object != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Trying to call same allocXxx() method second time");
            throw illegalStateException;
        }
    }

    public final void _verifyRelease(byte[] array, byte[] array2) {
        if (array == array2) {
            return;
        }
        int length = array.length;
        int length2 = array2.length;
        if (length < length2) {
            IllegalArgumentException illegalArgumentException = this.wrongBuf();
            throw illegalArgumentException;
        }
    }

    public final void _verifyRelease(char[] array, char[] array2) {
        if (array == array2) {
            return;
        }
        int length = array.length;
        int length2 = array2.length;
        if (length < length2) {
            IllegalArgumentException illegalArgumentException = this.wrongBuf();
            throw illegalArgumentException;
        }
    }

    public byte[] allocBase64Buffer() {
        byte[] array = this._base64Buffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(3);
        this._base64Buffer = array2;
        return array2;
    }

    public byte[] allocBase64Buffer(int value) {
        byte[] array = this._base64Buffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(3, value);
        this._base64Buffer = array2;
        return array2;
    }

    public char[] allocConcatBuffer() {
        char[] array = this._concatCBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        char[] array2 = bufferRecycler.allocCharBuffer(1);
        this._concatCBuffer = array2;
        return array2;
    }

    public char[] allocNameCopyBuffer(int value) {
        char[] array = this._nameCopyBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        char[] array2 = bufferRecycler.allocCharBuffer(3, value);
        this._nameCopyBuffer = array2;
        return array2;
    }

    public byte[] allocReadIOBuffer() {
        byte[] array = this._readIOBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(0);
        this._readIOBuffer = array2;
        return array2;
    }

    public byte[] allocReadIOBuffer(int value) {
        byte[] array = this._readIOBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(0, value);
        this._readIOBuffer = array2;
        return array2;
    }

    public char[] allocTokenBuffer() {
        char[] array = this._tokenCBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        char[] array2 = bufferRecycler.allocCharBuffer(0);
        this._tokenCBuffer = array2;
        return array2;
    }

    public char[] allocTokenBuffer(int value) {
        char[] array = this._tokenCBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        char[] array2 = bufferRecycler.allocCharBuffer(0, value);
        this._tokenCBuffer = array2;
        return array2;
    }

    public byte[] allocWriteEncodingBuffer() {
        byte[] array = this._writeEncodingBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(1);
        this._writeEncodingBuffer = array2;
        return array2;
    }

    public byte[] allocWriteEncodingBuffer(int value) {
        byte[] array = this._writeEncodingBuffer;
        this._verifyAlloc((Object) array);
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        byte[] array2 = bufferRecycler.allocByteBuffer(1, value);
        this._writeEncodingBuffer = array2;
        return array2;
    }

    public com.fasterxml.jackson.core.util.TextBuffer constructTextBuffer() {
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        return new com.fasterxml.jackson.core.util.TextBuffer(bufferRecycler);
    }

    public com.fasterxml.jackson.core.JsonEncoding getEncoding() {
        return this._encoding;
    }

    public Object getSourceReference() {
        return this._sourceRef;
    }

    public boolean isResourceManaged() {
        return this._managedResource;
    }

    public void releaseBase64Buffer(byte[] array) {
        if (array == null) {
            return;
        }
        byte[] array2 = this._base64Buffer;
        this._verifyRelease(array, array2);
        this._base64Buffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseByteBuffer(3, array);
    }

    public void releaseConcatBuffer(char[] array) {
        if (array == null) {
            return;
        }
        char[] array2 = this._concatCBuffer;
        this._verifyRelease(array, array2);
        this._concatCBuffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseCharBuffer(1, array);
    }

    public void releaseNameCopyBuffer(char[] array) {
        if (array == null) {
            return;
        }
        char[] array2 = this._nameCopyBuffer;
        this._verifyRelease(array, array2);
        this._nameCopyBuffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseCharBuffer(3, array);
    }

    public void releaseReadIOBuffer(byte[] array) {
        if (array == null) {
            return;
        }
        byte[] array2 = this._readIOBuffer;
        this._verifyRelease(array, array2);
        this._readIOBuffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseByteBuffer(0, array);
    }

    public void releaseTokenBuffer(char[] array) {
        if (array == null) {
            return;
        }
        char[] array2 = this._tokenCBuffer;
        this._verifyRelease(array, array2);
        this._tokenCBuffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseCharBuffer(0, array);
    }

    public void releaseWriteEncodingBuffer(byte[] array) {
        if (array == null) {
            return;
        }
        byte[] array2 = this._writeEncodingBuffer;
        this._verifyRelease(array, array2);
        this._writeEncodingBuffer = null;
        com.fasterxml.jackson.core.util.BufferRecycler bufferRecycler = this._bufferRecycler;
        bufferRecycler.releaseByteBuffer(1, array);
    }

    public void setEncoding(com.fasterxml.jackson.core.JsonEncoding jsonEncoding) {
        this._encoding = jsonEncoding;
    }

    public com.fasterxml.jackson.core.io.IOContext withEncoding(com.fasterxml.jackson.core.JsonEncoding jsonEncoding) {
        this._encoding = jsonEncoding;
        return this;
    }
}
