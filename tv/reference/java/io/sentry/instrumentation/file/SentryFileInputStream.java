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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryFileInputStream extends FileInputStream {

    /* JADX INFO: renamed from: e */
    public final FileInputStream f15477e;

    /* JADX INFO: renamed from: i */
    public final FileIOSpanManager f15478i;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.h$b */
    /* JADX INFO: compiled from: SentryFileInputStream.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static FileInputStream m17595a(FileInputStream fileInputStream, File file) {
            return new SentryFileInputStream(SentryFileInputStream.m17584N(file, fileInputStream, HubAdapter.m16046a()));
        }

        /* JADX INFO: renamed from: b */
        public static FileInputStream m17596b(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
            return new SentryFileInputStream(SentryFileInputStream.m17585S(fileDescriptor, fileInputStream, HubAdapter.m16046a()), fileDescriptor);
        }

        /* JADX INFO: renamed from: c */
        public static FileInputStream m17597c(FileInputStream fileInputStream, String str) {
            return new SentryFileInputStream(SentryFileInputStream.m17584N(str != null ? new File(str) : null, fileInputStream, HubAdapter.m16046a()));
        }
    }

    /* JADX INFO: renamed from: J */
    public static FileDescriptor m17583J(FileInputStream fileInputStream) throws FileNotFoundException {
        try {
            return fileInputStream.getFD();
        } catch (IOException unused) {
            throw new FileNotFoundException("No file descriptor");
        }
    }

    /* JADX INFO: renamed from: N */
    public static FileInputStreamInitData m17584N(File file, FileInputStream fileInputStream, IHub iHub) {
        ISpan iSpanM17578d = FileIOSpanManager.m17578d(iHub, "file.read");
        if (fileInputStream == null) {
            fileInputStream = new FileInputStream(file);
        }
        return new FileInputStreamInitData(file, iSpanM17578d, fileInputStream, iHub.mo16036v());
    }

    /* JADX INFO: renamed from: S */
    public static FileInputStreamInitData m17585S(FileDescriptor fileDescriptor, FileInputStream fileInputStream, IHub iHub) {
        ISpan iSpanM17578d = FileIOSpanManager.m17578d(iHub, "file.read");
        if (fileInputStream == null) {
            fileInputStream = new FileInputStream(fileDescriptor);
        }
        return new FileInputStreamInitData(null, iSpanM17578d, fileInputStream, iHub.mo16036v());
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ Integer m17591T(AtomicInteger atomicInteger) throws IOException {
        int i9 = this.f15477e.read();
        atomicInteger.set(i9);
        return Integer.valueOf(i9 != -1 ? 1 : 0);
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ Integer m17592W(byte[] bArr) {
        return Integer.valueOf(this.f15477e.read(bArr));
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15478i.m17579a(this.f15477e);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ Integer m17593g0(byte[] bArr, int i9, int i10) {
        return Integer.valueOf(this.f15477e.read(bArr, i9, i10));
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ Long m17594o0(long j9) {
        return Long.valueOf(this.f15477e.skip(j9));
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read() throws IOException {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f15478i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.g
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15475a.m17591T(atomicInteger);
            }
        });
        return atomicInteger.get();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public long skip(final long j9) {
        return ((Long) this.f15478i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.d
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15467a.m17594o0(j9);
            }
        })).longValue();
    }

    public SentryFileInputStream(FileInputStreamInitData fileInputStreamInitData, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f15478i = new FileIOSpanManager(fileInputStreamInitData.f15459b, fileInputStreamInitData.f15458a, fileInputStreamInitData.f15461d);
        this.f15477e = fileInputStreamInitData.f15460c;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(final byte[] bArr) {
        return ((Integer) this.f15478i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.f
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15473a.m17592W(bArr);
            }
        })).intValue();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(final byte[] bArr, final int i9, final int i10) {
        return ((Integer) this.f15478i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.e
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15469a.m17593g0(bArr, i9, i10);
            }
        })).intValue();
    }

    public SentryFileInputStream(FileInputStreamInitData fileInputStreamInitData) {
        super(m17583J(fileInputStreamInitData.f15460c));
        this.f15478i = new FileIOSpanManager(fileInputStreamInitData.f15459b, fileInputStreamInitData.f15458a, fileInputStreamInitData.f15461d);
        this.f15477e = fileInputStreamInitData.f15460c;
    }
}
