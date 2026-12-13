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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryFileOutputStream extends FileOutputStream {

    /* JADX INFO: renamed from: e */
    public final FileOutputStream f15487e;

    /* JADX INFO: renamed from: i */
    public final FileIOSpanManager f15488i;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.l$b */
    /* JADX INFO: compiled from: SentryFileOutputStream.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static FileOutputStream m17609a(FileOutputStream fileOutputStream, File file) {
            return new SentryFileOutputStream(SentryFileOutputStream.m17599J(file, false, fileOutputStream, HubAdapter.m16046a()));
        }

        /* JADX INFO: renamed from: b */
        public static FileOutputStream m17610b(FileOutputStream fileOutputStream, File file, boolean z9) {
            return new SentryFileOutputStream(SentryFileOutputStream.m17599J(file, z9, fileOutputStream, HubAdapter.m16046a()));
        }

        /* JADX INFO: renamed from: c */
        public static FileOutputStream m17611c(FileOutputStream fileOutputStream, FileDescriptor fileDescriptor) {
            return new SentryFileOutputStream(SentryFileOutputStream.m17600N(fileDescriptor, fileOutputStream, HubAdapter.m16046a()), fileDescriptor);
        }

        /* JADX INFO: renamed from: d */
        public static FileOutputStream m17612d(FileOutputStream fileOutputStream, String str) {
            return new SentryFileOutputStream(SentryFileOutputStream.m17599J(str != null ? new File(str) : null, false, fileOutputStream, HubAdapter.m16046a()));
        }
    }

    /* JADX INFO: renamed from: B */
    public static FileDescriptor m17598B(FileOutputStream fileOutputStream) throws FileNotFoundException {
        try {
            return fileOutputStream.getFD();
        } catch (IOException unused) {
            throw new FileNotFoundException("No file descriptor");
        }
    }

    /* JADX INFO: renamed from: J */
    public static FileOutputStreamInitData m17599J(File file, boolean z9, FileOutputStream fileOutputStream, IHub iHub) {
        ISpan iSpanM17578d = FileIOSpanManager.m17578d(iHub, "file.write");
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(file, z9);
        }
        return new FileOutputStreamInitData(file, z9, iSpanM17578d, fileOutputStream, iHub.mo16036v());
    }

    /* JADX INFO: renamed from: N */
    public static FileOutputStreamInitData m17600N(FileDescriptor fileDescriptor, FileOutputStream fileOutputStream, IHub iHub) {
        ISpan iSpanM17578d = FileIOSpanManager.m17578d(iHub, "file.write");
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(fileDescriptor);
        }
        return new FileOutputStreamInitData(null, false, iSpanM17578d, fileOutputStream, iHub.mo16036v());
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ Integer m17606S(int i9) throws IOException {
        this.f15487e.write(i9);
        return 1;
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ Integer m17607T(byte[] bArr) throws IOException {
        this.f15487e.write(bArr);
        return Integer.valueOf(bArr.length);
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ Integer m17608W(byte[] bArr, int i9, int i10) throws IOException {
        this.f15487e.write(bArr, i9, i10);
        return Integer.valueOf(i10);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15488i.m17579a(this.f15487e);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final int i9) throws IOException {
        this.f15488i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.j
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15483a.m17606S(i9);
            }
        });
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final byte[] bArr) throws IOException {
        this.f15488i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.k
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15485a.m17607T(bArr);
            }
        });
    }

    public SentryFileOutputStream(File file) {
        this(file, false, (IHub) HubAdapter.m16046a());
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(final byte[] bArr, final int i9, final int i10) throws IOException {
        this.f15488i.m17581c(new FileIOSpanManager.a() { // from class: io.sentry.instrumentation.file.i
            @Override // io.sentry.instrumentation.file.FileIOSpanManager.a
            public final Object call() {
                return this.f15479a.m17608W(bArr, i9, i10);
            }
        });
    }

    public SentryFileOutputStream(File file, boolean z9, IHub iHub) {
        this(m17599J(file, z9, null, iHub));
    }

    public SentryFileOutputStream(FileOutputStreamInitData fileOutputStreamInitData, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f15488i = new FileIOSpanManager(fileOutputStreamInitData.f15463b, fileOutputStreamInitData.f15462a, fileOutputStreamInitData.f15466e);
        this.f15487e = fileOutputStreamInitData.f15465d;
    }

    public SentryFileOutputStream(FileOutputStreamInitData fileOutputStreamInitData) {
        super(m17598B(fileOutputStreamInitData.f15465d));
        this.f15488i = new FileIOSpanManager(fileOutputStreamInitData.f15463b, fileOutputStreamInitData.f15462a, fileOutputStreamInitData.f15466e);
        this.f15487e = fileOutputStreamInitData.f15465d;
    }
}
