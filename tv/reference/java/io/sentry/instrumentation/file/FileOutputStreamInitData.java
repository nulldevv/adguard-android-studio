package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import io.sentry.SentryOptions;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.c, reason: use source file name */
/* JADX INFO: compiled from: FileOutputStreamInitData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FileOutputStreamInitData {

    /* JADX INFO: renamed from: a */
    public final File f15462a;

    /* JADX INFO: renamed from: b */
    public final ISpan f15463b;

    /* JADX INFO: renamed from: c */
    public final boolean f15464c;

    /* JADX INFO: renamed from: d */
    public final FileOutputStream f15465d;

    /* JADX INFO: renamed from: e */
    public final SentryOptions f15466e;

    public FileOutputStreamInitData(File file, boolean z9, ISpan iSpan, FileOutputStream fileOutputStream, SentryOptions sentryOptions) {
        this.f15462a = file;
        this.f15464c = z9;
        this.f15463b = iSpan;
        this.f15465d = fileOutputStream;
        this.f15466e = sentryOptions;
    }
}
