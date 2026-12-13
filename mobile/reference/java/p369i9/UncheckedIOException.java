package p369i9;

import java.io.IOException;

/* JADX INFO: renamed from: i9.e, reason: use source file name */
/* JADX INFO: compiled from: UncheckedIOException.java */
/* JADX INFO: loaded from: classes3.dex */
public class UncheckedIOException extends RuntimeException {
    public UncheckedIOException(IOException iOException) {
        super(iOException);
    }

    /* JADX INFO: renamed from: a */
    public IOException m29973a() {
        return (IOException) getCause();
    }
}
