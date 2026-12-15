package androidx.security.crypto;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;

/** EncryptedFile.java */
final class EncryptedFile$EncryptedFileOutputStream extends FileOutputStream {
    private final OutputStream mEncryptedOutputStream;

    public EncryptedFile$EncryptedFileOutputStream(FileDescriptor fileDescriptor, OutputStream mEncryptedOutputStream) {
        super(fileDescriptor);
        this.mEncryptedOutputStream = mEncryptedOutputStream;
    }

    public void close() throws java.io.IOException {
        this.mEncryptedOutputStream.close();
    }

    public void flush() throws java.io.IOException {
        this.mEncryptedOutputStream.flush();
    }

    public FileChannel getChannel() {
        throw new UnsupportedOperationException("For encrypted files, please open the relevant FileInput/FileOutputStream.");
    }

    public void write(int number) throws java.io.IOException {
        this.mEncryptedOutputStream.write(number);
    }

    public void write(byte[] bytes) throws java.io.IOException {
        this.mEncryptedOutputStream.write(bytes);
    }

    public void write(byte[] bytes, int number, int number2) throws java.io.IOException {
        this.mEncryptedOutputStream.write(bytes, number, number2);
    }
}
