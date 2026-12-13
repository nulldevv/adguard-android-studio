package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import io.sentry.SentryOptions;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.c, reason: use source file name */
/* JADX INFO: compiled from: FileOutputStreamInitData.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FileOutputStreamInitData {

    /* JADX INFO: renamed from: a */
    public final File f35314a;

    /* JADX INFO: renamed from: b */
    public final ISpan f35315b;

    /* JADX INFO: renamed from: c */
    public final boolean f35316c;

    /* JADX INFO: renamed from: d */
    public final FileOutputStream f35317d;

    /* JADX INFO: renamed from: e */
    public final SentryOptions f35318e;

    public FileOutputStreamInitData(File file, boolean z9, ISpan iSpan, FileOutputStream fileOutputStream, SentryOptions sentryOptions) {
        this.f35314a = file;
        this.f35316c = z9;
        this.f35315b = iSpan;
        this.f35317d = fileOutputStream;
        this.f35318e = sentryOptions;
    }
}
