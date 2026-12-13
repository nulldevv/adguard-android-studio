package io.sentry.instrumentation.file;

import java.io.File;
import java.io.OutputStreamWriter;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.m, reason: use source file name */
/* JADX INFO: compiled from: SentryFileWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryFileWriter extends OutputStreamWriter {
    public SentryFileWriter(File file) {
        super(new SentryFileOutputStream(file));
    }
}
