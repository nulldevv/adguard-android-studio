package p369i9;

import java.io.IOException;

/* JADX INFO: renamed from: i9.b, reason: use source file name */
/* JADX INFO: compiled from: HttpStatusException.java */
/* JADX INFO: loaded from: classes3.dex */
public class HttpStatusException extends IOException {

    /* JADX INFO: renamed from: e */
    public int f33879e;

    /* JADX INFO: renamed from: i */
    public String f33880i;

    public HttpStatusException(String str, int i10, String str2) {
        super(str);
        this.f33879e = i10;
        this.f33880i = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Status=" + this.f33879e + ", URL=" + this.f33880i;
    }
}
