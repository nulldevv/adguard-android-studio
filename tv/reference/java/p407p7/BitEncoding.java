package p407p7;

/* JADX INFO: renamed from: p7.a, reason: use source file name */
/* JADX INFO: compiled from: BitEncoding.java */
/* JADX INFO: loaded from: classes3.dex */
public class BitEncoding {

    /* JADX INFO: renamed from: a */
    public static final boolean f19500a;

    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        f19500a = "true".equals(property);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23198a(int i9) {
        String str = (i9 == 1 || i9 == 3 || i9 == 6 || i9 == 8 || i9 == 10 || i9 == 12 || i9 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 3 || i9 == 6 || i9 == 8 || i9 == 10 || i9 == 12 || i9 == 14) ? 2 : 3];
        if (i9 == 1 || i9 == 3 || i9 == 6 || i9 == 8 || i9 == 10 || i9 == 12 || i9 == 14) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[0] = "data";
        }
        if (i9 == 1) {
            objArr[1] = "encodeBytes";
        } else if (i9 == 3) {
            objArr[1] = "encode8to7";
        } else if (i9 == 6) {
            objArr[1] = "splitBytesToStringArray";
        } else if (i9 == 8) {
            objArr[1] = "decodeBytes";
        } else if (i9 == 10) {
            objArr[1] = "dropMarker";
        } else if (i9 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i9 != 14) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i9) {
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
        if (i9 != 1 && i9 != 3 && i9 != 6 && i9 != 8 && i9 != 10 && i9 != 12 && i9 != 14) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m23199b(byte[] bArr, int i9) {
        if (bArr == null) {
            m23198a(4);
        }
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) ((bArr[i10] + i9) & 127);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m23200c(String[] strArr) {
        if (strArr == null) {
            m23198a(11);
        }
        int length = 0;
        for (String str : strArr) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i9 = 0;
        for (String str2 : strArr) {
            int length2 = str2.length();
            int i10 = 0;
            while (i10 < length2) {
                bArr[i9] = (byte) str2.charAt(i10);
                i10++;
                i9++;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m23201d(byte[] bArr) {
        if (bArr == null) {
            m23198a(13);
        }
        int length = (bArr.length * 7) / 8;
        byte[] bArr2 = new byte[length];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i9 + 1;
            int i13 = i10 + 1;
            bArr2[i11] = (byte) (((bArr[i9] & 255) >>> i10) + ((bArr[i12] & ((1 << i13) - 1)) << (7 - i10)));
            if (i10 == 6) {
                i9 += 2;
                i10 = 0;
            } else {
                i9 = i12;
                i10 = i13;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m23202e(String[] strArr) {
        if (strArr == null) {
            m23198a(7);
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                byte[] bArrM23234a = utfEncoding.m23234a(m23203f(strArr));
                if (bArrM23234a == null) {
                    m23198a(8);
                }
                return bArrM23234a;
            }
            if (cCharAt == 65535) {
                strArr = m23203f(strArr);
            }
        }
        byte[] bArrM23200c = m23200c(strArr);
        m23199b(bArrM23200c, 127);
        return m23201d(bArrM23200c);
    }

    /* JADX INFO: renamed from: f */
    public static String[] m23203f(String[] strArr) {
        if (strArr == null) {
            m23198a(9);
        }
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[0] = strArr2[0].substring(1);
        return strArr2;
    }
}
