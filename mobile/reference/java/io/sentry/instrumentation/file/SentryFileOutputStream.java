package io.sentry.instrumentation.file;

import io.sentry.HubAdapter;
import io.sentry.IHub;
import io.sentry.ISpan;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.l, reason: use source file name */
/* JADX INFO: compiled from: SentryFileOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryFileOutputStream extends FileOutputStream {

    /* JADX INFO: renamed from: e */
    public final FileOutputStream f35339e;

    /* JADX INFO: renamed from: i */
    public final FileIOSpanManager f35340i;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.l$b */
    /* JADX INFO: compiled from: SentryFileOutputStream.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static FileOutputStream m31789a(FileOutputStream fileOutputStream, File file) {
            return new SentryFileOutputStream(SentryFileOutputStream.m31779K(file, false, fileOutputStream, HubAdapter.m30226a()));
        }

        /* JADX INFO: renamed from: b */
        public static FileOutputStream m31790b(FileOutputStream fileOutputStream, File file, boolean z9) {
            return new SentryFileOutputStream(SentryFileOutputStream.m31779K(file, z9, fileOutputStream, HubAdapter.m30226a()));
        }

        /* JADX INFO: renamed from: c */
        public static FileOutputStream m31791c(FileOutputStream fileOutputStream, FileDescriptor fileDescriptor) {
            return new SentryFileOutputStream(SentryFileOutputStream.m31780N(fileDescriptor, fileOutputStream, HubAdapter.m30226a()), fileDescriptor);
        }

        /* JADX INFO: renamed from: d */
        public static FileOutputStream m31792d(FileOutputStream fileOutputStream, String str) {
            return new SentryFileOutputStream(SentryFileOutputStream.m31779K(str != null ? new File(str) : null, false, fileOutputStream, HubAdapter.m30226a()));
        }
    }

    /* JADX INFO: renamed from: D */
    public static FileDescriptor m31778D(FileOutputStream fileOutputStream) throws FileNotFoundException {
        try {
            return fileOutputStream.getFD();
        } catch (IOException unused) {
            throw new FileNotFoundException("No file descriptor");
        }
    }

    /* JADX INFO: renamed from: K */
    public static FileOutputStreamInitData m31779K(File file, boolean z9, FileOutputStream fileOutputStream, IHub iHub) {
        ISpan iSpanM31758d = FileIOSpanManager.m31758d(iHub, "file.write");
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(file, z9);
        }
        return new FileOutputStreamInitData(file, z9, iSpanM31758d, fileOutputStream, iHub.mo30216v());
    }

    /* JADX INFO: renamed from: N */
    public static FileOutputStreamInitData m31780N(FileDescriptor fileDescriptor, FileOutputStream fileOutputStream, IHub iHub) {
        ISpan iSpanM31758d = FileIOSpanManager.m31758d(iHub, "file.write");
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(fileDescriptor);
        }
        return new FileOutputStreamInitData(null, false, iSpanM31758d, fileOutputStream, iHub.mo30216v());
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ Integer m31786R(int i10) throws IOException {
        this.f35339e.write(i10);
        return 1;
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Integer m31787X(byte[] bArr) throws IOException {
        this.f35339e.write(bArr);
        return Integer.valueOf(bArr.length);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35340i.m31759a(this.f35339e);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ Integer m31788f0(byte[] bArr, int i10, int i11) throws IOException {
        this.f35339e.write(bArr, i10, i11);
        return Integer.valueOf(i11);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final int i10) throws IOException {
        this.f35340i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.j
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35335a.m31786R(i10);
            }
        });
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final byte[] bArr) throws IOException {
        this.f35340i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.k
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35337a.m31787X(bArr);
            }
        });
    }

    public SentryFileOutputStream(File file) {
        this(file, false, (IHub) HubAdapter.m30226a());
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final byte[] bArr, final int i10, final int i11) throws IOException {
        this.f35340i.m31761c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.i
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f35331a.m31788f0(bArr, i10, i11);
            }
        });
    }

    public SentryFileOutputStream(File file, boolean z9, IHub iHub) {
        this(m31779K(file, z9, null, iHub));
    }

    public SentryFileOutputStream(FileOutputStreamInitData fileOutputStreamInitData, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f35340i = new FileIOSpanManager(fileOutputStreamInitData.f35315b, fileOutputStreamInitData.f35314a, fileOutputStreamInitData.f35318e);
        this.f35339e = fileOutputStreamInitData.f35317d;
    }

    public SentryFileOutputStream(FileOutputStreamInitData fileOutputStreamInitData) {
        super(m31778D(fileOutputStreamInitData.f35317d));
        this.f35340i = new FileIOSpanManager(fileOutputStreamInitData.f35315b, fileOutputStreamInitData.f35314a, fileOutputStreamInitData.f35318e);
        this.f35339e = fileOutputStreamInitData.f35317d;
    }
}
