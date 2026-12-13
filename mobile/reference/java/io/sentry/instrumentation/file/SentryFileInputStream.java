package io.sentry.instrumentation.file;

import io.sentry.HubAdapter;
import io.sentry.IHub;
import io.sentry.ISpan;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.h, reason: use source file name */
/* JADX INFO: compiled from: SentryFileInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryFileInputStream extends FileInputStream {

    /* JADX INFO: renamed from: e */
    public final FileInputStream f35329e;

    /* JADX INFO: renamed from: i */
    public final FileIOSpanManager f35330i;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.h$b */
    /* JADX INFO: compiled from: SentryFileInputStream.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static FileInputStream m31775a(FileInputStream fileInputStream, File file) {
            return new SentryFileInputStream(SentryFileInputStream.m31764N(file, fileInputStream, HubAdapter.m30226a()));
        }

        /* JADX INFO: renamed from: b */
        public static FileInputStream m31776b(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
            return new SentryFileInputStream(SentryFileInputStream.m31765R(fileDescriptor, fileInputStream, HubAdapter.m30226a()), fileDescriptor);
        }

        /* JADX INFO: renamed from: c */
        public static FileInputStream m31777c(FileInputStream fileInputStream, String str) {
            return new SentryFileInputStream(SentryFileInputStream.m31764N(str != null ? new File(str) : null, fileInputStream, HubAdapter.m30226a()));
        }
    }

    /* JADX INFO: renamed from: K */
    public static FileDescriptor m31763K(FileInputStream fileInputStream) throws FileNotFoundException {
        try {
            return fileInputStream.getFD();
        } catch (IOException unused) {
            throw new FileNotFoundException("No file descriptor");
        }
    }

    /* JADX INFO: renamed from: N */
    public static FileInputStreamInitData m31764N(File file, FileInputStream fileInputStream, IHub iHub) {
        ISpan iSpanM31758d = FileIOSpanManager.m31758d(iHub, "file.read");
        if (fileInputStream == null) {
            fileInputStream = new FileInputStream(file);
        }
        return new FileInputStreamInitData(file, iSpanM31758d, fileInputStream, iHub.mo30216v());
    }

    /* JADX INFO: renamed from: R */
    public static FileInputStreamInitData m31765R(FileDescriptor fileDescriptor, FileInputStream fileInputStream, IHub iHub) {
        ISpan iSpanM31758d = FileIOSpanManager.m31758d(iHub, "file.read");
        if (fileInputStream == null) {
            fileInputStream = new FileInputStream(fileDescriptor);
        }
        return new FileInputStreamInitData(null, iSpanM31758d, fileInputStream, iHub.mo30216v());
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Integer m31771X(AtomicInteger atomicInteger) throws IOException {
        int i10 = this.f35329e.read();
        atomicInteger.set(i10);
        return Integer.valueOf(i10 != -1 ? 1 : 0);
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35330i.m31759a(this.f35329e);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ Integer m31772f0(byte[] bArr) {
        return Integer.valueOf(this.f35329e.read(bArr));
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ Integer m31773l0(byte[] bArr, int i10, int i11) {
        return Integer.valueOf(this.f35329e.read(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ Long m31774p0(long j10) {
        return Long.valueOf(this.f35329e.skip(j10));
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read() throws IOException {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f35330i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.g
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35327a.m31771X(atomicInteger);
            }
        });
        return atomicInteger.get();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public long skip(final long j10) {
        return ((Long) this.f35330i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.d
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35319a.m31774p0(j10);
            }
        })).longValue();
    }

    public SentryFileInputStream(FileInputStreamInitData fileInputStreamInitData, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f35330i = new FileIOSpanManager(fileInputStreamInitData.f35311b, fileInputStreamInitData.f35310a, fileInputStreamInitData.f35313d);
        this.f35329e = fileInputStreamInitData.f35312c;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(final byte[] bArr) {
        return ((Integer) this.f35330i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.f
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35325a.m31772f0(bArr);
            }
        })).intValue();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(final byte[] bArr, final int i10, final int i11) {
        return ((Integer) this.f35330i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.e
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35321a.m31773l0(bArr, i10, i11);
            }
        })).intValue();
    }

    public SentryFileInputStream(FileInputStreamInitData fileInputStreamInitData) {
        super(m31763K(fileInputStreamInitData.f35312c));
        this.f35330i = new FileIOSpanManager(fileInputStreamInitData.f35311b, fileInputStreamInitData.f35310a, fileInputStreamInitData.f35313d);
        this.f35329e = fileInputStreamInitData.f35312c;
    }
}
