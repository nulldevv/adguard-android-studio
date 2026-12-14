package lowered.a9;

/** a9.b */
public final class b {
    /** [C */
    public static char[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 16;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 48;
        ((char[]) o0)[1] = (char) 49;
        ((char[]) o0)[2] = (char) 50;
        ((char[]) o0)[3] = (char) 51;
        ((char[]) o0)[4] = (char) 52;
        ((char[]) o0)[5] = (char) 53;
        ((char[]) o0)[6] = (char) 54;
        ((char[]) o0)[7] = (char) 55;
        ((char[]) o0)[8] = (char) 56;
        ((char[]) o0)[9] = (char) 57;
        ((char[]) o0)[10] = (char) 97;
        ((char[]) o0)[11] = (char) 98;
        ((char[]) o0)[12] = (char) 99;
        ((char[]) o0)[13] = (char) 100;
        ((char[]) o0)[14] = (char) 101;
        ((char[]) o0)[15] = (char) 102;
        api.a9.b.a = o0;
        return;
    }

    /** a([BI)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.a9.b.b(arg1, arg2);
        return iA0;
    }

    /** b([BI)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg2;
                    i3 = 1;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                    i7 = i6;
                case 1:
                    if (i5 >= i4) { block = 154; continue; }
                case 2:
                    i8 = ((byte[]) o0)[i5];
                    i9 = 65533;
                    i10 = 160;
                    i11 = 127;
                    i12 = 32;
                    i13 = 13;
                    i14 = 10;
                    i15 = 0x10000;
                    i16 = -1;
                    if (i8 < 0) { block = 37; continue; }
                case 3:
                    i17 = i7 + 1;
                    if (i7 != i1) { block = 5; continue; }
                case 4:
                    return i6;
                case 5:
                    if (i8 == i14) { block = 13; continue; }
                case 6:
                    if (i8 == i13) { block = 13; continue; }
                case 7:
                    if (i8 < 0) { block = 10; continue; }
                case 8:
                    if (i8 >= i12) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    if (i11 > i8) { block = 13; continue; }
                case 11:
                    if (i8 >= i10) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    if (i8 != i9) { block = 15; continue; }
                case 14:
                    return i16;
                case 15:
                    if (i8 >= i15) { block = 17; continue; }
                case 16:
                    i7 = i3;
                    block = 18; continue;
                case 17:
                    i7 = 2;
                case 18:
                    i6 = i6 + i7;
                    i5 = i5 + i3;
                case 19:
                    i7 = i17;
                    if (i5 >= i4) { block = 1; continue; }
                case 20:
                    i8 = ((byte[]) o0)[i5];
                    if (i8 < 0) { block = 1; continue; }
                case 21:
                    i5 = i5 + i3;
                    i17 = i7 + 1;
                    if (i7 != i1) { block = 23; continue; }
                case 22:
                    return i6;
                case 23:
                    if (i8 == i14) { block = 31; continue; }
                case 24:
                    if (i8 == i13) { block = 31; continue; }
                case 25:
                    if (i8 < 0) { block = 28; continue; }
                case 26:
                    if (i8 >= i12) { block = 28; continue; }
                case 27:
                    block = 32; continue;
                case 28:
                    if (i11 > i8) { block = 31; continue; }
                case 29:
                    if (i8 >= i10) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    if (i8 != i9) { block = 33; continue; }
                case 32:
                    return i16;
                case 33:
                    if (i8 >= i15) { block = 35; continue; }
                case 34:
                    i7 = i3;
                    block = 36; continue;
                case 35:
                    i7 = 2;
                case 36:
                    i6 = i6 + i7;
                    block = 19; continue;
                case 37:
                    i2 = i8 >> 5;
                    i15 = -2;
                    i9 = 128;
                    if (i2 != i15) { block = 67; continue; }
                case 38:
                    i2 = i5 + 1;
                    if (i4 > i2) { block = 42; continue; }
                case 39:
                    if (i7 != i1) { block = 41; continue; }
                case 40:
                    return i6;
                case 41:
                    return i16;
                case 42:
                    i2 = ((byte[]) o0)[i2];
                    i15 = i2 & 192;
                    if (i15 != i9) { block = 64; continue; }
                case 43:
                    i2 = i2 ^ 3968;
                    i8 = i8 << 6;
                    i2 = i2 ^ i8;
                    if (i2 >= i9) { block = 47; continue; }
                case 44:
                    if (i7 != i1) { block = 46; continue; }
                case 45:
                    return i6;
                case 46:
                    return i16;
                case 47:
                    i8 = i7 + 1;
                    if (i7 != i1) { block = 49; continue; }
                case 48:
                    return i6;
                case 49:
                    if (i2 == i14) { block = 57; continue; }
                case 50:
                    if (i2 == i13) { block = 57; continue; }
                case 51:
                    if (i2 < 0) { block = 54; continue; }
                case 52:
                    if (i2 >= i12) { block = 54; continue; }
                case 53:
                    block = 58; continue;
                case 54:
                    if (i11 > i2) { block = 57; continue; }
                case 55:
                    if (i2 >= i10) { block = 57; continue; }
                case 56:
                    block = 58; continue;
                case 57:
                    i7 = 65533;
                    if (i2 != i7) { block = 59; continue; }
                case 58:
                    return i16;
                case 59:
                    i7 = 0x10000;
                    if (i2 >= i7) { block = 61; continue; }
                case 60:
                    i2 = i3;
                    block = 62; continue;
                case 61:
                    i2 = 2;
                case 62:
                    i6 = i6 + i2;
                    o2 = api.e7.E.a;
                    i2 = 2;
                    i5 = i5 + i2;
                case 63:
                    i7 = i8;
                    block = 1; continue;
                case 64:
                    if (i7 != i1) { block = 66; continue; }
                case 65:
                    return i6;
                case 66:
                    return i16;
                case 67:
                    i2 = 2;
                    i10 = i8 >> 4;
                    i11 = 57344;
                    i12 = 55296;
                    if (i10 != i15) { block = 105; continue; }
                case 68:
                    i10 = i5 + 2;
                    if (i4 > i10) { block = 72; continue; }
                case 69:
                    if (i7 != i1) { block = 71; continue; }
                case 70:
                    return i6;
                case 71:
                    return i16;
                case 72:
                    i2 = i5 + 1;
                    i2 = ((byte[]) o0)[i2];
                    i15 = i2 & 192;
                    if (i15 != i9) { block = 102; continue; }
                case 73:
                    i10 = ((byte[]) o0)[i10];
                    i15 = i10 & 192;
                    if (i15 != i9) { block = 99; continue; }
                case 74:
                    i9 = -123008;
                    i9 = i9 ^ i10;
                    i2 = i2 << 6;
                    i2 = i2 ^ i9;
                    i8 = i8 << 12;
                    i2 = i2 ^ i8;
                    i8 = 2048;
                    if (i2 >= i8) { block = 78; continue; }
                case 75:
                    if (i7 != i1) { block = 77; continue; }
                case 76:
                    return i6;
                case 77:
                    return i16;
                case 78:
                    if (i12 > i2) { block = 83; continue; }
                case 79:
                    if (i2 >= i11) { block = 83; continue; }
                case 80:
                    if (i7 != i1) { block = 82; continue; }
                case 81:
                    return i6;
                case 82:
                    return i16;
                case 83:
                    i8 = i7 + 1;
                    if (i7 != i1) { block = 85; continue; }
                case 84:
                    return i6;
                case 85:
                    if (i2 == i14) { block = 93; continue; }
                case 86:
                    if (i2 == i13) { block = 93; continue; }
                case 87:
                    if (i2 < 0) { block = 90; continue; }
                case 88:
                    i7 = 32;
                    if (i2 >= i7) { block = 90; continue; }
                case 89:
                    block = 94; continue;
                case 90:
                    i7 = 127;
                    if (i7 > i2) { block = 93; continue; }
                case 91:
                    i7 = 160;
                    if (i2 >= i7) { block = 93; continue; }
                case 92:
                    block = 94; continue;
                case 93:
                    i7 = 65533;
                    if (i2 != i7) { block = 95; continue; }
                case 94:
                    return i16;
                case 95:
                    i7 = 0x10000;
                    if (i2 >= i7) { block = 97; continue; }
                case 96:
                    i2 = i3;
                    block = 98; continue;
                case 97:
                    i2 = 2;
                case 98:
                    i6 = i6 + i2;
                    o2 = api.e7.E.a;
                    i5 = i5 + 3;
                    block = 63; continue;
                case 99:
                    if (i7 != i1) { block = 101; continue; }
                case 100:
                    return i6;
                case 101:
                    return i16;
                case 102:
                    if (i7 != i1) { block = 104; continue; }
                case 103:
                    return i6;
                case 104:
                    return i16;
                case 105:
                    i2 = i8 >> 3;
                    if (i2 != i15) { block = 151; continue; }
                case 106:
                    i2 = i5 + 3;
                    if (i4 > i2) { block = 110; continue; }
                case 107:
                    if (i7 != i1) { block = 109; continue; }
                case 108:
                    return i6;
                case 109:
                    return i16;
                case 110:
                    i10 = i5 + 1;
                    i10 = ((byte[]) o0)[i10];
                    i15 = i10 & 192;
                    if (i15 != i9) { block = 148; continue; }
                case 111:
                    i15 = 2;
                    i17 = i5 + 2;
                    i15 = ((byte[]) o0)[i17];
                    i13 = i15 & 192;
                    if (i13 != i9) { block = 145; continue; }
                case 112:
                    i2 = ((byte[]) o0)[i2];
                    i13 = i2 & 192;
                    if (i13 != i9) { block = 142; continue; }
                case 113:
                    i9 = 0x381f80;
                    i2 = i2 ^ i9;
                    i9 = i15 << 6;
                    i2 = i2 ^ i9;
                    i9 = i10 << 12;
                    i2 = i2 ^ i9;
                    i8 = i8 << 18;
                    i2 = i2 ^ i8;
                    i8 = 0x10ffff;
                    if (i2 <= i8) { block = 117; continue; }
                case 114:
                    if (i7 != i1) { block = 116; continue; }
                case 115:
                    return i6;
                case 116:
                    return i16;
                case 117:
                    if (i12 > i2) { block = 122; continue; }
                case 118:
                    if (i2 >= i11) { block = 122; continue; }
                case 119:
                    if (i7 != i1) { block = 121; continue; }
                case 120:
                    return i6;
                case 121:
                    return i16;
                case 122:
                    i8 = 0x10000;
                    if (i2 >= i8) { block = 126; continue; }
                case 123:
                    if (i7 != i1) { block = 125; continue; }
                case 124:
                    return i6;
                case 125:
                    return i16;
                case 126:
                    i8 = i7 + 1;
                    if (i7 != i1) { block = 128; continue; }
                case 127:
                    return i6;
                case 128:
                    if (i2 == i14) { block = 136; continue; }
                case 129:
                    i7 = 13;
                    if (i2 == i7) { block = 136; continue; }
                case 130:
                    if (i2 < 0) { block = 133; continue; }
                case 131:
                    i7 = 32;
                    if (i2 >= i7) { block = 133; continue; }
                case 132:
                    block = 137; continue;
                case 133:
                    i7 = 127;
                    if (i7 > i2) { block = 136; continue; }
                case 134:
                    i7 = 160;
                    if (i2 >= i7) { block = 136; continue; }
                case 135:
                    block = 137; continue;
                case 136:
                    i7 = 65533;
                    if (i2 != i7) { block = 138; continue; }
                case 137:
                    return i16;
                case 138:
                    i7 = 0x10000;
                    if (i2 >= i7) { block = 140; continue; }
                case 139:
                    i2 = i3;
                    block = 141; continue;
                case 140:
                    i2 = 2;
                case 141:
                    i6 = i6 + i2;
                    o2 = api.e7.E.a;
                    i5 = i5 + 4;
                    block = 63; continue;
                case 142:
                    if (i7 != i1) { block = 144; continue; }
                case 143:
                    return i6;
                case 144:
                    return i16;
                case 145:
                    if (i7 != i1) { block = 147; continue; }
                case 146:
                    return i6;
                case 147:
                    return i16;
                case 148:
                    if (i7 != i1) { block = 150; continue; }
                case 149:
                    return i6;
                case 150:
                    return i16;
                case 151:
                    if (i7 != i1) { block = 153; continue; }
                case 152:
                    return i6;
                case 153:
                    return i16;
                case 154:
                    return i6;
            }
        }
    }

    /** c(LZ8/e;LZ8/b;II)V */
    public static void c(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "buffer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg1 = ((api.Z8.e) arg1).i();
        ((api.Z8.b) arg2).b1(arg1, arg3, arg4);
        return;
    }

    /** d()[C */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.a9.b.a;
        return o0;
    }
}
