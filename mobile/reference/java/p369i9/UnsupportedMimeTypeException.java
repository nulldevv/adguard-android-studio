package p369i9;

import java.io.IOException;

/* JADX INFO: renamed from: i9.f, reason: use source file name */
/* JADX INFO: compiled from: UnsupportedMimeTypeException.java */
/* JADX INFO: loaded from: classes3.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: e */
    public String f33881e;

    /* JADX INFO: renamed from: i */
    public String f33882i;

    public UnsupportedMimeTypeException(String str, String str2, String str3) {
        super(str);
        this.f33881e = str2;
        this.f33882i = str3;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f33881e + ", URL=" + this.f33882i;
    }
}
