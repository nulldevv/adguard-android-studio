package p390k8;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: k8.j, reason: use source file name */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes3.dex */
public class Internal3 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f36632a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f36633b;

    /* JADX INFO: renamed from: k8.j$a */
    /* JADX INFO: compiled from: Internal.java */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: k8.j$b */
    /* JADX INFO: compiled from: Internal.java */
    public interface b<T extends a> {
        /* JADX INFO: renamed from: a */
        T mo26553a(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f36632a = bArr;
        f36633b = ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m34090a(byte[] bArr) {
        return Utf84.m34176e(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m34091b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }
}
