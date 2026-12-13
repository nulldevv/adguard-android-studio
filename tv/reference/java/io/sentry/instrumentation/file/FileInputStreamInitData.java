package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import io.sentry.SentryOptions;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.b, reason: use source file name */
/* JADX INFO: compiled from: FileInputStreamInitData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FileInputStreamInitData {

    /* JADX INFO: renamed from: a */
    public final File f15458a;

    /* JADX INFO: renamed from: b */
    public final ISpan f15459b;

    /* JADX INFO: renamed from: c */
    public final FileInputStream f15460c;

    /* JADX INFO: renamed from: d */
    public final SentryOptions f15461d;

    public FileInputStreamInitData(File file, ISpan iSpan, FileInputStream fileInputStream, SentryOptions sentryOptions) {
        this.f15458a = file;
        this.f15459b = iSpan;
        this.f15460c = fileInputStream;
        this.f15461d = sentryOptions;
    }
}
