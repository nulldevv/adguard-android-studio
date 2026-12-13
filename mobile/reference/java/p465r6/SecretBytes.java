package p465r6;

import p282b6.SecretKeyAccess;

/* JADX INFO: renamed from: r6.b, reason: use source file name */
/* JADX INFO: compiled from: SecretBytes.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SecretBytes {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f39582a;

    public SecretBytes(Bytes2 bytes2) {
        this.f39582a = bytes2;
    }

    /* JADX INFO: renamed from: a */
    public static SecretBytes m37776a(byte[] bArr, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return new SecretBytes(Bytes2.m37773a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    /* JADX INFO: renamed from: b */
    public int m37777b() {
        return this.f39582a.m37775c();
    }
}
