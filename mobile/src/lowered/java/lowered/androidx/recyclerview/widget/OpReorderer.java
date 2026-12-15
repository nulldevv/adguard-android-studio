package lowered.androidx.recyclerview.widget;

/** OpReorderer.java (androidx.recyclerview.widget.OpReorderer) */
public final class OpReorderer {
    /** Landroidx/recyclerview/widget/OpReorderer$Callback; */
    public Object mCallback;

    /** <init>(Landroidx/recyclerview/widget/OpReorderer$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback = arg1;
        return;
    }

    /** getLastMoveOutOfOrder(Ljava/util/List;)I */
    public static int getLastMoveOutOfOrder(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).cmd;
                    i4 = 8;
                    if (i3 != i4) { block = 5; continue; }
                case 3:
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    return i0;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** swapMoveAdd(Ljava/util/List;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void swapMoveAdd(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i2 = -1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    if (i3 >= i1) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                case 5:
                    if (i1 > i3) { block = 7; continue; }
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i3 = i3 + i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart = i3;
                case 7:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i1 > i0) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 + i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i0;
                case 9:
                    i1 = i1 + i2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart = i1;
                    ((api.java.util.List) arg1).set(arg2, arg5);
                    ((api.java.util.List) arg1).set(arg4, arg3);
                    return;
            }
        }
    }

    /** swapMoveOp(Ljava/util/List;II)V */
    public static void swapMoveOp(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.List) arg1).get(arg2);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    o0 = ((api.java.util.List) arg1).get(arg3);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).cmd;
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 4;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i5 = arg3;
                    ((api.androidx.recyclerview.widget.OpReorderer) o1).swapMoveUpdate(o2, i3, o4, i5, o6);
                    block = 7; continue;
                case 5:
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i5 = arg3;
                    ((api.androidx.recyclerview.widget.OpReorderer) o1).swapMoveRemove(o2, i3, o4, i5, o6);
                    block = 7; continue;
                case 6:
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i5 = arg3;
                    ((api.androidx.recyclerview.widget.OpReorderer) o1).swapMoveAdd(o2, i3, o4, i5, o6);
                case 7:
                    return;
            }
        }
    }

    /** reorderOps(Ljava/util/List;)V */
    public static void reorderOps(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.OpReorderer) self).getLastMoveOutOfOrder(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i1 = i0 + 1;
                    ((api.androidx.recyclerview.widget.OpReorderer) self).swapMoveOp(arg1, i0, i1);
                    block = 0; continue;
                case 2:
                    return;
            }
        }
    }

    /** swapMoveRemove(Ljava/util/List;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void swapMoveRemove(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i4 != i0) { block = 4; continue; }
                case 2:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i1 - i0;
                    if (i4 != i0) { block = 4; continue; }
                case 3:
                    i0 = i3;
                    i3 = i2;
                    block = 9; continue;
                case 4:
                    i0 = i3;
                    block = 9; continue;
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    i5 = i1 + 1;
                    if (i4 != i5) { block = 8; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 - i1;
                    if (i4 != i0) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    i3 = i0;
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    i5 = 2;
                    if (i1 >= i4) { block = 11; continue; }
                case 10:
                    i4 = i4 - i2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart = i4;
                    block = 15; continue;
                case 11:
                    i6 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i4 = i4 + i6;
                    if (i1 >= i4) { block = 15; continue; }
                case 12:
                    i6 = i6 - i2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount = i6;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).cmd = i5;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i2;
                    arg2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    if (arg2 != 0) { block = 14; continue; }
                case 13:
                    ((api.java.util.List) arg1).remove(arg4);
                    arg1 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    ((api.androidx.recyclerview.widget.OpReorderer$Callback) arg1).recycleUpdateOp(arg5);
                case 14:
                    return;
                case 15:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    i6 = 0;
                    o6 = null;
                    if (i1 > i4) { block = 17; continue; }
                case 16:
                    i4 = i4 + i2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart = i4;
                    block = 19; continue;
                case 17:
                    i7 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i8 = i4 + i7;
                    if (i1 >= i8) { block = 19; continue; }
                case 18:
                    i4 = i4 + i7;
                    i4 = i4 - i1;
                    o7 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    i1 = i1 + i2;
                    o6 = ((api.androidx.recyclerview.widget.OpReorderer$Callback) o7).obtainUpdateOp(i5, i1, i4, o6);
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    i1 = i1 - i2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount = i1;
                case 19:
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    ((api.java.util.List) arg1).set(arg2, arg5);
                    ((api.java.util.List) arg1).remove(arg4);
                    arg1 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    ((api.androidx.recyclerview.widget.OpReorderer$Callback) arg1).recycleUpdateOp(arg3);
                    return;
                case 21:
                    if (i0 == 0) { block = 31; continue; }
                case 22:
                    if (o6 == null) { block = 27; continue; }
                case 23:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).positionStart;
                    if (i0 <= i1) { block = 25; continue; }
                case 24:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart = i0;
                case 25:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).positionStart;
                    if (i0 <= i1) { block = 27; continue; }
                case 26:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i0;
                case 27:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i0 <= i1) { block = 29; continue; }
                case 28:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart = i0;
                case 29:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i0 <= i1) { block = 40; continue; }
                case 30:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i0;
                    block = 40; continue;
                case 31:
                    if (o6 == null) { block = 36; continue; }
                case 32:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).positionStart;
                    if (i0 < i1) { block = 34; continue; }
                case 33:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart = i0;
                case 34:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).positionStart;
                    if (i0 < i1) { block = 36; continue; }
                case 35:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o6).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i0;
                case 36:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i0 < i1) { block = 38; continue; }
                case 37:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart = i0;
                case 38:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i0 < i1) { block = 40; continue; }
                case 39:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount = i0;
                case 40:
                    ((api.java.util.List) arg1).set(arg2, arg5);
                    iA5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    if (iA5 == i0) { block = 42; continue; }
                case 41:
                    ((api.java.util.List) arg1).set(arg4, arg3);
                    block = 43; continue;
                case 42:
                    ((api.java.util.List) arg1).remove(arg4);
                case 43:
                    if (o6 == null) { block = 45; continue; }
                case 44:
                    ((api.java.util.List) arg1).add(arg2, o6);
                case 45:
                    return;
            }
        }
    }

    /** swapMoveUpdate(Ljava/util/List;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;ILandroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void swapMoveUpdate(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).itemCount;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i1 = i1 - i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart = i1;
                    block = 4; continue;
                case 2:
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i1 = i1 + i5;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i5 = i5 - i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount = i5;
                    o0 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    o5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).payload;
                    o0 = ((api.androidx.recyclerview.widget.OpReorderer$Callback) o0).obtainUpdateOp(i2, i1, i3, o5);
                    block = 5; continue;
                case 4:
                    o0 = o4;
                case 5:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg3).positionStart;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart;
                    if (i1 > i5) { block = 7; continue; }
                case 6:
                    i5 = i5 + i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).positionStart = i5;
                    block = 9; continue;
                case 7:
                    i6 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i7 = i5 + i6;
                    if (i1 >= i7) { block = 9; continue; }
                case 8:
                    i5 = i5 + i6;
                    i5 = i5 - i1;
                    o4 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    i1 = i1 + i3;
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).payload;
                    o4 = ((api.androidx.recyclerview.widget.OpReorderer$Callback) o4).obtainUpdateOp(i2, i1, i5, o3);
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    i1 = i1 - i5;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount = i1;
                case 9:
                    ((api.java.util.List) arg1).set(arg4, arg3);
                    iA3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg5).itemCount;
                    if (iA3 <= 0) { block = 11; continue; }
                case 10:
                    ((api.java.util.List) arg1).set(arg2, arg5);
                    block = 12; continue;
                case 11:
                    ((api.java.util.List) arg1).remove(arg2);
                    arg3 = ((api.androidx.recyclerview.widget.OpReorderer) self).mCallback;
                    ((api.androidx.recyclerview.widget.OpReorderer$Callback) arg3).recycleUpdateOp(arg5);
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.java.util.List) arg1).add(arg2, o0);
                case 14:
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    ((api.java.util.List) arg1).add(arg2, o4);
                case 16:
                    return;
            }
        }
    }
}
