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
/* JADX INFO: loaded from: classes3.dex */
public final class MessageSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: r */
    public static final int[] f26154r = new int[0];

    /* JADX INFO: renamed from: s */
    public static final Unsafe f26155s = UnsafeUtil.m25730D();

    /* JADX INFO: renamed from: a */
    public final int[] f26156a;

    /* JADX INFO: renamed from: b */
    public final Object[] f26157b;

    /* JADX INFO: renamed from: c */
    public final int f26158c;

    /* JADX INFO: renamed from: d */
    public final int f26159d;

    /* JADX INFO: renamed from: e */
    public final MessageLite f26160e;

    /* JADX INFO: renamed from: f */
    public final boolean f26161f;

    /* JADX INFO: renamed from: g */
    public final boolean f26162g;

    /* JADX INFO: renamed from: h */
    public final boolean f26163h;

    /* JADX INFO: renamed from: i */
    public final boolean f26164i;

    /* JADX INFO: renamed from: j */
    public final int[] f26165j;

    /* JADX INFO: renamed from: k */
    public final int f26166k;

    /* JADX INFO: renamed from: l */
    public final int f26167l;

    /* JADX INFO: renamed from: m */
    public final NewInstanceSchema f26168m;

    /* JADX INFO: renamed from: n */
    public final ListFieldSchema f26169n;

    /* JADX INFO: renamed from: o */
    public final UnknownFieldSchema<?, ?> f26170o;

    /* JADX INFO: renamed from: p */
    public final ExtensionSchema<?> f26171p;

    /* JADX INFO: renamed from: q */
    public final MapFieldSchema f26172q;

    public MessageSchema(int[] iArr, Object[] objArr, int i10, int i11, MessageLite messageLite, boolean z9, boolean z10, int[] iArr2, int i12, int i13, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.f26156a = iArr;
        this.f26157b = objArr;
        this.f26158c = i10;
        this.f26159d = i11;
        this.f26162g = messageLite instanceof GeneratedMessageLite;
        this.f26163h = z9;
        this.f26161f = extensionSchema != null && extensionSchema.mo25695e(messageLite);
        this.f26164i = z10;
        this.f26165j = iArr2;
        this.f26166k = i12;
        this.f26167l = i13;
        this.f26168m = newInstanceSchema;
        this.f26169n = listFieldSchema;
        this.f26170o = unknownFieldSchema;
        this.f26171p = extensionSchema;
        this.f26160e = messageLite;
        this.f26172q = mapFieldSchema;
    }

    /* JADX INFO: renamed from: A */
    public static <T> int m25075A(T t10, long j10) {
        return UnsafeUtil.m25772z(t10, j10);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m25076B(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static boolean m25077E(Object obj, int i10, Schema schema) {
        return schema.mo25118c(UnsafeUtil.m25729C(obj, m25085Y(i10)));
    }

    /* JADX INFO: renamed from: H */
    public static boolean m25078H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).m25896E();
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m25079K(int i10) {
        return (i10 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: L */
    public static List<?> m25080L(Object obj, long j10) {
        return (List) UnsafeUtil.m25729C(obj, j10);
    }

    /* JADX INFO: renamed from: M */
    public static <T> long m25081M(T t10, long j10) {
        return UnsafeUtil.m25727A(t10, j10);
    }

    /* JADX INFO: renamed from: U */
    public static <T> MessageSchema<T> m25082U(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? m25084W((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : m25083V((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: V */
    public static <T> MessageSchema<T> m25083V(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        boolean z9 = structuralMessageInfo.mo25057c() == ProtoSyntax.PROTO3;
        FieldInfo[] fieldInfoArrM25630e = structuralMessageInfo.m25630e();
        if (fieldInfoArrM25630e.length != 0) {
            FieldInfo fieldInfo = fieldInfoArrM25630e[0];
            throw null;
        }
        int length = fieldInfoArrM25630e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (fieldInfoArrM25630e.length > 0) {
            FieldInfo fieldInfo2 = fieldInfoArrM25630e[0];
            throw null;
        }
        int[] iArrM25629d = structuralMessageInfo.m25629d();
        if (iArrM25629d == null) {
            iArrM25629d = f26154r;
        }
        if (fieldInfoArrM25630e.length > 0) {
            FieldInfo fieldInfo3 = fieldInfoArrM25630e[0];
            throw null;
        }
        int[] iArr2 = f26154r;
        int[] iArr3 = f26154r;
        int[] iArr4 = new int[iArrM25629d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM25629d, 0, iArr4, 0, iArrM25629d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM25629d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM25629d.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, 0, 0, structuralMessageInfo.mo25056b(), z9, true, iArr4, iArrM25629d.length, iArrM25629d.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x024f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0255  */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x026f  */
    /* JADX WARN: Code duplicated, block: B:163:0x031f  */
    /* JADX WARN: Code duplicated, block: B:179:0x036d  */
    /* JADX WARN: Code duplicated, block: B:182:0x037a  */
    /* JADX INFO: renamed from: W */
    public static <T> MessageSchema<T> m25084W(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i27;
        int i28;
        Field fieldM25094q0;
        char cCharAt9;
        int i29;
        int i30;
        int i31;
        Object obj;
        Field fieldM25094q1;
        int i32;
        Object obj2;
        Field fieldM25094q2;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        boolean z9 = rawMessageInfo.mo25057c() == ProtoSyntax.PROTO3;
        String strM25250e = rawMessageInfo.m25250e();
        int length = strM25250e.length();
        char c10 = 55296;
        if (strM25250e.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i10 = i37 + 1;
                if (strM25250e.charAt(i37) < 55296) {
                    break;
                }
                i37 = i10;
            }
        } else {
            i10 = 1;
        }
        int i38 = i10 + 1;
        int iCharAt6 = strM25250e.charAt(i10);
        if (iCharAt6 >= 55296) {
            int i39 = iCharAt6 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                cCharAt13 = strM25250e.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            iCharAt6 = i39 | (cCharAt13 << i40);
            i38 = i36;
        }
        if (iCharAt6 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            i11 = 0;
            iArr = f26154r;
            i12 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt7 = strM25250e.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i20 = i41 + 1;
                    cCharAt8 = strM25250e.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i20;
                }
                iCharAt7 = i42 | (cCharAt8 << i43);
                i41 = i20;
            }
            int i44 = i41 + 1;
            int iCharAt8 = strM25250e.charAt(i41);
            if (iCharAt8 >= 55296) {
                int i45 = iCharAt8 & 8191;
                int i46 = 13;
                while (true) {
                    i19 = i44 + 1;
                    cCharAt7 = strM25250e.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i19;
                }
                iCharAt8 = i45 | (cCharAt7 << i46);
                i44 = i19;
            }
            int i47 = i44 + 1;
            iCharAt = strM25250e.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i18 = i47 + 1;
                    cCharAt6 = strM25250e.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i18;
                }
                iCharAt = i48 | (cCharAt6 << i49);
                i47 = i18;
            }
            int i50 = i47 + 1;
            iCharAt2 = strM25250e.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i17 = i50 + 1;
                    cCharAt5 = strM25250e.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i17;
                }
                iCharAt2 = i51 | (cCharAt5 << i52);
                i50 = i17;
            }
            int i53 = i50 + 1;
            iCharAt3 = strM25250e.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i16 = i53 + 1;
                    cCharAt4 = strM25250e.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i16;
                }
                iCharAt3 = i54 | (cCharAt4 << i55);
                i53 = i16;
            }
            int i56 = i53 + 1;
            iCharAt4 = strM25250e.charAt(i53);
            if (iCharAt4 >= 55296) {
                int i57 = iCharAt4 & 8191;
                int i58 = 13;
                while (true) {
                    i15 = i56 + 1;
                    cCharAt3 = strM25250e.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i15;
                }
                iCharAt4 = i57 | (cCharAt3 << i58);
                i56 = i15;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strM25250e.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i14 = i59 + 1;
                    cCharAt2 = strM25250e.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i14;
                }
                iCharAt9 = i60 | (cCharAt2 << i61);
                i59 = i14;
            }
            int i62 = i59 + 1;
            iCharAt5 = strM25250e.charAt(i59);
            if (iCharAt5 >= 55296) {
                int i63 = iCharAt5 & 8191;
                int i64 = 13;
                while (true) {
                    i13 = i62 + 1;
                    cCharAt = strM25250e.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i13;
                }
                iCharAt5 = i63 | (cCharAt << i64);
                i62 = i13;
            }
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
            i11 = (iCharAt7 * 2) + iCharAt8;
            i12 = iCharAt7;
            i38 = i62;
        }
        Unsafe unsafe = f26155s;
        Object[] objArrM25249d = rawMessageInfo.m25249d();
        Class<?> cls = rawMessageInfo.mo25056b().getClass();
        int[] iArr2 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i65 = iCharAt5 + iCharAt4;
        int i66 = iCharAt5;
        int i67 = i65;
        int i68 = 0;
        int i69 = 0;
        while (i38 < length) {
            int i70 = i38 + 1;
            int iCharAt10 = strM25250e.charAt(i38);
            if (iCharAt10 >= c10) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i35 = i72 + 1;
                    cCharAt12 = strM25250e.charAt(i72);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i35;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i21 = i35;
            } else {
                i21 = i70;
            }
            int i74 = i21 + 1;
            int iCharAt11 = strM25250e.charAt(i21);
            if (iCharAt11 >= c10) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i34 = i76 + 1;
                    cCharAt11 = strM25250e.charAt(i76);
                    i22 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i34;
                    length = i22;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i23 = i34;
            } else {
                i22 = length;
                i23 = i74;
            }
            int i78 = iCharAt11 & 255;
            int i79 = iCharAt5;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i80 = i68;
            if (i78 >= 51) {
                int i81 = i23 + 1;
                int iCharAt12 = strM25250e.charAt(i23);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i82 = iCharAt12 & 8191;
                    int i83 = 13;
                    while (true) {
                        i33 = i81 + 1;
                        cCharAt10 = strM25250e.charAt(i81);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i82 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i81 = i33;
                        c11 = 55296;
                    }
                    iCharAt12 = i82 | (cCharAt10 << i83);
                    i81 = i33;
                }
                int i84 = i78 - 51;
                int i85 = i81;
                if (i84 == 9 || i84 == 17) {
                    i30 = i11 + 1;
                    objArr[((i69 / 3) * 2) + 1] = objArrM25249d[i11];
                } else {
                    if (i84 == 12 && !z9) {
                        i30 = i11 + 1;
                        objArr[((i69 / 3) * 2) + 1] = objArrM25249d[i11];
                    }
                    i31 = iCharAt12 * 2;
                    obj = objArrM25249d[i31];
                    if (obj instanceof Field) {
                        fieldM25094q1 = (Field) obj;
                    } else {
                        fieldM25094q1 = m25094q0(cls, (String) obj);
                        objArrM25249d[i31] = fieldM25094q1;
                    }
                    i24 = iCharAt;
                    i25 = iCharAt2;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM25094q1);
                    i32 = i31 + 1;
                    obj2 = objArrM25249d[i32];
                    if (obj2 instanceof Field) {
                        fieldM25094q2 = (Field) obj2;
                    } else {
                        fieldM25094q2 = m25094q0(cls, (String) obj2);
                        objArrM25249d[i32] = fieldM25094q2;
                    }
                    strM25250e = strM25250e;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM25094q2);
                    z9 = z9;
                    i27 = i85;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i28 = 0;
                }
                i11 = i30;
                i31 = iCharAt12 * 2;
                obj = objArrM25249d[i31];
                if (obj instanceof Field) {
                    fieldM25094q1 = (Field) obj;
                } else {
                    fieldM25094q1 = m25094q0(cls, (String) obj);
                    objArrM25249d[i31] = fieldM25094q1;
                }
                i24 = iCharAt;
                i25 = iCharAt2;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM25094q1);
                i32 = i31 + 1;
                obj2 = objArrM25249d[i32];
                if (obj2 instanceof Field) {
                    fieldM25094q2 = (Field) obj2;
                } else {
                    fieldM25094q2 = m25094q0(cls, (String) obj2);
                    objArrM25249d[i32] = fieldM25094q2;
                }
                strM25250e = strM25250e;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM25094q2);
                z9 = z9;
                i27 = i85;
                iObjectFieldOffset = iObjectFieldOffset4;
                i28 = 0;
            } else {
                i24 = iCharAt;
                i25 = iCharAt2;
                int i86 = i11 + 1;
                Field fieldM25094q3 = m25094q0(cls, (String) objArrM25249d[i11]);
                if (i78 == 9 || i78 == 17) {
                    objArr[((i69 / 3) * 2) + 1] = fieldM25094q3.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i29 = i11 + 2;
                        objArr[((i69 / 3) * 2) + 1] = objArrM25249d[i86];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        if (!z9) {
                            i29 = i11 + 2;
                            objArr[((i69 / 3) * 2) + 1] = objArrM25249d[i86];
                        }
                    } else if (i78 == 50) {
                        int i87 = i66 + 1;
                        iArr[i66] = i69;
                        int i88 = (i69 / 3) * 2;
                        int i89 = i11 + 2;
                        objArr[i88] = objArrM25249d[i86];
                        if ((iCharAt11 & 2048) != 0) {
                            i86 = i11 + 3;
                            objArr[i88 + 1] = objArrM25249d[i89];
                            i66 = i87;
                        } else {
                            i66 = i87;
                            i26 = i89;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM25094q3);
                        i11 = i26;
                        if ((iCharAt11 & 4096) == 4096 || i78 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i27 = i23;
                            i28 = 0;
                        } else {
                            int i90 = i23 + 1;
                            int iCharAt13 = strM25250e.charAt(i23);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i27 = i90 + 1;
                                    cCharAt9 = strM25250e.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i27;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i27 = i90;
                            }
                            int i93 = (i12 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM25249d[i93];
                            if (obj3 instanceof Field) {
                                fieldM25094q0 = (Field) obj3;
                            } else {
                                fieldM25094q0 = m25094q0(cls, (String) obj3);
                                objArrM25249d[i93] = fieldM25094q0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM25094q0);
                            i28 = iCharAt13 % 32;
                        }
                        if (i78 >= 18 && i78 <= 49) {
                            iArr[i67] = iObjectFieldOffset;
                            i67++;
                        }
                    }
                    i26 = i29;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM25094q3);
                    i11 = i26;
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i27 = i23;
                        i28 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i27 = i23;
                        i28 = 0;
                    }
                    if (i78 >= 18) {
                        iArr[i67] = iObjectFieldOffset;
                        i67++;
                    }
                }
                i26 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM25094q3);
                i11 = i26;
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i27 = i23;
                    i28 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i27 = i23;
                    i28 = 0;
                }
                if (i78 >= 18) {
                    iArr[i67] = iObjectFieldOffset;
                    i67++;
                }
            }
            int i94 = i69 + 1;
            iArr2[i69] = iCharAt10;
            int i95 = i69 + 2;
            iArr2[i94] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i78 << 20) | iObjectFieldOffset;
            i69 += 3;
            iArr2[i95] = (i28 << 20) | iObjectFieldOffset2;
            z9 = z9;
            iCharAt = i24;
            iCharAt5 = i79;
            i38 = i27;
            length = i22;
            strM25250e = strM25250e;
            i68 = i80;
            iCharAt2 = i25;
            c10 = 55296;
        }
        return new MessageSchema<>(iArr2, objArr, iCharAt, iCharAt2, rawMessageInfo.mo25056b(), z9, false, iArr, iCharAt5, i65, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: Y */
    public static long m25085Y(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: Z */
    public static <T> boolean m25086Z(T t10, long j10) {
        return ((Boolean) UnsafeUtil.m25729C(t10, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> double m25087a0(T t10, long j10) {
        return ((Double) UnsafeUtil.m25729C(t10, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> float m25088b0(T t10, long j10) {
        return ((Float) UnsafeUtil.m25729C(t10, j10)).floatValue();
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> int m25089c0(T t10, long j10) {
        return ((Integer) UnsafeUtil.m25729C(t10, j10)).intValue();
    }

    /* JADX INFO: renamed from: d0 */
    public static <T> long m25090d0(T t10, long j10) {
        return ((Long) UnsafeUtil.m25729C(t10, j10)).longValue();
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m25091l(T t10, long j10) {
        return UnsafeUtil.m25764r(t10, j10);
    }

    /* JADX INFO: renamed from: m */
    public static void m25092m(Object obj) {
        if (m25078H(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: o */
    public static <T> double m25093o(T t10, long j10) {
        return UnsafeUtil.m25770x(t10, j10);
    }

    /* JADX INFO: renamed from: q0 */
    public static Field m25094q0(Class<?> cls, String str) {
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
    public static <T> float m25095s(T t10, long j10) {
        return UnsafeUtil.m25771y(t10, j10);
    }

    /* JADX INFO: renamed from: w */
    public static UnknownFieldSetLite m25096w(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.m25673c()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteM25677k = UnknownFieldSetLite.m25677k();
        generatedMessageLite.unknownFields = unknownFieldSetLiteM25677k;
        return unknownFieldSetLiteM25677k;
    }

    /* JADX INFO: renamed from: w0 */
    public static int m25097w0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: A0 */
    public final void m25098A0(T t10, Writer writer) {
        Iterator itM25846g;
        Map.Entry<?, ?> entry;
        m25103D0(this.f26170o, t10, writer);
        if (this.f26161f) {
            FieldSet<T> fieldSetMo25693c = this.f26171p.mo25693c(t10);
            if (fieldSetMo25693c.m25851m()) {
                itM25846g = null;
                entry = null;
            } else {
                itM25846g = fieldSetMo25693c.m25846g();
                entry = (Map.Entry) itM25846g.next();
            }
        } else {
            itM25846g = null;
            entry = null;
        }
        for (int length = this.f26156a.length - 3; length >= 0; length -= 3) {
            int iM25152x0 = m25152x0(length);
            int iM25115X = m25115X(length);
            while (entry != null && this.f26171p.mo25691a(entry) > iM25115X) {
                this.f26171p.mo25700j(writer, entry);
                entry = itM25846g.hasNext() ? (Map.Entry) itM25846g.next() : null;
            }
            switch (m25097w0(iM25152x0)) {
                case 0:
                    if (m25100C(t10, length)) {
                        writer.mo25607e(iM25115X, m25093o(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 1:
                    if (m25100C(t10, length)) {
                        writer.mo25592G(iM25115X, m25095s(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 2:
                    if (m25100C(t10, length)) {
                        writer.mo25620r(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 3:
                    if (m25100C(t10, length)) {
                        writer.mo25616n(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 4:
                    if (m25100C(t10, length)) {
                        writer.mo25625w(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 5:
                    if (m25100C(t10, length)) {
                        writer.mo25612j(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 6:
                    if (m25100C(t10, length)) {
                        writer.mo25606d(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 7:
                    if (m25100C(t10, length)) {
                        writer.mo25621s(iM25115X, m25091l(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 8:
                    if (m25100C(t10, length)) {
                        m25101C0(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    }
                    break;
                case 9:
                    if (m25100C(t10, length)) {
                        writer.mo25609g(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(length));
                    }
                    break;
                case 10:
                    if (m25100C(t10, length)) {
                        writer.mo25588C(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 11:
                    if (m25100C(t10, length)) {
                        writer.mo25604b(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 12:
                    if (m25100C(t10, length)) {
                        writer.mo25595J(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 13:
                    if (m25100C(t10, length)) {
                        writer.mo25623u(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 14:
                    if (m25100C(t10, length)) {
                        writer.mo25628z(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 15:
                    if (m25100C(t10, length)) {
                        writer.mo25599N(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 16:
                    if (m25100C(t10, length)) {
                        writer.mo25591F(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 17:
                    if (m25100C(t10, length)) {
                        writer.mo25617o(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(length));
                    }
                    break;
                case 18:
                    SchemaUtil.m25416P(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m25420T(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m25423W(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m25436e0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m25422V(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m25419S(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m25418R(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m25414N(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m25432c0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    break;
                case 27:
                    SchemaUtil.m25424X(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, m25149v(length));
                    break;
                case 28:
                    SchemaUtil.m25415O(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m25434d0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m25417Q(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m25425Y(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m25426Z(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m25428a0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 34:
                    SchemaUtil.m25430b0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 35:
                    SchemaUtil.m25416P(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m25420T(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m25423W(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 38:
                    SchemaUtil.m25436e0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 39:
                    SchemaUtil.m25422V(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m25419S(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m25418R(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m25414N(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m25434d0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m25417Q(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m25425Y(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m25426Z(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m25428a0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m25430b0(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m25421U(m25115X(length), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, m25149v(length));
                    break;
                case 50:
                    m25099B0(writer, iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), length);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25607e(iM25115X, m25087a0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25592G(iM25115X, m25088b0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25620r(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25616n(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25625w(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25612j(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25606d(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25621s(iM25115X, m25086Z(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, length)) {
                        m25101C0(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25609g(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(length));
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25588C(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25604b(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25595J(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25623u(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25628z(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25599N(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25591F(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, length)) {
                        writer.mo25617o(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f26171p.mo25700j(writer, entry);
            entry = itM25846g.hasNext() ? (Map.Entry) itM25846g.next() : null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final <K, V> void m25099B0(Writer writer, int i10, Object obj, int i11) {
        if (obj != null) {
            this.f26172q.mo25044c(m25147u(i11));
            writer.mo25611i(i10, null, this.f26172q.mo25049h(obj));
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m25100C(T t10, int i10) {
        int iM25134l0 = m25134l0(i10);
        long j10 = 1048575 & iM25134l0;
        if (j10 != 1048575) {
            return (UnsafeUtil.m25772z(t10, j10) & (1 << (iM25134l0 >>> 20))) != 0;
        }
        int iM25152x0 = m25152x0(i10);
        long jM25085Y = m25085Y(iM25152x0);
        switch (m25097w0(iM25152x0)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.m25770x(t10, jM25085Y)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.m25771y(t10, jM25085Y)) != 0;
            case 2:
                return UnsafeUtil.m25727A(t10, jM25085Y) != 0;
            case 3:
                return UnsafeUtil.m25727A(t10, jM25085Y) != 0;
            case 4:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 5:
                return UnsafeUtil.m25727A(t10, jM25085Y) != 0;
            case 6:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 7:
                return UnsafeUtil.m25764r(t10, jM25085Y);
            case 8:
                Object objM25729C = UnsafeUtil.m25729C(t10, jM25085Y);
                if (objM25729C instanceof String) {
                    return !((String) objM25729C).isEmpty();
                }
                if (objM25729C instanceof ByteString3) {
                    return !ByteString3.f26202i.equals(objM25729C);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.m25729C(t10, jM25085Y) != null;
            case 10:
                return !ByteString3.f26202i.equals(UnsafeUtil.m25729C(t10, jM25085Y));
            case 11:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 12:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 13:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 14:
                return UnsafeUtil.m25727A(t10, jM25085Y) != 0;
            case 15:
                return UnsafeUtil.m25772z(t10, jM25085Y) != 0;
            case 16:
                return UnsafeUtil.m25727A(t10, jM25085Y) != 0;
            case 17:
                return UnsafeUtil.m25729C(t10, jM25085Y) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m25101C0(int i10, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.mo25615m(i10, (String) obj);
        } else {
            writer.mo25588C(i10, (ByteString3) obj);
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m25102D(T t10, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m25100C(t10, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: D0 */
    public final <UT, UB> void m25103D0(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10, Writer writer) {
        unknownFieldSchema.mo25670t(unknownFieldSchema.mo25657g(t10), writer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public final <N> boolean m25104F(Object obj, int i10, int i11) {
        List list = (List) UnsafeUtil.m25729C(obj, m25085Y(i10));
        if (list.isEmpty()) {
            return true;
        }
        Schema schemaM25149v = m25149v(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!schemaM25149v.mo25118c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m25105G(T t10, int i10, int i11) {
        if (this.f26172q.mo25049h(UnsafeUtil.m25729C(t10, m25085Y(i10))).isEmpty()) {
            return true;
        }
        this.f26172q.mo25044c(m25147u(i11));
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m25106I(T t10, T t11, int i10) {
        long jM25134l0 = m25134l0(i10) & 1048575;
        return UnsafeUtil.m25772z(t10, jM25134l0) == UnsafeUtil.m25772z(t11, jM25134l0);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m25107J(T t10, int i10, int i11) {
        return UnsafeUtil.m25772z(t10, (long) (m25134l0(i11) & 1048575)) == i10;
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
    public final <UT, UB, ET extends FieldSet.b<ET>> void m25108N(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        UnknownFieldSchema unknownFieldSchema2;
        T t11;
        int i10;
        Object objM25141q;
        T t12;
        Object objMo25694d;
        ExtensionRegistryLite extensionRegistryLite2;
        int i11;
        Object objM25141q2;
        int i12;
        Object objM25141q3;
        Object obj;
        UnknownFieldSchema unknownFieldSchema3 = unknownFieldSchema;
        T t13 = t10;
        ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite;
        Object objMo25656f = null;
        Object obj2 = null;
        while (true) {
            try {
                int iMo25252A = reader.mo25252A();
                int iM25131j0 = m25131j0(iMo25252A);
                if (iM25131j0 >= 0) {
                    t11 = t13;
                    try {
                        int iM25152x0 = m25152x0(iM25131j0);
                        try {
                            switch (m25097w0(iM25152x0)) {
                                case 0:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25740N(t11, m25085Y(iM25152x0), reader.readDouble());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 1:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25741O(t11, m25085Y(iM25152x0), reader.readFloat());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 2:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25743Q(t11, m25085Y(iM25152x0), reader.mo25264M());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 3:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25743Q(t11, m25085Y(iM25152x0), reader.mo25269c());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 4:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), reader.mo25257F());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 5:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25743Q(t11, m25085Y(iM25152x0), reader.mo25270d());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 6:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), reader.mo25275i());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 7:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25734H(t11, m25085Y(iM25152x0), reader.mo25276j());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 8:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m25138o0(t11, iM25152x0, reader);
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 9:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite = (MessageLite) m25113S(t11, iM25131j0);
                                    reader.mo25268b(messageLite, m25149v(iM25131j0), extensionRegistryLite2);
                                    m25148u0(t11, iM25131j0, messageLite);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 10:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), reader.mo25255D());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 11:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), reader.mo25280n());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 12:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    int iMo25285s = reader.mo25285s();
                                    Internal2.e eVarM25145t = m25145t(iM25131j0);
                                    if (eVarM25145t == null || eVarM25145t.mo24965a(iMo25285s)) {
                                        UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), iMo25285s);
                                        m25143r0(t11, iM25131j0);
                                        objMo25656f = obj;
                                    } else {
                                        objMo25656f = SchemaUtil.m25412L(t11, iMo25252A, iMo25285s, obj, unknownFieldSchema2);
                                    }
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 13:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), reader.mo25259H());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 14:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25743Q(t11, m25085Y(iM25152x0), reader.mo25278l());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 15:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25742P(t11, m25085Y(iM25152x0), reader.mo25287u());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 16:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m25743Q(t11, m25085Y(iM25152x0), reader.mo25288v());
                                    m25143r0(t11, iM25131j0);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 17:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite2 = (MessageLite) m25113S(t11, iM25131j0);
                                    reader.mo25277k(messageLite2, m25149v(iM25131j0), extensionRegistryLite2);
                                    m25148u0(t11, iM25131j0, messageLite2);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 18:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25262K(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 19:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25256E(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 20:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25281o(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 21:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25279m(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 22:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25283q(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 23:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25266O(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 24:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25286t(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 25:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25290x(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 26:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m25140p0(t11, iM25152x0, reader);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 27:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m25137n0(t10, iM25152x0, reader, m25149v(iM25131j0), extensionRegistryLite);
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 28:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25260I(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25273g(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 30:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List<Integer> listMo25004e = this.f26169n.mo25004e(t11, m25085Y(iM25152x0));
                                    reader.mo25284r(listMo25004e);
                                    objMo25656f = SchemaUtil.m25401A(t10, iMo25252A, listMo25004e, m25145t(iM25131j0), objMo25656f, unknownFieldSchema);
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25271e(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 32:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25282p(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 33:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25267a(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 34:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25272f(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 35:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25262K(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 36:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25256E(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 37:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25281o(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 38:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25279m(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 39:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25283q(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 40:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25266O(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 41:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25286t(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 42:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25290x(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 43:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25273g(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 44:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List<Integer> listMo25004e2 = this.f26169n.mo25004e(t11, m25085Y(iM25152x0));
                                    reader.mo25284r(listMo25004e2);
                                    objMo25656f = SchemaUtil.m25401A(t10, iMo25252A, listMo25004e2, m25145t(iM25131j0), objMo25656f, unknownFieldSchema);
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 45:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25271e(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 46:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25282p(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 47:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25267a(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 48:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.mo25272f(this.f26169n.mo25004e(t11, m25085Y(iM25152x0)));
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    try {
                                        m25135m0(t10, m25085Y(iM25152x0), reader, m25149v(iM25131j0), extensionRegistryLite);
                                        objMo25656f = obj;
                                    } catch (InvalidProtocolBufferException.a unused) {
                                        objMo25656f = obj;
                                        try {
                                            if (!unknownFieldSchema2.mo25667q(reader)) {
                                                if (objMo25656f == null) {
                                                    objMo25656f = unknownFieldSchema2.mo25656f(t11);
                                                }
                                                if (!unknownFieldSchema2.m25663m(objMo25656f, reader)) {
                                                    objM25141q2 = objMo25656f;
                                                    for (i11 = this.f26166k; i11 < this.f26167l; i11++) {
                                                        objM25141q2 = m25141q(t10, this.f26165j[i11], objM25141q2, unknownFieldSchema, t10);
                                                    }
                                                    if (objM25141q2 != null) {
                                                        unknownFieldSchema2.mo25665o(t11, objM25141q2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.mo25258G()) {
                                                objM25141q3 = objMo25656f;
                                                for (i12 = this.f26166k; i12 < this.f26167l; i12++) {
                                                    objM25141q3 = m25141q(t10, this.f26165j[i12], objM25141q3, unknownFieldSchema, t10);
                                                }
                                                if (objM25141q3 != null) {
                                                    unknownFieldSchema2.mo25665o(t11, objM25141q3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objMo25656f = obj;
                                        objM25141q = objMo25656f;
                                        for (i10 = this.f26166k; i10 < this.f26167l; i10++) {
                                            objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
                                        }
                                        if (objM25141q != null) {
                                            unknownFieldSchema2.mo25665o(t11, objM25141q);
                                        }
                                        throw th;
                                    }
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 50:
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    try {
                                        m25109O(t10, iM25131j0, m25147u(iM25131j0), extensionRegistryLite, reader);
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo25656f = obj;
                                    } catch (InvalidProtocolBufferException.a unused2) {
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo25656f = obj;
                                        if (!unknownFieldSchema2.mo25667q(reader)) {
                                            if (objMo25656f == null) {
                                                objMo25656f = unknownFieldSchema2.mo25656f(t11);
                                            }
                                            if (!unknownFieldSchema2.m25663m(objMo25656f, reader)) {
                                                objM25141q2 = objMo25656f;
                                                while (i11 < this.f26167l) {
                                                    objM25141q2 = m25141q(t10, this.f26165j[i11], objM25141q2, unknownFieldSchema, t10);
                                                }
                                                if (objM25141q2 != null) {
                                                    unknownFieldSchema2.mo25665o(t11, objM25141q2);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else if (!reader.mo25258G()) {
                                            objM25141q3 = objMo25656f;
                                            while (i12 < this.f26167l) {
                                                objM25141q3 = m25141q(t10, this.f26165j[i12], objM25141q3, unknownFieldSchema, t10);
                                            }
                                            if (objM25141q3 != null) {
                                                unknownFieldSchema2.mo25665o(t11, objM25141q3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo25656f = obj;
                                        objM25141q = objMo25656f;
                                        while (i10 < this.f26167l) {
                                            objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
                                        }
                                        if (objM25141q != null) {
                                            unknownFieldSchema2.mo25665o(t11, objM25141q);
                                        }
                                        throw th;
                                    }
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Double.valueOf(reader.readDouble()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Float.valueOf(reader.readFloat()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 53:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Long.valueOf(reader.mo25264M()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Long.valueOf(reader.mo25269c()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(reader.mo25257F()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case SyslogConstants.LOG_NEWS /* 56 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Long.valueOf(reader.mo25270d()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 57:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(reader.mo25275i()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 58:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Boolean.valueOf(reader.mo25276j()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 59:
                                    m25138o0(t11, iM25152x0, reader);
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 60:
                                    MessageLite messageLite3 = (MessageLite) m25114T(t11, iMo25252A, iM25131j0);
                                    reader.mo25268b(messageLite3, m25149v(iM25131j0), extensionRegistryLite3);
                                    m25150v0(t11, iMo25252A, iM25131j0, messageLite3);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 61:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), reader.mo25255D());
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 62:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(reader.mo25280n()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                    int iMo25285s2 = reader.mo25285s();
                                    Internal2.e eVarM25145t2 = m25145t(iM25131j0);
                                    if (eVarM25145t2 != null && !eVarM25145t2.mo24965a(iMo25285s2)) {
                                        objMo25656f = SchemaUtil.m25412L(t11, iMo25252A, iMo25285s2, objMo25656f, unknownFieldSchema3);
                                        extensionRegistryLite2 = extensionRegistryLite3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        t13 = t11;
                                        extensionRegistryLite3 = extensionRegistryLite2;
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                    }
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(iMo25285s2));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 64:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(reader.mo25259H()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Long.valueOf(reader.mo25278l()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Integer.valueOf(reader.mo25287u()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 67:
                                    UnsafeUtil.m25744R(t11, m25085Y(iM25152x0), Long.valueOf(reader.mo25288v()));
                                    m25144s0(t11, iMo25252A, iM25131j0);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                case 68:
                                    MessageLite messageLite4 = (MessageLite) m25114T(t11, iMo25252A, iM25131j0);
                                    reader.mo25277k(messageLite4, m25149v(iM25131j0), extensionRegistryLite3);
                                    m25150v0(t11, iMo25252A, iM25131j0, messageLite4);
                                    obj = objMo25656f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo25656f = obj;
                                    t13 = t11;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    break;
                                default:
                                    if (objMo25656f == null) {
                                        try {
                                            objMo25656f = unknownFieldSchema3.mo25656f(t11);
                                            break;
                                        } catch (InvalidProtocolBufferException.a unused3) {
                                            extensionRegistryLite2 = extensionRegistryLite3;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            if (!unknownFieldSchema2.mo25667q(reader)) {
                                                if (objMo25656f == null) {
                                                    objMo25656f = unknownFieldSchema2.mo25656f(t11);
                                                }
                                                if (!unknownFieldSchema2.m25663m(objMo25656f, reader)) {
                                                    objM25141q2 = objMo25656f;
                                                    while (i11 < this.f26167l) {
                                                        objM25141q2 = m25141q(t10, this.f26165j[i11], objM25141q2, unknownFieldSchema, t10);
                                                    }
                                                    if (objM25141q2 != null) {
                                                        unknownFieldSchema2.mo25665o(t11, objM25141q2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.mo25258G()) {
                                                objM25141q3 = objMo25656f;
                                                while (i12 < this.f26167l) {
                                                    objM25141q3 = m25141q(t10, this.f26165j[i12], objM25141q3, unknownFieldSchema, t10);
                                                }
                                                if (objM25141q3 != null) {
                                                    unknownFieldSchema2.mo25665o(t11, objM25141q3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            objM25141q = objMo25656f;
                                            while (i10 < this.f26167l) {
                                                objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
                                            }
                                            if (objM25141q != null) {
                                                unknownFieldSchema2.mo25665o(t11, objM25141q);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!unknownFieldSchema3.m25663m(objMo25656f, reader)) {
                                        Object objM25141q4 = objMo25656f;
                                        for (int i13 = this.f26166k; i13 < this.f26167l; i13++) {
                                            objM25141q4 = m25141q(t10, this.f26165j[i13], objM25141q4, unknownFieldSchema, t10);
                                        }
                                        if (objM25141q4 != null) {
                                            unknownFieldSchema3.mo25665o(t11, objM25141q4);
                                            return;
                                        }
                                        return;
                                    }
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    t13 = t11;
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
                    if (iMo25252A == Integer.MAX_VALUE) {
                        Object objM25141q5 = objMo25656f;
                        for (int i14 = this.f26166k; i14 < this.f26167l; i14++) {
                            objM25141q5 = m25141q(t10, this.f26165j[i14], objM25141q5, unknownFieldSchema, t10);
                        }
                        if (objM25141q5 != null) {
                            unknownFieldSchema3.mo25665o(t13, objM25141q5);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objMo25692b = !this.f26161f ? null : extensionSchema.mo25692b(extensionRegistryLite3, this.f26160e, iMo25252A);
                        if (objMo25692b != null) {
                            if (obj2 == null) {
                                try {
                                    objMo25694d = extensionSchema.mo25694d(t10);
                                } catch (Throwable th6) {
                                    th = th6;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    t11 = t13;
                                    objM25141q = objMo25656f;
                                    while (i10 < this.f26167l) {
                                        objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
                                    }
                                    if (objM25141q != null) {
                                        unknownFieldSchema2.mo25665o(t11, objM25141q);
                                    }
                                    throw th;
                                }
                            } else {
                                objMo25694d = obj2;
                            }
                            t12 = t13;
                            try {
                                objMo25656f = extensionSchema.mo25697g(t10, reader, objMo25692b, extensionRegistryLite, objMo25694d, objMo25656f, unknownFieldSchema);
                                obj2 = objMo25694d;
                            } catch (Throwable th7) {
                                th = th7;
                                t11 = t12;
                                unknownFieldSchema2 = unknownFieldSchema3;
                                objM25141q = objMo25656f;
                                while (i10 < this.f26167l) {
                                    objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
                                }
                                if (objM25141q != null) {
                                    unknownFieldSchema2.mo25665o(t11, objM25141q);
                                }
                                throw th;
                            }
                        } else {
                            t12 = t13;
                            if (!unknownFieldSchema3.mo25667q(reader)) {
                                if (objMo25656f == null) {
                                    objMo25656f = unknownFieldSchema3.mo25656f(t12);
                                }
                                if (!unknownFieldSchema3.m25663m(objMo25656f, reader)) {
                                }
                            } else if (!reader.mo25258G()) {
                            }
                        }
                        t13 = t12;
                    } catch (Throwable th8) {
                        th = th8;
                        t11 = t13;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
            objM25141q = objMo25656f;
            while (i10 < this.f26167l) {
                objM25141q = m25141q(t10, this.f26165j[i10], objM25141q, unknownFieldSchema, t10);
            }
            if (objM25141q != null) {
                unknownFieldSchema2.mo25665o(t11, objM25141q);
            }
            throw th;
        }
        int i15 = this.f26166k;
        Object objM25141q6 = objMo25656f;
        while (i15 < this.f26167l) {
            objM25141q6 = m25141q(t10, this.f26165j[i15], objM25141q6, unknownFieldSchema, t10);
            i15++;
            t12 = t12;
        }
        T t14 = t12;
        if (objM25141q6 != null) {
            unknownFieldSchema3.mo25665o(t14, objM25141q6);
        }
    }

    /* JADX INFO: renamed from: O */
    public final <K, V> void m25109O(Object obj, int i10, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jM25085Y = m25085Y(m25152x0(i10));
        Object objM25729C = UnsafeUtil.m25729C(obj, jM25085Y);
        if (objM25729C == null) {
            objM25729C = this.f26172q.mo25046e(obj2);
            UnsafeUtil.m25744R(obj, jM25085Y, objM25729C);
        } else if (this.f26172q.mo25048g(objM25729C)) {
            Object objMo25046e = this.f26172q.mo25046e(obj2);
            this.f26172q.mo25042a(objMo25046e, objM25729C);
            UnsafeUtil.m25744R(obj, jM25085Y, objMo25046e);
            objM25729C = objMo25046e;
        }
        Map<?, ?> mapMo25045d = this.f26172q.mo25045d(objM25729C);
        this.f26172q.mo25044c(obj2);
        reader.mo25261J(mapMo25045d, null, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final void m25110P(T t10, T t11, int i10) {
        if (m25100C(t11, i10)) {
            long jM25085Y = m25085Y(m25152x0(i10));
            Unsafe unsafe = f26155s;
            Object object = unsafe.getObject(t11, jM25085Y);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m25115X(i10) + " is present but null: " + t11);
            }
            Schema schemaM25149v = m25149v(i10);
            if (!m25100C(t10, i10)) {
                if (m25078H(object)) {
                    Object objMo25128i = schemaM25149v.mo25128i();
                    schemaM25149v.mo25116a(objMo25128i, object);
                    unsafe.putObject(t10, jM25085Y, objMo25128i);
                } else {
                    unsafe.putObject(t10, jM25085Y, object);
                }
                m25143r0(t10, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, jM25085Y);
            if (!m25078H(object2)) {
                Object objMo25128i2 = schemaM25149v.mo25128i();
                schemaM25149v.mo25116a(objMo25128i2, object2);
                unsafe.putObject(t10, jM25085Y, objMo25128i2);
                object2 = objMo25128i2;
            }
            schemaM25149v.mo25116a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m25111Q(T t10, T t11, int i10) {
        int iM25115X = m25115X(i10);
        if (m25107J(t11, iM25115X, i10)) {
            long jM25085Y = m25085Y(m25152x0(i10));
            Unsafe unsafe = f26155s;
            Object object = unsafe.getObject(t11, jM25085Y);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m25115X(i10) + " is present but null: " + t11);
            }
            Schema schemaM25149v = m25149v(i10);
            if (!m25107J(t10, iM25115X, i10)) {
                if (m25078H(object)) {
                    Object objMo25128i = schemaM25149v.mo25128i();
                    schemaM25149v.mo25116a(objMo25128i, object);
                    unsafe.putObject(t10, jM25085Y, objMo25128i);
                } else {
                    unsafe.putObject(t10, jM25085Y, object);
                }
                m25144s0(t10, iM25115X, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, jM25085Y);
            if (!m25078H(object2)) {
                Object objMo25128i2 = schemaM25149v.mo25128i();
                schemaM25149v.mo25116a(objMo25128i2, object2);
                unsafe.putObject(t10, jM25085Y, objMo25128i2);
                object2 = objMo25128i2;
            }
            schemaM25149v.mo25116a(object2, object);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m25112R(T t10, T t11, int i10) {
        int iM25152x0 = m25152x0(i10);
        long jM25085Y = m25085Y(iM25152x0);
        int iM25115X = m25115X(i10);
        switch (m25097w0(iM25152x0)) {
            case 0:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25740N(t10, jM25085Y, UnsafeUtil.m25770x(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 1:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25741O(t10, jM25085Y, UnsafeUtil.m25771y(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 2:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25743Q(t10, jM25085Y, UnsafeUtil.m25727A(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 3:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25743Q(t10, jM25085Y, UnsafeUtil.m25727A(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 4:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 5:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25743Q(t10, jM25085Y, UnsafeUtil.m25727A(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 6:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 7:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25734H(t10, jM25085Y, UnsafeUtil.m25764r(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 8:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25744R(t10, jM25085Y, UnsafeUtil.m25729C(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 9:
                m25110P(t10, t11, i10);
                break;
            case 10:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25744R(t10, jM25085Y, UnsafeUtil.m25729C(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 11:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 12:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 13:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 14:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25743Q(t10, jM25085Y, UnsafeUtil.m25727A(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 15:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25742P(t10, jM25085Y, UnsafeUtil.m25772z(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 16:
                if (m25100C(t11, i10)) {
                    UnsafeUtil.m25743Q(t10, jM25085Y, UnsafeUtil.m25727A(t11, jM25085Y));
                    m25143r0(t10, i10);
                }
                break;
            case 17:
                m25110P(t10, t11, i10);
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
                this.f26169n.mo25003d(t10, t11, jM25085Y);
                break;
            case 50:
                SchemaUtil.m25406F(this.f26172q, t10, t11, jM25085Y);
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
                if (m25107J(t11, iM25115X, i10)) {
                    UnsafeUtil.m25744R(t10, jM25085Y, UnsafeUtil.m25729C(t11, jM25085Y));
                    m25144s0(t10, iM25115X, i10);
                }
                break;
            case 60:
                m25111Q(t10, t11, i10);
                break;
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
                if (m25107J(t11, iM25115X, i10)) {
                    UnsafeUtil.m25744R(t10, jM25085Y, UnsafeUtil.m25729C(t11, jM25085Y));
                    m25144s0(t10, iM25115X, i10);
                }
                break;
            case 68:
                m25111Q(t10, t11, i10);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final Object m25113S(T t10, int i10) {
        Schema schemaM25149v = m25149v(i10);
        long jM25085Y = m25085Y(m25152x0(i10));
        if (!m25100C(t10, i10)) {
            return schemaM25149v.mo25128i();
        }
        Object object = f26155s.getObject(t10, jM25085Y);
        if (m25078H(object)) {
            return object;
        }
        Object objMo25128i = schemaM25149v.mo25128i();
        if (object != null) {
            schemaM25149v.mo25116a(objMo25128i, object);
        }
        return objMo25128i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final Object m25114T(T t10, int i10, int i11) {
        Schema schemaM25149v = m25149v(i11);
        if (!m25107J(t10, i10, i11)) {
            return schemaM25149v.mo25128i();
        }
        Object object = f26155s.getObject(t10, m25085Y(m25152x0(i11)));
        if (m25078H(object)) {
            return object;
        }
        Object objMo25128i = schemaM25149v.mo25128i();
        if (object != null) {
            schemaM25149v.mo25116a(objMo25128i, object);
        }
        return objMo25128i;
    }

    /* JADX INFO: renamed from: X */
    public final int m25115X(int i10) {
        return this.f26156a[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo25116a(T t10, T t11) {
        m25092m(t10);
        t11.getClass();
        for (int i10 = 0; i10 < this.f26156a.length; i10 += 3) {
            m25112R(t10, t11, i10);
        }
        SchemaUtil.m25407G(this.f26170o, t10, t11);
        if (this.f26161f) {
            SchemaUtil.m25405E(this.f26171p, t10, t11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo25117b(T t10) {
        if (m25078H(t10)) {
            if (t10 instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
                generatedMessageLite.m25905q();
                generatedMessageLite.m25904p();
                generatedMessageLite.m25898G();
            }
            int length = this.f26156a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM25152x0 = m25152x0(i10);
                long jM25085Y = m25085Y(iM25152x0);
                int iM25097w0 = m25097w0(iM25152x0);
                if (iM25097w0 != 9) {
                    switch (iM25097w0) {
                        case 17:
                            if (m25100C(t10, i10)) {
                                m25149v(i10).mo25117b(f26155s.getObject(t10, jM25085Y));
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
                            this.f26169n.mo25002c(t10, jM25085Y);
                            break;
                        case 50:
                            Unsafe unsafe = f26155s;
                            Object object = unsafe.getObject(t10, jM25085Y);
                            if (object != null) {
                                unsafe.putObject(t10, jM25085Y, this.f26172q.mo25043b(object));
                            }
                            break;
                    }
                } else if (m25100C(t10, i10)) {
                    m25149v(i10).mo25117b(f26155s.getObject(t10, jM25085Y));
                }
            }
            this.f26170o.mo25660j(t10);
            if (this.f26161f) {
                this.f26171p.mo25696f(t10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:58:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public final boolean mo25118c(T t10) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f26166k) {
            int i15 = this.f26165j[i14];
            int iM25115X = m25115X(i15);
            int iM25152x0 = m25152x0(i15);
            int i16 = this.f26156a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i13 = f26155s.getInt(t10, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if (m25079K(iM25152x0) && !m25102D(t10, i15, i10, i11, i18)) {
                return false;
            }
            int iM25097w0 = m25097w0(iM25152x0);
            if (iM25097w0 == 9 || iM25097w0 == 17) {
                if (m25102D(t10, i15, i10, i11, i18) && !m25077E(t10, iM25152x0, m25149v(i15))) {
                    return false;
                }
            } else if (iM25097w0 == 27) {
                if (!m25104F(t10, iM25152x0, i15)) {
                    return false;
                }
            } else if (iM25097w0 == 60 || iM25097w0 == 68) {
                if (m25107J(t10, iM25115X, i15) && !m25077E(t10, iM25152x0, m25149v(i15))) {
                    return false;
                }
            } else if (iM25097w0 != 49) {
                if (iM25097w0 == 50 && !m25105G(t10, iM25152x0, i15)) {
                    return false;
                }
            } else if (!m25104F(t10, iM25152x0, i15)) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        return !this.f26161f || this.f26171p.mo25693c(t10).m25853o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: d */
    public void mo25119d(T t10, byte[] bArr, int i10, int i11, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        if (this.f26163h) {
            m25127h0(t10, bArr, i10, i11, bVar);
        } else {
            m25125g0(t10, bArr, i10, i11, 0, bVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: e */
    public void mo25120e(T t10, Writer writer) {
        if (writer.mo25613k() == Writer.a.DESCENDING) {
            m25098A0(t10, writer);
        } else if (this.f26163h) {
            m25156z0(t10, writer);
        } else {
            m25154y0(t10, writer);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final <K, V> int m25121e0(T t10, byte[] bArr, int i10, int i11, int i12, long j10, ArrayDecoders.b bVar) {
        Unsafe unsafe = f26155s;
        Object objM25147u = m25147u(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.f26172q.mo25048g(object)) {
            Object objMo25046e = this.f26172q.mo25046e(objM25147u);
            this.f26172q.mo25042a(objMo25046e, object);
            unsafe.putObject(t10, j10, objMo25046e);
            object = objMo25046e;
        }
        this.f26172q.mo25044c(objM25147u);
        return m25136n(bArr, i10, i11, null, this.f26172q.mo25045d(object), bVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: f */
    public void mo25122f(T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        extensionRegistryLite.getClass();
        m25092m(t10);
        m25108N(this.f26170o, this.f26171p, t10, reader, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m25123f0(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f26155s;
        long j11 = this.f26156a[i17 + 2] & 1048575;
        switch (i16) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Double.valueOf(ArrayDecoders.m25209d(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i18;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Float.valueOf(ArrayDecoders.m25217l(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i19;
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                if (i14 != 0) {
                    return i10;
                }
                int iM25201L = ArrayDecoders.m25201L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(bVar.f26189b));
                unsafe.putInt(t10, j11, i13);
                return iM25201L;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iM25198I = ArrayDecoders.m25198I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(bVar.f26188a));
                unsafe.putInt(t10, j11, i13);
                return iM25198I;
            case SyslogConstants.LOG_NEWS /* 56 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Long.valueOf(ArrayDecoders.m25215j(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(ArrayDecoders.m25213h(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM25201L2 = ArrayDecoders.m25201L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Boolean.valueOf(bVar.f26189b != 0));
                unsafe.putInt(t10, j11, i13);
                return iM25201L2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iM25198I2 = ArrayDecoders.m25198I(bArr, i10, bVar);
                int i22 = bVar.f26188a;
                if (i22 == 0) {
                    unsafe.putObject(t10, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Utf83.m25806n(bArr, iM25198I2, iM25198I2 + i22)) {
                        throw InvalidProtocolBufferException.m24971d();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, iM25198I2, i22, Internal2.f26122b));
                    iM25198I2 += i22;
                }
                unsafe.putInt(t10, j11, i13);
                return iM25198I2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object objM25114T = m25114T(t10, i13, i17);
                int iM25204O = ArrayDecoders.m25204O(objM25114T, m25149v(i17), bArr, i10, i11, bVar);
                m25150v0(t10, i13, i17, objM25114T);
                return iM25204O;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iM25207b = ArrayDecoders.m25207b(bArr, i10, bVar);
                unsafe.putObject(t10, j10, bVar.f26190c);
                unsafe.putInt(t10, j11, i13);
                return iM25207b;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                if (i14 != 0) {
                    return i10;
                }
                int iM25198I3 = ArrayDecoders.m25198I(bArr, i10, bVar);
                int i23 = bVar.f26188a;
                Internal2.e eVarM25145t = m25145t(i17);
                if (eVarM25145t == null || eVarM25145t.mo24965a(i23)) {
                    unsafe.putObject(t10, j10, Integer.valueOf(i23));
                    unsafe.putInt(t10, j11, i13);
                } else {
                    m25096w(t10).m25688n(i12, Long.valueOf(i23));
                }
                return iM25198I3;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                if (i14 != 0) {
                    return i10;
                }
                int iM25198I4 = ArrayDecoders.m25198I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(CodedInputStream.m25325b(bVar.f26188a)));
                unsafe.putInt(t10, j11, i13);
                return iM25198I4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM25201L3 = ArrayDecoders.m25201L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(CodedInputStream.m25326c(bVar.f26189b)));
                unsafe.putInt(t10, j11, i13);
                return iM25201L3;
            case 68:
                if (i14 != 3) {
                    return i10;
                }
                Object objM25114T2 = m25114T(t10, i13, i17);
                int iM25203N = ArrayDecoders.m25203N(objM25114T2, m25149v(i17), bArr, i10, i11, (i12 & (-8)) | 4, bVar);
                m25150v0(t10, i13, i17, objM25114T2);
                return iM25203N;
            default:
                return i10;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: g */
    public boolean mo25124g(T t10, T t11) {
        int length = this.f26156a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m25139p(t10, t11, i10)) {
                return false;
            }
        }
        if (!this.f26170o.mo25657g(t10).equals(this.f26170o.mo25657g(t11))) {
            return false;
        }
        if (this.f26161f) {
            return this.f26171p.mo25693c(t10).equals(this.f26171p.mo25693c(t11));
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0090. Please report as an issue. */
    /* JADX INFO: renamed from: g0 */
    public int m25125g0(T t10, byte[] bArr, int i10, int i11, int i12, ArrayDecoders.b bVar) {
        Unsafe unsafe;
        MessageSchema<T> messageSchema;
        int i13;
        int i14;
        int i15;
        int i16;
        T t11;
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
        int i27;
        byte[] bArr2;
        int iM25201L;
        int i28;
        int i29;
        MessageSchema<T> messageSchema2 = this;
        T t12 = t10;
        byte[] bArr3 = bArr;
        int i30 = i11;
        i12 = i12;
        ArrayDecoders.b bVar2 = bVar;
        m25092m(t10);
        Unsafe unsafe2 = f26155s;
        int iM25196G = i10;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = -1;
        int i35 = 1048575;
        while (true) {
            if (iM25196G < i30) {
                int i36 = iM25196G + 1;
                byte b10 = bArr3[iM25196G];
                if (b10 < 0) {
                    int iM25197H = ArrayDecoders.m25197H(b10, bArr3, i36, bVar2);
                    i17 = bVar2.f26188a;
                    i36 = iM25197H;
                } else {
                    i17 = b10;
                }
                int i37 = i17 >>> 3;
                int i38 = i17 & 7;
                int iM25133k0 = i37 > i34 ? messageSchema2.m25133k0(i37, i31 / 3) : messageSchema2.m25131j0(i37);
                if (iM25133k0 == -1) {
                    i18 = i37;
                    i19 = i36;
                    i14 = i17;
                    i20 = i33;
                    i21 = i35;
                    unsafe = unsafe2;
                    i12 = i12;
                    i22 = 0;
                } else {
                    int i39 = messageSchema2.f26156a[iM25133k0 + 1];
                    int iM25097w0 = m25097w0(i39);
                    long jM25085Y = m25085Y(i39);
                    int i40 = i17;
                    if (iM25097w0 <= 17) {
                        int i41 = messageSchema2.f26156a[iM25133k0 + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = i41 & 1048575;
                        if (i43 != i35) {
                            if (i35 != 1048575) {
                                unsafe2.putInt(t12, i35, i33);
                            }
                            i24 = i43;
                            i23 = unsafe2.getInt(t12, i43);
                        } else {
                            i23 = i33;
                            i24 = i35;
                        }
                        switch (iM25097w0) {
                            case 0:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 1) {
                                    UnsafeUtil.m25740N(t12, jM25085Y, ArrayDecoders.m25209d(bArr2, i36));
                                    iM25196G = i36 + 8;
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 5) {
                                    UnsafeUtil.m25741O(t12, jM25085Y, ArrayDecoders.m25217l(bArr2, i36));
                                    iM25196G = i36 + 4;
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 0) {
                                    iM25201L = ArrayDecoders.m25201L(bArr2, i36, bVar2);
                                    unsafe2.putLong(t10, jM25085Y, bVar2.f26189b);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    iM25196G = iM25201L;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 0) {
                                    iM25196G = ArrayDecoders.m25198I(bArr2, i36, bVar2);
                                    unsafe2.putInt(t12, jM25085Y, bVar2.f26188a);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 1) {
                                    unsafe2.putLong(t10, jM25085Y, ArrayDecoders.m25215j(bArr2, i36));
                                    iM25196G = i36 + 8;
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 5) {
                                    unsafe2.putInt(t12, jM25085Y, ArrayDecoders.m25213h(bArr2, i36));
                                    iM25196G = i36 + 4;
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 0) {
                                    iM25196G = ArrayDecoders.m25201L(bArr2, i36, bVar2);
                                    UnsafeUtil.m25734H(t12, jM25085Y, bVar2.f26189b != 0);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 2) {
                                    iM25196G = (536870912 & i39) == 0 ? ArrayDecoders.m25192C(bArr2, i36, bVar2) : ArrayDecoders.m25195F(bArr2, i36, bVar2);
                                    unsafe2.putObject(t12, jM25085Y, bVar2.f26190c);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 2) {
                                    Object objM25113S = messageSchema2.m25113S(t12, i27);
                                    iM25196G = ArrayDecoders.m25204O(objM25113S, messageSchema2.m25149v(i27), bArr, i36, i11, bVar);
                                    messageSchema2.m25148u0(t12, i27, objM25113S);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 2) {
                                    iM25196G = ArrayDecoders.m25207b(bArr2, i36, bVar2);
                                    unsafe2.putObject(t12, jM25085Y, bVar2.f26190c);
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 0) {
                                    iM25196G = ArrayDecoders.m25198I(bArr2, i36, bVar2);
                                    int i44 = bVar2.f26188a;
                                    Internal2.e eVarM25145t = messageSchema2.m25145t(i27);
                                    if (eVarM25145t == null || eVarM25145t.mo24965a(i44)) {
                                        unsafe2.putInt(t12, jM25085Y, i44);
                                        i33 = i23 | i42;
                                        i31 = i27;
                                        i32 = i26;
                                        i34 = i18;
                                        i35 = i25;
                                    } else {
                                        m25096w(t10).m25688n(i26, Long.valueOf(i44));
                                        i31 = i27;
                                        i33 = i23;
                                        i32 = i26;
                                        i34 = i18;
                                        i35 = i25;
                                        i12 = i12;
                                    }
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                if (i38 == 0) {
                                    iM25196G = ArrayDecoders.m25198I(bArr2, i36, bVar2);
                                    unsafe2.putInt(t12, jM25085Y, CodedInputStream.m25325b(bVar2.f26188a));
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 16:
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                bArr2 = bArr;
                                if (i38 == 0) {
                                    iM25201L = ArrayDecoders.m25201L(bArr2, i36, bVar2);
                                    unsafe2.putLong(t10, jM25085Y, CodedInputStream.m25326c(bVar2.f26189b));
                                    i33 = i23 | i42;
                                    i31 = i27;
                                    iM25196G = iM25201L;
                                    i32 = i26;
                                    i34 = i18;
                                    i35 = i25;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            case 17:
                                if (i38 == 3) {
                                    Object objM25113S2 = messageSchema2.m25113S(t12, iM25133k0);
                                    iM25196G = ArrayDecoders.m25203N(objM25113S2, messageSchema2.m25149v(iM25133k0), bArr, i36, i11, (i37 << 3) | 4, bVar);
                                    messageSchema2.m25148u0(t12, iM25133k0, objM25113S2);
                                    i33 = i23 | i42;
                                    i35 = i24;
                                    i12 = i12;
                                    i31 = iM25133k0;
                                    i32 = i40;
                                    i34 = i37;
                                    bArr3 = bArr;
                                } else {
                                    i18 = i37;
                                    i25 = i24;
                                    i26 = i40;
                                    i27 = iM25133k0;
                                    i21 = i25;
                                    i12 = i12;
                                    i19 = i36;
                                    i22 = i27;
                                    unsafe = unsafe2;
                                    i20 = i23;
                                    i14 = i26;
                                }
                                break;
                            default:
                                i18 = i37;
                                i27 = iM25133k0;
                                i25 = i24;
                                i26 = i40;
                                i21 = i25;
                                i12 = i12;
                                i19 = i36;
                                i22 = i27;
                                unsafe = unsafe2;
                                i20 = i23;
                                i14 = i26;
                                break;
                        }
                    } else {
                        i18 = i37;
                        i21 = i35;
                        i20 = i33;
                        if (iM25097w0 == 27) {
                            if (i38 == 2) {
                                Internal2.i iVarMo24966D = (Internal2.i) unsafe2.getObject(t12, jM25085Y);
                                if (!iVarMo24966D.mo24967P0()) {
                                    int size = iVarMo24966D.size();
                                    iVarMo24966D = iVarMo24966D.mo24966D(size == 0 ? 10 : size * 2);
                                    unsafe2.putObject(t12, jM25085Y, iVarMo24966D);
                                }
                                iM25196G = ArrayDecoders.m25222q(messageSchema2.m25149v(iM25133k0), i40, bArr, i36, i11, iVarMo24966D, bVar);
                                i31 = iM25133k0;
                                i32 = i40;
                                i35 = i21;
                                i33 = i20;
                                i34 = i18;
                                bArr3 = bArr;
                                i12 = i12;
                            } else {
                                i28 = i36;
                                unsafe = unsafe2;
                                i22 = iM25133k0;
                                i29 = i40;
                                i19 = i28;
                                i14 = i29;
                            }
                        } else if (iM25097w0 <= 49) {
                            int i45 = i36;
                            unsafe = unsafe2;
                            i22 = iM25133k0;
                            i29 = i40;
                            iM25196G = m25129i0(t10, bArr, i36, i11, i40, i18, i38, iM25133k0, i39, iM25097w0, jM25085Y, bVar);
                            if (iM25196G != i45) {
                                messageSchema2 = this;
                                t12 = t10;
                                bArr3 = bArr;
                                i30 = i11;
                                i12 = i12;
                                bVar2 = bVar;
                                i35 = i21;
                                i33 = i20;
                                i31 = i22;
                                i32 = i29;
                                i34 = i18;
                                unsafe2 = unsafe;
                            } else {
                                i19 = iM25196G;
                                i14 = i29;
                            }
                        } else {
                            i28 = i36;
                            unsafe = unsafe2;
                            i22 = iM25133k0;
                            i29 = i40;
                            if (iM25097w0 != 50) {
                                iM25196G = m25123f0(t10, bArr, i28, i11, i29, i18, i38, i39, iM25097w0, jM25085Y, i22, bVar);
                                if (iM25196G != i28) {
                                    messageSchema2 = this;
                                    t12 = t10;
                                    bArr3 = bArr;
                                    i30 = i11;
                                    i12 = i12;
                                    bVar2 = bVar;
                                    i35 = i21;
                                    i33 = i20;
                                    i31 = i22;
                                    i32 = i29;
                                    i34 = i18;
                                    unsafe2 = unsafe;
                                } else {
                                    i19 = iM25196G;
                                    i14 = i29;
                                }
                            } else if (i38 == 2) {
                                iM25196G = m25121e0(t10, bArr, i28, i11, i22, jM25085Y, bVar);
                                if (iM25196G != i28) {
                                    messageSchema2 = this;
                                    t12 = t10;
                                    bArr3 = bArr;
                                    i30 = i11;
                                    i12 = i12;
                                    bVar2 = bVar;
                                    i35 = i21;
                                    i33 = i20;
                                    i31 = i22;
                                    i32 = i29;
                                    i34 = i18;
                                    unsafe2 = unsafe;
                                } else {
                                    i19 = iM25196G;
                                    i14 = i29;
                                }
                            } else {
                                i19 = i28;
                                i14 = i29;
                            }
                        }
                    }
                }
                if (i14 != i12 || i12 == 0) {
                    iM25196G = (!this.f26161f || bVar.f26191d == ExtensionRegistryLite.m25671b()) ? ArrayDecoders.m25196G(i14, bArr, i19, i11, m25096w(t10), bVar) : ArrayDecoders.m25212g(i14, bArr, i19, i11, t10, this.f26160e, this.f26170o, bVar);
                    t12 = t10;
                    bArr3 = bArr;
                    i30 = i11;
                    i32 = i14;
                    messageSchema2 = this;
                    bVar2 = bVar;
                    i35 = i21;
                    i33 = i20;
                    i31 = i22;
                    i34 = i18;
                    unsafe2 = unsafe;
                    i12 = i12;
                } else {
                    i16 = 1048575;
                    messageSchema = this;
                    i13 = i19;
                    i15 = i21;
                    i33 = i20;
                }
            } else {
                int i46 = i35;
                unsafe = unsafe2;
                i12 = i12;
                messageSchema = messageSchema2;
                i13 = iM25196G;
                i14 = i32;
                i15 = i46;
                i16 = 1048575;
            }
        }
        if (i15 != i16) {
            t11 = t10;
            unsafe.putInt(t11, i15, i33);
        } else {
            t11 = t10;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i47 = messageSchema.f26166k; i47 < messageSchema.f26167l; i47++) {
            unknownFieldSetLite = (UnknownFieldSetLite) m25141q(t10, messageSchema.f26165j[i47], unknownFieldSetLite, messageSchema.f26170o, t10);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.f26170o.mo25665o(t11, unknownFieldSetLite);
        }
        if (i12 == 0) {
            if (i13 != i11) {
                throw InvalidProtocolBufferException.m24975h();
            }
        } else if (i13 > i11 || i14 != i12) {
            throw InvalidProtocolBufferException.m24975h();
        }
        return i13;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: h */
    public int mo25126h(T t10) {
        return this.f26163h ? m25153y(t10) : m25151x(t10);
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
    public final int m25127h0(T t10, byte[] bArr, int i10, int i11, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int i12;
        int iM25197H;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int iM25207b;
        this = this;
        t10 = t10;
        bArr = bArr;
        i11 = i11;
        bVar = bVar;
        m25092m(t10);
        Unsafe unsafe2 = f26155s;
        int i23 = -1;
        int iM25196G = i10;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1048575;
        while (iM25196G < i11) {
            int i28 = iM25196G + 1;
            byte b10 = bArr[iM25196G];
            if (b10 < 0) {
                iM25197H = ArrayDecoders.m25197H(b10, bArr, i28, bVar);
                i12 = bVar.f26188a;
            } else {
                i12 = b10;
                iM25197H = i28;
            }
            int i29 = i12 >>> 3;
            int i30 = i12 & 7;
            int iM25133k0 = i29 > i24 ? this.m25133k0(i29, i25 / 3) : this.m25131j0(i29);
            if (iM25133k0 == i23) {
                i13 = iM25197H;
                i14 = i29;
                i15 = i23;
                unsafe = unsafe2;
                i16 = 0;
            } else {
                int i31 = this.f26156a[iM25133k0 + 1];
                int iM25097w0 = m25097w0(i31);
                long jM25085Y = m25085Y(i31);
                if (iM25097w0 <= 17) {
                    int i32 = this.f26156a[iM25133k0 + 2];
                    int i33 = 1 << (i32 >>> 20);
                    int i34 = 1048575;
                    int i35 = i32 & 1048575;
                    if (i35 != i27) {
                        if (i27 != 1048575) {
                            unsafe2.putInt(t10, i27, i26);
                            i34 = 1048575;
                        }
                        if (i35 != i34) {
                            i26 = unsafe2.getInt(t10, i35);
                        }
                        i27 = i35;
                    }
                    switch (iM25097w0) {
                        case 0:
                            i14 = i29;
                            i20 = iM25133k0;
                            i21 = iM25197H;
                            i22 = i26;
                            if (i30 != 1) {
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                UnsafeUtil.m25740N(t10, jM25085Y, ArrayDecoders.m25209d(bArr, i21));
                                iM25196G = i21 + 8;
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 1:
                            i14 = i29;
                            bVar = bVar;
                            i21 = iM25197H;
                            i22 = i26;
                            i20 = iM25133k0;
                            if (i30 != 5) {
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                UnsafeUtil.m25741O(t10, jM25085Y, ArrayDecoders.m25217l(bArr, i21));
                                iM25196G = i21 + 4;
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            i21 = iM25197H;
                            i22 = i26;
                            if (i30 != 0) {
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                int iM25201L = ArrayDecoders.m25201L(bArr, i21, bVar);
                                unsafe2.putLong(t10, jM25085Y, bVar.f26189b);
                                i26 = i22 | i33;
                                i25 = i20;
                                iM25196G = iM25201L;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            i21 = iM25197H;
                            i22 = i26;
                            if (i30 != 0) {
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                iM25196G = ArrayDecoders.m25198I(bArr, i21, bVar);
                                unsafe2.putInt(t10, jM25085Y, bVar.f26188a);
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i14 = i29;
                            i20 = iM25133k0;
                            i22 = i26;
                            if (i30 != 1) {
                                i21 = iM25197H;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                i21 = iM25197H;
                                unsafe2.putLong(t10, jM25085Y, ArrayDecoders.m25215j(bArr, iM25197H));
                                iM25196G = i21 + 8;
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i14 = i29;
                            bVar = bVar;
                            i22 = i26;
                            i20 = iM25133k0;
                            if (i30 != 5) {
                                i21 = iM25197H;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                unsafe2.putInt(t10, jM25085Y, ArrayDecoders.m25213h(bArr, iM25197H));
                                iM25196G = iM25197H + 4;
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 7:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            i22 = i26;
                            if (i30 != 0) {
                                i21 = iM25197H;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                int iM25201L2 = ArrayDecoders.m25201L(bArr, iM25197H, bVar);
                                UnsafeUtil.m25734H(t10, jM25085Y, bVar.f26189b != 0);
                                i26 = i22 | i33;
                                iM25196G = iM25201L2;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 8:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            i22 = i26;
                            if (i30 != 2) {
                                i21 = iM25197H;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                iM25196G = (536870912 & i31) == 0 ? ArrayDecoders.m25192C(bArr, iM25197H, bVar) : ArrayDecoders.m25195F(bArr, iM25197H, bVar);
                                unsafe2.putObject(t10, jM25085Y, bVar.f26190c);
                                i26 = i22 | i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 9:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            if (i30 != 2) {
                                i21 = iM25197H;
                                i22 = i26;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                Object objM25113S = this.m25113S(t10, i20);
                                iM25196G = ArrayDecoders.m25204O(objM25113S, this.m25149v(i20), bArr, iM25197H, i11, bVar);
                                this.m25148u0(t10, i20, objM25113S);
                                i26 |= i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 10:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            if (i30 != 2) {
                                i21 = iM25197H;
                                i22 = i26;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                iM25207b = ArrayDecoders.m25207b(bArr, iM25197H, bVar);
                                unsafe2.putObject(t10, jM25085Y, bVar.f26190c);
                                i26 |= i33;
                                iM25196G = iM25207b;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 12:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            if (i30 != 0) {
                                i21 = iM25197H;
                                i22 = i26;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                iM25207b = ArrayDecoders.m25198I(bArr, iM25197H, bVar);
                                unsafe2.putInt(t10, jM25085Y, bVar.f26188a);
                                i26 |= i33;
                                iM25196G = iM25207b;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 15:
                            i14 = i29;
                            bVar = bVar;
                            i20 = iM25133k0;
                            if (i30 != 0) {
                                i21 = iM25197H;
                                i22 = i26;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                iM25196G = ArrayDecoders.m25198I(bArr, iM25197H, bVar);
                                unsafe2.putInt(t10, jM25085Y, CodedInputStream.m25325b(bVar.f26188a));
                                i26 |= i33;
                                i25 = i20;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        case 16:
                            if (i30 != 0) {
                                i14 = i29;
                                i20 = iM25133k0;
                                i21 = iM25197H;
                                i22 = i26;
                                i26 = i22;
                                i16 = i20;
                                unsafe = unsafe2;
                                i13 = i21;
                                i15 = -1;
                            } else {
                                bVar = bVar;
                                int iM25201L3 = ArrayDecoders.m25201L(bArr, iM25197H, bVar);
                                i14 = i29;
                                unsafe2.putLong(t10, jM25085Y, CodedInputStream.m25326c(bVar.f26189b));
                                i26 |= i33;
                                i25 = iM25133k0;
                                iM25196G = iM25201L3;
                                i24 = i14;
                                i23 = -1;
                            }
                            break;
                        default:
                            i14 = i29;
                            i20 = iM25133k0;
                            i21 = iM25197H;
                            i22 = i26;
                            i26 = i22;
                            i16 = i20;
                            unsafe = unsafe2;
                            i13 = i21;
                            i15 = -1;
                            break;
                    }
                } else {
                    i14 = i29;
                    int i36 = i26;
                    bVar = bVar;
                    int i37 = iM25197H;
                    if (iM25097w0 != 27) {
                        if (iM25097w0 <= 49) {
                            i17 = i36;
                            i16 = iM25133k0;
                            i15 = -1;
                            unsafe = unsafe2;
                            i18 = i27;
                            iM25196G = m25129i0(t10, bArr, i37, i11, i12, i14, i30, iM25133k0, i31, iM25097w0, jM25085Y, bVar);
                            if (iM25196G != i37) {
                                i24 = i14;
                                i23 = i15;
                                i27 = i18;
                                i26 = i17;
                            } else {
                                i13 = iM25196G;
                                i27 = i18;
                                i26 = i17;
                            }
                        } else {
                            i17 = i36;
                            i18 = i27;
                            i16 = iM25133k0;
                            unsafe = unsafe2;
                            i19 = i37;
                            i15 = -1;
                            if (iM25097w0 == 50) {
                                if (i30 == 2) {
                                    iM25196G = m25121e0(t10, bArr, i19, i11, i16, jM25085Y, bVar);
                                    if (iM25196G != i19) {
                                        i24 = i14;
                                        i23 = i15;
                                        i27 = i18;
                                        i26 = i17;
                                    } else {
                                        i13 = iM25196G;
                                    }
                                }
                                i27 = i18;
                                i26 = i17;
                            } else {
                                iM25196G = m25123f0(t10, bArr, i19, i11, i12, i14, i30, i31, iM25097w0, jM25085Y, i16, bVar);
                                if (iM25196G != i19) {
                                    i24 = i14;
                                    i23 = i15;
                                    i27 = i18;
                                    i26 = i17;
                                } else {
                                    i13 = iM25196G;
                                    i27 = i18;
                                    i26 = i17;
                                }
                            }
                        }
                        i25 = i16;
                        unsafe2 = unsafe;
                    } else if (i30 == 2) {
                        Internal2.i iVarMo24966D = (Internal2.i) unsafe2.getObject(t10, jM25085Y);
                        if (!iVarMo24966D.mo24967P0()) {
                            int size = iVarMo24966D.size();
                            iVarMo24966D = iVarMo24966D.mo24966D(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t10, jM25085Y, iVarMo24966D);
                        }
                        iM25196G = ArrayDecoders.m25222q(this.m25149v(iM25133k0), i12, bArr, i37, i11, iVarMo24966D, bVar);
                        i25 = iM25133k0;
                        i26 = i36;
                        i24 = i14;
                        i23 = -1;
                    } else {
                        i18 = i27;
                        i16 = iM25133k0;
                        unsafe = unsafe2;
                        i19 = i37;
                        i17 = i36;
                        i15 = -1;
                    }
                    i13 = i19;
                    i27 = i18;
                    i26 = i17;
                }
            }
            iM25196G = ArrayDecoders.m25196G(i12, bArr, i13, i11, m25096w(t10), bVar);
            i24 = i14;
            i23 = i15;
            i25 = i16;
            unsafe2 = unsafe;
        }
        int i38 = i26;
        Unsafe unsafe3 = unsafe2;
        if (i27 != 1048575) {
            unsafe3.putInt(t10, i27, i38);
        }
        if (iM25196G == i11) {
            return iM25196G;
        }
        throw InvalidProtocolBufferException.m24975h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: i */
    public T mo25128i() {
        return (T) this.f26168m.mo25162a(this.f26160e);
    }

    /* JADX INFO: renamed from: i0 */
    public final int m25129i0(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int iM25199J;
        Unsafe unsafe = f26155s;
        Internal2.i iVarMo24966D = (Internal2.i) unsafe.getObject(t10, j11);
        if (!iVarMo24966D.mo24967P0()) {
            int size = iVarMo24966D.size();
            iVarMo24966D = iVarMo24966D.mo24966D(size == 0 ? 10 : size * 2);
            unsafe.putObject(t10, j11, iVarMo24966D);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return ArrayDecoders.m25224s(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 1 ? ArrayDecoders.m25210e(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return ArrayDecoders.m25227v(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 5 ? ArrayDecoders.m25218m(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return ArrayDecoders.m25231z(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 0 ? ArrayDecoders.m25202M(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 22:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 39:
            case 43:
                if (i14 == 2) {
                    return ArrayDecoders.m25230y(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 0 ? ArrayDecoders.m25199J(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return ArrayDecoders.m25226u(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 1 ? ArrayDecoders.m25216k(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 41:
            case 45:
                if (i14 == 2) {
                    return ArrayDecoders.m25225t(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 5 ? ArrayDecoders.m25214i(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return ArrayDecoders.m25223r(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 0 ? ArrayDecoders.m25206a(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? ArrayDecoders.m25193D(i12, bArr, i10, i11, iVarMo24966D, bVar) : ArrayDecoders.m25194E(i12, bArr, i10, i11, iVarMo24966D, bVar);
                }
                return i10;
            case 27:
                return i14 == 2 ? ArrayDecoders.m25222q(m25149v(i15), i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 28:
                return i14 == 2 ? ArrayDecoders.m25208c(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 30:
            case 44:
                if (i14 == 2) {
                    iM25199J = ArrayDecoders.m25230y(bArr, i10, iVarMo24966D, bVar);
                } else {
                    if (i14 != 0) {
                        return i10;
                    }
                    iM25199J = ArrayDecoders.m25199J(i12, bArr, i10, i11, iVarMo24966D, bVar);
                }
                SchemaUtil.m25401A(t10, i13, iVarMo24966D, m25145t(i15), null, this.f26170o);
                return iM25199J;
            case 33:
            case 47:
                if (i14 == 2) {
                    return ArrayDecoders.m25228w(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 0 ? ArrayDecoders.m25190A(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return ArrayDecoders.m25229x(bArr, i10, iVarMo24966D, bVar);
                }
                return i14 == 0 ? ArrayDecoders.m25191B(i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                return i14 == 3 ? ArrayDecoders.m25220o(m25149v(i15), i12, bArr, i10, i11, iVarMo24966D, bVar) : i10;
            default:
                return i10;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: j */
    public int mo25130j(T t10) {
        int i10;
        int iM24959f;
        int length = this.f26156a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM25152x0 = m25152x0(i12);
            int iM25115X = m25115X(i12);
            long jM25085Y = m25085Y(iM25152x0);
            int iHashCode = 37;
            switch (m25097w0(iM25152x0)) {
                case 0:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(Double.doubleToLongBits(UnsafeUtil.m25770x(t10, jM25085Y)));
                    i11 = i10 + iM24959f;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM24959f = Float.floatToIntBits(UnsafeUtil.m25771y(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(UnsafeUtil.m25727A(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(UnsafeUtil.m25727A(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(UnsafeUtil.m25727A(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24956c(UnsafeUtil.m25764r(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM24959f = ((String) UnsafeUtil.m25729C(t10, jM25085Y)).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 9:
                    Object objM25729C = UnsafeUtil.m25729C(t10, jM25085Y);
                    if (objM25729C != null) {
                        iHashCode = objM25729C.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(UnsafeUtil.m25727A(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25772z(t10, jM25085Y);
                    i11 = i10 + iM24959f;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM24959f = Internal2.m24959f(UnsafeUtil.m25727A(t10, jM25085Y));
                    i11 = i10 + iM24959f;
                    break;
                case 17:
                    Object objM25729C2 = UnsafeUtil.m25729C(t10, jM25085Y);
                    if (objM25729C2 != null) {
                        iHashCode = objM25729C2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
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
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(Double.doubleToLongBits(m25087a0(t10, jM25085Y)));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Float.floatToIntBits(m25088b0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(m25090d0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(m25090d0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(m25090d0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24956c(m25086Z(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = ((String) UnsafeUtil.m25729C(t10, jM25085Y)).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(m25090d0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m25089c0(t10, jM25085Y);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Internal2.m24959f(m25090d0(t10, jM25085Y));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, i12)) {
                        i10 = i11 * 53;
                        iM24959f = UnsafeUtil.m25729C(t10, jM25085Y).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f26170o.mo25657g(t10).hashCode();
        return this.f26161f ? (iHashCode2 * 53) + this.f26171p.mo25693c(t10).hashCode() : iHashCode2;
    }

    /* JADX INFO: renamed from: j0 */
    public final int m25131j0(int i10) {
        if (i10 < this.f26158c || i10 > this.f26159d) {
            return -1;
        }
        return m25146t0(i10, 0);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m25132k(T t10, T t11, int i10) {
        return m25100C(t10, i10) == m25100C(t11, i10);
    }

    /* JADX INFO: renamed from: k0 */
    public final int m25133k0(int i10, int i11) {
        if (i10 < this.f26158c || i10 > this.f26159d) {
            return -1;
        }
        return m25146t0(i10, i11);
    }

    /* JADX INFO: renamed from: l0 */
    public final int m25134l0(int i10) {
        return this.f26156a[i10 + 2];
    }

    /* JADX INFO: renamed from: m0 */
    public final <E> void m25135m0(Object obj, long j10, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo25263L(this.f26169n.mo25004e(obj, j10), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: n */
    public final <K, V> int m25136n(byte[] bArr, int i10, int i11, MapEntryLite.a<K, V> aVar, Map<K, V> map, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        int iM25198I = ArrayDecoders.m25198I(bArr, i10, bVar);
        int i12 = bVar.f26188a;
        if (i12 < 0 || i12 > i11 - iM25198I) {
            throw InvalidProtocolBufferException.m24978m();
        }
        throw null;
    }

    /* JADX INFO: renamed from: n0 */
    public final <E> void m25137n0(Object obj, int i10, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo25274h(this.f26169n.mo25004e(obj, m25085Y(i10)), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m25138o0(Object obj, int i10, Reader reader) {
        if (m25076B(i10)) {
            UnsafeUtil.m25744R(obj, m25085Y(i10), reader.mo25265N());
        } else if (this.f26162g) {
            UnsafeUtil.m25744R(obj, m25085Y(i10), reader.mo25291y());
        } else {
            UnsafeUtil.m25744R(obj, m25085Y(i10), reader.mo25255D());
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m25139p(T t10, T t11, int i10) {
        int iM25152x0 = m25152x0(i10);
        long jM25085Y = m25085Y(iM25152x0);
        switch (m25097w0(iM25152x0)) {
            case 0:
                return m25132k(t10, t11, i10) && Double.doubleToLongBits(UnsafeUtil.m25770x(t10, jM25085Y)) == Double.doubleToLongBits(UnsafeUtil.m25770x(t11, jM25085Y));
            case 1:
                return m25132k(t10, t11, i10) && Float.floatToIntBits(UnsafeUtil.m25771y(t10, jM25085Y)) == Float.floatToIntBits(UnsafeUtil.m25771y(t11, jM25085Y));
            case 2:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25727A(t10, jM25085Y) == UnsafeUtil.m25727A(t11, jM25085Y);
            case 3:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25727A(t10, jM25085Y) == UnsafeUtil.m25727A(t11, jM25085Y);
            case 4:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 5:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25727A(t10, jM25085Y) == UnsafeUtil.m25727A(t11, jM25085Y);
            case 6:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 7:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25764r(t10, jM25085Y) == UnsafeUtil.m25764r(t11, jM25085Y);
            case 8:
                return m25132k(t10, t11, i10) && SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
            case 9:
                return m25132k(t10, t11, i10) && SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
            case 10:
                return m25132k(t10, t11, i10) && SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
            case 11:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 12:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 13:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 14:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25727A(t10, jM25085Y) == UnsafeUtil.m25727A(t11, jM25085Y);
            case 15:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25772z(t10, jM25085Y) == UnsafeUtil.m25772z(t11, jM25085Y);
            case 16:
                return m25132k(t10, t11, i10) && UnsafeUtil.m25727A(t10, jM25085Y) == UnsafeUtil.m25727A(t11, jM25085Y);
            case 17:
                return m25132k(t10, t11, i10) && SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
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
                return SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
            case 50:
                return SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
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
                return m25106I(t10, t11, i10) && SchemaUtil.m25411K(UnsafeUtil.m25729C(t10, jM25085Y), UnsafeUtil.m25729C(t11, jM25085Y));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m25140p0(Object obj, int i10, Reader reader) {
        if (m25076B(i10)) {
            reader.mo25254C(this.f26169n.mo25004e(obj, m25085Y(i10)));
        } else {
            reader.mo25253B(this.f26169n.mo25004e(obj, m25085Y(i10)));
        }
    }

    /* JADX INFO: renamed from: q */
    public final <UT, UB> UB m25141q(Object obj, int i10, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj2) {
        Internal2.e eVarM25145t;
        int iM25115X = m25115X(i10);
        Object objM25729C = UnsafeUtil.m25729C(obj, m25085Y(m25152x0(i10)));
        return (objM25729C == null || (eVarM25145t = m25145t(i10)) == null) ? ub : (UB) m25142r(i10, iM25115X, this.f26172q.mo25045d(objM25729C), eVarM25145t, ub, unknownFieldSchema, obj2);
    }

    /* JADX INFO: renamed from: r */
    public final <K, V, UT, UB> UB m25142r(int i10, int i11, Map<K, V> map, Internal2.e eVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema, Object obj) {
        this.f26172q.mo25044c(m25147u(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.mo24965a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.mo25656f(obj);
                }
                ByteString3.h hVarM25301o = ByteString3.m25301o(MapEntryLite.m25027b(null, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.m25028d(hVarM25301o.m25323b(), null, next.getKey(), next.getValue());
                    unknownFieldSchema.mo25654d(ub, i11, hVarM25301o.m25322a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m25143r0(T t10, int i10) {
        int iM25134l0 = m25134l0(i10);
        long j10 = 1048575 & iM25134l0;
        if (j10 == 1048575) {
            return;
        }
        UnsafeUtil.m25742P(t10, j10, (1 << (iM25134l0 >>> 20)) | UnsafeUtil.m25772z(t10, j10));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m25144s0(T t10, int i10, int i11) {
        UnsafeUtil.m25742P(t10, m25134l0(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: t */
    public final Internal2.e m25145t(int i10) {
        return (Internal2.e) this.f26157b[((i10 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: t0 */
    public final int m25146t0(int i10, int i11) {
        int length = (this.f26156a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iM25115X = m25115X(i13);
            if (i10 == iM25115X) {
                return i13;
            }
            if (i10 < iM25115X) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    public final Object m25147u(int i10) {
        return this.f26157b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: u0 */
    public final void m25148u0(T t10, int i10, Object obj) {
        f26155s.putObject(t10, m25085Y(m25152x0(i10)), obj);
        m25143r0(t10, i10);
    }

    /* JADX INFO: renamed from: v */
    public final Schema m25149v(int i10) {
        int i11 = (i10 / 3) * 2;
        Schema schema = (Schema) this.f26157b[i11];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaM25188c = Protobuf.m25186a().m25188c((Class) this.f26157b[i11 + 1]);
        this.f26157b[i11] = schemaM25188c;
        return schemaM25188c;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m25150v0(T t10, int i10, int i11, Object obj) {
        f26155s.putObject(t10, m25085Y(m25152x0(i11)), obj);
        m25144s0(t10, i10, i11);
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
    public final int m25151x(T t10) {
        int i10;
        int i11;
        int iM25492i;
        int iM25486d;
        int iM25467J;
        boolean z9;
        int iM25437f;
        int iM25440i;
        int iM25477T;
        int iM25479V;
        Unsafe unsafe = f26155s;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < this.f26156a.length) {
            int iM25152x0 = m25152x0(i14);
            int iM25115X = m25115X(i14);
            int iM25097w0 = m25097w0(iM25152x0);
            if (iM25097w0 <= 17) {
                i10 = this.f26156a[i14 + 2];
                int i17 = i10 & i12;
                i11 = 1 << (i10 >>> 20);
                if (i17 != i13) {
                    i16 = unsafe.getInt(t10, i17);
                    i13 = i17;
                }
            } else {
                i10 = (!this.f26164i || iM25097w0 < FieldType.DOUBLE_LIST_PACKED.m25866id() || iM25097w0 > FieldType.SINT64_LIST_PACKED.m25866id()) ? 0 : this.f26156a[i14 + 2] & i12;
                i11 = 0;
            }
            long jM25085Y = m25085Y(iM25152x0);
            switch (iM25097w0) {
                case 0:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25492i(iM25115X, 0.0d);
                        i15 += iM25492i;
                    }
                    break;
                case 1:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25500q(iM25115X, 0.0f);
                        i15 += iM25492i;
                    }
                    break;
                case 2:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25507x(iM25115X, unsafe.getLong(t10, jM25085Y));
                        i15 += iM25492i;
                    }
                    break;
                case 3:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25480W(iM25115X, unsafe.getLong(t10, jM25085Y));
                        i15 += iM25492i;
                    }
                    break;
                case 4:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25505v(iM25115X, unsafe.getInt(t10, jM25085Y));
                        i15 += iM25492i;
                    }
                    break;
                case 5:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25498o(iM25115X, 0L);
                        i15 += iM25492i;
                    }
                    break;
                case 6:
                    if ((i16 & i11) != 0) {
                        iM25492i = CodedOutputStream.m25496m(iM25115X, 0);
                        i15 += iM25492i;
                    }
                    break;
                case 7:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25486d(iM25115X, true);
                        i15 += iM25486d;
                    }
                    break;
                case 8:
                    if ((i16 & i11) != 0) {
                        Object object = unsafe.getObject(t10, jM25085Y);
                        iM25486d = object instanceof ByteString3 ? CodedOutputStream.m25490g(iM25115X, (ByteString3) object) : CodedOutputStream.m25475R(iM25115X, (String) object);
                        i15 += iM25486d;
                    }
                    break;
                case 9:
                    if ((i16 & i11) != 0) {
                        iM25486d = SchemaUtil.m25446o(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i14));
                        i15 += iM25486d;
                    }
                    break;
                case 10:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25490g(iM25115X, (ByteString3) unsafe.getObject(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 11:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25478U(iM25115X, unsafe.getInt(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 12:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25494k(iM25115X, unsafe.getInt(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 13:
                    if ((i16 & i11) != 0) {
                        iM25467J = CodedOutputStream.m25467J(iM25115X, 0);
                        i15 += iM25467J;
                    }
                    break;
                case 14:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25469L(iM25115X, 0L);
                        i15 += iM25486d;
                    }
                    break;
                case 15:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25471N(iM25115X, unsafe.getInt(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 16:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25473P(iM25115X, unsafe.getLong(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 17:
                    if ((i16 & i11) != 0) {
                        iM25486d = CodedOutputStream.m25502s(iM25115X, (MessageLite) unsafe.getObject(t10, jM25085Y), m25149v(i14));
                        i15 += iM25486d;
                    }
                    break;
                case 18:
                    iM25486d = SchemaUtil.m25439h(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25486d;
                    break;
                case 19:
                    z9 = false;
                    iM25437f = SchemaUtil.m25437f(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 20:
                    z9 = false;
                    iM25437f = SchemaUtil.m25444m(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 21:
                    z9 = false;
                    iM25437f = SchemaUtil.m25455x(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 22:
                    z9 = false;
                    iM25437f = SchemaUtil.m25442k(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 23:
                    z9 = false;
                    iM25437f = SchemaUtil.m25439h(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 24:
                    z9 = false;
                    iM25437f = SchemaUtil.m25437f(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 25:
                    z9 = false;
                    iM25437f = SchemaUtil.m25427a(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 26:
                    iM25486d = SchemaUtil.m25452u(iM25115X, (List) unsafe.getObject(t10, jM25085Y));
                    i15 += iM25486d;
                    break;
                case 27:
                    iM25486d = SchemaUtil.m25447p(iM25115X, (List) unsafe.getObject(t10, jM25085Y), m25149v(i14));
                    i15 += iM25486d;
                    break;
                case 28:
                    iM25486d = SchemaUtil.m25431c(iM25115X, (List) unsafe.getObject(t10, jM25085Y));
                    i15 += iM25486d;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    iM25486d = SchemaUtil.m25453v(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25486d;
                    break;
                case 30:
                    z9 = false;
                    iM25437f = SchemaUtil.m25433d(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    z9 = false;
                    iM25437f = SchemaUtil.m25437f(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 32:
                    z9 = false;
                    iM25437f = SchemaUtil.m25439h(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 33:
                    z9 = false;
                    iM25437f = SchemaUtil.m25448q(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 34:
                    z9 = false;
                    iM25437f = SchemaUtil.m25450s(iM25115X, (List) unsafe.getObject(t10, jM25085Y), false);
                    i15 += iM25437f;
                    break;
                case 35:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 36:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 37:
                    iM25440i = SchemaUtil.m25445n((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 38:
                    iM25440i = SchemaUtil.m25456y((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 39:
                    iM25440i = SchemaUtil.m25443l((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 40:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 41:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 42:
                    iM25440i = SchemaUtil.m25429b((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 43:
                    iM25440i = SchemaUtil.m25454w((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 44:
                    iM25440i = SchemaUtil.m25435e((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 45:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 46:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 47:
                    iM25440i = SchemaUtil.m25449r((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case 48:
                    iM25440i = SchemaUtil.m25451t((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i10, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25467J = iM25477T + iM25479V + iM25440i;
                        i15 += iM25467J;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    iM25486d = SchemaUtil.m25441j(iM25115X, (List) unsafe.getObject(t10, jM25085Y), m25149v(i14));
                    i15 += iM25486d;
                    break;
                case 50:
                    iM25486d = this.f26172q.mo25047f(iM25115X, unsafe.getObject(t10, jM25085Y), m25147u(i14));
                    i15 += iM25486d;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25492i(iM25115X, 0.0d);
                        i15 += iM25486d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25500q(iM25115X, 0.0f);
                        i15 += iM25486d;
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25507x(iM25115X, m25090d0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25480W(iM25115X, m25090d0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25505v(iM25115X, m25089c0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25498o(iM25115X, 0L);
                        i15 += iM25486d;
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25467J = CodedOutputStream.m25496m(iM25115X, 0);
                        i15 += iM25467J;
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25486d(iM25115X, true);
                        i15 += iM25486d;
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, i14)) {
                        Object object2 = unsafe.getObject(t10, jM25085Y);
                        iM25486d = object2 instanceof ByteString3 ? CodedOutputStream.m25490g(iM25115X, (ByteString3) object2) : CodedOutputStream.m25475R(iM25115X, (String) object2);
                        i15 += iM25486d;
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = SchemaUtil.m25446o(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i14));
                        i15 += iM25486d;
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25490g(iM25115X, (ByteString3) unsafe.getObject(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25478U(iM25115X, m25089c0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25494k(iM25115X, m25089c0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25467J = CodedOutputStream.m25467J(iM25115X, 0);
                        i15 += iM25467J;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25469L(iM25115X, 0L);
                        i15 += iM25486d;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25471N(iM25115X, m25089c0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25473P(iM25115X, m25090d0(t10, jM25085Y));
                        i15 += iM25486d;
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, i14)) {
                        iM25486d = CodedOutputStream.m25502s(iM25115X, (MessageLite) unsafe.getObject(t10, jM25085Y), m25149v(i14));
                        i15 += iM25486d;
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
        int iM25155z = i15 + m25155z(this.f26170o, t10);
        return this.f26161f ? iM25155z + this.f26171p.mo25693c(t10).m25850l() : iM25155z;
    }

    /* JADX INFO: renamed from: x0 */
    public final int m25152x0(int i10) {
        return this.f26156a[i10 + 1];
    }

    /* JADX INFO: renamed from: y */
    public final int m25153y(T t10) {
        int iM25492i;
        int iM25440i;
        int iM25477T;
        int iM25479V;
        Unsafe unsafe = f26155s;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f26156a.length; i11 += 3) {
            int iM25152x0 = m25152x0(i11);
            int iM25097w0 = m25097w0(iM25152x0);
            int iM25115X = m25115X(i11);
            long jM25085Y = m25085Y(iM25152x0);
            int i12 = (iM25097w0 < FieldType.DOUBLE_LIST_PACKED.m25866id() || iM25097w0 > FieldType.SINT64_LIST_PACKED.m25866id()) ? 0 : this.f26156a[i11 + 2] & 1048575;
            switch (iM25097w0) {
                case 0:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25492i(iM25115X, 0.0d);
                        i10 += iM25492i;
                    }
                    break;
                case 1:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25500q(iM25115X, 0.0f);
                        i10 += iM25492i;
                    }
                    break;
                case 2:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25507x(iM25115X, UnsafeUtil.m25727A(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 3:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25480W(iM25115X, UnsafeUtil.m25727A(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 4:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25505v(iM25115X, UnsafeUtil.m25772z(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 5:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25498o(iM25115X, 0L);
                        i10 += iM25492i;
                    }
                    break;
                case 6:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25496m(iM25115X, 0);
                        i10 += iM25492i;
                    }
                    break;
                case 7:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25486d(iM25115X, true);
                        i10 += iM25492i;
                    }
                    break;
                case 8:
                    if (m25100C(t10, i11)) {
                        Object objM25729C = UnsafeUtil.m25729C(t10, jM25085Y);
                        iM25492i = objM25729C instanceof ByteString3 ? CodedOutputStream.m25490g(iM25115X, (ByteString3) objM25729C) : CodedOutputStream.m25475R(iM25115X, (String) objM25729C);
                        i10 += iM25492i;
                    }
                    break;
                case 9:
                    if (m25100C(t10, i11)) {
                        iM25492i = SchemaUtil.m25446o(iM25115X, UnsafeUtil.m25729C(t10, jM25085Y), m25149v(i11));
                        i10 += iM25492i;
                    }
                    break;
                case 10:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25490g(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 11:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25478U(iM25115X, UnsafeUtil.m25772z(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 12:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25494k(iM25115X, UnsafeUtil.m25772z(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 13:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25467J(iM25115X, 0);
                        i10 += iM25492i;
                    }
                    break;
                case 14:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25469L(iM25115X, 0L);
                        i10 += iM25492i;
                    }
                    break;
                case 15:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25471N(iM25115X, UnsafeUtil.m25772z(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 16:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25473P(iM25115X, UnsafeUtil.m25727A(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 17:
                    if (m25100C(t10, i11)) {
                        iM25492i = CodedOutputStream.m25502s(iM25115X, (MessageLite) UnsafeUtil.m25729C(t10, jM25085Y), m25149v(i11));
                        i10 += iM25492i;
                    }
                    break;
                case 18:
                    iM25492i = SchemaUtil.m25439h(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 19:
                    iM25492i = SchemaUtil.m25437f(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 20:
                    iM25492i = SchemaUtil.m25444m(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 21:
                    iM25492i = SchemaUtil.m25455x(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 22:
                    iM25492i = SchemaUtil.m25442k(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 23:
                    iM25492i = SchemaUtil.m25439h(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 24:
                    iM25492i = SchemaUtil.m25437f(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 25:
                    iM25492i = SchemaUtil.m25427a(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 26:
                    iM25492i = SchemaUtil.m25452u(iM25115X, m25080L(t10, jM25085Y));
                    i10 += iM25492i;
                    break;
                case 27:
                    iM25492i = SchemaUtil.m25447p(iM25115X, m25080L(t10, jM25085Y), m25149v(i11));
                    i10 += iM25492i;
                    break;
                case 28:
                    iM25492i = SchemaUtil.m25431c(iM25115X, m25080L(t10, jM25085Y));
                    i10 += iM25492i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    iM25492i = SchemaUtil.m25453v(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 30:
                    iM25492i = SchemaUtil.m25433d(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    iM25492i = SchemaUtil.m25437f(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 32:
                    iM25492i = SchemaUtil.m25439h(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 33:
                    iM25492i = SchemaUtil.m25448q(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 34:
                    iM25492i = SchemaUtil.m25450s(iM25115X, m25080L(t10, jM25085Y), false);
                    i10 += iM25492i;
                    break;
                case 35:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 36:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 37:
                    iM25440i = SchemaUtil.m25445n((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 38:
                    iM25440i = SchemaUtil.m25456y((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 39:
                    iM25440i = SchemaUtil.m25443l((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 40:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 41:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 42:
                    iM25440i = SchemaUtil.m25429b((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 43:
                    iM25440i = SchemaUtil.m25454w((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 44:
                    iM25440i = SchemaUtil.m25435e((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 45:
                    iM25440i = SchemaUtil.m25438g((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 46:
                    iM25440i = SchemaUtil.m25440i((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 47:
                    iM25440i = SchemaUtil.m25449r((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case 48:
                    iM25440i = SchemaUtil.m25451t((List) unsafe.getObject(t10, jM25085Y));
                    if (iM25440i > 0) {
                        if (this.f26164i) {
                            unsafe.putInt(t10, i12, iM25440i);
                        }
                        iM25477T = CodedOutputStream.m25477T(iM25115X);
                        iM25479V = CodedOutputStream.m25479V(iM25440i);
                        iM25492i = iM25477T + iM25479V + iM25440i;
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    iM25492i = SchemaUtil.m25441j(iM25115X, m25080L(t10, jM25085Y), m25149v(i11));
                    i10 += iM25492i;
                    break;
                case 50:
                    iM25492i = this.f26172q.mo25047f(iM25115X, UnsafeUtil.m25729C(t10, jM25085Y), m25147u(i11));
                    i10 += iM25492i;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25492i(iM25115X, 0.0d);
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25500q(iM25115X, 0.0f);
                        i10 += iM25492i;
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25507x(iM25115X, m25090d0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25480W(iM25115X, m25090d0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25505v(iM25115X, m25089c0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25498o(iM25115X, 0L);
                        i10 += iM25492i;
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25496m(iM25115X, 0);
                        i10 += iM25492i;
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25486d(iM25115X, true);
                        i10 += iM25492i;
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, i11)) {
                        Object objM25729C2 = UnsafeUtil.m25729C(t10, jM25085Y);
                        iM25492i = objM25729C2 instanceof ByteString3 ? CodedOutputStream.m25490g(iM25115X, (ByteString3) objM25729C2) : CodedOutputStream.m25475R(iM25115X, (String) objM25729C2);
                        i10 += iM25492i;
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = SchemaUtil.m25446o(iM25115X, UnsafeUtil.m25729C(t10, jM25085Y), m25149v(i11));
                        i10 += iM25492i;
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25490g(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25478U(iM25115X, m25089c0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25494k(iM25115X, m25089c0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25467J(iM25115X, 0);
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25469L(iM25115X, 0L);
                        i10 += iM25492i;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25471N(iM25115X, m25089c0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25473P(iM25115X, m25090d0(t10, jM25085Y));
                        i10 += iM25492i;
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, i11)) {
                        iM25492i = CodedOutputStream.m25502s(iM25115X, (MessageLite) UnsafeUtil.m25729C(t10, jM25085Y), m25149v(i11));
                        i10 += iM25492i;
                    }
                    break;
            }
        }
        return i10 + m25155z(this.f26170o, t10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: y0 */
    public final void m25154y0(T t10, Writer writer) {
        Iterator itM25854s;
        Map.Entry<?, ?> entry;
        int i10;
        if (this.f26161f) {
            FieldSet<T> fieldSetMo25693c = this.f26171p.mo25693c(t10);
            if (fieldSetMo25693c.m25851m()) {
                itM25854s = null;
                entry = null;
            } else {
                itM25854s = fieldSetMo25693c.m25854s();
                entry = (Map.Entry) itM25854s.next();
            }
        } else {
            itM25854s = null;
            entry = null;
        }
        int length = this.f26156a.length;
        Unsafe unsafe = f26155s;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int iM25152x0 = m25152x0(i13);
            int iM25115X = m25115X(i13);
            int iM25097w0 = m25097w0(iM25152x0);
            if (iM25097w0 <= 17) {
                int i15 = this.f26156a[i13 + 2];
                int i16 = i15 & i11;
                if (i16 != i12) {
                    i14 = unsafe.getInt(t10, i16);
                    i12 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                i10 = 0;
            }
            while (entry != null && this.f26171p.mo25691a(entry) <= iM25115X) {
                this.f26171p.mo25700j(writer, entry);
                entry = itM25854s.hasNext() ? (Map.Entry) itM25854s.next() : null;
            }
            long jM25085Y = m25085Y(iM25152x0);
            switch (iM25097w0) {
                case 0:
                    if ((i10 & i14) != 0) {
                        writer.mo25607e(iM25115X, m25093o(t10, jM25085Y));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 1:
                    if ((i10 & i14) != 0) {
                        writer.mo25592G(iM25115X, m25095s(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 2:
                    if ((i10 & i14) != 0) {
                        writer.mo25620r(iM25115X, unsafe.getLong(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 3:
                    if ((i10 & i14) != 0) {
                        writer.mo25616n(iM25115X, unsafe.getLong(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 4:
                    if ((i10 & i14) != 0) {
                        writer.mo25625w(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 5:
                    if ((i10 & i14) != 0) {
                        writer.mo25612j(iM25115X, unsafe.getLong(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 6:
                    if ((i10 & i14) != 0) {
                        writer.mo25606d(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 7:
                    if ((i10 & i14) != 0) {
                        writer.mo25621s(iM25115X, m25091l(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 8:
                    if ((i10 & i14) != 0) {
                        m25101C0(iM25115X, unsafe.getObject(t10, jM25085Y), writer);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 9:
                    if ((i10 & i14) != 0) {
                        writer.mo25609g(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 10:
                    if ((i10 & i14) != 0) {
                        writer.mo25588C(iM25115X, (ByteString3) unsafe.getObject(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 11:
                    if ((i10 & i14) != 0) {
                        writer.mo25604b(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 12:
                    if ((i10 & i14) != 0) {
                        writer.mo25595J(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 13:
                    if ((i10 & i14) != 0) {
                        writer.mo25623u(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 14:
                    if ((i10 & i14) != 0) {
                        writer.mo25628z(iM25115X, unsafe.getLong(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 15:
                    if ((i10 & i14) != 0) {
                        writer.mo25599N(iM25115X, unsafe.getInt(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 16:
                    if ((i10 & i14) != 0) {
                        writer.mo25591F(iM25115X, unsafe.getLong(t10, jM25085Y));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 17:
                    if ((i10 & i14) != 0) {
                        writer.mo25617o(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 18:
                    SchemaUtil.m25416P(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 19:
                    SchemaUtil.m25420T(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 20:
                    SchemaUtil.m25423W(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 21:
                    SchemaUtil.m25436e0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 22:
                    SchemaUtil.m25422V(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 23:
                    SchemaUtil.m25419S(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 24:
                    SchemaUtil.m25418R(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 25:
                    SchemaUtil.m25414N(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 26:
                    SchemaUtil.m25432c0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer);
                    break;
                case 27:
                    SchemaUtil.m25424X(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, m25149v(i13));
                    break;
                case 28:
                    SchemaUtil.m25415O(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m25434d0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 30:
                    SchemaUtil.m25417Q(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m25425Y(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 32:
                    SchemaUtil.m25426Z(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 33:
                    SchemaUtil.m25428a0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 34:
                    SchemaUtil.m25430b0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 35:
                    SchemaUtil.m25416P(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 36:
                    SchemaUtil.m25420T(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 37:
                    SchemaUtil.m25423W(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 38:
                    SchemaUtil.m25436e0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 39:
                    SchemaUtil.m25422V(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 40:
                    SchemaUtil.m25419S(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 41:
                    SchemaUtil.m25418R(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 42:
                    SchemaUtil.m25414N(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 43:
                    SchemaUtil.m25434d0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 44:
                    SchemaUtil.m25417Q(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 45:
                    SchemaUtil.m25425Y(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 46:
                    SchemaUtil.m25426Z(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 47:
                    SchemaUtil.m25428a0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case 48:
                    SchemaUtil.m25430b0(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m25421U(m25115X(i13), (List) unsafe.getObject(t10, jM25085Y), writer, m25149v(i13));
                    break;
                case 50:
                    m25099B0(writer, iM25115X, unsafe.getObject(t10, jM25085Y), i13);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25607e(iM25115X, m25087a0(t10, jM25085Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25592G(iM25115X, m25088b0(t10, jM25085Y));
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25620r(iM25115X, m25090d0(t10, jM25085Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25616n(iM25115X, m25090d0(t10, jM25085Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25625w(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25612j(iM25115X, m25090d0(t10, jM25085Y));
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25606d(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25621s(iM25115X, m25086Z(t10, jM25085Y));
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, i13)) {
                        m25101C0(iM25115X, unsafe.getObject(t10, jM25085Y), writer);
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25609g(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i13));
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25588C(iM25115X, (ByteString3) unsafe.getObject(t10, jM25085Y));
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25604b(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25595J(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25623u(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25628z(iM25115X, m25090d0(t10, jM25085Y));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25599N(iM25115X, m25089c0(t10, jM25085Y));
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25591F(iM25115X, m25090d0(t10, jM25085Y));
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, i13)) {
                        writer.mo25617o(iM25115X, unsafe.getObject(t10, jM25085Y), m25149v(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        while (entry != null) {
            this.f26171p.mo25700j(writer, entry);
            entry = itM25854s.hasNext() ? (Map.Entry) itM25854s.next() : null;
        }
        m25103D0(this.f26170o, t10, writer);
    }

    /* JADX INFO: renamed from: z */
    public final <UT, UB> int m25155z(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10) {
        return unknownFieldSchema.mo25658h(unknownFieldSchema.mo25657g(t10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: z0 */
    public final void m25156z0(T t10, Writer writer) {
        Iterator itM25854s;
        Map.Entry<?, ?> entry;
        if (this.f26161f) {
            FieldSet<T> fieldSetMo25693c = this.f26171p.mo25693c(t10);
            if (fieldSetMo25693c.m25851m()) {
                itM25854s = null;
                entry = null;
            } else {
                itM25854s = fieldSetMo25693c.m25854s();
                entry = (Map.Entry) itM25854s.next();
            }
        } else {
            itM25854s = null;
            entry = null;
        }
        int length = this.f26156a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iM25152x0 = m25152x0(i10);
            int iM25115X = m25115X(i10);
            while (entry != null && this.f26171p.mo25691a(entry) <= iM25115X) {
                this.f26171p.mo25700j(writer, entry);
                entry = itM25854s.hasNext() ? (Map.Entry) itM25854s.next() : null;
            }
            switch (m25097w0(iM25152x0)) {
                case 0:
                    if (m25100C(t10, i10)) {
                        writer.mo25607e(iM25115X, m25093o(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 1:
                    if (m25100C(t10, i10)) {
                        writer.mo25592G(iM25115X, m25095s(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 2:
                    if (m25100C(t10, i10)) {
                        writer.mo25620r(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 3:
                    if (m25100C(t10, i10)) {
                        writer.mo25616n(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 4:
                    if (m25100C(t10, i10)) {
                        writer.mo25625w(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 5:
                    if (m25100C(t10, i10)) {
                        writer.mo25612j(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 6:
                    if (m25100C(t10, i10)) {
                        writer.mo25606d(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 7:
                    if (m25100C(t10, i10)) {
                        writer.mo25621s(iM25115X, m25091l(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 8:
                    if (m25100C(t10, i10)) {
                        m25101C0(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    }
                    break;
                case 9:
                    if (m25100C(t10, i10)) {
                        writer.mo25609g(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(i10));
                    }
                    break;
                case 10:
                    if (m25100C(t10, i10)) {
                        writer.mo25588C(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 11:
                    if (m25100C(t10, i10)) {
                        writer.mo25604b(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 12:
                    if (m25100C(t10, i10)) {
                        writer.mo25595J(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 13:
                    if (m25100C(t10, i10)) {
                        writer.mo25623u(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 14:
                    if (m25100C(t10, i10)) {
                        writer.mo25628z(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 15:
                    if (m25100C(t10, i10)) {
                        writer.mo25599N(iM25115X, m25075A(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 16:
                    if (m25100C(t10, i10)) {
                        writer.mo25591F(iM25115X, m25081M(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 17:
                    if (m25100C(t10, i10)) {
                        writer.mo25617o(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(i10));
                    }
                    break;
                case 18:
                    SchemaUtil.m25416P(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m25420T(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m25423W(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m25436e0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m25422V(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m25419S(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m25418R(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m25414N(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m25432c0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    break;
                case 27:
                    SchemaUtil.m25424X(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, m25149v(i10));
                    break;
                case 28:
                    SchemaUtil.m25415O(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    SchemaUtil.m25434d0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m25417Q(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    SchemaUtil.m25425Y(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m25426Z(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m25428a0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 34:
                    SchemaUtil.m25430b0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, false);
                    break;
                case 35:
                    SchemaUtil.m25416P(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m25420T(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m25423W(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 38:
                    SchemaUtil.m25436e0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 39:
                    SchemaUtil.m25422V(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m25419S(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m25418R(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m25414N(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m25434d0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m25417Q(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m25425Y(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m25426Z(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m25428a0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m25430b0(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, true);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    SchemaUtil.m25421U(m25115X(i10), (List) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer, m25149v(i10));
                    break;
                case 50:
                    m25099B0(writer, iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), i10);
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25607e(iM25115X, m25087a0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25592G(iM25115X, m25088b0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 53:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25620r(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25616n(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25625w(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25612j(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 57:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25606d(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 58:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25621s(iM25115X, m25086Z(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 59:
                    if (m25107J(t10, iM25115X, i10)) {
                        m25101C0(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), writer);
                    }
                    break;
                case 60:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25609g(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(i10));
                    }
                    break;
                case 61:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25588C(iM25115X, (ByteString3) UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 62:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25604b(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25595J(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 64:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25623u(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25628z(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25599N(iM25115X, m25089c0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 67:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25591F(iM25115X, m25090d0(t10, m25085Y(iM25152x0)));
                    }
                    break;
                case 68:
                    if (m25107J(t10, iM25115X, i10)) {
                        writer.mo25617o(iM25115X, UnsafeUtil.m25729C(t10, m25085Y(iM25152x0)), m25149v(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f26171p.mo25700j(writer, entry);
            entry = itM25854s.hasNext() ? (Map.Entry) itM25854s.next() : null;
        }
        m25103D0(this.f26170o, t10, writer);
    }
}
