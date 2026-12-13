package p437s7;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: s7.j, reason: use source file name */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes3.dex */
public class Internal3 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f20311a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f20312b;

    /* JADX INFO: renamed from: s7.j$a */
    /* JADX INFO: compiled from: Internal.java */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: s7.j$b */
    /* JADX INFO: compiled from: Internal.java */
    public interface b<T extends a> {
        /* JADX INFO: renamed from: a */
        T mo20166a(int i9);
    }

    static {
        byte[] bArr = new byte[0];
        f20311a = bArr;
        f20312b = ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24150a(byte[] bArr) {
        return Utf84.m24236e(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m24151b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e9) {
            throw new RuntimeException("UTF-8 not supported?", e9);
        }
    }
}
