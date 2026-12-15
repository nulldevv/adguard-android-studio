package i9;

import java.io.IOException;

/** UncheckedIOException.java */
public class e extends RuntimeException {
    public e(IOException iOException) {
        super(iOException);
    }

    public IOException a() {
        return (IOException)this.getCause();
    }
}
