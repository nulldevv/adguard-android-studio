package androidx.emoji2.text.flatbuffer;

/** Utf8Old.java */
class Utf8Old$Cache {
    final java.nio.charset.CharsetDecoder decoder;
    final java.nio.charset.CharsetEncoder encoder;
    CharSequence lastInput;
    java.nio.ByteBuffer lastOutput;

    public Utf8Old$Cache() {
        this.lastInput = null;
        this.lastOutput = null;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        java.nio.charset.CharsetEncoder charsetEncoder = charset.newEncoder();
        this.encoder = charsetEncoder;
        java.nio.charset.CharsetDecoder charsetDecoder = charset.newDecoder();
        this.decoder = charsetDecoder;
    }
}
