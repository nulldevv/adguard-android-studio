package lowered.r5;

/** Extensions.kt (r5.a) */
public final class Extensions {

    /** a(Landroid/view/View;IIIIIIIII)V */
    public static void a(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2;
                    o1 = "<this>";
                    o14 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i12 = 255;
                    i13 = 0;
                    o13 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0x3f800000;
                    o2 = arg1;
                    api.W4.ApplyConfigExtensions.b(o2, i3, i4, i5, i6, i7, i8, i9, i10, Float.intBitsToFloat(i11), i12, o13);
                    block = 7; continue;
                case 5:
                    i12 = 255;
                    i13 = 0;
                    o13 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0x3f000000;
                    o2 = arg1;
                    api.W4.ApplyConfigExtensions.b(o2, i3, i4, i5, i6, i7, i8, i9, i10, Float.intBitsToFloat(i11), i12, o13);
                    block = 7; continue;
                case 6:
                    i12 = 255;
                    i13 = 0;
                    o13 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o2 = arg1;
                    api.W4.ApplyConfigExtensions.b(o2, i3, i4, i5, i6, i7, i8, i9, i10, Float.intBitsToFloat(i11), i12, o13);
                case 7:
                    o2 = arg1;
                    i3 = arg3;
                    i4 = arg5;
                    i5 = arg4;
                    i6 = arg6;
                    i7 = arg7;
                    i8 = arg8;
                    i9 = arg9;
                    i10 = arg10;
                    api.W4.ApplyConfigExtensions.d(o2, i3, i4, i5, i6, i7, i8, i9, i10);
                    return;
            }
        }
    }

    /** b(Landroid/view/View;IIIIIIIIIILjava/lang/Object;)V */
    public static void b(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 2;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = arg3;
                case 3:
                    i3 = i0 & 4;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = i2;
                    block = 6; continue;
                case 5:
                    i3 = arg4;
                case 6:
                    i4 = i0 & 8;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i2;
                    block = 9; continue;
                case 8:
                    i4 = arg5;
                case 9:
                    i5 = i0 & 16;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    i5 = i2;
                    block = 12; continue;
                case 11:
                    i5 = arg6;
                case 12:
                    i6 = i0 & 32;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    i6 = i2;
                    block = 15; continue;
                case 14:
                    i6 = arg7;
                case 15:
                    i7 = i0 & 64;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    i7 = i2;
                    block = 18; continue;
                case 17:
                    i7 = arg8;
                case 18:
                    i8 = i0 & 128;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = arg9;
                case 21:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i2 = arg10;
                case 24:
                    oA2 = arg1;
                    arg4 = arg2;
                    arg5 = i1;
                    arg6 = i3;
                    arg7 = i4;
                    arg8 = i5;
                    arg9 = i6;
                    arg10 = i7;
                    arg11 = i8;
                    iA11 = i2;
                    api.r5.Extensions.a(oA2, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, iA11);
                    return;
            }
        }
    }
}
