package ch.qos.logback.core.encoder;

import java.io.FilterInputStream;
import java.io.InputStream;

public class NonClosableInputStream extends FilterInputStream {
    public NonClosableInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public void close() {
    }

    public void realClose() throws java.io.IOException {
        super.close();
    }
}
