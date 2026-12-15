package lowered.androidx.recyclerview.widget;

/** DiffUtil.java (androidx.recyclerview.widget.DiffUtil) */
public final class DiffUtil {
    /** Ljava/util/Comparator; */
    public static Object SNAKE_COMPARATOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.DiffUtil$1.$allocate();
        ((api.androidx.recyclerview.widget.DiffUtil$1) o0).$init();
        api.androidx.recyclerview.widget.DiffUtil.SNAKE_COMPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** calculateDiff(Landroidx/recyclerview/widget/DiffUtil$Callback;)Landroidx/recyclerview/widget/DiffUtil$DiffResult; */
    public static Object calculateDiff(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = api.androidx.recyclerview.widget.DiffUtil.calculateDiff(arg1, i0);
        return arg1;
    }

    /** calculateDiff(Landroidx/recyclerview/widget/DiffUtil$Callback;Z)Landroidx/recyclerview/widget/DiffUtil$DiffResult; */
    public static Object calculateDiff$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) arg1).getOldListSize();
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) arg1).getNewListSize();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.androidx.recyclerview.widget.DiffUtil$Range.$allocate();
                    i5 = 0;
                    o5 = null;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o3).$init(i5, i0, i5, i1);
                    ((api.java.util.List) o2).add(o3);
                    i3 = i0 + i1;
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    i3 = i3 + i0;
                    i0 = i3 * 2;
                    o1 = new int[i0];
                    o0 = new int[i0];
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                case 1:
                    i5 = ((api.java.util.List) o2).isEmpty();
                    if (i5 != 0) { block = 20; continue; }
                case 2:
                    i5 = ((api.java.util.List) o2).size();
                    i5 = i5 + -1;
                    o5 = ((api.java.util.List) o2).remove(i5);
                    o14 = o5;
                    o14 = bridge.Runtime.cast(o14, api.androidx.recyclerview.widget.DiffUtil$Range.class);
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListEnd;
                    i8 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart;
                    i9 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListEnd;
                    o5 = arg1;
                    o10 = o1;
                    o11 = o0;
                    i12 = i3;
                    o5 = api.androidx.recyclerview.widget.DiffUtil.diffPartial(o5, i6, i7, i8, i9, o10, o11, i12);
                    if (o5 == null) { block = 19; continue; }
                case 3:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).size;
                    if (i6 <= 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) o4).add(o5);
                case 5:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart;
                    i6 = i6 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x = i6;
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart;
                    i6 = i6 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y = i6;
                    i6 = ((api.java.util.List) o13).isEmpty();
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o6 = api.androidx.recyclerview.widget.DiffUtil$Range.$allocate();
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).$init();
                    block = 8; continue;
                case 7:
                    i6 = ((api.java.util.List) o13).size();
                    i6 = i6 + -1;
                    o6 = ((api.java.util.List) o13).remove(i6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.DiffUtil$Range.class);
                case 8:
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).oldListStart = i7;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).newListStart = i7;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).reverse;
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).oldListEnd = i7;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).newListEnd = i7;
                    block = 13; continue;
                case 10:
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).removal;
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    i7 = i7 + -1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).oldListEnd = i7;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).newListEnd = i7;
                    block = 13; continue;
                case 12:
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).oldListEnd = i7;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    i7 = i7 + -1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o6).newListEnd = i7;
                case 13:
                    ((api.java.util.List) o2).add(o6);
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).reverse;
                    if (i6 == 0) { block = 17; continue; }
                case 14:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).removal;
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).size;
                    i6 = i6 + i7;
                    i6 = i6 + 1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart = i6;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    i5 = i5 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart = i5;
                    block = 18; continue;
                case 16:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).size;
                    i6 = i6 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart = i6;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    i5 = i5 + i7;
                    i5 = i5 + 1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart = i5;
                    block = 18; continue;
                case 17:
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).x;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).size;
                    i6 = i6 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).oldListStart = i6;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o5).y;
                    i5 = i5 + i7;
                    ((api.androidx.recyclerview.widget.DiffUtil$Range) o14).newListStart = i5;
                case 18:
                    ((api.java.util.List) o2).add(o14);
                    block = 1; continue;
                case 19:
                    ((api.java.util.List) o13).add(o14);
                    block = 1; continue;
                case 20:
                    o2 = api.androidx.recyclerview.widget.DiffUtil.SNAKE_COMPARATOR;
                    api.java.util.Collections.sort(o4, o2);
                    o8 = api.androidx.recyclerview.widget.DiffUtil$DiffResult.$allocate();
                    o2 = o8;
                    o3 = arg1;
                    o5 = o1;
                    o6 = o0;
                    i7 = arg2;
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) o2).$init(o3, o4, o5, o6, i7);
                    return o8;
            }
        }
    }

    /** diffPartial(Landroidx/recyclerview/widget/DiffUtil$Callback;IIII[I[II)Landroidx/recyclerview/widget/DiffUtil$Snake; */
    public static Object diffPartial(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o10 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg6;
                    o2 = arg7;
                    i3 = arg3 - arg2;
                    i4 = arg5 - arg4;
                    i5 = 1;
                    if (i3 < i5) { block = 51; continue; }
                case 1:
                    if (i4 >= i5) { block = 3; continue; }
                case 2:
                    block = 51; continue;
                case 3:
                    i6 = i3 - i4;
                    i7 = i3 + i4;
                    i7 = i7 + i5;
                    i7 = i7 / 2;
                    i8 = arg8 - i7;
                    i8 = i8 - i5;
                    i9 = arg8 + i7;
                    i9 = i9 + i5;
                    i10 = 0;
                    o10 = null;
                    api.java.util.Arrays.fill$2(o1, i8, i9, i10);
                    i8 = i8 + i6;
                    i9 = i9 + i6;
                    api.java.util.Arrays.fill$2(o2, i8, i9, i3);
                    i8 = i6 % 2;
                    if (i8 == 0) { block = 5; continue; }
                case 4:
                    i8 = i5;
                    block = 6; continue;
                case 5:
                    i8 = i10;
                case 6:
                    i9 = i10;
                case 7:
                    if (i9 > i7) { block = 50; continue; }
                case 8:
                    i11 = -i9;
                    i12 = i11;
                case 9:
                    if (i12 > i9) { block = 27; continue; }
                case 10:
                    if (i12 == i11) { block = 15; continue; }
                case 11:
                    if (i12 == i9) { block = 14; continue; }
                case 12:
                    i13 = arg8 + i12;
                    i14 = i13 + -1;
                    i14 = ((int[]) o1)[i14];
                    i13 = i13 + i5;
                    i13 = ((int[]) o1)[i13];
                    if (i14 >= i13) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i13 = arg8 + i12;
                    i13 = i13 - i5;
                    i13 = ((int[]) o1)[i13];
                    i13 = i13 + i5;
                    i14 = i5;
                    block = 16; continue;
                case 15:
                    i13 = arg8 + i12;
                    i13 = i13 + i5;
                    i13 = ((int[]) o1)[i13];
                    i14 = i10;
                case 16:
                    i15 = i13 - i12;
                case 17:
                    if (i13 >= i3) { block = 21; continue; }
                case 18:
                    if (i15 >= i4) { block = 21; continue; }
                case 19:
                    i10 = arg2 + i13;
                    i5 = arg4 + i15;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o0).areItemsTheSame(i10, i5);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    i13 = i13 + 1;
                    i15 = i15 + 1;
                    i5 = 1;
                    i10 = 0;
                    o10 = null;
                    block = 17; continue;
                case 21:
                    i5 = arg8 + i12;
                    ((int[]) o1)[i5] = i13;
                    if (i8 == 0) { block = 26; continue; }
                case 22:
                    i10 = i6 - i9;
                    i15 = 1;
                    i10 = i10 + i15;
                    if (i12 < i10) { block = 26; continue; }
                case 23:
                    i10 = i6 + i9;
                    i10 = i10 - i15;
                    if (i12 > i10) { block = 26; continue; }
                case 24:
                    i10 = ((int[]) o2)[i5];
                    if (i13 < i10) { block = 26; continue; }
                case 25:
                    o0 = api.androidx.recyclerview.widget.DiffUtil$Snake.$allocate();
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).$init();
                    i2 = ((int[]) o2)[i5];
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).x = i2;
                    i3 = i2 - i12;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).y = i3;
                    i1 = ((int[]) o1)[i5];
                    i1 = i1 - i2;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).size = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).removal = i14;
                    i15 = 0;
                    o15 = null;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).reverse = i15;
                    return o0;
                case 26:
                    i15 = 0;
                    o15 = null;
                    i12 = i12 + 2;
                    i10 = i15;
                    i5 = 1;
                    block = 9; continue;
                case 27:
                    i15 = i10;
                    i5 = i11;
                case 28:
                    if (i5 > i9) { block = 49; continue; }
                case 29:
                    i10 = i5 + i6;
                    i12 = i9 + i6;
                    if (i10 == i12) { block = 35; continue; }
                case 30:
                    i12 = i11 + i6;
                    if (i10 == i12) { block = 33; continue; }
                case 31:
                    i12 = arg8 + i10;
                    i13 = i12 + -1;
                    i13 = ((int[]) o2)[i13];
                    i14 = 1;
                    i12 = i12 + i14;
                    i12 = ((int[]) o2)[i12];
                    if (i13 >= i12) { block = 34; continue; }
                case 32:
                    block = 36; continue;
                case 33:
                    i14 = 1;
                case 34:
                    i12 = arg8 + i10;
                    i12 = i12 + i14;
                    i12 = ((int[]) o2)[i12];
                    i12 = i12 - i14;
                    i13 = i14;
                    block = 37; continue;
                case 35:
                    i14 = 1;
                case 36:
                    i12 = arg8 + i10;
                    i12 = i12 - i14;
                    i12 = ((int[]) o2)[i12];
                    i13 = i15;
                case 37:
                    i16 = i12 - i10;
                case 38:
                    if (i12 <= 0) { block = 42; continue; }
                case 39:
                    if (i16 <= 0) { block = 42; continue; }
                case 40:
                    i17 = arg2 + i12;
                    i15 = i17 + -1;
                    i17 = arg4 + i16;
                    i18 = i3;
                    i3 = i17 + -1;
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o0).areItemsTheSame(i15, i3);
                    if (i3 == 0) { block = 43; continue; }
                case 41:
                    i12 = i12 + -1;
                    i16 = i16 + -1;
                    i3 = i18;
                    i14 = 1;
                    i15 = 0;
                    o15 = null;
                    block = 38; continue;
                case 42:
                    i18 = i3;
                case 43:
                    i3 = arg8 + i10;
                    ((int[]) o2)[i3] = i12;
                    if (i8 != 0) { block = 48; continue; }
                case 44:
                    if (i10 < i11) { block = 48; continue; }
                case 45:
                    if (i10 > i9) { block = 48; continue; }
                case 46:
                    i14 = ((int[]) o1)[i3];
                    if (i14 < i12) { block = 48; continue; }
                case 47:
                    o0 = api.androidx.recyclerview.widget.DiffUtil$Snake.$allocate();
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).$init();
                    i2 = ((int[]) o2)[i3];
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).x = i2;
                    i4 = i2 - i10;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).y = i4;
                    i1 = ((int[]) o1)[i3];
                    i1 = i1 - i2;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).size = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).removal = i13;
                    i3 = 1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).reverse = i3;
                    return o0;
                case 48:
                    i3 = 1;
                    i5 = i5 + 2;
                    i3 = i18;
                    i15 = 0;
                    o15 = null;
                    block = 28; continue;
                case 49:
                    i18 = i3;
                    i3 = 1;
                    i9 = i9 + 1;
                    i5 = i3;
                    i3 = i18;
                    i10 = 0;
                    o10 = null;
                    block = 7; continue;
                case 50:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "DiffUtil hit an unexpected case while trying to calculate the optimal path. Please make sure your data is not changing during the diff calculation.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 51:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
