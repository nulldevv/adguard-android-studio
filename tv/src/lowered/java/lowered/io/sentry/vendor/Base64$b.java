package lowered.io.sentry.vendor;

/** Base64.java (io.sentry.vendor.a$b) */
public final class Base64$b {
    /** [B */
    public static byte[] j;
    /** [B */
    public static byte[] k;
    /** [B */
    public byte[] c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    /** [B */
    public byte[] i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 64;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 65;
        ((byte[]) o0)[1] = (byte) 66;
        ((byte[]) o0)[2] = (byte) 67;
        ((byte[]) o0)[3] = (byte) 68;
        ((byte[]) o0)[4] = (byte) 69;
        ((byte[]) o0)[5] = (byte) 70;
        ((byte[]) o0)[6] = (byte) 71;
        ((byte[]) o0)[7] = (byte) 72;
        ((byte[]) o0)[8] = (byte) 73;
        ((byte[]) o0)[9] = (byte) 74;
        ((byte[]) o0)[10] = (byte) 75;
        ((byte[]) o0)[11] = (byte) 76;
        ((byte[]) o0)[12] = (byte) 77;
        ((byte[]) o0)[13] = (byte) 78;
        ((byte[]) o0)[14] = (byte) 79;
        ((byte[]) o0)[15] = (byte) 80;
        ((byte[]) o0)[16] = (byte) 81;
        ((byte[]) o0)[17] = (byte) 82;
        ((byte[]) o0)[18] = (byte) 83;
        ((byte[]) o0)[19] = (byte) 84;
        ((byte[]) o0)[20] = (byte) 85;
        ((byte[]) o0)[21] = (byte) 86;
        ((byte[]) o0)[22] = (byte) 87;
        ((byte[]) o0)[23] = (byte) 88;
        ((byte[]) o0)[24] = (byte) 89;
        ((byte[]) o0)[25] = (byte) 90;
        ((byte[]) o0)[26] = (byte) 97;
        ((byte[]) o0)[27] = (byte) 98;
        ((byte[]) o0)[28] = (byte) 99;
        ((byte[]) o0)[29] = (byte) 100;
        ((byte[]) o0)[30] = (byte) 101;
        ((byte[]) o0)[31] = (byte) 102;
        ((byte[]) o0)[32] = (byte) 103;
        ((byte[]) o0)[33] = (byte) 104;
        ((byte[]) o0)[34] = (byte) 105;
        ((byte[]) o0)[35] = (byte) 106;
        ((byte[]) o0)[36] = (byte) 107;
        ((byte[]) o0)[37] = (byte) 108;
        ((byte[]) o0)[38] = (byte) 109;
        ((byte[]) o0)[39] = (byte) 110;
        ((byte[]) o0)[40] = (byte) 111;
        ((byte[]) o0)[41] = (byte) 112;
        ((byte[]) o0)[42] = (byte) 113;
        ((byte[]) o0)[43] = (byte) 114;
        ((byte[]) o0)[44] = (byte) 115;
        ((byte[]) o0)[45] = (byte) 116;
        ((byte[]) o0)[46] = (byte) 117;
        ((byte[]) o0)[47] = (byte) 118;
        ((byte[]) o0)[48] = (byte) 119;
        ((byte[]) o0)[49] = (byte) 120;
        ((byte[]) o0)[50] = (byte) 121;
        ((byte[]) o0)[51] = (byte) 122;
        ((byte[]) o0)[52] = (byte) 48;
        ((byte[]) o0)[53] = (byte) 49;
        ((byte[]) o0)[54] = (byte) 50;
        ((byte[]) o0)[55] = (byte) 51;
        ((byte[]) o0)[56] = (byte) 52;
        ((byte[]) o0)[57] = (byte) 53;
        ((byte[]) o0)[58] = (byte) 54;
        ((byte[]) o0)[59] = (byte) 55;
        ((byte[]) o0)[60] = (byte) 56;
        ((byte[]) o0)[61] = (byte) 57;
        ((byte[]) o0)[62] = (byte) 43;
        ((byte[]) o0)[63] = (byte) 47;
        api.io.sentry.vendor.Base64$b.j = o0;
        i0 = 64;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 65;
        ((byte[]) o0)[1] = (byte) 66;
        ((byte[]) o0)[2] = (byte) 67;
        ((byte[]) o0)[3] = (byte) 68;
        ((byte[]) o0)[4] = (byte) 69;
        ((byte[]) o0)[5] = (byte) 70;
        ((byte[]) o0)[6] = (byte) 71;
        ((byte[]) o0)[7] = (byte) 72;
        ((byte[]) o0)[8] = (byte) 73;
        ((byte[]) o0)[9] = (byte) 74;
        ((byte[]) o0)[10] = (byte) 75;
        ((byte[]) o0)[11] = (byte) 76;
        ((byte[]) o0)[12] = (byte) 77;
        ((byte[]) o0)[13] = (byte) 78;
        ((byte[]) o0)[14] = (byte) 79;
        ((byte[]) o0)[15] = (byte) 80;
        ((byte[]) o0)[16] = (byte) 81;
        ((byte[]) o0)[17] = (byte) 82;
        ((byte[]) o0)[18] = (byte) 83;
        ((byte[]) o0)[19] = (byte) 84;
        ((byte[]) o0)[20] = (byte) 85;
        ((byte[]) o0)[21] = (byte) 86;
        ((byte[]) o0)[22] = (byte) 87;
        ((byte[]) o0)[23] = (byte) 88;
        ((byte[]) o0)[24] = (byte) 89;
        ((byte[]) o0)[25] = (byte) 90;
        ((byte[]) o0)[26] = (byte) 97;
        ((byte[]) o0)[27] = (byte) 98;
        ((byte[]) o0)[28] = (byte) 99;
        ((byte[]) o0)[29] = (byte) 100;
        ((byte[]) o0)[30] = (byte) 101;
        ((byte[]) o0)[31] = (byte) 102;
        ((byte[]) o0)[32] = (byte) 103;
        ((byte[]) o0)[33] = (byte) 104;
        ((byte[]) o0)[34] = (byte) 105;
        ((byte[]) o0)[35] = (byte) 106;
        ((byte[]) o0)[36] = (byte) 107;
        ((byte[]) o0)[37] = (byte) 108;
        ((byte[]) o0)[38] = (byte) 109;
        ((byte[]) o0)[39] = (byte) 110;
        ((byte[]) o0)[40] = (byte) 111;
        ((byte[]) o0)[41] = (byte) 112;
        ((byte[]) o0)[42] = (byte) 113;
        ((byte[]) o0)[43] = (byte) 114;
        ((byte[]) o0)[44] = (byte) 115;
        ((byte[]) o0)[45] = (byte) 116;
        ((byte[]) o0)[46] = (byte) 117;
        ((byte[]) o0)[47] = (byte) 118;
        ((byte[]) o0)[48] = (byte) 119;
        ((byte[]) o0)[49] = (byte) 120;
        ((byte[]) o0)[50] = (byte) 121;
        ((byte[]) o0)[51] = (byte) 122;
        ((byte[]) o0)[52] = (byte) 48;
        ((byte[]) o0)[53] = (byte) 49;
        ((byte[]) o0)[54] = (byte) 50;
        ((byte[]) o0)[55] = (byte) 51;
        ((byte[]) o0)[56] = (byte) 52;
        ((byte[]) o0)[57] = (byte) 53;
        ((byte[]) o0)[58] = (byte) 54;
        ((byte[]) o0)[59] = (byte) 55;
        ((byte[]) o0)[60] = (byte) 56;
        ((byte[]) o0)[61] = (byte) 57;
        ((byte[]) o0)[62] = (byte) 45;
        ((byte[]) o0)[63] = (byte) 95;
        api.io.sentry.vendor.Base64$b.k = o0;
        return;
    }

    /** <init>(I[B)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.vendor.Base64$a) self).$init();
                    ((api.io.sentry.vendor.Base64$a) self).a = arg2;
                    iA2 = arg1 & 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA2 = i1;
                    block = 3; continue;
                case 2:
                    iA2 = i0;
                case 3:
                    ((api.io.sentry.vendor.Base64$b) self).f = iA2;
                    iA2 = arg1 & 2;
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    iA2 = i1;
                    block = 6; continue;
                case 5:
                    iA2 = i0;
                case 6:
                    ((api.io.sentry.vendor.Base64$b) self).g = iA2;
                    i2 = arg1 & 4;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i0;
                case 9:
                    ((api.io.sentry.vendor.Base64$b) self).h = i1;
                    arg1 = arg1 & 8;
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    oA1 = api.io.sentry.vendor.Base64$b.j;
                    block = 12; continue;
                case 11:
                    oA1 = api.io.sentry.vendor.Base64$b.k;
                case 12:
                    ((api.io.sentry.vendor.Base64$b) self).i = oA1;
                    arg1 = 2;
                    oA1 = new byte[arg1];
                    ((api.io.sentry.vendor.Base64$b) self).c = oA1;
                    ((api.io.sentry.vendor.Base64$b) self).d = i0;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg1 = 19;
                    block = 15; continue;
                case 14:
                    arg1 = -1;
                case 15:
                    ((api.io.sentry.vendor.Base64$b) self).e = arg1;
                    return;
            }
        }
    }

    /** a([BIIZ)Z */
    public static int a(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.io.sentry.vendor.Base64$b) o0).i;
                    o2 = ((api.io.sentry.vendor.Base64$a) o0).a;
                    i3 = ((api.io.sentry.vendor.Base64$b) o0).e;
                    i4 = arg3 + arg2;
                    i5 = ((api.io.sentry.vendor.Base64$b) o0).d;
                    i6 = 2;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    i9 = -1;
                    if (i5 == i7) { block = 5; continue; }
                case 1:
                    if (i5 == i6) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i5 = arg2 + 1;
                    if (i5 > i4) { block = 7; continue; }
                case 4:
                    o10 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i11 = ((byte[]) o10)[i8];
                    i11 = i11 & 255;
                    i11 = i11 << 16;
                    i10 = ((byte[]) o10)[i7];
                    i10 = i10 & 255;
                    i10 = i10 << 8;
                    i10 = i10 | i11;
                    i11 = ((byte[]) arg1)[arg2];
                    i11 = i11 & 255;
                    i10 = i10 | i11;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i8;
                    i11 = i5;
                    block = 8; continue;
                case 5:
                    i5 = arg2 + 2;
                    if (i5 > i4) { block = 7; continue; }
                case 6:
                    o5 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i5 = ((byte[]) o5)[i8];
                    i5 = i5 & 255;
                    i5 = i5 << 16;
                    i10 = arg2 + 1;
                    i11 = ((byte[]) arg1)[arg2];
                    i11 = i11 & 255;
                    i11 = i11 << 8;
                    i5 = i5 | i11;
                    i11 = arg2 + 2;
                    i10 = ((byte[]) arg1)[i10];
                    i10 = i10 & 255;
                    i10 = i10 | i5;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i8;
                    block = 8; continue;
                case 7:
                    i11 = arg2;
                    i10 = i9;
                case 8:
                    i12 = 13;
                    i13 = 4;
                    i14 = 10;
                    if (i10 == i9) { block = 16; continue; }
                case 9:
                    i9 = i10 >> 18;
                    i9 = i9 & 63;
                    i9 = ((byte[]) o1)[i9];
                    ((byte[]) o2)[i8] = (byte) i9;
                    i9 = i10 >> 12;
                    i9 = i9 & 63;
                    i9 = ((byte[]) o1)[i9];
                    ((byte[]) o2)[i7] = (byte) i9;
                    i9 = i10 >> 6;
                    i9 = i9 & 63;
                    i9 = ((byte[]) o1)[i9];
                    ((byte[]) o2)[i6] = (byte) i9;
                    i9 = i10 & 63;
                    i9 = ((byte[]) o1)[i9];
                    i10 = 3;
                    ((byte[]) o2)[i10] = (byte) i9;
                    i3 = i3 + -1;
                    if (i3 != 0) { block = 15; continue; }
                case 10:
                    i3 = ((api.io.sentry.vendor.Base64$b) o0).h;
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    ((byte[]) o2)[i13] = (byte) i12;
                    i3 = 5;
                    block = 13; continue;
                case 12:
                    i3 = i13;
                case 13:
                    i9 = i3 + 1;
                    ((byte[]) o2)[i3] = (byte) i14;
                case 14:
                    i3 = 19;
                    block = 17; continue;
                case 15:
                    i9 = i13;
                    block = 17; continue;
                case 16:
                    i9 = i8;
                case 17:
                    i10 = i11 + 3;
                    if (i10 > i4) { block = 23; continue; }
                case 18:
                    i15 = ((byte[]) arg1)[i11];
                    i15 = i15 & 255;
                    i15 = i15 << 16;
                    i16 = i11 + 1;
                    i5 = ((byte[]) arg1)[i16];
                    i5 = i5 & 255;
                    i5 = i5 << 8;
                    i5 = i5 | i15;
                    i11 = i11 + 2;
                    i11 = ((byte[]) arg1)[i11];
                    i11 = i11 & 255;
                    i5 = i5 | i11;
                    i11 = i5 >> 18;
                    i11 = i11 & 63;
                    i11 = ((byte[]) o1)[i11];
                    ((byte[]) o2)[i9] = (byte) i11;
                    i11 = i9 + 1;
                    i15 = i5 >> 12;
                    i15 = i15 & 63;
                    i15 = ((byte[]) o1)[i15];
                    ((byte[]) o2)[i11] = (byte) i15;
                    i11 = i9 + 2;
                    i15 = i5 >> 6;
                    i15 = i15 & 63;
                    i15 = ((byte[]) o1)[i15];
                    ((byte[]) o2)[i11] = (byte) i15;
                    i11 = i9 + 3;
                    i5 = i5 & 63;
                    i5 = ((byte[]) o1)[i5];
                    ((byte[]) o2)[i11] = (byte) i5;
                    i5 = i9 + 4;
                    i3 = i3 + -1;
                    if (i3 != 0) { block = 22; continue; }
                case 19:
                    i3 = ((api.io.sentry.vendor.Base64$b) o0).h;
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    i9 = i9 + 5;
                    ((byte[]) o2)[i5] = (byte) i12;
                    i5 = i9;
                case 21:
                    i9 = i5 + 1;
                    ((byte[]) o2)[i5] = (byte) i14;
                    i11 = i10;
                    block = 14; continue;
                case 22:
                    i9 = i5;
                    i11 = i10;
                    block = 17; continue;
                case 23:
                    if (arg4 == 0) { block = 56; continue; }
                case 24:
                    i5 = ((api.io.sentry.vendor.Base64$b) o0).d;
                    i10 = i11 - i5;
                    i15 = i4 + -1;
                    i16 = 61;
                    if (i10 != i15) { block = 36; continue; }
                case 25:
                    if (i5 <= 0) { block = 27; continue; }
                case 26:
                    o4 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i4 = ((byte[]) o4)[i8];
                    i8 = i7;
                    block = 28; continue;
                case 27:
                    i4 = ((byte[]) arg1)[i11];
                case 28:
                    i4 = i4 & 255;
                    i4 = i4 << i13;
                    i5 = i5 - i8;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i5;
                    i5 = i9 + 1;
                    i6 = i4 >> 6;
                    i6 = i6 & 63;
                    i6 = ((byte[]) o1)[i6];
                    ((byte[]) o2)[i9] = (byte) i6;
                    i6 = i9 + 2;
                    i4 = i4 & 63;
                    i1 = ((byte[]) o1)[i4];
                    ((byte[]) o2)[i5] = (byte) i1;
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).f;
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    i1 = i9 + 3;
                    ((byte[]) o2)[i6] = (byte) i16;
                    i6 = i9 + 4;
                    ((byte[]) o2)[i1] = (byte) i16;
                case 30:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).g;
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).h;
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    i1 = i6 + 1;
                    ((byte[]) o2)[i6] = (byte) i12;
                    i6 = i1;
                case 33:
                    i1 = i6 + 1;
                    ((byte[]) o2)[i6] = (byte) i14;
                case 34:
                    i9 = i1;
                    block = 60; continue;
                case 35:
                    i9 = i6;
                    block = 60; continue;
                case 36:
                    i10 = i11 - i5;
                    i4 = i4 - i6;
                    if (i10 != i4) { block = 50; continue; }
                case 37:
                    if (i5 <= i7) { block = 39; continue; }
                case 38:
                    o4 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i4 = ((byte[]) o4)[i8];
                    i8 = i7;
                    block = 40; continue;
                case 39:
                    i4 = i11 + 1;
                    i10 = ((byte[]) arg1)[i11];
                    i11 = i4;
                    i4 = i10;
                case 40:
                    i4 = i4 & 255;
                    i4 = i4 << i14;
                    if (i5 <= 0) { block = 42; continue; }
                case 41:
                    o10 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i11 = i8 + 1;
                    i8 = ((byte[]) o10)[i8];
                    block = 43; continue;
                case 42:
                    i10 = ((byte[]) arg1)[i11];
                    i11 = i8;
                    i8 = i10;
                case 43:
                    i8 = i8 & 255;
                    i6 = i8 << 2;
                    i4 = i4 | i6;
                    i5 = i5 - i11;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i5;
                    i5 = i9 + 1;
                    i6 = i4 >> 12;
                    i6 = i6 & 63;
                    i6 = ((byte[]) o1)[i6];
                    ((byte[]) o2)[i9] = (byte) i6;
                    i6 = i9 + 2;
                    i8 = i4 >> 6;
                    i8 = i8 & 63;
                    i8 = ((byte[]) o1)[i8];
                    ((byte[]) o2)[i5] = (byte) i8;
                    i5 = i9 + 3;
                    i4 = i4 & 63;
                    i1 = ((byte[]) o1)[i4];
                    ((byte[]) o2)[i6] = (byte) i1;
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).f;
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    i9 = i9 + 4;
                    ((byte[]) o2)[i5] = (byte) i16;
                    i5 = i9;
                case 45:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).g;
                    if (i1 == 0) { block = 49; continue; }
                case 46:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).h;
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    i1 = i5 + 1;
                    ((byte[]) o2)[i5] = (byte) i12;
                    i5 = i1;
                case 48:
                    i1 = i5 + 1;
                    ((byte[]) o2)[i5] = (byte) i14;
                    block = 34; continue;
                case 49:
                    i9 = i5;
                    block = 60; continue;
                case 50:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).g;
                    if (i1 == 0) { block = 60; continue; }
                case 51:
                    if (i9 <= 0) { block = 60; continue; }
                case 52:
                    i1 = 19;
                    if (i3 == i1) { block = 60; continue; }
                case 53:
                    i1 = ((api.io.sentry.vendor.Base64$b) o0).h;
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    i1 = i9 + 1;
                    ((byte[]) o2)[i9] = (byte) i12;
                    i9 = i1;
                case 55:
                    i1 = i9 + 1;
                    ((byte[]) o2)[i9] = (byte) i14;
                    block = 34; continue;
                case 56:
                    i1 = i4 + -1;
                    if (i11 != i1) { block = 58; continue; }
                case 57:
                    o1 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i2 = ((api.io.sentry.vendor.Base64$b) o0).d;
                    i4 = i2 + 1;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i4;
                    i4 = ((byte[]) arg1)[i11];
                    ((byte[]) o1)[i2] = (byte) i4;
                    block = 60; continue;
                case 58:
                    i4 = i4 - i6;
                    if (i11 != i4) { block = 60; continue; }
                case 59:
                    o1 = ((api.io.sentry.vendor.Base64$b) o0).c;
                    i2 = ((api.io.sentry.vendor.Base64$b) o0).d;
                    i4 = i2 + 1;
                    i5 = ((byte[]) arg1)[i11];
                    ((byte[]) o1)[i2] = (byte) i5;
                    i2 = i2 + i6;
                    ((api.io.sentry.vendor.Base64$b) o0).d = i2;
                    i11 = i11 + i7;
                    i2 = ((byte[]) arg1)[i11];
                    ((byte[]) o1)[i4] = (byte) i2;
                case 60:
                    ((api.io.sentry.vendor.Base64$a) o0).b = i9;
                    ((api.io.sentry.vendor.Base64$b) o0).e = i3;
                    return i7;
            }
        }
    }
}
