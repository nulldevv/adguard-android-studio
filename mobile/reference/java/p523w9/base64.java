package p523w9;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: w9.c, reason: use source file name */
/* JADX INFO: compiled from: base64.java */
/* JADX INFO: loaded from: classes3.dex */
public class base64 {
    /* JADX INFO: renamed from: a */
    public static String m39721a(byte[] bArr, int i10, String str, boolean z9) {
        String strM39722b = m39722b(bArr);
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        while (i11 < strM39722b.length()) {
            stringBuffer.append(str);
            int i12 = i11 + i10;
            if (i12 >= strM39722b.length()) {
                stringBuffer.append(strM39722b.substring(i11));
                if (z9) {
                    stringBuffer.append(" )");
                }
            } else {
                stringBuffer.append(strM39722b.substring(i11, i12));
                stringBuffer.append("\n");
            }
            i11 = i12;
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m39722b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 < (bArr.length + 2) / 3; i10++) {
            short[] sArr = new short[3];
            short[] sArr2 = new short[4];
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = (i10 * 3) + i11;
                if (i12 < bArr.length) {
                    sArr[i11] = (short) (bArr[i12] & 255);
                } else {
                    sArr[i11] = -1;
                }
            }
            sArr2[0] = (short) (sArr[0] >> 2);
            short s10 = sArr[1];
            if (s10 == -1) {
                sArr2[1] = (short) ((sArr[0] & 3) << 4);
            } else {
                sArr2[1] = (short) (((sArr[0] & 3) << 4) + (s10 >> 4));
            }
            short s11 = sArr[1];
            if (s11 == -1) {
                sArr2[3] = 64;
                sArr2[2] = 64;
            } else {
                short s12 = sArr[2];
                if (s12 == -1) {
                    sArr2[2] = (short) ((s11 & 15) << 2);
                    sArr2[3] = 64;
                } else {
                    sArr2[2] = (short) (((s11 & 15) << 2) + (s12 >> 6));
                    sArr2[3] = (short) (sArr[2] & 63);
                }
            }
            for (int i13 = 0; i13 < 4; i13++) {
                byteArrayOutputStream.write("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".charAt(sArr2[i13]));
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
