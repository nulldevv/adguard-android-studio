package p357h8;

/* JADX INFO: renamed from: h8.a, reason: use source file name */
/* JADX INFO: compiled from: BitEncoding.java */
/* JADX INFO: loaded from: classes3.dex */
public class BitEncoding {

    /* JADX INFO: renamed from: a */
    public static final boolean f32829a;

    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        f32829a = "true".equals(property);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29598a(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 12 || i10 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 12 || i10 == 14) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 12 || i10 == 14) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[0] = "data";
        }
        if (i10 == 1) {
            objArr[1] = "encodeBytes";
        } else if (i10 == 3) {
            objArr[1] = "encode8to7";
        } else if (i10 == 6) {
            objArr[1] = "splitBytesToStringArray";
        } else if (i10 == 8) {
            objArr[1] = "decodeBytes";
        } else if (i10 == 10) {
            objArr[1] = "dropMarker";
        } else if (i10 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i10 != 14) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i10) {
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
                break;
            case 2:
                objArr[2] = "encode8to7";
                break;
            case 4:
                objArr[2] = "addModuloByte";
                break;
            case 5:
                objArr[2] = "splitBytesToStringArray";
                break;
            case 7:
                objArr[2] = "decodeBytes";
                break;
            case 9:
                objArr[2] = "dropMarker";
                break;
            case 11:
                objArr[2] = "combineStringArrayIntoBytes";
                break;
            case 13:
                objArr[2] = "decode7to8";
                break;
            default:
                objArr[2] = "encodeBytes";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 12 && i10 != 14) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m29599b(byte[] bArr, int i10) {
        if (bArr == null) {
            m29598a(4);
        }
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = (byte) ((bArr[i11] + i10) & 127);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m29600c(String[] strArr) {
        if (strArr == null) {
            m29598a(11);
        }
        int length = 0;
        for (String str : strArr) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i10 = 0;
        for (String str2 : strArr) {
            int length2 = str2.length();
            int i11 = 0;
            while (i11 < length2) {
                bArr[i10] = (byte) str2.charAt(i11);
                i11++;
                i10++;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m29601d(byte[] bArr) {
        if (bArr == null) {
            m29598a(13);
        }
        int length = (bArr.length * 7) / 8;
        byte[] bArr2 = new byte[length];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i10 + 1;
            int i14 = i11 + 1;
            bArr2[i12] = (byte) (((bArr[i10] & 255) >>> i11) + ((bArr[i13] & ((1 << i14) - 1)) << (7 - i11)));
            if (i11 == 6) {
                i10 += 2;
                i11 = 0;
            } else {
                i10 = i13;
                i11 = i14;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m29602e(String[] strArr) {
        if (strArr == null) {
            m29598a(7);
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                byte[] bArrM29634a = utfEncoding.m29634a(m29603f(strArr));
                if (bArrM29634a == null) {
                    m29598a(8);
                }
                return bArrM29634a;
            }
            if (cCharAt == 65535) {
                strArr = m29603f(strArr);
            }
        }
        byte[] bArrM29600c = m29600c(strArr);
        m29599b(bArrM29600c, 127);
        return m29601d(bArrM29600c);
    }

    /* JADX INFO: renamed from: f */
    public static String[] m29603f(String[] strArr) {
        if (strArr == null) {
            m29598a(9);
        }
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[0] = strArr2[0].substring(1);
        return strArr2;
    }
}
