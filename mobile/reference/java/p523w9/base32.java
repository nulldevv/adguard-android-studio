package p523w9;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: w9.b, reason: use source file name */
/* JADX INFO: compiled from: base32.java */
/* JADX INFO: loaded from: classes3.dex */
public class base32 {

    /* JADX INFO: renamed from: a */
    public String f41685a;

    /* JADX INFO: renamed from: b */
    public boolean f41686b;

    /* JADX INFO: renamed from: c */
    public boolean f41687c;

    public base32(String str, boolean z9, boolean z10) {
        this.f41685a = str;
        this.f41686b = z9;
        this.f41687c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static int m39719a(int i10) {
        if (i10 == 1) {
            return 6;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 == 3) {
            return 3;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public String m39720b(byte[] bArr) {
        int i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 < (bArr.length + 4) / 5; i11++) {
            short[] sArr = new short[5];
            int i12 = 5;
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = (i11 * 5) + i13;
                if (i14 < bArr.length) {
                    sArr[i13] = (short) (bArr[i14] & 255);
                } else {
                    sArr[i13] = 0;
                    i12--;
                }
            }
            int iM39719a = m39719a(i12);
            short s10 = sArr[0];
            int i15 = (byte) ((s10 >> 3) & 31);
            short s11 = sArr[1];
            int i16 = (byte) (((s10 & 7) << 2) | ((s11 >> 6) & 3));
            int i17 = (byte) ((s11 >> 1) & 31);
            short s12 = sArr[2];
            int i18 = (byte) (((s11 & 1) << 4) | ((s12 >> 4) & 15));
            short s13 = sArr[3];
            short s14 = sArr[4];
            int[] iArr = {i15, i16, i17, i18, (byte) (((s12 & 15) << 1) | ((s13 >> 7) & 1)), (byte) ((s13 >> 2) & 31), (byte) (((s14 >> 5) & 7) | ((s13 & 3) << 3)), (byte) (s14 & 31)};
            int i19 = 0;
            while (true) {
                i10 = 8 - iM39719a;
                if (i19 >= i10) {
                    break;
                }
                char cCharAt = this.f41685a.charAt(iArr[i19]);
                if (this.f41687c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i19++;
            }
            if (this.f41686b) {
                while (i10 < 8) {
                    byteArrayOutputStream.write(61);
                    i10++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
