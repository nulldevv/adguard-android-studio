package lowered.w8;

/** ProtoEnumFlags.kt (w8.B$a) */
public final class ProtoEnumFlags$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;
    /** [I */
    public static int[] e;
    /** [I */
    public static int[] f;
    /** [I */
    public static int[] g;
    /** [I */
    public static int[] h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$k.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.d8.ProtoBuf$k.FINAL;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.d8.ProtoBuf$k.OPEN;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.d8.ProtoBuf$k.ABSTRACT;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.d8.ProtoBuf$k.SEALED;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    api.w8.ProtoEnumFlags$a.a = o0;
                    o0 = api.J7.Modality.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 9:
                    try {
                        o5 = api.J7.Modality.FINAL;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o5 = api.J7.Modality.OPEN;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o5 = api.J7.Modality.ABSTRACT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o5 = api.J7.Modality.SEALED;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    api.w8.ProtoEnumFlags$a.b = o0;
                    o0 = api.d8.ProtoBuf$x.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 14:
                    try {
                        o5 = api.d8.ProtoBuf$x.INTERNAL;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o5 = api.d8.ProtoBuf$x.PRIVATE;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o5 = api.d8.ProtoBuf$x.PRIVATE_TO_THIS;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o5 = api.d8.ProtoBuf$x.PROTECTED;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    i5 = 5;
                case 19:
                    try {
                        o6 = api.d8.ProtoBuf$x.PUBLIC;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    i6 = 6;
                case 21:
                    try {
                        o7 = api.d8.ProtoBuf$x.LOCAL;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    api.w8.ProtoEnumFlags$a.c = o0;
                    o0 = api.d8.ProtoBuf$c$c$c.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 23:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.INTERFACE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.ENUM_CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.ENUM_ENTRY;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.ANNOTATION_CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.OBJECT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o7 = api.d8.ProtoBuf$c$c$c.COMPANION_OBJECT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        i8 = 7;
                        ((int[]) o0)[i7] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    api.w8.ProtoEnumFlags$a.d = o0;
                    o0 = api.J7.ClassKind.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 31:
                    try {
                        o7 = api.J7.ClassKind.CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o7 = api.J7.ClassKind.INTERFACE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    try {
                        o7 = api.J7.ClassKind.ENUM_CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 34:
                    try {
                        o7 = api.J7.ClassKind.ENUM_ENTRY;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o7 = api.J7.ClassKind.ANNOTATION_CLASS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o5 = api.J7.ClassKind.OBJECT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    api.w8.ProtoEnumFlags$a.e = o0;
                    o0 = api.d8.ProtoBuf$c$s$c.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 38:
                    try {
                        o5 = api.d8.ProtoBuf$c$s$c.IN;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    try {
                        o5 = api.d8.ProtoBuf$c$s$c.OUT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 40:
                    try {
                        o5 = api.d8.ProtoBuf$c$s$c.INV;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    api.w8.ProtoEnumFlags$a.f = o0;
                    o0 = api.d8.ProtoBuf$b$c$q$b$c.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 42:
                    try {
                        o5 = api.d8.ProtoBuf$b$c$q$b$c.IN;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 43:
                    try {
                        o5 = api.d8.ProtoBuf$b$c$q$b$c.OUT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        o5 = api.d8.ProtoBuf$b$c$q$b$c.INV;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o5 = api.d8.ProtoBuf$b$c$q$b$c.STAR;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 46:
                    api.w8.ProtoEnumFlags$a.g = o0;
                    o0 = api.A8.Variance.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 47:
                    try {
                        o4 = api.A8.Variance.IN_VARIANCE;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 48:
                    try {
                        o1 = api.A8.Variance.OUT_VARIANCE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 49:
                    try {
                        o1 = api.A8.Variance.INVARIANT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 50:
                    api.w8.ProtoEnumFlags$a.h = o0;
                    return;
            }
        }
    }
}
