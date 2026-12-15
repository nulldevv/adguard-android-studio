package lowered.A4;

/** DefaultDialogInflater.kt (A4.t$a) */
public final class DefaultDialogInflater$a {
    public boolean configured;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.ArrayList) self).$init();
        return;
    }

    /** a(LA4/j;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.ArrayList) self).$parent$size();
        return i0;
    }

    /** c(LA4/j;)I */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.A4.ViewInfos$j ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A4.ViewInfos$j.class);
                    iA1 = ((api.A4.DefaultDialogInflater$a) self).a(arg1);
                    return iA1;
            }
        }
    }

    /** d(LA4/j;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** e(LA4/j;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** g(Landroid/content/Context;II)V */
    public static void g(Object self, Object context, int firstButtonTopMarginId, int regularButtonTopMarginId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    i0 = ((api.A4.DefaultDialogInflater$a) self).configured;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.lang.Iterable) self).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 24; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 6; continue; }
                case 5:
                    api.f7.q.w();
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewInfos$j.class);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    i5 = 0;
                    o5 = null;
                    block = 9; continue;
                case 8:
                    i5 = i2 + -1;
                    o5 = ((api.java.util.AbstractList) self).get(i5);
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$j.class);
                case 9:
                    i6 = (o3 instanceof api.A4.ViewInfos$k ? 1 : 0);
                    if (i6 == 0) { block = 18; continue; }
                case 10:
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    i2 = api.y3.DimensionExtensions.d(context, firstButtonTopMarginId);
                    block = 23; continue;
                case 12:
                    i2 = (o5 instanceof api.A4.ViewInfos$k ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i2 = api.y3.DimensionExtensions.d(context, regularButtonTopMarginId);
                    block = 23; continue;
                case 14:
                    i2 = (o5 instanceof api.A4.ViewInfos$v ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    i2 = api.y3.DimensionExtensions.d(context, regularButtonTopMarginId);
                    i2 = i2 / 2;
                    block = 23; continue;
                case 16:
                    o2 = api.A4.DefaultDialogInflater.A();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Unknown element in the buttons block: ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o2).warn(o5);
                case 17:
                    i2 = i1;
                    block = 23; continue;
                case 18:
                    i2 = (o3 instanceof api.A4.ViewInfos$v ? 1 : 0);
                    if (i2 == 0) { block = 22; continue; }
                case 19:
                    i2 = (o5 instanceof api.A4.ViewInfos$k ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    i2 = api.y3.DimensionExtensions.d(context, regularButtonTopMarginId);
                    i2 = i2 / 2;
                    block = 23; continue;
                case 21:
                    o2 = api.A4.DefaultDialogInflater.A();
                    o5 = "Wrong order of elements in the buttons block";
                    ((api.C3.Logger) o2).warn(o5);
                    block = 17; continue;
                case 22:
                    o2 = api.A4.DefaultDialogInflater.A();
                    o5 = ((api.A4.ViewInfos$F) o3).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Unknown element element type in the buttons block ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o2).warn(o5);
                    block = 17; continue;
                case 23:
                    ((api.A4.ViewInfos$F) o3).c(i2);
                    i2 = i4;
                    block = 3; continue;
                case 24:
                    iA1 = 1;
                    ((api.A4.DefaultDialogInflater$a) self).configured = iA1;
                    return;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.A4.ViewInfos$j ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A4.ViewInfos$j.class);
                    iA1 = ((api.A4.DefaultDialogInflater$a) self).c(arg1);
                    return iA1;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.A4.ViewInfos$j ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A4.ViewInfos$j.class);
                    iA1 = ((api.A4.DefaultDialogInflater$a) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.A4.ViewInfos$j ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A4.ViewInfos$j.class);
                    iA1 = ((api.A4.DefaultDialogInflater$a) self).e(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.DefaultDialogInflater$a) self).b();
        return i0;
    }
}
