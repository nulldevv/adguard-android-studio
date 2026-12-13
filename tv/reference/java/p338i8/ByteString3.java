package p338i8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p328h8.Buffer;
import p328h8.ByteString2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i8.b, reason: use source file name */
/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\r\" \u0010\u0015\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m19802d2 = {"Lh8/e;", "Lh8/b;", "buffer", "", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Lm6/E;", "c", "(Lh8/e;Lh8/b;II)V", "", "s", "codePointCount", "b", "([BI)I", "", "a", "[C", DateTokenConverter.CONVERTER_KEY, "()[C", "getHEX_DIGIT_CHARS$annotations", "()V", "HEX_DIGIT_CHARS", "okio"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ByteString3 {

    /* JADX INFO: renamed from: a */
    public static final char[] f14030a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final int m15789b(byte[] bArr, int i9) {
        byte b9;
        int i10;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                int i14 = i13 + 1;
                if (i13 == i9) {
                    return i12;
                }
                if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                    return -1;
                }
                i12 += b10 < 65536 ? 1 : 2;
                i11++;
                while (true) {
                    i13 = i14;
                    if (i11 >= length || (b9 = bArr[i11]) < 0) {
                        break;
                    }
                    i11++;
                    i14 = i13 + 1;
                    if (i13 == i9) {
                        return i12;
                    }
                    if ((b9 != 10 && b9 != 13 && ((b9 >= 0 && b9 < 32) || (127 <= b9 && b9 < 160))) || b9 == 65533) {
                        return -1;
                    }
                    i12 += b9 < 65536 ? 1 : 2;
                }
            } else {
                if ((b10 >> 5) == -2) {
                    int i15 = i11 + 1;
                    if (length <= i15) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b11 = bArr[i15];
                    if ((b11 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    int i16 = (b11 ^ 3968) ^ (b10 << 6);
                    if (i16 < 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    i10 = i13 + 1;
                    if (i13 == i9) {
                        return i12;
                    }
                    if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                        return -1;
                    }
                    i12 += i16 < 65536 ? 1 : 2;
                    Unit unit = Unit.f18551a;
                    i11 += 2;
                } else if ((b10 >> 4) == -2) {
                    int i17 = i11 + 2;
                    if (length <= i17) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b12 = bArr[i11 + 1];
                    if ((b12 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b13 = bArr[i17];
                    if ((b13 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    int i18 = ((b12 << 6) ^ ((-123008) ^ b13)) ^ (b10 << 12);
                    if (i18 < 2048) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    if (55296 <= i18 && i18 < 57344) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    i10 = i13 + 1;
                    if (i13 == i9) {
                        return i12;
                    }
                    if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                        return -1;
                    }
                    i12 += i18 < 65536 ? 1 : 2;
                    Unit unit2 = Unit.f18551a;
                    i11 += 3;
                } else {
                    if ((b10 >> 3) != -2) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    int i19 = i11 + 3;
                    if (length <= i19) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b14 = bArr[i11 + 1];
                    if ((b14 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b15 = bArr[i11 + 2];
                    if ((b15 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    byte b16 = bArr[i19];
                    if ((b16 & 192) != 128) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    int i20 = (((b16 ^ 3678080) ^ (b15 << 6)) ^ (b14 << 12)) ^ (b10 << 18);
                    if (i20 > 1114111) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    if (55296 <= i20 && i20 < 57344) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    if (i20 < 65536) {
                        if (i13 == i9) {
                            return i12;
                        }
                        return -1;
                    }
                    i10 = i13 + 1;
                    if (i13 == i9) {
                        return i12;
                    }
                    if ((i20 != 10 && i20 != 13 && ((i20 >= 0 && i20 < 32) || (127 <= i20 && i20 < 160))) || i20 == 65533) {
                        return -1;
                    }
                    i12 += i20 < 65536 ? 1 : 2;
                    Unit unit3 = Unit.f18551a;
                    i11 += 4;
                }
                i13 = i10;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: c */
    public static final void m15790c(ByteString2 byteString2, Buffer buffer, int i9, int i10) {
        Intrinsics.m19859f(byteString2, "<this>");
        Intrinsics.m19859f(buffer, "buffer");
        buffer.m15415W0(byteString2.getData(), i9, i10);
    }

    /* JADX INFO: renamed from: d */
    public static final char[] m15791d() {
        return f14030a;
    }
}
