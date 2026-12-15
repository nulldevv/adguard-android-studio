package io.sentry.instrumentation.file;

import java.io.File;
import java.io.OutputStreamWriter;

/** SentryFileWriter.java */
public final class m extends OutputStreamWriter {
    public m(File file) {
        super(new l(file));
    }
}
