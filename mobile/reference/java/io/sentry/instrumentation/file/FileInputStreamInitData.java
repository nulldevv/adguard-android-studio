package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import io.sentry.SentryOptions;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.b, reason: use source file name */
/* JADX INFO: compiled from: FileInputStreamInitData.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FileInputStreamInitData {

    /* JADX INFO: renamed from: a */
    public final File f35310a;

    /* JADX INFO: renamed from: b */
    public final ISpan f35311b;

    /* JADX INFO: renamed from: c */
    public final FileInputStream f35312c;

    /* JADX INFO: renamed from: d */
    public final SentryOptions f35313d;

    public FileInputStreamInitData(File file, ISpan iSpan, FileInputStream fileInputStream, SentryOptions sentryOptions) {
        this.f35310a = file;
        this.f35311b = iSpan;
        this.f35312c = fileInputStream;
        this.f35313d = sentryOptions;
    }
}
