package p508z8;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: z8.a, reason: use source file name */
/* JADX INFO: compiled from: base16.java */
/* JADX INFO: loaded from: classes3.dex */
public class base16 {
    /* JADX INFO: renamed from: a */
    public static String m26408a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (byte b9 : bArr) {
            short s9 = (short) (b9 & 255);
            byteArrayOutputStream.write("0123456789ABCDEF".charAt((byte) (s9 >> 4)));
            byteArrayOutputStream.write("0123456789ABCDEF".charAt((byte) (s9 & 15)));
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
