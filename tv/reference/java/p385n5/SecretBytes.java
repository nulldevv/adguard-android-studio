package p385n5;

import p212X4.SecretKeyAccess;

/* JADX INFO: renamed from: n5.b, reason: use source file name */
/* JADX INFO: compiled from: SecretBytes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SecretBytes {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f18772a;

    public SecretBytes(Bytes2 bytes2) {
        this.f18772a = bytes2;
    }

    /* JADX INFO: renamed from: a */
    public static SecretBytes m21873a(byte[] bArr, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return new SecretBytes(Bytes2.m21870a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    /* JADX INFO: renamed from: b */
    public int m21874b() {
        return this.f18772a.m21872c();
    }
}
