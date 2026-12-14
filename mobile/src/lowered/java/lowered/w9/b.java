package lowered.w9;

/** w9.b */
public final class b {
    public String a;
    public boolean b;
    public boolean c;

    /** <init>(Ljava/lang/String;ZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.w9.b) self).a = arg1;
        ((api.w9.b) self).b = arg2;
        ((api.w9.b) self).c = arg3;
        return;
    }

    /** a(I)I */
    public static int a(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i1 = 2;
                    i2 = 4;
                    if (arg1 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (arg1 == i1) { block = 8; continue; }
                case 3:
                    if (arg1 == i2) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    arg1 = -1;
                    return arg1;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 7:
                    return i0;
                case 8:
                    return i1;
                case 9:
                    return i2;
                case 10:
                    arg1 = 6;
                    return arg1;
            }
        }
    }

    /** b([B)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o2).$init();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = java.lang.reflect.Array.getLength(o1);
                    i6 = 4;
                    i5 = i5 + i6;
                    i7 = 5;
                    i5 = i5 / i7;
                    if (i4 >= i5) { block = 17; continue; }
                case 2:
                    o5 = new short[i7];
                    i8 = i3;
                    i9 = i7;
                case 3:
                    if (i8 >= i7) { block = 8; continue; }
                case 4:
                    i10 = i4 * 5;
                    i10 = i10 + i8;
                    i11 = java.lang.reflect.Array.getLength(o1);
                    if (i10 >= i11) { block = 6; continue; }
                case 5:
                    i10 = ((byte[]) o1)[i10];
                    i10 = i10 & 255;
                    i10 = (short) i10;
                    ((short[]) o5)[i8] = (short) i10;
                    block = 7; continue;
                case 6:
                    ((short[]) o5)[i8] = (short) i3;
                    i9 = i9 + -1;
                case 7:
                    i8 = i8 + 1;
                    block = 3; continue;
                case 8:
                    i7 = api.w9.b.a(i9);
                    i8 = ((short[]) o5)[i3];
                    i9 = i8 >> 3;
                    i9 = i9 & 31;
                    i10 = (byte) i9;
                    i8 = i8 & 7;
                    i9 = 2;
                    i8 = i8 << i9;
                    i11 = 1;
                    i12 = ((short[]) o5)[i11];
                    i13 = i12 >> 6;
                    i14 = 3;
                    i13 = i13 & i14;
                    i8 = i8 | i13;
                    i8 = (byte) i8;
                    i13 = i12 >> 1;
                    i13 = i13 & 31;
                    i13 = (byte) i13;
                    i12 = i12 & i11;
                    i12 = i12 << i6;
                    i9 = ((short[]) o5)[i9];
                    i15 = i9 >> 4;
                    i15 = i15 & 15;
                    i12 = i12 | i15;
                    i15 = (byte) i12;
                    i9 = i9 & 15;
                    i9 = i9 << i11;
                    i12 = ((short[]) o5)[i14];
                    i16 = i12 >> 7;
                    i11 = i16 & 1;
                    i9 = i9 | i11;
                    i9 = (byte) i9;
                    i11 = i12 >> 2;
                    i11 = i11 & 31;
                    i11 = (byte) i11;
                    i12 = i12 & i14;
                    i12 = i12 << i14;
                    i5 = ((short[]) o5)[i6];
                    i6 = i5 >> 5;
                    i6 = i6 & 7;
                    i6 = i6 | i12;
                    i6 = (byte) i6;
                    i5 = i5 & 31;
                    i5 = (byte) i5;
                    i16 = i11;
                    i11 = i8;
                    i12 = i13;
                    i13 = i15;
                    i14 = i9;
                    i15 = i16;
                    i16 = i6;
                    i17 = i5;
                    o5 = new int[] {i10, i11, i12, i13, i14, i15, i16, i17};
                    i6 = i3;
                case 9:
                    i8 = 8;
                    i9 = 8 - i7;
                    if (i6 >= i9) { block = 13; continue; }
                case 10:
                    o8 = ((api.w9.b) o0).a;
                    i9 = ((int[]) o5)[i6];
                    i8 = ((api.java.lang.String) o8).charAt(i9);
                    i9 = ((api.w9.b) o0).c;
                    if (i9 == 0) { block = 12; continue; }
                case 11:
                    i8 = api.java.lang.Character.toLowerCase(i8);
                case 12:
                    ((api.java.io.ByteArrayOutputStream) o2).write(i8);
                    i6 = i6 + 1;
                    block = 9; continue;
                case 13:
                    i5 = ((api.w9.b) o0).b;
                    if (i5 == 0) { block = 16; continue; }
                case 14:
                    if (i9 >= i8) { block = 16; continue; }
                case 15:
                    i5 = 61;
                    ((api.java.io.ByteArrayOutputStream) o2).write(i5);
                    i9 = i9 + 1;
                    block = 14; continue;
                case 16:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 17:
                    o1 = api.java.lang.String.$allocate();
                    o2 = ((api.java.io.ByteArrayOutputStream) o2).toByteArray();
                    ((api.java.lang.String) o1).$init$3(o2);
                    return o1;
            }
        }
    }
}
