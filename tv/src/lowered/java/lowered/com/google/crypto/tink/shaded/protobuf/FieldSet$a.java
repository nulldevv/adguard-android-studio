package lowered.com.google.crypto.tink.shaded.protobuf;

/** FieldSet.java (com.google.crypto.tink.shaded.protobuf.u$a) */
public final class FieldSet$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.DOUBLE;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.FLOAT;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i2 = 3;
                case 5:
                    try {
                        o3 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o4 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.INT64;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i3 = 4;
                case 7:
                    try {
                        o4 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o5 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.UINT64;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i4 = 5;
                case 9:
                    try {
                        o5 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o6 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.INT32;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    i5 = 6;
                case 11:
                    try {
                        o6 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o7 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.FIXED64;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o6)[i7] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    i6 = 7;
                case 13:
                    try {
                        o7 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o8 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.FIXED32;
                        i8 = ((api.java.lang.Enum) o8).ordinal();
                        ((int[]) o7)[i8] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    i7 = 8;
                case 15:
                    try {
                        o8 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o9 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.BOOL;
                        i9 = ((api.java.lang.Enum) o9).ordinal();
                        ((int[]) o8)[i9] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    i8 = 9;
                case 17:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.GROUP;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        ((int[]) o9)[i10] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.MESSAGE;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 10;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.STRING;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 11;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.BYTES;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 12;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.UINT32;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 13;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.SFIXED32;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 14;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.SFIXED64;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 15;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.SINT32;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 16;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.SINT64;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 17;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o9 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.ENUM;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        i11 = 18;
                        ((int[]) o9)[i10] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    o9 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.values();
                    i9 = java.lang.reflect.Array.getLength(o9);
                    o9 = new int[i9];
                    api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a = o9;
                case 28:
                    try {
                        o10 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.INT;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        ((int[]) o9)[i10] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    try {
                        o1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o9 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.LONG;
                        i9 = ((api.java.lang.Enum) o9).ordinal();
                        ((int[]) o1)[i9] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.FLOAT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.DOUBLE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.BOOLEAN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.STRING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 34:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.BYTE_STRING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.ENUM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.MESSAGE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    return;
            }
        }
    }
}
