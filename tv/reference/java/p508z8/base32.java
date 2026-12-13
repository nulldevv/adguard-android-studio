package p508z8;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: z8.b, reason: use source file name */
/* JADX INFO: compiled from: base32.java */
/* JADX INFO: loaded from: classes3.dex */
public class base32 {

    /* JADX INFO: renamed from: a */
    public String f22001a;

    /* JADX INFO: renamed from: b */
    public boolean f22002b;

    /* JADX INFO: renamed from: c */
    public boolean f22003c;

    public base32(String str, boolean z9, boolean z10) {
        this.f22001a = str;
        this.f22002b = z9;
        this.f22003c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static int m26409a(int i9) {
        if (i9 == 1) {
            return 6;
        }
        if (i9 == 2) {
            return 4;
        }
        if (i9 == 3) {
            return 3;
        }
        if (i9 != 4) {
            return i9 != 5 ? -1 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public String m26410b(byte[] bArr) {
        int i9;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 < (bArr.length + 4) / 5; i10++) {
            short[] sArr = new short[5];
            int i11 = 5;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = (i10 * 5) + i12;
                if (i13 < bArr.length) {
                    sArr[i12] = (short) (bArr[i13] & 255);
                } else {
                    sArr[i12] = 0;
                    i11--;
                }
            }
            int iM26409a = m26409a(i11);
            short s9 = sArr[0];
            int i14 = (byte) ((s9 >> 3) & 31);
            short s10 = sArr[1];
            int i15 = (byte) (((s9 & 7) << 2) | ((s10 >> 6) & 3));
            int i16 = (byte) ((s10 >> 1) & 31);
            short s11 = sArr[2];
            int i17 = (byte) (((s10 & 1) << 4) | ((s11 >> 4) & 15));
            short s12 = sArr[3];
            short s13 = sArr[4];
            int[] iArr = {i14, i15, i16, i17, (byte) (((s11 & 15) << 1) | ((s12 >> 7) & 1)), (byte) ((s12 >> 2) & 31), (byte) (((s13 >> 5) & 7) | ((s12 & 3) << 3)), (byte) (s13 & 31)};
            int i18 = 0;
            while (true) {
                i9 = 8 - iM26409a;
                if (i18 >= i9) {
                    break;
                }
                char cCharAt = this.f22001a.charAt(iArr[i18]);
                if (this.f22003c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i18++;
            }
            if (this.f22002b) {
                while (i9 < 8) {
                    byteArrayOutputStream.write(61);
                    i9++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
