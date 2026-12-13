package com.google.crypto.tink.shaded.protobuf;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.V, reason: use source file name */
/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: r */
    public static final int[] f11767r = new int[0];

    /* JADX INFO: renamed from: s */
    public static final Unsafe f11768s = UnsafeUtil.m13751D();

    /* JADX INFO: renamed from: a */
    public final int[] f11769a;

    /* JADX INFO: renamed from: b */
    public final Object[] f11770b;

    /* JADX INFO: renamed from: c */
    public final int f11771c;

    /* JADX INFO: renamed from: d */
    public final int f11772d;

    /* JADX INFO: renamed from: e */
    public final MessageLite f11773e;

    /* JADX INFO: renamed from: f */
    public final boolean f11774f;

    /* JADX INFO: renamed from: g */
    public final boolean f11775g;

    /* JADX INFO: renamed from: h */
    public final boolean f11776h;

    /* JADX INFO: renamed from: i */
    public final boolean f11777i;

    /* JADX INFO: renamed from: j */
    public final int[] f11778j;

    /* JADX INFO: renamed from: k */
    public final int f11779k;

    /* JADX INFO: renamed from: l */
    public final int f11780l;

    /* JADX INFO: renamed from: m */
    public final NewInstanceSchema f11781m;

    /* JADX INFO: renamed from: n */
    public final ListFieldSchema f11782n;

    /* JADX INFO: renamed from: o */
    public final UnknownFieldSchema<?, ?> f11783o;

    /* JADX INFO: renamed from: p */
    public final ExtensionSchema<?> f11784p;

    /* JADX INFO: renamed from: q */
    public final MapFieldSchema f11785q;

    public MessageSchema(int[] iArr, Object[] objArr, int i9, int i10, MessageLite messageLite, boolean z9, boolean z10, int[] iArr2, int i11, int i12, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.f11769a = iArr;
        this.f11770b = objArr;
        this.f11771c = i9;
        this.f11772d = i10;
        this.f11775g = messageLite instanceof GeneratedMessageLite;
        this.f11776h = z9;
        this.f11774f = extensionSchema != null && extensionSchema.mo13716e(messageLite);
        this.f11777i = z10;
        this.f11778j = iArr2;
        this.f11779k = i11;
        this.f11780l = i12;
        this.f11781m = newInstanceSchema;
        this.f11782n = listFieldSchema;
        this.f11783o = unknownFieldSchema;
        this.f11784p = extensionSchema;
        this.f11773e = messageLite;
        this.f11785q = mapFieldSchema;
    }

    /* JADX INFO: renamed from: A */
    public static <T> int m13096A(T t9, long j9) {
        return UnsafeUtil.m13793z(t9, j9);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m13097B(int i9) {
        return (i9 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static boolean m13098E(Object obj, int i9, Schema schema) {
        return schema.mo13139c(UnsafeUtil.m13750C(obj, m13106Y(i9)));
    }

    /* JADX INFO: renamed from: H */
    public static boolean m13099H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).m13917E();
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m13100K(int i9) {
        return (i9 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: L */
    public static List<?> m13101L(Object obj, long j9) {
        return (List) UnsafeUtil.m13750C(obj, j9);
    }

    /* JADX INFO: renamed from: M */
    public static <T> long m13102M(T t9, long j9) {
        return UnsafeUtil.m13748A(t9, j9);
    }

    /* JADX INFO: renamed from: U */
    public static <T> MessageSchema<T> m13103U(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? m13105W((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : m13104V((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: V */
    public static <T> MessageSchema<T> m13104V(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        boolean z9 = structuralMessageInfo.mo13078c() == ProtoSyntax.PROTO3;
        FieldInfo[] fieldInfoArrM13651e = structuralMessageInfo.m13651e();
        if (fieldInfoArrM13651e.length != 0) {
            FieldInfo fieldInfo = fieldInfoArrM13651e[0];
            throw null;
        }
        int length = fieldInfoArrM13651e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (fieldInfoArrM13651e.length > 0) {
            FieldInfo fieldInfo2 = fieldInfoArrM13651e[0];
            throw null;
        }
        int[] iArrM13650d = structuralMessageInfo.m13650d();
        if (iArrM13650d == null) {
            iArrM13650d = f11767r;
        }
        if (fieldInfoArrM13651e.length > 0) {
            FieldInfo fieldInfo3 = fieldInfoArrM13651e[0];
            throw null;
        }
        int[] iArr2 = f11767r;
        int[] iArr3 = f11767r;
        int[] iArr4 = new int[iArrM13650d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM13650d, 0, iArr4, 0, iArrM13650d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM13650d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM13650d.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, 0, 0, structuralMessageInfo.mo13077b(), z9, true, iArr4, iArrM13650d.length, iArrM13650d.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x024f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0255  */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x026f  */
    /* JADX WARN: Code duplicated, block: B:163:0x031f  */
    /* JADX WARN: Code duplicated, block: B:179:0x036d  */
    /* JADX WARN: Code duplicated, block: B:182:0x037a  */
    /* JADX INFO: renamed from: W */
    public static <T> MessageSchema<T> m13105W(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i9;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int[] iArr;
        int i10;
        int i11;
        int i12;
        char cCharAt;
        int i13;
        char cCharAt2;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        int i16;
        char cCharAt5;
        int i17;
        char cCharAt6;
        int i18;
        char cCharAt7;
        int i19;
        char cCharAt8;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i26;
        int i27;
        Field fieldM13115q0;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldM13115q1;
        int i31;
        Object obj2;
        Field fieldM13115q2;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        boolean z9 = rawMessageInfo.mo13078c() == ProtoSyntax.PROTO3;
        String strM13271e = rawMessageInfo.m13271e();
        int length = strM13271e.length();
        char c9 = 55296;
        if (strM13271e.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i9 = i36 + 1;
                if (strM13271e.charAt(i36) < 55296) {
                    break;
                }
                i36 = i9;
            }
        } else {
            i9 = 1;
        }
        int i37 = i9 + 1;
        int iCharAt6 = strM13271e.charAt(i9);
        if (iCharAt6 >= 55296) {
            int i38 = iCharAt6 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strM13271e.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt6 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt6 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            i10 = 0;
            iArr = f11767r;
            i11 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt7 = strM13271e.charAt(i37);
            if (iCharAt7 >= 55296) {
                int i41 = iCharAt7 & 8191;
                int i42 = 13;
                while (true) {
                    i19 = i40 + 1;
                    cCharAt8 = strM13271e.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i19;
                }
                iCharAt7 = i41 | (cCharAt8 << i42);
                i40 = i19;
            }
            int i43 = i40 + 1;
            int iCharAt8 = strM13271e.charAt(i40);
            if (iCharAt8 >= 55296) {
                int i44 = iCharAt8 & 8191;
                int i45 = 13;
                while (true) {
                    i18 = i43 + 1;
                    cCharAt7 = strM13271e.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i18;
                }
                iCharAt8 = i44 | (cCharAt7 << i45);
                i43 = i18;
            }
            int i46 = i43 + 1;
            iCharAt = strM13271e.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i17 = i46 + 1;
                    cCharAt6 = strM13271e.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i17;
                }
                iCharAt = i47 | (cCharAt6 << i48);
                i46 = i17;
            }
            int i49 = i46 + 1;
            iCharAt2 = strM13271e.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & 8191;
                int i51 = 13;
                while (true) {
                    i16 = i49 + 1;
                    cCharAt5 = strM13271e.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i16;
                }
                iCharAt2 = i50 | (cCharAt5 << i51);
                i49 = i16;
            }
            int i52 = i49 + 1;
            iCharAt3 = strM13271e.charAt(i49);
            if (iCharAt3 >= 55296) {
                int i53 = iCharAt3 & 8191;
                int i54 = 13;
                while (true) {
                    i15 = i52 + 1;
                    cCharAt4 = strM13271e.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i15;
                }
                iCharAt3 = i53 | (cCharAt4 << i54);
                i52 = i15;
            }
            int i55 = i52 + 1;
            iCharAt4 = strM13271e.charAt(i52);
            if (iCharAt4 >= 55296) {
                int i56 = iCharAt4 & 8191;
                int i57 = 13;
                while (true) {
                    i14 = i55 + 1;
                    cCharAt3 = strM13271e.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i14;
                }
                iCharAt4 = i56 | (cCharAt3 << i57);
                i55 = i14;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strM13271e.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i13 = i58 + 1;
                    cCharAt2 = strM13271e.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i13;
                }
                iCharAt9 = i59 | (cCharAt2 << i60);
                i58 = i13;
            }
            int i61 = i58 + 1;
            iCharAt5 = strM13271e.charAt(i58);
            if (iCharAt5 >= 55296) {
                int i62 = iCharAt5 & 8191;
                int i63 = 13;
                while (true) {
                    i12 = i61 + 1;
                    cCharAt = strM13271e.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i12;
                }
                iCharAt5 = i62 | (cCharAt << i63);
                i61 = i12;
            }
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
            i10 = (iCharAt7 * 2) + iCharAt8;
            i11 = iCharAt7;
            i37 = i61;
        }
        Unsafe unsafe = f11768s;
        Object[] objArrM13270d = rawMessageInfo.m13270d();
        Class<?> cls = rawMessageInfo.mo13077b().getClass();
        int[] iArr2 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i64 = iCharAt5 + iCharAt4;
        int i65 = iCharAt5;
        int i66 = i64;
        int i67 = 0;
        int i68 = 0;
        while (i37 < length) {
            int i69 = i37 + 1;
            int iCharAt10 = strM13271e.charAt(i37);
            if (iCharAt10 >= c9) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i34 = i71 + 1;
                    cCharAt12 = strM13271e.charAt(i71);
                    if (cCharAt12 < c9) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i34;
                }
                iCharAt10 = i70 | (cCharAt12 << i72);
                i20 = i34;
            } else {
                i20 = i69;
            }
            int i73 = i20 + 1;
            int iCharAt11 = strM13271e.charAt(i20);
            if (iCharAt11 >= c9) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i33 = i75 + 1;
                    cCharAt11 = strM13271e.charAt(i75);
                    i21 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i33;
                    length = i21;
                }
                iCharAt11 = i74 | (cCharAt11 << i76);
                i22 = i33;
            } else {
                i21 = length;
                i22 = i73;
            }
            int i77 = iCharAt11 & 255;
            int i78 = iCharAt5;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i79 = i67;
            if (i77 >= 51) {
                int i80 = i22 + 1;
                int iCharAt12 = strM13271e.charAt(i22);
                char c10 = 55296;
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = 13;
                    while (true) {
                        i32 = i80 + 1;
                        cCharAt10 = strM13271e.charAt(i80);
                        if (cCharAt10 < c10) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i80 = i32;
                        c10 = 55296;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i82);
                    i80 = i32;
                }
                int i83 = i77 - 51;
                int i84 = i80;
                if (i83 == 9 || i83 == 17) {
                    i29 = i10 + 1;
                    objArr[((i68 / 3) * 2) + 1] = objArrM13270d[i10];
                } else {
                    if (i83 == 12 && !z9) {
                        i29 = i10 + 1;
                        objArr[((i68 / 3) * 2) + 1] = objArrM13270d[i10];
                    }
                    i30 = iCharAt12 * 2;
                    obj = objArrM13270d[i30];
                    if (obj instanceof Field) {
                        fieldM13115q1 = (Field) obj;
                    } else {
                        fieldM13115q1 = m13115q0(cls, (String) obj);
                        objArrM13270d[i30] = fieldM13115q1;
                    }
                    i23 = iCharAt;
                    i24 = iCharAt2;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM13115q1);
                    i31 = i30 + 1;
                    obj2 = objArrM13270d[i31];
                    if (obj2 instanceof Field) {
                        fieldM13115q2 = (Field) obj2;
                    } else {
                        fieldM13115q2 = m13115q0(cls, (String) obj2);
                        objArrM13270d[i31] = fieldM13115q2;
                    }
                    strM13271e = strM13271e;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM13115q2);
                    z9 = z9;
                    i26 = i84;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i27 = 0;
                }
                i10 = i29;
                i30 = iCharAt12 * 2;
                obj = objArrM13270d[i30];
                if (obj instanceof Field) {
                    fieldM13115q1 = (Field) obj;
                } else {
                    fieldM13115q1 = m13115q0(cls, (String) obj);
                    objArrM13270d[i30] = fieldM13115q1;
                }
                i23 = iCharAt;
                i24 = iCharAt2;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM13115q1);
                i31 = i30 + 1;
                obj2 = objArrM13270d[i31];
                if (obj2 instanceof Field) {
                    fieldM13115q2 = (Field) obj2;
                } else {
                    fieldM13115q2 = m13115q0(cls, (String) obj2);
                    objArrM13270d[i31] = fieldM13115q2;
                }
                strM13271e = strM13271e;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM13115q2);
                z9 = z9;
                i26 = i84;
                iObjectFieldOffset = iObjectFieldOffset4;
                i27 = 0;
            } else {
                i23 = iCharAt;
                i24 = iCharAt2;
                int i85 = i10 + 1;
                Field fieldM13115q3 = m13115q0(cls, (String) objArrM13270d[i10]);
                if (i77 == 9 || i77 == 17) {
                    objArr[((i68 / 3) * 2) + 1] = fieldM13115q3.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i28 = i10 + 2;
                        objArr[((i68 / 3) * 2) + 1] = objArrM13270d[i85];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (!z9) {
                            i28 = i10 + 2;
                            objArr[((i68 / 3) * 2) + 1] = objArrM13270d[i85];
                        }
                    } else if (i77 == 50) {
                        int i86 = i65 + 1;
                        iArr[i65] = i68;
                        int i87 = (i68 / 3) * 2;
                        int i88 = i10 + 2;
                        objArr[i87] = objArrM13270d[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            i85 = i10 + 3;
                            objArr[i87 + 1] = objArrM13270d[i88];
                            i65 = i86;
                        } else {
                            i65 = i86;
                            i25 = i88;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM13115q3);
                        i10 = i25;
                        if ((iCharAt11 & 4096) == 4096 || i77 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i26 = i22;
                            i27 = 0;
                        } else {
                            int i89 = i22 + 1;
                            int iCharAt13 = strM13271e.charAt(i22);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i26 = i89 + 1;
                                    cCharAt9 = strM13271e.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i26;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i26 = i89;
                            }
                            int i92 = (i11 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM13270d[i92];
                            if (obj3 instanceof Field) {
                                fieldM13115q0 = (Field) obj3;
                            } else {
                                fieldM13115q0 = m13115q0(cls, (String) obj3);
                                objArrM13270d[i92] = fieldM13115q0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM13115q0);
                            i27 = iCharAt13 % 32;
                        }
                        if (i77 >= 18 && i77 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                    }
                    i25 = i28;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM13115q3);
                    i10 = i25;
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i26 = i22;
                        i27 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i26 = i22;
                        i27 = 0;
                    }
                    if (i77 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                }
                i25 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM13115q3);
                i10 = i25;
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i26 = i22;
                    i27 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i26 = i22;
                    i27 = 0;
                }
                if (i77 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
            }
            int i93 = i68 + 1;
            iArr2[i68] = iCharAt10;
            int i94 = i68 + 2;
            iArr2[i93] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i77 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr2[i94] = (i27 << 20) | iObjectFieldOffset2;
            z9 = z9;
            iCharAt = i23;
            iCharAt5 = i78;
            i37 = i26;
            length = i21;
            strM13271e = strM13271e;
            i67 = i79;
            iCharAt2 = i24;
            c9 = 55296;
        }
        return new MessageSchema<>(iArr2, objArr, iCharAt, iCharAt2, rawMessageInfo.mo13077b(), z9, false, iArr, iCharAt5, i64, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: Y */
    public static long m13106Y(int i9) {
        return i9 & 1048575;
    }

    /* JADX INFO: renamed from: Z */
    public static <T> boolean m13107Z(T t9, long j9) {
        return ((Boolean) UnsafeUtil.m13750C(t9, j9)).booleanValue();
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> double m13108a0(T t9, long j9) {
        return ((Double) UnsafeUtil.m13750C(t9, j9)).doubleValue();
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> float m13109b0(T t9, long j9) {
        return ((Float) UnsafeUtil.m13750C(t9, j9)).floatValue();
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> int m13110c0(T t9, long j9) {
        return ((Integer) UnsafeUtil.m13750C(t9, j9)).intValue();
    }

    /* JADX INFO: renamed from: d0 */
    public static <T> long m13111d0(T t9, long j9) {
        return ((Long) UnsafeUtil.m13750C(t9, j9)).longValue();
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m13112l(T t9, long j9) {
        return UnsafeUtil.m13785r(t9, j9);
    }

    /* JADX INFO: renamed from: m */
    public static void m13113m(Object obj) {
        if (m13099H(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: o */
    public static <T> double m13114o(T t9, long j9) {
        return UnsafeUtil.m13791x(t9, j9);
    }

    /* JADX INFO: renamed from: q0 */
    public static Field m13115q0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: s */
    public static <T> float m13116s(T t9, long j9) {
        return UnsafeUtil.m13792y(t9, j9);
    }

    /* JADX INFO: renamed from: w */
    public static UnknownFieldSetLite m13117w(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.m13694c()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteM13698k = UnknownFieldSetLite.m13698k();
        generatedMessageLite.unknownFields = unknownFieldSetLiteM13698k;
        return unknownFieldSetLiteM13698k;
    }

    /* JADX INFO: renamed from: w0 */
    public static int m13118w0(int i9) {
        return (i9 & 267386880) >>> 20;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: A0 */
    public final void m13119A0(T t9, Writer writer) {
        Iterator itM13867g;
        Map.Entry<?, ?> entry;
        m13124D0(this.f11783o, t9, writer);
        if (this.f11774f) {
            FieldSet<T> fieldSetMo13714c = this.f11784p.mo13714c(t9);
            if (fieldSetMo13714c.m13872m()) {
                itM13867g = null;
                entry = null;
            } else {
                itM13867g = fieldSetMo13714c.m13867g();
                entry = (Map.Entry) itM13867g.next();
            }
        } else {
            itM13867g = null;
            entry = null;
        }
        for (int length = this.f11769a.length - 3; length >= 0; length -= 3) {
            int iM13173x0 = m13173x0(length);
            int iM13136X = m13136X(length);
            while (entry != null && this.f11784p.mo13712a(entry) > iM13136X) {
                this.f11784p.mo13721j(writer, entry);
                entry = itM13867g.hasNext() ? (Map.Entry) itM13867g.next() : null;
            }
            switch (m13118w0(iM13173x0)) {
                case 0:
                    if (m13121C(t9, length)) {
                        writer.mo13628e(iM13136X, m13114o(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 1:
                    if (m13121C(t9, length)) {
                        writer.mo13613G(iM13136X, m13116s(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 2:
                    if (m13121C(t9, length)) {
                        writer.mo13641r(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 3:
                    if (m13121C(t9, length)) {
                        writer.mo13637n(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 4:
                    if (m13121C(t9, length)) {
                        writer.mo13646w(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 5:
                    if (m13121C(t9, length)) {
                        writer.mo13633j(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 6:
                    if (m13121C(t9, length)) {
                        writer.mo13627d(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 7:
                    if (m13121C(t9, length)) {
                        writer.mo13642s(iM13136X, m13112l(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 8:
                    if (m13121C(t9, length)) {
                        m13122C0(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    }
                    break;
                case 9:
                    if (m13121C(t9, length)) {
                        writer.mo13630g(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(length));
                    }
                    break;
                case 10:
                    if (m13121C(t9, length)) {
                        writer.mo13609C(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 11:
                    if (m13121C(t9, length)) {
                        writer.mo13625b(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 12:
                    if (m13121C(t9, length)) {
                        writer.mo13616J(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 13:
                    if (m13121C(t9, length)) {
                        writer.mo13644u(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 14:
                    if (m13121C(t9, length)) {
                        writer.mo13649z(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 15:
                    if (m13121C(t9, length)) {
                        writer.mo13620N(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 16:
                    if (m13121C(t9, length)) {
                        writer.mo13612F(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 17:
                    if (m13121C(t9, length)) {
                        writer.mo13638o(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(length));
                    }
                    break;
                case 18:
                    SchemaUtil.m13437P(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m13441T(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m13444W(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m13457e0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m13443V(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m13440S(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m13439R(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m13435N(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m13453c0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    break;
                case 27:
                    SchemaUtil.m13445X(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, m13170v(length));
                    break;
                case 28:
                    SchemaUtil.m13436O(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m13455d0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m13438Q(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m13446Y(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m13447Z(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m13449a0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 34:
                    SchemaUtil.m13451b0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 35:
                    SchemaUtil.m13437P(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m13441T(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m13444W(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 38:
                    SchemaUtil.m13457e0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 39:
                    SchemaUtil.m13443V(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m13440S(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m13439R(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m13435N(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m13455d0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m13438Q(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m13446Y(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m13447Z(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m13449a0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m13451b0(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m13442U(m13136X(length), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, m13170v(length));
                    break;
                case 50:
                    m13120B0(writer, iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), length);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13628e(iM13136X, m13108a0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13613G(iM13136X, m13109b0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13641r(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13637n(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13646w(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13633j(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13627d(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13642s(iM13136X, m13107Z(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, length)) {
                        m13122C0(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13630g(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(length));
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13609C(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13625b(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13616J(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13644u(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13649z(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13620N(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13612F(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, length)) {
                        writer.mo13638o(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11784p.mo13721j(writer, entry);
            entry = itM13867g.hasNext() ? (Map.Entry) itM13867g.next() : null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final <K, V> void m13120B0(Writer writer, int i9, Object obj, int i10) {
        if (obj != null) {
            this.f11785q.mo13065c(m13168u(i10));
            writer.mo13632i(i9, null, this.f11785q.mo13070h(obj));
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m13121C(T t9, int i9) {
        int iM13155l0 = m13155l0(i9);
        long j9 = 1048575 & iM13155l0;
        if (j9 != 1048575) {
            return (UnsafeUtil.m13793z(t9, j9) & (1 << (iM13155l0 >>> 20))) != 0;
        }
        int iM13173x0 = m13173x0(i9);
        long jM13106Y = m13106Y(iM13173x0);
        switch (m13118w0(iM13173x0)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.m13791x(t9, jM13106Y)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.m13792y(t9, jM13106Y)) != 0;
            case 2:
                return UnsafeUtil.m13748A(t9, jM13106Y) != 0;
            case 3:
                return UnsafeUtil.m13748A(t9, jM13106Y) != 0;
            case 4:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 5:
                return UnsafeUtil.m13748A(t9, jM13106Y) != 0;
            case 6:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 7:
                return UnsafeUtil.m13785r(t9, jM13106Y);
            case 8:
                Object objM13750C = UnsafeUtil.m13750C(t9, jM13106Y);
                if (objM13750C instanceof String) {
                    return !((String) objM13750C).isEmpty();
                }
                if (objM13750C instanceof ByteString) {
                    return !ByteString.f11815i.equals(objM13750C);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.m13750C(t9, jM13106Y) != null;
            case 10:
                return !ByteString.f11815i.equals(UnsafeUtil.m13750C(t9, jM13106Y));
            case 11:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 12:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 13:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 14:
                return UnsafeUtil.m13748A(t9, jM13106Y) != 0;
            case 15:
                return UnsafeUtil.m13793z(t9, jM13106Y) != 0;
            case 16:
                return UnsafeUtil.m13748A(t9, jM13106Y) != 0;
            case 17:
                return UnsafeUtil.m13750C(t9, jM13106Y) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m13122C0(int i9, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.mo13636m(i9, (String) obj);
        } else {
            writer.mo13609C(i9, (ByteString) obj);
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m13123D(T t9, int i9, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return m13121C(t9, i9);
        }
        return (i11 & i12) != 0;
    }

    /* JADX INFO: renamed from: D0 */
    public final <UT, UB> void m13124D0(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t9, Writer writer) {
        unknownFieldSchema.mo13691t(unknownFieldSchema.mo13678g(t9), writer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public final <N> boolean m13125F(Object obj, int i9, int i10) {
        List list = (List) UnsafeUtil.m13750C(obj, m13106Y(i9));
        if (list.isEmpty()) {
            return true;
        }
        Schema schemaM13170v = m13170v(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!schemaM13170v.mo13139c(list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m13126G(T t9, int i9, int i10) {
        if (this.f11785q.mo13070h(UnsafeUtil.m13750C(t9, m13106Y(i9))).isEmpty()) {
            return true;
        }
        this.f11785q.mo13065c(m13168u(i10));
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m13127I(T t9, T t10, int i9) {
        long jM13155l0 = m13155l0(i9) & 1048575;
        return UnsafeUtil.m13793z(t9, jM13155l0) == UnsafeUtil.m13793z(t10, jM13155l0);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m13128J(T t9, int i9, int i10) {
        return UnsafeUtil.m13793z(t9, (long) (m13155l0(i10) & 1048575)) == i9;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x064f A[Catch: all -> 0x0675, TRY_LEAVE, TryCatch #8 {all -> 0x0675, blocks: (B:170:0x0649, B:172:0x064f, B:184:0x0679, B:185:0x067e), top: B:213:0x0649 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x065c A[LOOP:2: B:175:0x0658->B:177:0x065c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x0671  */
    /* JADX WARN: Code duplicated, block: B:183:0x0677 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0679 A[Catch: all -> 0x0675, TRY_ENTER, TryCatch #8 {all -> 0x0675, blocks: (B:170:0x0649, B:172:0x064f, B:184:0x0679, B:185:0x067e), top: B:213:0x0649 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x068b A[LOOP:3: B:188:0x0687->B:190:0x068b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:200:0x06b5 A[LOOP:4: B:198:0x06b1->B:200:0x06b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:231:0x0655 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0684 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final <UT, UB, ET extends FieldSet.b<ET>> void m13129N(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t9, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        UnknownFieldSchema unknownFieldSchema2;
        T t10;
        int i9;
        Object objM13162q;
        T t11;
        Object objMo13715d;
        ExtensionRegistryLite extensionRegistryLite2;
        int i10;
        Object objM13162q2;
        int i11;
        Object objM13162q3;
        Object obj;
        UnknownFieldSchema unknownFieldSchema3 = unknownFieldSchema;
        T t12 = t9;
        ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite;
        Object objMo13677f = null;
        Object obj2 = null;
        while (true) {
            try {
                int iMo13273A = reader.mo13273A();
                int iM13152j0 = m13152j0(iMo13273A);
                if (iM13152j0 >= 0) {
                    t10 = t12;
                    try {
                        int iM13173x0 = m13173x0(iM13152j0);
                        try {
                            switch (m13118w0(iM13173x0)) {
                                case 0:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13761N(t10, m13106Y(iM13173x0), reader.readDouble());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 1:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13762O(t10, m13106Y(iM13173x0), reader.readFloat());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 2:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13764Q(t10, m13106Y(iM13173x0), reader.mo13285M());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 3:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13764Q(t10, m13106Y(iM13173x0), reader.mo13290c());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 4:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), reader.mo13278F());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 5:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13764Q(t10, m13106Y(iM13173x0), reader.mo13291d());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 6:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), reader.mo13296i());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 7:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13755H(t10, m13106Y(iM13173x0), reader.mo13297j());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 8:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m13159o0(t10, iM13173x0, reader);
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 9:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite = (MessageLite) m13134S(t10, iM13152j0);
                                    reader.mo13289b(messageLite, m13170v(iM13152j0), extensionRegistryLite2);
                                    m13169u0(t10, iM13152j0, messageLite);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 10:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), reader.mo13276D());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 11:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), reader.mo13301n());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 12:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    int iMo13306s = reader.mo13306s();
                                    Internal2.e eVarM13166t = m13166t(iM13152j0);
                                    if (eVarM13166t == null || eVarM13166t.mo12986a(iMo13306s)) {
                                        UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), iMo13306s);
                                        m13164r0(t10, iM13152j0);
                                        objMo13677f = obj;
                                    } else {
                                        objMo13677f = SchemaUtil.m13433L(t10, iMo13273A, iMo13306s, obj, unknownFieldSchema2);
                                    }
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 13:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), reader.mo13280H());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 14:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13764Q(t10, m13106Y(iM13173x0), reader.mo13299l());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 15:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13763P(t10, m13106Y(iM13173x0), reader.mo13308u());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 16:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m13764Q(t10, m13106Y(iM13173x0), reader.mo13309v());
                                    m13164r0(t10, iM13152j0);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 17:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite2 = (MessageLite) m13134S(t10, iM13152j0);
                                    reader.mo13298k(messageLite2, m13170v(iM13152j0), extensionRegistryLite2);
                                    m13169u0(t10, iM13152j0, messageLite2);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 18:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13283K(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 19:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13277E(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 20:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13302o(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 21:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13300m(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 22:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13304q(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 23:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13287O(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 24:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13307t(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 25:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13311x(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 26:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m13161p0(t10, iM13173x0, reader);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 27:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m13158n0(t9, iM13173x0, reader, m13170v(iM13152j0), extensionRegistryLite);
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 28:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13281I(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13294g(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 30:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List<Integer> listMo13025e = this.f11782n.mo13025e(t10, m13106Y(iM13173x0));
                                    reader.mo13305r(listMo13025e);
                                    objMo13677f = SchemaUtil.m13422A(t9, iMo13273A, listMo13025e, m13166t(iM13152j0), objMo13677f, unknownFieldSchema);
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13292e(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 32:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13303p(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 33:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13288a(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 34:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13293f(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 35:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13283K(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 36:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13277E(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 37:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13302o(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 38:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13300m(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 39:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13304q(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 40:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13287O(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 41:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13307t(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 42:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13311x(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 43:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13294g(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 44:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List<Integer> listMo13025e2 = this.f11782n.mo13025e(t10, m13106Y(iM13173x0));
                                    reader.mo13305r(listMo13025e2);
                                    objMo13677f = SchemaUtil.m13422A(t9, iMo13273A, listMo13025e2, m13166t(iM13152j0), objMo13677f, unknownFieldSchema);
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 45:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13292e(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 46:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13303p(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 47:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13288a(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 48:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo13293f(this.f11782n.mo13025e(t10, m13106Y(iM13173x0)));
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    try {
                                        m13156m0(t9, m13106Y(iM13173x0), reader, m13170v(iM13152j0), extensionRegistryLite);
                                        objMo13677f = obj;
                                    } catch (InvalidProtocolBufferException.a unused) {
                                        objMo13677f = obj;
                                        try {
                                            if (!unknownFieldSchema2.mo13688q(reader)) {
                                                if (objMo13677f == null) {
                                                    objMo13677f = unknownFieldSchema2.mo13677f(t10);
                                                }
                                                if (!unknownFieldSchema2.m13684m(objMo13677f, reader)) {
                                                    objM13162q2 = objMo13677f;
                                                    for (i10 = this.f11779k; i10 < this.f11780l; i10++) {
                                                        objM13162q2 = m13162q(t9, this.f11778j[i10], objM13162q2, unknownFieldSchema, t9);
                                                    }
                                                    if (objM13162q2 != null) {
                                                        unknownFieldSchema2.mo13686o(t10, objM13162q2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.mo13279G()) {
                                                objM13162q3 = objMo13677f;
                                                for (i11 = this.f11779k; i11 < this.f11780l; i11++) {
                                                    objM13162q3 = m13162q(t9, this.f11778j[i11], objM13162q3, unknownFieldSchema, t9);
                                                }
                                                if (objM13162q3 != null) {
                                                    unknownFieldSchema2.mo13686o(t10, objM13162q3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objMo13677f = obj;
                                        objM13162q = objMo13677f;
                                        for (i9 = this.f11779k; i9 < this.f11780l; i9++) {
                                            objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
                                        }
                                        if (objM13162q != null) {
                                            unknownFieldSchema2.mo13686o(t10, objM13162q);
                                        }
                                        throw th;
                                    }
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 50:
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    try {
                                        m13130O(t9, iM13152j0, m13168u(iM13152j0), extensionRegistryLite, reader);
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo13677f = obj;
                                    } catch (InvalidProtocolBufferException.a unused2) {
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo13677f = obj;
                                        if (!unknownFieldSchema2.mo13688q(reader)) {
                                            if (objMo13677f == null) {
                                                objMo13677f = unknownFieldSchema2.mo13677f(t10);
                                            }
                                            if (!unknownFieldSchema2.m13684m(objMo13677f, reader)) {
                                                objM13162q2 = objMo13677f;
                                                while (i10 < this.f11780l) {
                                                    objM13162q2 = m13162q(t9, this.f11778j[i10], objM13162q2, unknownFieldSchema, t9);
                                                }
                                                if (objM13162q2 != null) {
                                                    unknownFieldSchema2.mo13686o(t10, objM13162q2);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else if (!reader.mo13279G()) {
                                            objM13162q3 = objMo13677f;
                                            while (i11 < this.f11780l) {
                                                objM13162q3 = m13162q(t9, this.f11778j[i11], objM13162q3, unknownFieldSchema, t9);
                                            }
                                            if (objM13162q3 != null) {
                                                unknownFieldSchema2.mo13686o(t10, objM13162q3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo13677f = obj;
                                        objM13162q = objMo13677f;
                                        while (i9 < this.f11780l) {
                                            objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
                                        }
                                        if (objM13162q != null) {
                                            unknownFieldSchema2.mo13686o(t10, objM13162q);
                                        }
                                        throw th;
                                    }
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Double.valueOf(reader.readDouble()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Float.valueOf(reader.readFloat()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 53:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Long.valueOf(reader.mo13285M()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Long.valueOf(reader.mo13290c()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(reader.mo13278F()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case SyslogConstants.LOG_NEWS /* 56 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Long.valueOf(reader.mo13291d()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 57:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(reader.mo13296i()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 58:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Boolean.valueOf(reader.mo13297j()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 59:
                                    m13159o0(t10, iM13173x0, reader);
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 60:
                                    MessageLite messageLite3 = (MessageLite) m13135T(t10, iMo13273A, iM13152j0);
                                    reader.mo13289b(messageLite3, m13170v(iM13152j0), extensionRegistryLite3);
                                    m13171v0(t10, iMo13273A, iM13152j0, messageLite3);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 61:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), reader.mo13276D());
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 62:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(reader.mo13301n()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                    int iMo13306s2 = reader.mo13306s();
                                    Internal2.e eVarM13166t2 = m13166t(iM13152j0);
                                    if (eVarM13166t2 != null && !eVarM13166t2.mo12986a(iMo13306s2)) {
                                        objMo13677f = SchemaUtil.m13433L(t10, iMo13273A, iMo13306s2, objMo13677f, unknownFieldSchema3);
                                        extensionRegistryLite2 = extensionRegistryLite3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        t12 = t10;
                                        extensionRegistryLite3 = extensionRegistryLite2;
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                    }
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(iMo13306s2));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 64:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(reader.mo13280H()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Long.valueOf(reader.mo13299l()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Integer.valueOf(reader.mo13308u()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 67:
                                    UnsafeUtil.m13765R(t10, m13106Y(iM13173x0), Long.valueOf(reader.mo13309v()));
                                    m13165s0(t10, iMo13273A, iM13152j0);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 68:
                                    MessageLite messageLite4 = (MessageLite) m13135T(t10, iMo13273A, iM13152j0);
                                    reader.mo13298k(messageLite4, m13170v(iM13152j0), extensionRegistryLite3);
                                    m13171v0(t10, iMo13273A, iM13152j0, messageLite4);
                                    obj = objMo13677f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo13677f = obj;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                default:
                                    if (objMo13677f == null) {
                                        try {
                                            objMo13677f = unknownFieldSchema3.mo13677f(t10);
                                            break;
                                        } catch (InvalidProtocolBufferException.a unused3) {
                                            extensionRegistryLite2 = extensionRegistryLite3;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            if (!unknownFieldSchema2.mo13688q(reader)) {
                                                if (objMo13677f == null) {
                                                    objMo13677f = unknownFieldSchema2.mo13677f(t10);
                                                }
                                                if (!unknownFieldSchema2.m13684m(objMo13677f, reader)) {
                                                    objM13162q2 = objMo13677f;
                                                    while (i10 < this.f11780l) {
                                                        objM13162q2 = m13162q(t9, this.f11778j[i10], objM13162q2, unknownFieldSchema, t9);
                                                    }
                                                    if (objM13162q2 != null) {
                                                        unknownFieldSchema2.mo13686o(t10, objM13162q2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.mo13279G()) {
                                                objM13162q3 = objMo13677f;
                                                while (i11 < this.f11780l) {
                                                    objM13162q3 = m13162q(t9, this.f11778j[i11], objM13162q3, unknownFieldSchema, t9);
                                                }
                                                if (objM13162q3 != null) {
                                                    unknownFieldSchema2.mo13686o(t10, objM13162q3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            objM13162q = objMo13677f;
                                            while (i9 < this.f11780l) {
                                                objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
                                            }
                                            if (objM13162q != null) {
                                                unknownFieldSchema2.mo13686o(t10, objM13162q);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!unknownFieldSchema3.m13684m(objMo13677f, reader)) {
                                        Object objM13162q4 = objMo13677f;
                                        for (int i12 = this.f11779k; i12 < this.f11780l; i12++) {
                                            objM13162q4 = m13162q(t9, this.f11778j[i12], objM13162q4, unknownFieldSchema, t9);
                                        }
                                        if (objM13162q4 != null) {
                                            unknownFieldSchema3.mo13686o(t10, objM13162q4);
                                            return;
                                        }
                                        return;
                                    }
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    t12 = t10;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                            }
                        } catch (InvalidProtocolBufferException.a unused4) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    if (iMo13273A == Integer.MAX_VALUE) {
                        Object objM13162q5 = objMo13677f;
                        for (int i13 = this.f11779k; i13 < this.f11780l; i13++) {
                            objM13162q5 = m13162q(t9, this.f11778j[i13], objM13162q5, unknownFieldSchema, t9);
                        }
                        if (objM13162q5 != null) {
                            unknownFieldSchema3.mo13686o(t12, objM13162q5);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objMo13713b = !this.f11774f ? null : extensionSchema.mo13713b(extensionRegistryLite3, this.f11773e, iMo13273A);
                        if (objMo13713b != null) {
                            if (obj2 == null) {
                                try {
                                    objMo13715d = extensionSchema.mo13715d(t9);
                                } catch (Throwable th6) {
                                    th = th6;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    t10 = t12;
                                    objM13162q = objMo13677f;
                                    while (i9 < this.f11780l) {
                                        objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
                                    }
                                    if (objM13162q != null) {
                                        unknownFieldSchema2.mo13686o(t10, objM13162q);
                                    }
                                    throw th;
                                }
                            } else {
                                objMo13715d = obj2;
                            }
                            t11 = t12;
                            try {
                                objMo13677f = extensionSchema.mo13718g(t9, reader, objMo13713b, extensionRegistryLite, objMo13715d, objMo13677f, unknownFieldSchema);
                                obj2 = objMo13715d;
                            } catch (Throwable th7) {
                                th = th7;
                                t10 = t11;
                                unknownFieldSchema2 = unknownFieldSchema3;
                                objM13162q = objMo13677f;
                                while (i9 < this.f11780l) {
                                    objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
                                }
                                if (objM13162q != null) {
                                    unknownFieldSchema2.mo13686o(t10, objM13162q);
                                }
                                throw th;
                            }
                        } else {
                            t11 = t12;
                            if (!unknownFieldSchema3.mo13688q(reader)) {
                                if (objMo13677f == null) {
                                    objMo13677f = unknownFieldSchema3.mo13677f(t11);
                                }
                                if (!unknownFieldSchema3.m13684m(objMo13677f, reader)) {
                                }
                            } else if (!reader.mo13279G()) {
                            }
                        }
                        t12 = t11;
                    } catch (Throwable th8) {
                        th = th8;
                        t10 = t12;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
            objM13162q = objMo13677f;
            while (i9 < this.f11780l) {
                objM13162q = m13162q(t9, this.f11778j[i9], objM13162q, unknownFieldSchema, t9);
            }
            if (objM13162q != null) {
                unknownFieldSchema2.mo13686o(t10, objM13162q);
            }
            throw th;
        }
        int i14 = this.f11779k;
        Object objM13162q6 = objMo13677f;
        while (i14 < this.f11780l) {
            objM13162q6 = m13162q(t9, this.f11778j[i14], objM13162q6, unknownFieldSchema, t9);
            i14++;
            t11 = t11;
        }
        T t13 = t11;
        if (objM13162q6 != null) {
            unknownFieldSchema3.mo13686o(t13, objM13162q6);
        }
    }

    /* JADX INFO: renamed from: O */
    public final <K, V> void m13130O(Object obj, int i9, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jM13106Y = m13106Y(m13173x0(i9));
        Object objM13750C = UnsafeUtil.m13750C(obj, jM13106Y);
        if (objM13750C == null) {
            objM13750C = this.f11785q.mo13067e(obj2);
            UnsafeUtil.m13765R(obj, jM13106Y, objM13750C);
        } else if (this.f11785q.mo13069g(objM13750C)) {
            Object objMo13067e = this.f11785q.mo13067e(obj2);
            this.f11785q.mo13063a(objMo13067e, objM13750C);
            UnsafeUtil.m13765R(obj, jM13106Y, objMo13067e);
            objM13750C = objMo13067e;
        }
        Map<?, ?> mapMo13066d = this.f11785q.mo13066d(objM13750C);
        this.f11785q.mo13065c(obj2);
        reader.mo13282J(mapMo13066d, null, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final void m13131P(T t9, T t10, int i9) {
        if (m13121C(t10, i9)) {
            long jM13106Y = m13106Y(m13173x0(i9));
            Unsafe unsafe = f11768s;
            Object object = unsafe.getObject(t10, jM13106Y);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m13136X(i9) + " is present but null: " + t10);
            }
            Schema schemaM13170v = m13170v(i9);
            if (!m13121C(t9, i9)) {
                if (m13099H(object)) {
                    Object objMo13149i = schemaM13170v.mo13149i();
                    schemaM13170v.mo13137a(objMo13149i, object);
                    unsafe.putObject(t9, jM13106Y, objMo13149i);
                } else {
                    unsafe.putObject(t9, jM13106Y, object);
                }
                m13164r0(t9, i9);
                return;
            }
            Object object2 = unsafe.getObject(t9, jM13106Y);
            if (!m13099H(object2)) {
                Object objMo13149i2 = schemaM13170v.mo13149i();
                schemaM13170v.mo13137a(objMo13149i2, object2);
                unsafe.putObject(t9, jM13106Y, objMo13149i2);
                object2 = objMo13149i2;
            }
            schemaM13170v.mo13137a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m13132Q(T t9, T t10, int i9) {
        int iM13136X = m13136X(i9);
        if (m13128J(t10, iM13136X, i9)) {
            long jM13106Y = m13106Y(m13173x0(i9));
            Unsafe unsafe = f11768s;
            Object object = unsafe.getObject(t10, jM13106Y);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m13136X(i9) + " is present but null: " + t10);
            }
            Schema schemaM13170v = m13170v(i9);
            if (!m13128J(t9, iM13136X, i9)) {
                if (m13099H(object)) {
                    Object objMo13149i = schemaM13170v.mo13149i();
                    schemaM13170v.mo13137a(objMo13149i, object);
                    unsafe.putObject(t9, jM13106Y, objMo13149i);
                } else {
                    unsafe.putObject(t9, jM13106Y, object);
                }
                m13165s0(t9, iM13136X, i9);
                return;
            }
            Object object2 = unsafe.getObject(t9, jM13106Y);
            if (!m13099H(object2)) {
                Object objMo13149i2 = schemaM13170v.mo13149i();
                schemaM13170v.mo13137a(objMo13149i2, object2);
                unsafe.putObject(t9, jM13106Y, objMo13149i2);
                object2 = objMo13149i2;
            }
            schemaM13170v.mo13137a(object2, object);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m13133R(T t9, T t10, int i9) {
        int iM13173x0 = m13173x0(i9);
        long jM13106Y = m13106Y(iM13173x0);
        int iM13136X = m13136X(i9);
        switch (m13118w0(iM13173x0)) {
            case 0:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13761N(t9, jM13106Y, UnsafeUtil.m13791x(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 1:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13762O(t9, jM13106Y, UnsafeUtil.m13792y(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 2:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13764Q(t9, jM13106Y, UnsafeUtil.m13748A(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 3:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13764Q(t9, jM13106Y, UnsafeUtil.m13748A(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 4:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 5:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13764Q(t9, jM13106Y, UnsafeUtil.m13748A(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 6:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 7:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13755H(t9, jM13106Y, UnsafeUtil.m13785r(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 8:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13765R(t9, jM13106Y, UnsafeUtil.m13750C(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 9:
                m13131P(t9, t10, i9);
                break;
            case 10:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13765R(t9, jM13106Y, UnsafeUtil.m13750C(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 11:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 12:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 13:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 14:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13764Q(t9, jM13106Y, UnsafeUtil.m13748A(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 15:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13763P(t9, jM13106Y, UnsafeUtil.m13793z(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 16:
                if (m13121C(t10, i9)) {
                    UnsafeUtil.m13764Q(t9, jM13106Y, UnsafeUtil.m13748A(t10, jM13106Y));
                    m13164r0(t9, i9);
                }
                break;
            case 17:
                m13131P(t9, t10, i9);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                this.f11782n.mo13024d(t9, t10, jM13106Y);
                break;
            case 50:
                SchemaUtil.m13427F(this.f11785q, t9, t10, jM13106Y);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
                if (m13128J(t10, iM13136X, i9)) {
                    UnsafeUtil.m13765R(t9, jM13106Y, UnsafeUtil.m13750C(t10, jM13106Y));
                    m13165s0(t9, iM13136X, i9);
                }
                break;
            case 60:
                m13132Q(t9, t10, i9);
                break;
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
                if (m13128J(t10, iM13136X, i9)) {
                    UnsafeUtil.m13765R(t9, jM13106Y, UnsafeUtil.m13750C(t10, jM13106Y));
                    m13165s0(t9, iM13136X, i9);
                }
                break;
            case 68:
                m13132Q(t9, t10, i9);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final Object m13134S(T t9, int i9) {
        Schema schemaM13170v = m13170v(i9);
        long jM13106Y = m13106Y(m13173x0(i9));
        if (!m13121C(t9, i9)) {
            return schemaM13170v.mo13149i();
        }
        Object object = f11768s.getObject(t9, jM13106Y);
        if (m13099H(object)) {
            return object;
        }
        Object objMo13149i = schemaM13170v.mo13149i();
        if (object != null) {
            schemaM13170v.mo13137a(objMo13149i, object);
        }
        return objMo13149i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final Object m13135T(T t9, int i9, int i10) {
        Schema schemaM13170v = m13170v(i10);
        if (!m13128J(t9, i9, i10)) {
            return schemaM13170v.mo13149i();
        }
        Object object = f11768s.getObject(t9, m13106Y(m13173x0(i10)));
        if (m13099H(object)) {
            return object;
        }
        Object objMo13149i = schemaM13170v.mo13149i();
        if (object != null) {
            schemaM13170v.mo13137a(objMo13149i, object);
        }
        return objMo13149i;
    }

    /* JADX INFO: renamed from: X */
    public final int m13136X(int i9) {
        return this.f11769a[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo13137a(T t9, T t10) {
        m13113m(t9);
        t10.getClass();
        for (int i9 = 0; i9 < this.f11769a.length; i9 += 3) {
            m13133R(t9, t10, i9);
        }
        SchemaUtil.m13428G(this.f11783o, t9, t10);
        if (this.f11774f) {
            SchemaUtil.m13426E(this.f11784p, t9, t10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo13138b(T t9) {
        if (m13099H(t9)) {
            if (t9 instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t9;
                generatedMessageLite.m13926q();
                generatedMessageLite.m13925p();
                generatedMessageLite.m13919G();
            }
            int length = this.f11769a.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int iM13173x0 = m13173x0(i9);
                long jM13106Y = m13106Y(iM13173x0);
                int iM13118w0 = m13118w0(iM13173x0);
                if (iM13118w0 != 9) {
                    switch (iM13118w0) {
                        case 17:
                            if (m13121C(t9, i9)) {
                                m13170v(i9).mo13138b(f11768s.getObject(t9, jM13106Y));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        case 30:
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            this.f11782n.mo13023c(t9, jM13106Y);
                            break;
                        case 50:
                            Unsafe unsafe = f11768s;
                            Object object = unsafe.getObject(t9, jM13106Y);
                            if (object != null) {
                                unsafe.putObject(t9, jM13106Y, this.f11785q.mo13064b(object));
                            }
                            break;
                    }
                } else if (m13121C(t9, i9)) {
                    m13170v(i9).mo13138b(f11768s.getObject(t9, jM13106Y));
                }
            }
            this.f11783o.mo13681j(t9);
            if (this.f11774f) {
                this.f11784p.mo13717f(t9);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:58:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public final boolean mo13139c(T t9) {
        int i9;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.f11779k) {
            int i14 = this.f11778j[i13];
            int iM13136X = m13136X(i14);
            int iM13173x0 = m13173x0(i14);
            int i15 = this.f11769a[i14 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i11) {
                if (i16 != 1048575) {
                    i12 = f11768s.getInt(t9, i16);
                }
                i10 = i12;
                i9 = i16;
            } else {
                i9 = i11;
                i10 = i12;
            }
            if (m13100K(iM13173x0) && !m13123D(t9, i14, i9, i10, i17)) {
                return false;
            }
            int iM13118w0 = m13118w0(iM13173x0);
            if (iM13118w0 == 9 || iM13118w0 == 17) {
                if (m13123D(t9, i14, i9, i10, i17) && !m13098E(t9, iM13173x0, m13170v(i14))) {
                    return false;
                }
            } else if (iM13118w0 == 27) {
                if (!m13125F(t9, iM13173x0, i14)) {
                    return false;
                }
            } else if (iM13118w0 == 60 || iM13118w0 == 68) {
                if (m13128J(t9, iM13136X, i14) && !m13098E(t9, iM13173x0, m13170v(i14))) {
                    return false;
                }
            } else if (iM13118w0 != 49) {
                if (iM13118w0 == 50 && !m13126G(t9, iM13173x0, i14)) {
                    return false;
                }
            } else if (!m13125F(t9, iM13173x0, i14)) {
                return false;
            }
            i13++;
            i11 = i9;
            i12 = i10;
        }
        return !this.f11774f || this.f11784p.mo13714c(t9).m13874o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: d */
    public void mo13140d(T t9, byte[] bArr, int i9, int i10, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        if (this.f11776h) {
            m13148h0(t9, bArr, i9, i10, bVar);
        } else {
            m13146g0(t9, bArr, i9, i10, 0, bVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: e */
    public void mo13141e(T t9, Writer writer) {
        if (writer.mo13634k() == Writer.a.DESCENDING) {
            m13119A0(t9, writer);
        } else if (this.f11776h) {
            m13177z0(t9, writer);
        } else {
            m13175y0(t9, writer);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final <K, V> int m13142e0(T t9, byte[] bArr, int i9, int i10, int i11, long j9, ArrayDecoders.b bVar) {
        Unsafe unsafe = f11768s;
        Object objM13168u = m13168u(i11);
        Object object = unsafe.getObject(t9, j9);
        if (this.f11785q.mo13069g(object)) {
            Object objMo13067e = this.f11785q.mo13067e(objM13168u);
            this.f11785q.mo13063a(objMo13067e, object);
            unsafe.putObject(t9, j9, objMo13067e);
            object = objMo13067e;
        }
        this.f11785q.mo13065c(objM13168u);
        return m13157n(bArr, i9, i10, null, this.f11785q.mo13066d(object), bVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: f */
    public void mo13143f(T t9, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        extensionRegistryLite.getClass();
        m13113m(t9);
        m13129N(this.f11783o, this.f11784p, t9, reader, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m13144f0(T t9, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j9, int i16, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f11768s;
        long j10 = this.f11769a[i16 + 2] & 1048575;
        switch (i15) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(t9, j9, Double.valueOf(ArrayDecoders.m13230d(bArr, i9)));
                int i17 = i9 + 8;
                unsafe.putInt(t9, j10, i12);
                return i17;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(t9, j9, Float.valueOf(ArrayDecoders.m13238l(bArr, i9)));
                int i18 = i9 + 4;
                unsafe.putInt(t9, j10, i12);
                return i18;
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                if (i13 != 0) {
                    return i9;
                }
                int iM13222L = ArrayDecoders.m13222L(bArr, i9, bVar);
                unsafe.putObject(t9, j9, Long.valueOf(bVar.f11802b));
                unsafe.putInt(t9, j10, i12);
                return iM13222L;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case 62:
                if (i13 != 0) {
                    return i9;
                }
                int iM13219I = ArrayDecoders.m13219I(bArr, i9, bVar);
                unsafe.putObject(t9, j9, Integer.valueOf(bVar.f11801a));
                unsafe.putInt(t9, j10, i12);
                return iM13219I;
            case SyslogConstants.LOG_NEWS /* 56 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(t9, j9, Long.valueOf(ArrayDecoders.m13236j(bArr, i9)));
                int i19 = i9 + 8;
                unsafe.putInt(t9, j10, i12);
                return i19;
            case 57:
            case 64:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(t9, j9, Integer.valueOf(ArrayDecoders.m13234h(bArr, i9)));
                int i20 = i9 + 4;
                unsafe.putInt(t9, j10, i12);
                return i20;
            case 58:
                if (i13 != 0) {
                    return i9;
                }
                int iM13222L2 = ArrayDecoders.m13222L(bArr, i9, bVar);
                unsafe.putObject(t9, j9, Boolean.valueOf(bVar.f11802b != 0));
                unsafe.putInt(t9, j10, i12);
                return iM13222L2;
            case 59:
                if (i13 != 2) {
                    return i9;
                }
                int iM13219I2 = ArrayDecoders.m13219I(bArr, i9, bVar);
                int i21 = bVar.f11801a;
                if (i21 == 0) {
                    unsafe.putObject(t9, j9, "");
                } else {
                    if ((i14 & 536870912) != 0 && !Utf82.m13827n(bArr, iM13219I2, iM13219I2 + i21)) {
                        throw InvalidProtocolBufferException.m12992d();
                    }
                    unsafe.putObject(t9, j9, new String(bArr, iM13219I2, i21, Internal2.f11735b));
                    iM13219I2 += i21;
                }
                unsafe.putInt(t9, j10, i12);
                return iM13219I2;
            case 60:
                if (i13 != 2) {
                    return i9;
                }
                Object objM13135T = m13135T(t9, i12, i16);
                int iM13225O = ArrayDecoders.m13225O(objM13135T, m13170v(i16), bArr, i9, i10, bVar);
                m13171v0(t9, i12, i16, objM13135T);
                return iM13225O;
            case 61:
                if (i13 != 2) {
                    return i9;
                }
                int iM13228b = ArrayDecoders.m13228b(bArr, i9, bVar);
                unsafe.putObject(t9, j9, bVar.f11803c);
                unsafe.putInt(t9, j10, i12);
                return iM13228b;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                if (i13 != 0) {
                    return i9;
                }
                int iM13219I3 = ArrayDecoders.m13219I(bArr, i9, bVar);
                int i22 = bVar.f11801a;
                Internal2.e eVarM13166t = m13166t(i16);
                if (eVarM13166t == null || eVarM13166t.mo12986a(i22)) {
                    unsafe.putObject(t9, j9, Integer.valueOf(i22));
                    unsafe.putInt(t9, j10, i12);
                } else {
                    m13117w(t9).m13709n(i11, Long.valueOf(i22));
                }
                return iM13219I3;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                if (i13 != 0) {
                    return i9;
                }
                int iM13219I4 = ArrayDecoders.m13219I(bArr, i9, bVar);
                unsafe.putObject(t9, j9, Integer.valueOf(CodedInputStream.m13346b(bVar.f11801a)));
                unsafe.putInt(t9, j10, i12);
                return iM13219I4;
            case 67:
                if (i13 != 0) {
                    return i9;
                }
                int iM13222L3 = ArrayDecoders.m13222L(bArr, i9, bVar);
                unsafe.putObject(t9, j9, Long.valueOf(CodedInputStream.m13347c(bVar.f11802b)));
                unsafe.putInt(t9, j10, i12);
                return iM13222L3;
            case 68:
                if (i13 != 3) {
                    return i9;
                }
                Object objM13135T2 = m13135T(t9, i12, i16);
                int iM13224N = ArrayDecoders.m13224N(objM13135T2, m13170v(i16), bArr, i9, i10, (i11 & (-8)) | 4, bVar);
                m13171v0(t9, i12, i16, objM13135T2);
                return iM13224N;
            default:
                return i9;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: g */
    public boolean mo13145g(T t9, T t10) {
        int length = this.f11769a.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            if (!m13160p(t9, t10, i9)) {
                return false;
            }
        }
        if (!this.f11783o.mo13678g(t9).equals(this.f11783o.mo13678g(t10))) {
            return false;
        }
        if (this.f11774f) {
            return this.f11784p.mo13714c(t9).equals(this.f11784p.mo13714c(t10));
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0090. Please report as an issue. */
    /* JADX INFO: renamed from: g0 */
    public int m13146g0(T t9, byte[] bArr, int i9, int i10, int i11, ArrayDecoders.b bVar) {
        Unsafe unsafe;
        MessageSchema<T> messageSchema;
        int i12;
        int i13;
        int i14;
        int i15;
        T t10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        byte[] bArr2;
        int iM13222L;
        int i27;
        int i28;
        MessageSchema<T> messageSchema2 = this;
        T t11 = t9;
        byte[] bArr3 = bArr;
        int i29 = i10;
        i11 = i11;
        ArrayDecoders.b bVar2 = bVar;
        m13113m(t9);
        Unsafe unsafe2 = f11768s;
        int iM13217G = i9;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = -1;
        int i34 = 1048575;
        while (true) {
            if (iM13217G < i29) {
                int i35 = iM13217G + 1;
                byte b9 = bArr3[iM13217G];
                if (b9 < 0) {
                    int iM13218H = ArrayDecoders.m13218H(b9, bArr3, i35, bVar2);
                    i16 = bVar2.f11801a;
                    i35 = iM13218H;
                } else {
                    i16 = b9;
                }
                int i36 = i16 >>> 3;
                int i37 = i16 & 7;
                int iM13154k0 = i36 > i33 ? messageSchema2.m13154k0(i36, i30 / 3) : messageSchema2.m13152j0(i36);
                if (iM13154k0 == -1) {
                    i17 = i36;
                    i18 = i35;
                    i13 = i16;
                    i19 = i32;
                    i20 = i34;
                    unsafe = unsafe2;
                    i11 = i11;
                    i21 = 0;
                } else {
                    int i38 = messageSchema2.f11769a[iM13154k0 + 1];
                    int iM13118w0 = m13118w0(i38);
                    long jM13106Y = m13106Y(i38);
                    int i39 = i16;
                    if (iM13118w0 <= 17) {
                        int i40 = messageSchema2.f11769a[iM13154k0 + 2];
                        int i41 = 1 << (i40 >>> 20);
                        int i42 = i40 & 1048575;
                        if (i42 != i34) {
                            if (i34 != 1048575) {
                                unsafe2.putInt(t11, i34, i32);
                            }
                            i23 = i42;
                            i22 = unsafe2.getInt(t11, i42);
                        } else {
                            i22 = i32;
                            i23 = i34;
                        }
                        switch (iM13118w0) {
                            case 0:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 1) {
                                    UnsafeUtil.m13761N(t11, jM13106Y, ArrayDecoders.m13230d(bArr2, i35));
                                    iM13217G = i35 + 8;
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 5) {
                                    UnsafeUtil.m13762O(t11, jM13106Y, ArrayDecoders.m13238l(bArr2, i35));
                                    iM13217G = i35 + 4;
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 0) {
                                    iM13222L = ArrayDecoders.m13222L(bArr2, i35, bVar2);
                                    unsafe2.putLong(t9, jM13106Y, bVar2.f11802b);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    iM13217G = iM13222L;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 0) {
                                    iM13217G = ArrayDecoders.m13219I(bArr2, i35, bVar2);
                                    unsafe2.putInt(t11, jM13106Y, bVar2.f11801a);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 1) {
                                    unsafe2.putLong(t9, jM13106Y, ArrayDecoders.m13236j(bArr2, i35));
                                    iM13217G = i35 + 8;
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 5) {
                                    unsafe2.putInt(t11, jM13106Y, ArrayDecoders.m13234h(bArr2, i35));
                                    iM13217G = i35 + 4;
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 0) {
                                    iM13217G = ArrayDecoders.m13222L(bArr2, i35, bVar2);
                                    UnsafeUtil.m13755H(t11, jM13106Y, bVar2.f11802b != 0);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 2) {
                                    iM13217G = (536870912 & i38) == 0 ? ArrayDecoders.m13213C(bArr2, i35, bVar2) : ArrayDecoders.m13216F(bArr2, i35, bVar2);
                                    unsafe2.putObject(t11, jM13106Y, bVar2.f11803c);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 2) {
                                    Object objM13134S = messageSchema2.m13134S(t11, i26);
                                    iM13217G = ArrayDecoders.m13225O(objM13134S, messageSchema2.m13170v(i26), bArr, i35, i10, bVar);
                                    messageSchema2.m13169u0(t11, i26, objM13134S);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 2) {
                                    iM13217G = ArrayDecoders.m13228b(bArr2, i35, bVar2);
                                    unsafe2.putObject(t11, jM13106Y, bVar2.f11803c);
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 0) {
                                    iM13217G = ArrayDecoders.m13219I(bArr2, i35, bVar2);
                                    int i43 = bVar2.f11801a;
                                    Internal2.e eVarM13166t = messageSchema2.m13166t(i26);
                                    if (eVarM13166t == null || eVarM13166t.mo12986a(i43)) {
                                        unsafe2.putInt(t11, jM13106Y, i43);
                                        i32 = i22 | i41;
                                        i30 = i26;
                                        i31 = i25;
                                        i33 = i17;
                                        i34 = i24;
                                    } else {
                                        m13117w(t9).m13709n(i25, Long.valueOf(i43));
                                        i30 = i26;
                                        i32 = i22;
                                        i31 = i25;
                                        i33 = i17;
                                        i34 = i24;
                                        i11 = i11;
                                    }
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                if (i37 == 0) {
                                    iM13217G = ArrayDecoders.m13219I(bArr2, i35, bVar2);
                                    unsafe2.putInt(t11, jM13106Y, CodedInputStream.m13346b(bVar2.f11801a));
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 16:
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    iM13222L = ArrayDecoders.m13222L(bArr2, i35, bVar2);
                                    unsafe2.putLong(t9, jM13106Y, CodedInputStream.m13347c(bVar2.f11802b));
                                    i32 = i22 | i41;
                                    i30 = i26;
                                    iM13217G = iM13222L;
                                    i31 = i25;
                                    i33 = i17;
                                    i34 = i24;
                                    bArr3 = bArr2;
                                } else {
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            case 17:
                                if (i37 == 3) {
                                    Object objM13134S2 = messageSchema2.m13134S(t11, iM13154k0);
                                    iM13217G = ArrayDecoders.m13224N(objM13134S2, messageSchema2.m13170v(iM13154k0), bArr, i35, i10, (i36 << 3) | 4, bVar);
                                    messageSchema2.m13169u0(t11, iM13154k0, objM13134S2);
                                    i32 = i22 | i41;
                                    i34 = i23;
                                    i11 = i11;
                                    i30 = iM13154k0;
                                    i31 = i39;
                                    i33 = i36;
                                    bArr3 = bArr;
                                } else {
                                    i17 = i36;
                                    i24 = i23;
                                    i25 = i39;
                                    i26 = iM13154k0;
                                    i20 = i24;
                                    i11 = i11;
                                    i18 = i35;
                                    i21 = i26;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i25;
                                }
                                break;
                            default:
                                i17 = i36;
                                i26 = iM13154k0;
                                i24 = i23;
                                i25 = i39;
                                i20 = i24;
                                i11 = i11;
                                i18 = i35;
                                i21 = i26;
                                unsafe = unsafe2;
                                i19 = i22;
                                i13 = i25;
                                break;
                        }
                    } else {
                        i17 = i36;
                        i20 = i34;
                        i19 = i32;
                        if (iM13118w0 == 27) {
                            if (i37 == 2) {
                                Internal2.i iVarMo12987B = (Internal2.i) unsafe2.getObject(t11, jM13106Y);
                                if (!iVarMo12987B.mo12988H0()) {
                                    int size = iVarMo12987B.size();
                                    iVarMo12987B = iVarMo12987B.mo12987B(size == 0 ? 10 : size * 2);
                                    unsafe2.putObject(t11, jM13106Y, iVarMo12987B);
                                }
                                iM13217G = ArrayDecoders.m13243q(messageSchema2.m13170v(iM13154k0), i39, bArr, i35, i10, iVarMo12987B, bVar);
                                i30 = iM13154k0;
                                i31 = i39;
                                i34 = i20;
                                i32 = i19;
                                i33 = i17;
                                bArr3 = bArr;
                                i11 = i11;
                            } else {
                                i27 = i35;
                                unsafe = unsafe2;
                                i21 = iM13154k0;
                                i28 = i39;
                                i18 = i27;
                                i13 = i28;
                            }
                        } else if (iM13118w0 <= 49) {
                            int i44 = i35;
                            unsafe = unsafe2;
                            i21 = iM13154k0;
                            i28 = i39;
                            iM13217G = m13150i0(t9, bArr, i35, i10, i39, i17, i37, iM13154k0, i38, iM13118w0, jM13106Y, bVar);
                            if (iM13217G != i44) {
                                messageSchema2 = this;
                                t11 = t9;
                                bArr3 = bArr;
                                i29 = i10;
                                i11 = i11;
                                bVar2 = bVar;
                                i34 = i20;
                                i32 = i19;
                                i30 = i21;
                                i31 = i28;
                                i33 = i17;
                                unsafe2 = unsafe;
                            } else {
                                i18 = iM13217G;
                                i13 = i28;
                            }
                        } else {
                            i27 = i35;
                            unsafe = unsafe2;
                            i21 = iM13154k0;
                            i28 = i39;
                            if (iM13118w0 != 50) {
                                iM13217G = m13144f0(t9, bArr, i27, i10, i28, i17, i37, i38, iM13118w0, jM13106Y, i21, bVar);
                                if (iM13217G != i27) {
                                    messageSchema2 = this;
                                    t11 = t9;
                                    bArr3 = bArr;
                                    i29 = i10;
                                    i11 = i11;
                                    bVar2 = bVar;
                                    i34 = i20;
                                    i32 = i19;
                                    i30 = i21;
                                    i31 = i28;
                                    i33 = i17;
                                    unsafe2 = unsafe;
                                } else {
                                    i18 = iM13217G;
                                    i13 = i28;
                                }
                            } else if (i37 == 2) {
                                iM13217G = m13142e0(t9, bArr, i27, i10, i21, jM13106Y, bVar);
                                if (iM13217G != i27) {
                                    messageSchema2 = this;
                                    t11 = t9;
                                    bArr3 = bArr;
                                    i29 = i10;
                                    i11 = i11;
                                    bVar2 = bVar;
                                    i34 = i20;
                                    i32 = i19;
                                    i30 = i21;
                                    i31 = i28;
                                    i33 = i17;
                                    unsafe2 = unsafe;
                                } else {
                                    i18 = iM13217G;
                                    i13 = i28;
                                }
                            } else {
                                i18 = i27;
                                i13 = i28;
                            }
                        }
                    }
                }
                if (i13 != i11 || i11 == 0) {
                    iM13217G = (!this.f11774f || bVar.f11804d == ExtensionRegistryLite.m13692b()) ? ArrayDecoders.m13217G(i13, bArr, i18, i10, m13117w(t9), bVar) : ArrayDecoders.m13233g(i13, bArr, i18, i10, t9, this.f11773e, this.f11783o, bVar);
                    t11 = t9;
                    bArr3 = bArr;
                    i29 = i10;
                    i31 = i13;
                    messageSchema2 = this;
                    bVar2 = bVar;
                    i34 = i20;
                    i32 = i19;
                    i30 = i21;
                    i33 = i17;
                    unsafe2 = unsafe;
                    i11 = i11;
                } else {
                    i15 = 1048575;
                    messageSchema = this;
                    i12 = i18;
                    i14 = i20;
                    i32 = i19;
                }
            } else {
                int i45 = i34;
                unsafe = unsafe2;
                i11 = i11;
                messageSchema = messageSchema2;
                i12 = iM13217G;
                i13 = i31;
                i14 = i45;
                i15 = 1048575;
            }
        }
        if (i14 != i15) {
            t10 = t9;
            unsafe.putInt(t10, i14, i32);
        } else {
            t10 = t9;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i46 = messageSchema.f11779k; i46 < messageSchema.f11780l; i46++) {
            unknownFieldSetLite = (UnknownFieldSetLite) m13162q(t9, messageSchema.f11778j[i46], unknownFieldSetLite, messageSchema.f11783o, t9);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.f11783o.mo13686o(t10, unknownFieldSetLite);
        }
        if (i11 == 0) {
            if (i12 != i10) {
                throw InvalidProtocolBufferException.m12996h();
            }
        } else if (i12 > i10 || i13 != i11) {
            throw InvalidProtocolBufferException.m12996h();
        }
        return i12;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: h */
    public int mo13147h(T t9) {
        return this.f11776h ? m13174y(t9) : m13172x(t9);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b2 A[PHI: r0 r19 r22 r26 r27 r28
  0x02b2: PHI (r0v18 int) = (r0v14 int), (r0v17 int), (r0v21 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r19v3 int) = (r19v2 int), (r19v2 int), (r19v5 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r22v1 int) = (r22v0 int), (r22v0 int), (r22v3 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r26v2 int) = (r26v1 int), (r26v1 int), (r26v4 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r27v4 int) = (r27v3 int), (r27v3 int), (r27v6 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x02b2: PHI (r28v5 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x029a A[PHI: r0 r19 r22 r26 r27 r28
  0x029a: PHI (r0v19 int) = (r0v14 int), (r0v17 int), (r0v21 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x029a: PHI (r19v4 int) = (r19v2 int), (r19v2 int), (r19v5 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x029a: PHI (r22v2 int) = (r22v0 int), (r22v0 int), (r22v3 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x029a: PHI (r26v3 int) = (r26v1 int), (r26v1 int), (r26v4 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x029a: PHI (r27v5 int) = (r27v3 int), (r27v3 int), (r27v6 int) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]
  0x029a: PHI (r28v6 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:112:0x0307, B:108:0x02e8, B:98:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0089. Please report as an issue. */
    /* JADX INFO: renamed from: h0 */
    public final int m13148h0(T t9, byte[] bArr, int i9, int i10, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int i11;
        int iM13218H;
        int i12;
        int i13;
        int i14;
        Unsafe unsafe;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iM13228b;
        this = this;
        t9 = t9;
        bArr = bArr;
        i10 = i10;
        bVar = bVar;
        m13113m(t9);
        Unsafe unsafe2 = f11768s;
        int i22 = -1;
        int iM13217G = i9;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        while (iM13217G < i10) {
            int i27 = iM13217G + 1;
            byte b9 = bArr[iM13217G];
            if (b9 < 0) {
                iM13218H = ArrayDecoders.m13218H(b9, bArr, i27, bVar);
                i11 = bVar.f11801a;
            } else {
                i11 = b9;
                iM13218H = i27;
            }
            int i28 = i11 >>> 3;
            int i29 = i11 & 7;
            int iM13154k0 = i28 > i23 ? this.m13154k0(i28, i24 / 3) : this.m13152j0(i28);
            if (iM13154k0 == i22) {
                i12 = iM13218H;
                i13 = i28;
                i14 = i22;
                unsafe = unsafe2;
                i15 = 0;
            } else {
                int i30 = this.f11769a[iM13154k0 + 1];
                int iM13118w0 = m13118w0(i30);
                long jM13106Y = m13106Y(i30);
                if (iM13118w0 <= 17) {
                    int i31 = this.f11769a[iM13154k0 + 2];
                    int i32 = 1 << (i31 >>> 20);
                    int i33 = 1048575;
                    int i34 = i31 & 1048575;
                    if (i34 != i26) {
                        if (i26 != 1048575) {
                            unsafe2.putInt(t9, i26, i25);
                            i33 = 1048575;
                        }
                        if (i34 != i33) {
                            i25 = unsafe2.getInt(t9, i34);
                        }
                        i26 = i34;
                    }
                    switch (iM13118w0) {
                        case 0:
                            i13 = i28;
                            i19 = iM13154k0;
                            i20 = iM13218H;
                            i21 = i25;
                            if (i29 != 1) {
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                UnsafeUtil.m13761N(t9, jM13106Y, ArrayDecoders.m13230d(bArr, i20));
                                iM13217G = i20 + 8;
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 1:
                            i13 = i28;
                            bVar = bVar;
                            i20 = iM13218H;
                            i21 = i25;
                            i19 = iM13154k0;
                            if (i29 != 5) {
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                UnsafeUtil.m13762O(t9, jM13106Y, ArrayDecoders.m13238l(bArr, i20));
                                iM13217G = i20 + 4;
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            i20 = iM13218H;
                            i21 = i25;
                            if (i29 != 0) {
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                int iM13222L = ArrayDecoders.m13222L(bArr, i20, bVar);
                                unsafe2.putLong(t9, jM13106Y, bVar.f11802b);
                                i25 = i21 | i32;
                                i24 = i19;
                                iM13217G = iM13222L;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            i20 = iM13218H;
                            i21 = i25;
                            if (i29 != 0) {
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                iM13217G = ArrayDecoders.m13219I(bArr, i20, bVar);
                                unsafe2.putInt(t9, jM13106Y, bVar.f11801a);
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i13 = i28;
                            i19 = iM13154k0;
                            i21 = i25;
                            if (i29 != 1) {
                                i20 = iM13218H;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                i20 = iM13218H;
                                unsafe2.putLong(t9, jM13106Y, ArrayDecoders.m13236j(bArr, iM13218H));
                                iM13217G = i20 + 8;
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i13 = i28;
                            bVar = bVar;
                            i21 = i25;
                            i19 = iM13154k0;
                            if (i29 != 5) {
                                i20 = iM13218H;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                unsafe2.putInt(t9, jM13106Y, ArrayDecoders.m13234h(bArr, iM13218H));
                                iM13217G = iM13218H + 4;
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 7:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            i21 = i25;
                            if (i29 != 0) {
                                i20 = iM13218H;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                int iM13222L2 = ArrayDecoders.m13222L(bArr, iM13218H, bVar);
                                UnsafeUtil.m13755H(t9, jM13106Y, bVar.f11802b != 0);
                                i25 = i21 | i32;
                                iM13217G = iM13222L2;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 8:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            i21 = i25;
                            if (i29 != 2) {
                                i20 = iM13218H;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                iM13217G = (536870912 & i30) == 0 ? ArrayDecoders.m13213C(bArr, iM13218H, bVar) : ArrayDecoders.m13216F(bArr, iM13218H, bVar);
                                unsafe2.putObject(t9, jM13106Y, bVar.f11803c);
                                i25 = i21 | i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 9:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            if (i29 != 2) {
                                i20 = iM13218H;
                                i21 = i25;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                Object objM13134S = this.m13134S(t9, i19);
                                iM13217G = ArrayDecoders.m13225O(objM13134S, this.m13170v(i19), bArr, iM13218H, i10, bVar);
                                this.m13169u0(t9, i19, objM13134S);
                                i25 |= i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 10:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            if (i29 != 2) {
                                i20 = iM13218H;
                                i21 = i25;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                iM13228b = ArrayDecoders.m13228b(bArr, iM13218H, bVar);
                                unsafe2.putObject(t9, jM13106Y, bVar.f11803c);
                                i25 |= i32;
                                iM13217G = iM13228b;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 12:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            if (i29 != 0) {
                                i20 = iM13218H;
                                i21 = i25;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                iM13228b = ArrayDecoders.m13219I(bArr, iM13218H, bVar);
                                unsafe2.putInt(t9, jM13106Y, bVar.f11801a);
                                i25 |= i32;
                                iM13217G = iM13228b;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 15:
                            i13 = i28;
                            bVar = bVar;
                            i19 = iM13154k0;
                            if (i29 != 0) {
                                i20 = iM13218H;
                                i21 = i25;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                iM13217G = ArrayDecoders.m13219I(bArr, iM13218H, bVar);
                                unsafe2.putInt(t9, jM13106Y, CodedInputStream.m13346b(bVar.f11801a));
                                i25 |= i32;
                                i24 = i19;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        case 16:
                            if (i29 != 0) {
                                i13 = i28;
                                i19 = iM13154k0;
                                i20 = iM13218H;
                                i21 = i25;
                                i25 = i21;
                                i15 = i19;
                                unsafe = unsafe2;
                                i12 = i20;
                                i14 = -1;
                            } else {
                                bVar = bVar;
                                int iM13222L3 = ArrayDecoders.m13222L(bArr, iM13218H, bVar);
                                i13 = i28;
                                unsafe2.putLong(t9, jM13106Y, CodedInputStream.m13347c(bVar.f11802b));
                                i25 |= i32;
                                i24 = iM13154k0;
                                iM13217G = iM13222L3;
                                i23 = i13;
                                i22 = -1;
                            }
                            break;
                        default:
                            i13 = i28;
                            i19 = iM13154k0;
                            i20 = iM13218H;
                            i21 = i25;
                            i25 = i21;
                            i15 = i19;
                            unsafe = unsafe2;
                            i12 = i20;
                            i14 = -1;
                            break;
                    }
                } else {
                    i13 = i28;
                    int i35 = i25;
                    bVar = bVar;
                    int i36 = iM13218H;
                    if (iM13118w0 != 27) {
                        if (iM13118w0 <= 49) {
                            i16 = i35;
                            i15 = iM13154k0;
                            i14 = -1;
                            unsafe = unsafe2;
                            i17 = i26;
                            iM13217G = m13150i0(t9, bArr, i36, i10, i11, i13, i29, iM13154k0, i30, iM13118w0, jM13106Y, bVar);
                            if (iM13217G != i36) {
                                i23 = i13;
                                i22 = i14;
                                i26 = i17;
                                i25 = i16;
                            } else {
                                i12 = iM13217G;
                                i26 = i17;
                                i25 = i16;
                            }
                        } else {
                            i16 = i35;
                            i17 = i26;
                            i15 = iM13154k0;
                            unsafe = unsafe2;
                            i18 = i36;
                            i14 = -1;
                            if (iM13118w0 == 50) {
                                if (i29 == 2) {
                                    iM13217G = m13142e0(t9, bArr, i18, i10, i15, jM13106Y, bVar);
                                    if (iM13217G != i18) {
                                        i23 = i13;
                                        i22 = i14;
                                        i26 = i17;
                                        i25 = i16;
                                    } else {
                                        i12 = iM13217G;
                                    }
                                }
                                i26 = i17;
                                i25 = i16;
                            } else {
                                iM13217G = m13144f0(t9, bArr, i18, i10, i11, i13, i29, i30, iM13118w0, jM13106Y, i15, bVar);
                                if (iM13217G != i18) {
                                    i23 = i13;
                                    i22 = i14;
                                    i26 = i17;
                                    i25 = i16;
                                } else {
                                    i12 = iM13217G;
                                    i26 = i17;
                                    i25 = i16;
                                }
                            }
                        }
                        i24 = i15;
                        unsafe2 = unsafe;
                    } else if (i29 == 2) {
                        Internal2.i iVarMo12987B = (Internal2.i) unsafe2.getObject(t9, jM13106Y);
                        if (!iVarMo12987B.mo12988H0()) {
                            int size = iVarMo12987B.size();
                            iVarMo12987B = iVarMo12987B.mo12987B(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t9, jM13106Y, iVarMo12987B);
                        }
                        iM13217G = ArrayDecoders.m13243q(this.m13170v(iM13154k0), i11, bArr, i36, i10, iVarMo12987B, bVar);
                        i24 = iM13154k0;
                        i25 = i35;
                        i23 = i13;
                        i22 = -1;
                    } else {
                        i17 = i26;
                        i15 = iM13154k0;
                        unsafe = unsafe2;
                        i18 = i36;
                        i16 = i35;
                        i14 = -1;
                    }
                    i12 = i18;
                    i26 = i17;
                    i25 = i16;
                }
            }
            iM13217G = ArrayDecoders.m13217G(i11, bArr, i12, i10, m13117w(t9), bVar);
            i23 = i13;
            i22 = i14;
            i24 = i15;
            unsafe2 = unsafe;
        }
        int i37 = i25;
        Unsafe unsafe3 = unsafe2;
        if (i26 != 1048575) {
            unsafe3.putInt(t9, i26, i37);
        }
        if (iM13217G == i10) {
            return iM13217G;
        }
        throw InvalidProtocolBufferException.m12996h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: i */
    public T mo13149i() {
        return (T) this.f11781m.mo13183a(this.f11773e);
    }

    /* JADX INFO: renamed from: i0 */
    public final int m13150i0(T t9, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, long j9, int i15, long j10, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int iM13220J;
        Unsafe unsafe = f11768s;
        Internal2.i iVarMo12987B = (Internal2.i) unsafe.getObject(t9, j10);
        if (!iVarMo12987B.mo12988H0()) {
            int size = iVarMo12987B.size();
            iVarMo12987B = iVarMo12987B.mo12987B(size == 0 ? 10 : size * 2);
            unsafe.putObject(t9, j10, iVarMo12987B);
        }
        switch (i15) {
            case 18:
            case 35:
                if (i13 == 2) {
                    return ArrayDecoders.m13245s(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 1 ? ArrayDecoders.m13231e(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 19:
            case 36:
                if (i13 == 2) {
                    return ArrayDecoders.m13248v(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 5 ? ArrayDecoders.m13239m(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i13 == 2) {
                    return ArrayDecoders.m13252z(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 0 ? ArrayDecoders.m13223M(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 22:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 39:
            case 43:
                if (i13 == 2) {
                    return ArrayDecoders.m13251y(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 0 ? ArrayDecoders.m13220J(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i13 == 2) {
                    return ArrayDecoders.m13247u(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 1 ? ArrayDecoders.m13237k(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 41:
            case 45:
                if (i13 == 2) {
                    return ArrayDecoders.m13246t(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 5 ? ArrayDecoders.m13235i(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 25:
            case 42:
                if (i13 == 2) {
                    return ArrayDecoders.m13244r(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 0 ? ArrayDecoders.m13227a(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 26:
                if (i13 == 2) {
                    return (j9 & 536870912) == 0 ? ArrayDecoders.m13214D(i11, bArr, i9, i10, iVarMo12987B, bVar) : ArrayDecoders.m13215E(i11, bArr, i9, i10, iVarMo12987B, bVar);
                }
                return i9;
            case 27:
                return i13 == 2 ? ArrayDecoders.m13243q(m13170v(i14), i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 28:
                return i13 == 2 ? ArrayDecoders.m13229c(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 30:
            case 44:
                if (i13 == 2) {
                    iM13220J = ArrayDecoders.m13251y(bArr, i9, iVarMo12987B, bVar);
                } else {
                    if (i13 != 0) {
                        return i9;
                    }
                    iM13220J = ArrayDecoders.m13220J(i11, bArr, i9, i10, iVarMo12987B, bVar);
                }
                SchemaUtil.m13422A(t9, i12, iVarMo12987B, m13166t(i14), null, this.f11783o);
                return iM13220J;
            case 33:
            case 47:
                if (i13 == 2) {
                    return ArrayDecoders.m13249w(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 0 ? ArrayDecoders.m13211A(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case 34:
            case 48:
                if (i13 == 2) {
                    return ArrayDecoders.m13250x(bArr, i9, iVarMo12987B, bVar);
                }
                return i13 == 0 ? ArrayDecoders.m13212B(i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                return i13 == 3 ? ArrayDecoders.m13241o(m13170v(i14), i11, bArr, i9, i10, iVarMo12987B, bVar) : i9;
            default:
                return i9;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: j */
    public int mo13151j(T t9) {
        int i9;
        int iM12980f;
        int length = this.f11769a.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int iM13173x0 = m13173x0(i11);
            int iM13136X = m13136X(i11);
            long jM13106Y = m13106Y(iM13173x0);
            int iHashCode = 37;
            switch (m13118w0(iM13173x0)) {
                case 0:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(Double.doubleToLongBits(UnsafeUtil.m13791x(t9, jM13106Y)));
                    i10 = i9 + iM12980f;
                    break;
                case 1:
                    i9 = i10 * 53;
                    iM12980f = Float.floatToIntBits(UnsafeUtil.m13792y(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 2:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(UnsafeUtil.m13748A(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 3:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(UnsafeUtil.m13748A(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 4:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 5:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(UnsafeUtil.m13748A(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 6:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 7:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12977c(UnsafeUtil.m13785r(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 8:
                    i9 = i10 * 53;
                    iM12980f = ((String) UnsafeUtil.m13750C(t9, jM13106Y)).hashCode();
                    i10 = i9 + iM12980f;
                    break;
                case 9:
                    Object objM13750C = UnsafeUtil.m13750C(t9, jM13106Y);
                    if (objM13750C != null) {
                        iHashCode = objM13750C.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 10:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                    i10 = i9 + iM12980f;
                    break;
                case 11:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 12:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 13:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 14:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(UnsafeUtil.m13748A(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 15:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13793z(t9, jM13106Y);
                    i10 = i9 + iM12980f;
                    break;
                case 16:
                    i9 = i10 * 53;
                    iM12980f = Internal2.m12980f(UnsafeUtil.m13748A(t9, jM13106Y));
                    i10 = i9 + iM12980f;
                    break;
                case 17:
                    Object objM13750C2 = UnsafeUtil.m13750C(t9, jM13106Y);
                    if (objM13750C2 != null) {
                        iHashCode = objM13750C2.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                    i10 = i9 + iM12980f;
                    break;
                case 50:
                    i9 = i10 * 53;
                    iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                    i10 = i9 + iM12980f;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(Double.doubleToLongBits(m13108a0(t9, jM13106Y)));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Float.floatToIntBits(m13109b0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(m13111d0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(m13111d0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(m13111d0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12977c(m13107Z(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = ((String) UnsafeUtil.m13750C(t9, jM13106Y)).hashCode();
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(m13111d0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = m13110c0(t9, jM13106Y);
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = Internal2.m12980f(m13111d0(t9, jM13106Y));
                        i10 = i9 + iM12980f;
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, i11)) {
                        i9 = i10 * 53;
                        iM12980f = UnsafeUtil.m13750C(t9, jM13106Y).hashCode();
                        i10 = i9 + iM12980f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i10 * 53) + this.f11783o.mo13678g(t9).hashCode();
        return this.f11774f ? (iHashCode2 * 53) + this.f11784p.mo13714c(t9).hashCode() : iHashCode2;
    }

    /* JADX INFO: renamed from: j0 */
    public final int m13152j0(int i9) {
        if (i9 < this.f11771c || i9 > this.f11772d) {
            return -1;
        }
        return m13167t0(i9, 0);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13153k(T t9, T t10, int i9) {
        return m13121C(t9, i9) == m13121C(t10, i9);
    }

    /* JADX INFO: renamed from: k0 */
    public final int m13154k0(int i9, int i10) {
        if (i9 < this.f11771c || i9 > this.f11772d) {
            return -1;
        }
        return m13167t0(i9, i10);
    }

    /* JADX INFO: renamed from: l0 */
    public final int m13155l0(int i9) {
        return this.f11769a[i9 + 2];
    }

    /* JADX INFO: renamed from: m0 */
    public final <E> void m13156m0(Object obj, long j9, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo13284L(this.f11782n.mo13025e(obj, j9), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: n */
    public final <K, V> int m13157n(byte[] bArr, int i9, int i10, MapEntryLite.a<K, V> aVar, Map<K, V> map, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int iM13219I = ArrayDecoders.m13219I(bArr, i9, bVar);
        int i11 = bVar.f11801a;
        if (i11 < 0 || i11 > i10 - iM13219I) {
            throw InvalidProtocolBufferException.m12999m();
        }
        throw null;
    }

    /* JADX INFO: renamed from: n0 */
    public final <E> void m13158n0(Object obj, int i9, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo13295h(this.f11782n.mo13025e(obj, m13106Y(i9)), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m13159o0(Object obj, int i9, Reader reader) {
        if (m13097B(i9)) {
            UnsafeUtil.m13765R(obj, m13106Y(i9), reader.mo13286N());
        } else if (this.f11775g) {
            UnsafeUtil.m13765R(obj, m13106Y(i9), reader.mo13312y());
        } else {
            UnsafeUtil.m13765R(obj, m13106Y(i9), reader.mo13276D());
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m13160p(T t9, T t10, int i9) {
        int iM13173x0 = m13173x0(i9);
        long jM13106Y = m13106Y(iM13173x0);
        switch (m13118w0(iM13173x0)) {
            case 0:
                return m13153k(t9, t10, i9) && Double.doubleToLongBits(UnsafeUtil.m13791x(t9, jM13106Y)) == Double.doubleToLongBits(UnsafeUtil.m13791x(t10, jM13106Y));
            case 1:
                return m13153k(t9, t10, i9) && Float.floatToIntBits(UnsafeUtil.m13792y(t9, jM13106Y)) == Float.floatToIntBits(UnsafeUtil.m13792y(t10, jM13106Y));
            case 2:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13748A(t9, jM13106Y) == UnsafeUtil.m13748A(t10, jM13106Y);
            case 3:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13748A(t9, jM13106Y) == UnsafeUtil.m13748A(t10, jM13106Y);
            case 4:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 5:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13748A(t9, jM13106Y) == UnsafeUtil.m13748A(t10, jM13106Y);
            case 6:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 7:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13785r(t9, jM13106Y) == UnsafeUtil.m13785r(t10, jM13106Y);
            case 8:
                return m13153k(t9, t10, i9) && SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case 9:
                return m13153k(t9, t10, i9) && SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case 10:
                return m13153k(t9, t10, i9) && SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case 11:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 12:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 13:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 14:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13748A(t9, jM13106Y) == UnsafeUtil.m13748A(t10, jM13106Y);
            case 15:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13793z(t9, jM13106Y) == UnsafeUtil.m13793z(t10, jM13106Y);
            case 16:
                return m13153k(t9, t10, i9) && UnsafeUtil.m13748A(t9, jM13106Y) == UnsafeUtil.m13748A(t10, jM13106Y);
            case 17:
                return m13153k(t9, t10, i9) && SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                return SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case 50:
                return SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 68:
                return m13127I(t9, t10, i9) && SchemaUtil.m13432K(UnsafeUtil.m13750C(t9, jM13106Y), UnsafeUtil.m13750C(t10, jM13106Y));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m13161p0(Object obj, int i9, Reader reader) {
        if (m13097B(i9)) {
            reader.mo13275C(this.f11782n.mo13025e(obj, m13106Y(i9)));
        } else {
            reader.mo13274B(this.f11782n.mo13025e(obj, m13106Y(i9)));
        }
    }

    /* JADX INFO: renamed from: q */
    public final <UT, UB> UB m13162q(Object obj, int i9, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj2) {
        Internal2.e eVarM13166t;
        int iM13136X = m13136X(i9);
        Object objM13750C = UnsafeUtil.m13750C(obj, m13106Y(m13173x0(i9)));
        return (objM13750C == null || (eVarM13166t = m13166t(i9)) == null) ? ub : (UB) m13163r(i9, iM13136X, this.f11785q.mo13066d(objM13750C), eVarM13166t, ub, unknownFieldSchema, obj2);
    }

    /* JADX INFO: renamed from: r */
    public final <K, V, UT, UB> UB m13163r(int i9, int i10, Map<K, V> map, Internal2.e eVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj) {
        this.f11785q.mo13065c(m13168u(i9));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.mo12986a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.mo13677f(obj);
                }
                ByteString.h hVarM13322q = ByteString.m13322q(MapEntryLite.m13048b(null, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.m13049d(hVarM13322q.m13344b(), null, next.getKey(), next.getValue());
                    unknownFieldSchema.mo13675d(ub, i10, hVarM13322q.m13343a());
                    it.remove();
                } catch (IOException e9) {
                    throw new RuntimeException(e9);
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m13164r0(T t9, int i9) {
        int iM13155l0 = m13155l0(i9);
        long j9 = 1048575 & iM13155l0;
        if (j9 == 1048575) {
            return;
        }
        UnsafeUtil.m13763P(t9, j9, (1 << (iM13155l0 >>> 20)) | UnsafeUtil.m13793z(t9, j9));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m13165s0(T t9, int i9, int i10) {
        UnsafeUtil.m13763P(t9, m13155l0(i10) & 1048575, i9);
    }

    /* JADX INFO: renamed from: t */
    public final Internal2.e m13166t(int i9) {
        return (Internal2.e) this.f11770b[((i9 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: t0 */
    public final int m13167t0(int i9, int i10) {
        int length = (this.f11769a.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int iM13136X = m13136X(i12);
            if (i9 == iM13136X) {
                return i12;
            }
            if (i9 < iM13136X) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    public final Object m13168u(int i9) {
        return this.f11770b[(i9 / 3) * 2];
    }

    /* JADX INFO: renamed from: u0 */
    public final void m13169u0(T t9, int i9, Object obj) {
        f11768s.putObject(t9, m13106Y(m13173x0(i9)), obj);
        m13164r0(t9, i9);
    }

    /* JADX INFO: renamed from: v */
    public final Schema m13170v(int i9) {
        int i10 = (i9 / 3) * 2;
        Schema schema = (Schema) this.f11770b[i10];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaM13209c = Protobuf.m13207a().m13209c((Class) this.f11770b[i10 + 1]);
        this.f11770b[i10] = schemaM13209c;
        return schemaM13209c;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13171v0(T t9, int i9, int i10, Object obj) {
        f11768s.putObject(t9, m13106Y(m13173x0(i10)), obj);
        m13165s0(t9, i9, i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[PHI: r6
  0x0077: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v9 int)
  (r6v1 int)
 binds: [B:20:0x005e, B:224:0x04c8, B:221:0x04bd, B:215:0x04a1, B:212:0x048f, B:209:0x047f, B:206:0x0471, B:203:0x0463, B:200:0x0458, B:197:0x044e, B:194:0x0440, B:191:0x0432, B:188:0x041e, B:164:0x032d, B:158:0x030f, B:152:0x02f1, B:146:0x02d3, B:140:0x02b5, B:134:0x0297, B:128:0x0279, B:122:0x025b, B:116:0x023d, B:110:0x0220, B:104:0x0203, B:98:0x01e6, B:92:0x01c9, B:85:0x01a9, B:80:0x0175, B:77:0x0169, B:74:0x0159, B:71:0x0149, B:68:0x0139, B:65:0x012d, B:62:0x0121, B:59:0x0114, B:53:0x00f6, B:50:0x00e3, B:47:0x00d2, B:44:0x00c3, B:41:0x00b4, B:39:0x00ae, B:37:0x00a7, B:34:0x009c, B:31:0x008d, B:28:0x007e, B:25:0x0076, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: x */
    public final int m13172x(T t9) {
        int i9;
        int i10;
        int iM13513i;
        int iM13507d;
        int iM13488J;
        boolean z9;
        int iM13458f;
        int iM13461i;
        int iM13498T;
        int iM13500V;
        Unsafe unsafe = f11768s;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < this.f11769a.length) {
            int iM13173x0 = m13173x0(i13);
            int iM13136X = m13136X(i13);
            int iM13118w0 = m13118w0(iM13173x0);
            if (iM13118w0 <= 17) {
                i9 = this.f11769a[i13 + 2];
                int i16 = i9 & i11;
                i10 = 1 << (i9 >>> 20);
                if (i16 != i12) {
                    i15 = unsafe.getInt(t9, i16);
                    i12 = i16;
                }
            } else {
                i9 = (!this.f11777i || iM13118w0 < FieldType.DOUBLE_LIST_PACKED.m13887id() || iM13118w0 > FieldType.SINT64_LIST_PACKED.m13887id()) ? 0 : this.f11769a[i13 + 2] & i11;
                i10 = 0;
            }
            long jM13106Y = m13106Y(iM13173x0);
            switch (iM13118w0) {
                case 0:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13513i(iM13136X, 0.0d);
                        i14 += iM13513i;
                    }
                    break;
                case 1:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13521q(iM13136X, 0.0f);
                        i14 += iM13513i;
                    }
                    break;
                case 2:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13528x(iM13136X, unsafe.getLong(t9, jM13106Y));
                        i14 += iM13513i;
                    }
                    break;
                case 3:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13501W(iM13136X, unsafe.getLong(t9, jM13106Y));
                        i14 += iM13513i;
                    }
                    break;
                case 4:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13526v(iM13136X, unsafe.getInt(t9, jM13106Y));
                        i14 += iM13513i;
                    }
                    break;
                case 5:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13519o(iM13136X, 0L);
                        i14 += iM13513i;
                    }
                    break;
                case 6:
                    if ((i15 & i10) != 0) {
                        iM13513i = CodedOutputStream.m13517m(iM13136X, 0);
                        i14 += iM13513i;
                    }
                    break;
                case 7:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13507d(iM13136X, true);
                        i14 += iM13507d;
                    }
                    break;
                case 8:
                    if ((i15 & i10) != 0) {
                        Object object = unsafe.getObject(t9, jM13106Y);
                        iM13507d = object instanceof ByteString ? CodedOutputStream.m13511g(iM13136X, (ByteString) object) : CodedOutputStream.m13496R(iM13136X, (String) object);
                        i14 += iM13507d;
                    }
                    break;
                case 9:
                    if ((i15 & i10) != 0) {
                        iM13507d = SchemaUtil.m13467o(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i13));
                        i14 += iM13507d;
                    }
                    break;
                case 10:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13511g(iM13136X, (ByteString) unsafe.getObject(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 11:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13499U(iM13136X, unsafe.getInt(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 12:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13515k(iM13136X, unsafe.getInt(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 13:
                    if ((i15 & i10) != 0) {
                        iM13488J = CodedOutputStream.m13488J(iM13136X, 0);
                        i14 += iM13488J;
                    }
                    break;
                case 14:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13490L(iM13136X, 0L);
                        i14 += iM13507d;
                    }
                    break;
                case 15:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13492N(iM13136X, unsafe.getInt(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 16:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13494P(iM13136X, unsafe.getLong(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 17:
                    if ((i15 & i10) != 0) {
                        iM13507d = CodedOutputStream.m13523s(iM13136X, (MessageLite) unsafe.getObject(t9, jM13106Y), m13170v(i13));
                        i14 += iM13507d;
                    }
                    break;
                case 18:
                    iM13507d = SchemaUtil.m13460h(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13507d;
                    break;
                case 19:
                    z9 = false;
                    iM13458f = SchemaUtil.m13458f(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 20:
                    z9 = false;
                    iM13458f = SchemaUtil.m13465m(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 21:
                    z9 = false;
                    iM13458f = SchemaUtil.m13476x(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 22:
                    z9 = false;
                    iM13458f = SchemaUtil.m13463k(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 23:
                    z9 = false;
                    iM13458f = SchemaUtil.m13460h(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 24:
                    z9 = false;
                    iM13458f = SchemaUtil.m13458f(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 25:
                    z9 = false;
                    iM13458f = SchemaUtil.m13448a(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 26:
                    iM13507d = SchemaUtil.m13473u(iM13136X, (List) unsafe.getObject(t9, jM13106Y));
                    i14 += iM13507d;
                    break;
                case 27:
                    iM13507d = SchemaUtil.m13468p(iM13136X, (List) unsafe.getObject(t9, jM13106Y), m13170v(i13));
                    i14 += iM13507d;
                    break;
                case 28:
                    iM13507d = SchemaUtil.m13452c(iM13136X, (List) unsafe.getObject(t9, jM13106Y));
                    i14 += iM13507d;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    iM13507d = SchemaUtil.m13474v(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13507d;
                    break;
                case 30:
                    z9 = false;
                    iM13458f = SchemaUtil.m13454d(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    z9 = false;
                    iM13458f = SchemaUtil.m13458f(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 32:
                    z9 = false;
                    iM13458f = SchemaUtil.m13460h(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 33:
                    z9 = false;
                    iM13458f = SchemaUtil.m13469q(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 34:
                    z9 = false;
                    iM13458f = SchemaUtil.m13471s(iM13136X, (List) unsafe.getObject(t9, jM13106Y), false);
                    i14 += iM13458f;
                    break;
                case 35:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 36:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 37:
                    iM13461i = SchemaUtil.m13466n((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 38:
                    iM13461i = SchemaUtil.m13477y((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 39:
                    iM13461i = SchemaUtil.m13464l((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 40:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 41:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 42:
                    iM13461i = SchemaUtil.m13450b((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 43:
                    iM13461i = SchemaUtil.m13475w((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 44:
                    iM13461i = SchemaUtil.m13456e((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 45:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 46:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 47:
                    iM13461i = SchemaUtil.m13470r((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case 48:
                    iM13461i = SchemaUtil.m13472t((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i9, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13488J = iM13498T + iM13500V + iM13461i;
                        i14 += iM13488J;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    iM13507d = SchemaUtil.m13462j(iM13136X, (List) unsafe.getObject(t9, jM13106Y), m13170v(i13));
                    i14 += iM13507d;
                    break;
                case 50:
                    iM13507d = this.f11785q.mo13068f(iM13136X, unsafe.getObject(t9, jM13106Y), m13168u(i13));
                    i14 += iM13507d;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13513i(iM13136X, 0.0d);
                        i14 += iM13507d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13521q(iM13136X, 0.0f);
                        i14 += iM13507d;
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13528x(iM13136X, m13111d0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13501W(iM13136X, m13111d0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13526v(iM13136X, m13110c0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13519o(iM13136X, 0L);
                        i14 += iM13507d;
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13488J = CodedOutputStream.m13517m(iM13136X, 0);
                        i14 += iM13488J;
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13507d(iM13136X, true);
                        i14 += iM13507d;
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, i13)) {
                        Object object2 = unsafe.getObject(t9, jM13106Y);
                        iM13507d = object2 instanceof ByteString ? CodedOutputStream.m13511g(iM13136X, (ByteString) object2) : CodedOutputStream.m13496R(iM13136X, (String) object2);
                        i14 += iM13507d;
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = SchemaUtil.m13467o(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i13));
                        i14 += iM13507d;
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13511g(iM13136X, (ByteString) unsafe.getObject(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13499U(iM13136X, m13110c0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13515k(iM13136X, m13110c0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13488J = CodedOutputStream.m13488J(iM13136X, 0);
                        i14 += iM13488J;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13490L(iM13136X, 0L);
                        i14 += iM13507d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13492N(iM13136X, m13110c0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13494P(iM13136X, m13111d0(t9, jM13106Y));
                        i14 += iM13507d;
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, i13)) {
                        iM13507d = CodedOutputStream.m13523s(iM13136X, (MessageLite) unsafe.getObject(t9, jM13106Y), m13170v(i13));
                        i14 += iM13507d;
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        int iM13176z = i14 + m13176z(this.f11783o, t9);
        return this.f11774f ? iM13176z + this.f11784p.mo13714c(t9).m13871l() : iM13176z;
    }

    /* JADX INFO: renamed from: x0 */
    public final int m13173x0(int i9) {
        return this.f11769a[i9 + 1];
    }

    /* JADX INFO: renamed from: y */
    public final int m13174y(T t9) {
        int iM13513i;
        int iM13461i;
        int iM13498T;
        int iM13500V;
        Unsafe unsafe = f11768s;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f11769a.length; i10 += 3) {
            int iM13173x0 = m13173x0(i10);
            int iM13118w0 = m13118w0(iM13173x0);
            int iM13136X = m13136X(i10);
            long jM13106Y = m13106Y(iM13173x0);
            int i11 = (iM13118w0 < FieldType.DOUBLE_LIST_PACKED.m13887id() || iM13118w0 > FieldType.SINT64_LIST_PACKED.m13887id()) ? 0 : this.f11769a[i10 + 2] & 1048575;
            switch (iM13118w0) {
                case 0:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13513i(iM13136X, 0.0d);
                        i9 += iM13513i;
                    }
                    break;
                case 1:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13521q(iM13136X, 0.0f);
                        i9 += iM13513i;
                    }
                    break;
                case 2:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13528x(iM13136X, UnsafeUtil.m13748A(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 3:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13501W(iM13136X, UnsafeUtil.m13748A(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 4:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13526v(iM13136X, UnsafeUtil.m13793z(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 5:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13519o(iM13136X, 0L);
                        i9 += iM13513i;
                    }
                    break;
                case 6:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13517m(iM13136X, 0);
                        i9 += iM13513i;
                    }
                    break;
                case 7:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13507d(iM13136X, true);
                        i9 += iM13513i;
                    }
                    break;
                case 8:
                    if (m13121C(t9, i10)) {
                        Object objM13750C = UnsafeUtil.m13750C(t9, jM13106Y);
                        iM13513i = objM13750C instanceof ByteString ? CodedOutputStream.m13511g(iM13136X, (ByteString) objM13750C) : CodedOutputStream.m13496R(iM13136X, (String) objM13750C);
                        i9 += iM13513i;
                    }
                    break;
                case 9:
                    if (m13121C(t9, i10)) {
                        iM13513i = SchemaUtil.m13467o(iM13136X, UnsafeUtil.m13750C(t9, jM13106Y), m13170v(i10));
                        i9 += iM13513i;
                    }
                    break;
                case 10:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13511g(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 11:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13499U(iM13136X, UnsafeUtil.m13793z(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 12:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13515k(iM13136X, UnsafeUtil.m13793z(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 13:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13488J(iM13136X, 0);
                        i9 += iM13513i;
                    }
                    break;
                case 14:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13490L(iM13136X, 0L);
                        i9 += iM13513i;
                    }
                    break;
                case 15:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13492N(iM13136X, UnsafeUtil.m13793z(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 16:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13494P(iM13136X, UnsafeUtil.m13748A(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 17:
                    if (m13121C(t9, i10)) {
                        iM13513i = CodedOutputStream.m13523s(iM13136X, (MessageLite) UnsafeUtil.m13750C(t9, jM13106Y), m13170v(i10));
                        i9 += iM13513i;
                    }
                    break;
                case 18:
                    iM13513i = SchemaUtil.m13460h(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 19:
                    iM13513i = SchemaUtil.m13458f(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 20:
                    iM13513i = SchemaUtil.m13465m(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 21:
                    iM13513i = SchemaUtil.m13476x(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 22:
                    iM13513i = SchemaUtil.m13463k(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 23:
                    iM13513i = SchemaUtil.m13460h(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 24:
                    iM13513i = SchemaUtil.m13458f(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 25:
                    iM13513i = SchemaUtil.m13448a(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 26:
                    iM13513i = SchemaUtil.m13473u(iM13136X, m13101L(t9, jM13106Y));
                    i9 += iM13513i;
                    break;
                case 27:
                    iM13513i = SchemaUtil.m13468p(iM13136X, m13101L(t9, jM13106Y), m13170v(i10));
                    i9 += iM13513i;
                    break;
                case 28:
                    iM13513i = SchemaUtil.m13452c(iM13136X, m13101L(t9, jM13106Y));
                    i9 += iM13513i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    iM13513i = SchemaUtil.m13474v(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 30:
                    iM13513i = SchemaUtil.m13454d(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    iM13513i = SchemaUtil.m13458f(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 32:
                    iM13513i = SchemaUtil.m13460h(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 33:
                    iM13513i = SchemaUtil.m13469q(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 34:
                    iM13513i = SchemaUtil.m13471s(iM13136X, m13101L(t9, jM13106Y), false);
                    i9 += iM13513i;
                    break;
                case 35:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 36:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 37:
                    iM13461i = SchemaUtil.m13466n((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 38:
                    iM13461i = SchemaUtil.m13477y((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 39:
                    iM13461i = SchemaUtil.m13464l((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 40:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 41:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 42:
                    iM13461i = SchemaUtil.m13450b((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 43:
                    iM13461i = SchemaUtil.m13475w((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 44:
                    iM13461i = SchemaUtil.m13456e((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 45:
                    iM13461i = SchemaUtil.m13459g((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 46:
                    iM13461i = SchemaUtil.m13461i((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 47:
                    iM13461i = SchemaUtil.m13470r((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case 48:
                    iM13461i = SchemaUtil.m13472t((List) unsafe.getObject(t9, jM13106Y));
                    if (iM13461i > 0) {
                        if (this.f11777i) {
                            unsafe.putInt(t9, i11, iM13461i);
                        }
                        iM13498T = CodedOutputStream.m13498T(iM13136X);
                        iM13500V = CodedOutputStream.m13500V(iM13461i);
                        iM13513i = iM13498T + iM13500V + iM13461i;
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    iM13513i = SchemaUtil.m13462j(iM13136X, m13101L(t9, jM13106Y), m13170v(i10));
                    i9 += iM13513i;
                    break;
                case 50:
                    iM13513i = this.f11785q.mo13068f(iM13136X, UnsafeUtil.m13750C(t9, jM13106Y), m13168u(i10));
                    i9 += iM13513i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13513i(iM13136X, 0.0d);
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13521q(iM13136X, 0.0f);
                        i9 += iM13513i;
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13528x(iM13136X, m13111d0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13501W(iM13136X, m13111d0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13526v(iM13136X, m13110c0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13519o(iM13136X, 0L);
                        i9 += iM13513i;
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13517m(iM13136X, 0);
                        i9 += iM13513i;
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13507d(iM13136X, true);
                        i9 += iM13513i;
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, i10)) {
                        Object objM13750C2 = UnsafeUtil.m13750C(t9, jM13106Y);
                        iM13513i = objM13750C2 instanceof ByteString ? CodedOutputStream.m13511g(iM13136X, (ByteString) objM13750C2) : CodedOutputStream.m13496R(iM13136X, (String) objM13750C2);
                        i9 += iM13513i;
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = SchemaUtil.m13467o(iM13136X, UnsafeUtil.m13750C(t9, jM13106Y), m13170v(i10));
                        i9 += iM13513i;
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13511g(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13499U(iM13136X, m13110c0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13515k(iM13136X, m13110c0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13488J(iM13136X, 0);
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13490L(iM13136X, 0L);
                        i9 += iM13513i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13492N(iM13136X, m13110c0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13494P(iM13136X, m13111d0(t9, jM13106Y));
                        i9 += iM13513i;
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, i10)) {
                        iM13513i = CodedOutputStream.m13523s(iM13136X, (MessageLite) UnsafeUtil.m13750C(t9, jM13106Y), m13170v(i10));
                        i9 += iM13513i;
                    }
                    break;
            }
        }
        return i9 + m13176z(this.f11783o, t9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: y0 */
    public final void m13175y0(T t9, Writer writer) {
        Iterator itM13875s;
        Map.Entry<?, ?> entry;
        int i9;
        if (this.f11774f) {
            FieldSet<T> fieldSetMo13714c = this.f11784p.mo13714c(t9);
            if (fieldSetMo13714c.m13872m()) {
                itM13875s = null;
                entry = null;
            } else {
                itM13875s = fieldSetMo13714c.m13875s();
                entry = (Map.Entry) itM13875s.next();
            }
        } else {
            itM13875s = null;
            entry = null;
        }
        int length = this.f11769a.length;
        Unsafe unsafe = f11768s;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iM13173x0 = m13173x0(i12);
            int iM13136X = m13136X(i12);
            int iM13118w0 = m13118w0(iM13173x0);
            if (iM13118w0 <= 17) {
                int i14 = this.f11769a[i12 + 2];
                int i15 = i14 & i10;
                if (i15 != i11) {
                    i13 = unsafe.getInt(t9, i15);
                    i11 = i15;
                }
                i9 = 1 << (i14 >>> 20);
            } else {
                i9 = 0;
            }
            while (entry != null && this.f11784p.mo13712a(entry) <= iM13136X) {
                this.f11784p.mo13721j(writer, entry);
                entry = itM13875s.hasNext() ? (Map.Entry) itM13875s.next() : null;
            }
            long jM13106Y = m13106Y(iM13173x0);
            switch (iM13118w0) {
                case 0:
                    if ((i9 & i13) != 0) {
                        writer.mo13628e(iM13136X, m13114o(t9, jM13106Y));
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 1:
                    if ((i9 & i13) != 0) {
                        writer.mo13613G(iM13136X, m13116s(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 2:
                    if ((i9 & i13) != 0) {
                        writer.mo13641r(iM13136X, unsafe.getLong(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 3:
                    if ((i9 & i13) != 0) {
                        writer.mo13637n(iM13136X, unsafe.getLong(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 4:
                    if ((i9 & i13) != 0) {
                        writer.mo13646w(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 5:
                    if ((i9 & i13) != 0) {
                        writer.mo13633j(iM13136X, unsafe.getLong(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 6:
                    if ((i9 & i13) != 0) {
                        writer.mo13627d(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 7:
                    if ((i9 & i13) != 0) {
                        writer.mo13642s(iM13136X, m13112l(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 8:
                    if ((i9 & i13) != 0) {
                        m13122C0(iM13136X, unsafe.getObject(t9, jM13106Y), writer);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 9:
                    if ((i9 & i13) != 0) {
                        writer.mo13630g(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 10:
                    if ((i9 & i13) != 0) {
                        writer.mo13609C(iM13136X, (ByteString) unsafe.getObject(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 11:
                    if ((i9 & i13) != 0) {
                        writer.mo13625b(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 12:
                    if ((i9 & i13) != 0) {
                        writer.mo13616J(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 13:
                    if ((i9 & i13) != 0) {
                        writer.mo13644u(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 14:
                    if ((i9 & i13) != 0) {
                        writer.mo13649z(iM13136X, unsafe.getLong(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 15:
                    if ((i9 & i13) != 0) {
                        writer.mo13620N(iM13136X, unsafe.getInt(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 16:
                    if ((i9 & i13) != 0) {
                        writer.mo13612F(iM13136X, unsafe.getLong(t9, jM13106Y));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 17:
                    if ((i9 & i13) != 0) {
                        writer.mo13638o(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 18:
                    SchemaUtil.m13437P(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 19:
                    SchemaUtil.m13441T(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 20:
                    SchemaUtil.m13444W(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 21:
                    SchemaUtil.m13457e0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 22:
                    SchemaUtil.m13443V(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 23:
                    SchemaUtil.m13440S(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 24:
                    SchemaUtil.m13439R(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 25:
                    SchemaUtil.m13435N(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 26:
                    SchemaUtil.m13453c0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer);
                    break;
                case 27:
                    SchemaUtil.m13445X(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, m13170v(i12));
                    break;
                case 28:
                    SchemaUtil.m13436O(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m13455d0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 30:
                    SchemaUtil.m13438Q(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m13446Y(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 32:
                    SchemaUtil.m13447Z(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 33:
                    SchemaUtil.m13449a0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 34:
                    SchemaUtil.m13451b0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 35:
                    SchemaUtil.m13437P(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 36:
                    SchemaUtil.m13441T(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 37:
                    SchemaUtil.m13444W(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 38:
                    SchemaUtil.m13457e0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 39:
                    SchemaUtil.m13443V(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 40:
                    SchemaUtil.m13440S(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 41:
                    SchemaUtil.m13439R(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 42:
                    SchemaUtil.m13435N(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 43:
                    SchemaUtil.m13455d0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 44:
                    SchemaUtil.m13438Q(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 45:
                    SchemaUtil.m13446Y(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 46:
                    SchemaUtil.m13447Z(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 47:
                    SchemaUtil.m13449a0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case 48:
                    SchemaUtil.m13451b0(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m13442U(m13136X(i12), (List) unsafe.getObject(t9, jM13106Y), writer, m13170v(i12));
                    break;
                case 50:
                    m13120B0(writer, iM13136X, unsafe.getObject(t9, jM13106Y), i12);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13628e(iM13136X, m13108a0(t9, jM13106Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13613G(iM13136X, m13109b0(t9, jM13106Y));
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13641r(iM13136X, m13111d0(t9, jM13106Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13637n(iM13136X, m13111d0(t9, jM13106Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13646w(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13633j(iM13136X, m13111d0(t9, jM13106Y));
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13627d(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13642s(iM13136X, m13107Z(t9, jM13106Y));
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, i12)) {
                        m13122C0(iM13136X, unsafe.getObject(t9, jM13106Y), writer);
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13630g(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i12));
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13609C(iM13136X, (ByteString) unsafe.getObject(t9, jM13106Y));
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13625b(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13616J(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13644u(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13649z(iM13136X, m13111d0(t9, jM13106Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13620N(iM13136X, m13110c0(t9, jM13106Y));
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13612F(iM13136X, m13111d0(t9, jM13106Y));
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, i12)) {
                        writer.mo13638o(iM13136X, unsafe.getObject(t9, jM13106Y), m13170v(i12));
                    }
                    break;
            }
            i12 += 3;
            i10 = 1048575;
        }
        while (entry != null) {
            this.f11784p.mo13721j(writer, entry);
            entry = itM13875s.hasNext() ? (Map.Entry) itM13875s.next() : null;
        }
        m13124D0(this.f11783o, t9, writer);
    }

    /* JADX INFO: renamed from: z */
    public final <UT, UB> int m13176z(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t9) {
        return unknownFieldSchema.mo13679h(unknownFieldSchema.mo13678g(t9));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: z0 */
    public final void m13177z0(T t9, Writer writer) {
        Iterator itM13875s;
        Map.Entry<?, ?> entry;
        if (this.f11774f) {
            FieldSet<T> fieldSetMo13714c = this.f11784p.mo13714c(t9);
            if (fieldSetMo13714c.m13872m()) {
                itM13875s = null;
                entry = null;
            } else {
                itM13875s = fieldSetMo13714c.m13875s();
                entry = (Map.Entry) itM13875s.next();
            }
        } else {
            itM13875s = null;
            entry = null;
        }
        int length = this.f11769a.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int iM13173x0 = m13173x0(i9);
            int iM13136X = m13136X(i9);
            while (entry != null && this.f11784p.mo13712a(entry) <= iM13136X) {
                this.f11784p.mo13721j(writer, entry);
                entry = itM13875s.hasNext() ? (Map.Entry) itM13875s.next() : null;
            }
            switch (m13118w0(iM13173x0)) {
                case 0:
                    if (m13121C(t9, i9)) {
                        writer.mo13628e(iM13136X, m13114o(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 1:
                    if (m13121C(t9, i9)) {
                        writer.mo13613G(iM13136X, m13116s(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 2:
                    if (m13121C(t9, i9)) {
                        writer.mo13641r(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 3:
                    if (m13121C(t9, i9)) {
                        writer.mo13637n(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 4:
                    if (m13121C(t9, i9)) {
                        writer.mo13646w(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 5:
                    if (m13121C(t9, i9)) {
                        writer.mo13633j(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 6:
                    if (m13121C(t9, i9)) {
                        writer.mo13627d(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 7:
                    if (m13121C(t9, i9)) {
                        writer.mo13642s(iM13136X, m13112l(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 8:
                    if (m13121C(t9, i9)) {
                        m13122C0(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    }
                    break;
                case 9:
                    if (m13121C(t9, i9)) {
                        writer.mo13630g(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(i9));
                    }
                    break;
                case 10:
                    if (m13121C(t9, i9)) {
                        writer.mo13609C(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 11:
                    if (m13121C(t9, i9)) {
                        writer.mo13625b(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 12:
                    if (m13121C(t9, i9)) {
                        writer.mo13616J(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 13:
                    if (m13121C(t9, i9)) {
                        writer.mo13644u(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 14:
                    if (m13121C(t9, i9)) {
                        writer.mo13649z(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 15:
                    if (m13121C(t9, i9)) {
                        writer.mo13620N(iM13136X, m13096A(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 16:
                    if (m13121C(t9, i9)) {
                        writer.mo13612F(iM13136X, m13102M(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 17:
                    if (m13121C(t9, i9)) {
                        writer.mo13638o(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(i9));
                    }
                    break;
                case 18:
                    SchemaUtil.m13437P(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m13441T(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m13444W(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m13457e0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m13443V(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m13440S(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m13439R(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m13435N(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m13453c0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    break;
                case 27:
                    SchemaUtil.m13445X(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, m13170v(i9));
                    break;
                case 28:
                    SchemaUtil.m13436O(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m13455d0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m13438Q(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m13446Y(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m13447Z(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m13449a0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 34:
                    SchemaUtil.m13451b0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, false);
                    break;
                case 35:
                    SchemaUtil.m13437P(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m13441T(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m13444W(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 38:
                    SchemaUtil.m13457e0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 39:
                    SchemaUtil.m13443V(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m13440S(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m13439R(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m13435N(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m13455d0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m13438Q(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m13446Y(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m13447Z(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m13449a0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m13451b0(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m13442U(m13136X(i9), (List) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer, m13170v(i9));
                    break;
                case 50:
                    m13120B0(writer, iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), i9);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13628e(iM13136X, m13108a0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13613G(iM13136X, m13109b0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 53:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13641r(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13637n(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13646w(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13633j(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 57:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13627d(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 58:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13642s(iM13136X, m13107Z(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 59:
                    if (m13128J(t9, iM13136X, i9)) {
                        m13122C0(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), writer);
                    }
                    break;
                case 60:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13630g(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(i9));
                    }
                    break;
                case 61:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13609C(iM13136X, (ByteString) UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 62:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13625b(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13616J(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 64:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13644u(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13649z(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13620N(iM13136X, m13110c0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 67:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13612F(iM13136X, m13111d0(t9, m13106Y(iM13173x0)));
                    }
                    break;
                case 68:
                    if (m13128J(t9, iM13136X, i9)) {
                        writer.mo13638o(iM13136X, UnsafeUtil.m13750C(t9, m13106Y(iM13173x0)), m13170v(i9));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11784p.mo13721j(writer, entry);
            entry = itM13875s.hasNext() ? (Map.Entry) itM13875s.next() : null;
        }
        m13124D0(this.f11783o, t9, writer);
    }
}
