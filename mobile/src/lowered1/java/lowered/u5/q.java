package lowered.u5;

/** u5.q */
public final class q {
    /** Lu5/q$a; */
    public static Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.q$a) o0).$init(o1);
        api.u5.q.x = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o7 = arg1;
        i0 = api.i3.j.e6;
        o8 = ((api.android.content.res.TypedArray) o7).getString(i0);
        i9 = api.i3.f.c0;
        i0 = api.i3.j.Y5;
        o10 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i0 = api.i3.j.X5;
        o11 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(o7, i0);
        i1 = api.i3.j.d6;
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        o2 = arg2;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.o.c(o0, i1, o2, i3, i4, i5, o6));
        i6 = (int) Float.intBitsToFloat(i0);
        i0 = api.i3.j.b6;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) o7).getResourceId(i0, i1);
        i2 = api.i3.j.a6;
        i12 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.c6;
        i13 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.Z5;
        i14 = ((api.android.content.res.TypedArray) o7).getResourceId(i2, i1);
        i2 = api.i3.j.W5;
        i15 = ((api.android.content.res.TypedArray) o7).getBoolean(i2, i1);
        o1 = self;
        i2 = i9;
        o3 = o8;
        o4 = o10;
        o5 = o11;
        i7 = i0;
        i8 = i12;
        i9 = i13;
        i10 = i14;
        i11 = i15;
        o12 = arg3;
        o13 = arg4;
        ((api.u5.e) o1).$init(i2, o3, o4, o5, i6, i7, i8, i9, i10, i11, o12, o13);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.u5.q) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(IZ)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        ((api.u5.e) self).K(arg1, arg2);
        return;
    }
}
