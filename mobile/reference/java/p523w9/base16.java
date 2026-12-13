package p523w9;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: w9.a, reason: use source file name */
/* JADX INFO: compiled from: base16.java */
/* JADX INFO: loaded from: classes3.dex */
public class base16 {
    /* JADX INFO: renamed from: a */
    public static String m39718a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (byte b10 : bArr) {
            short s10 = (short) (b10 & 255);
            byteArrayOutputStream.write("0123456789ABCDEF".charAt((byte) (s10 >> 4)));
            byteArrayOutputStream.write("0123456789ABCDEF".charAt((byte) (s10 & 15)));
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
