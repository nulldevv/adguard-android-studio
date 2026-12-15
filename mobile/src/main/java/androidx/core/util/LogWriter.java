package androidx.core.util;

import android.util.Log;
import java.io.Writer;

@java.lang.Deprecated
public class LogWriter extends Writer {
    private StringBuilder mBuilder = new StringBuilder(128);
    private final String mTag;

    public LogWriter(String mTag) {
        this.mTag = mTag;
    }

    private void flushBuilder() {
        if (this.mBuilder.length() > 0) {
            Log.d(this.mTag, this.mBuilder.toString());
            StringBuilder mBuilder = this.mBuilder;
            mBuilder.delete(0, mBuilder.length());
        }
    }

    public void close() {
        this.flushBuilder();
    }

    public void flush() {
        this.flushBuilder();
    }

    public void write(char[] characters, int number, int number2) {
        for (int index = 0; index < number2; index++) {
            char character = characters[number + index];
            if (character == '\n') {
                this.flushBuilder();
            } else {
                this.mBuilder.append(character);
            }
        }
    }
}
