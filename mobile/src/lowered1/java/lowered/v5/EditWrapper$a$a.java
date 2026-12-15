package lowered.v5;

/** EditWrapper.kt (v5.d$a$a) */
public final class EditWrapper$a$a {
    /** Landroid/content/Context; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lt7/a; */
    public Object k;

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.v5.EditWrapper$a$a) self).e = arg1;
        ((api.v5.EditWrapper$a$a) self).i = arg2;
        ((api.v5.EditWrapper$a$a) self).j = arg3;
        ((api.v5.EditWrapper$a$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/res/TypedArray;)Lv5/d; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o16 = null, o17 = null, o18 = null, o23 = null, o24 = null, o25 = null, o28 = null, o29 = null, o33 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i26 = 0, i27 = 0, i30 = 0, i31 = 0, i32 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o8 = arg1;
                    o1 = "$this$useStyledAttributes";
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
                    o9 = ((api.v5.EditWrapper$a$a) o0).e;
                    i1 = api.i3.j.F0;
                    o10 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.i3.j.K0;
                    o11 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.i3.j.I0;
                    i12 = 0;
                    o12 = null;
                    i13 = ((api.android.content.res.TypedArray) o8).getInt(i1, i12);
                    i1 = api.i3.j.J0;
                    o14 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.i3.j.H0;
                    i15 = 1;
                    i16 = ((api.android.content.res.TypedArray) o8).getInt(i1, i15);
                    i1 = api.i3.j.G0;
                    i17 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i15);
                    i1 = api.i3.j.T0;
                    o18 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.i3.j.Y0;
                    o3 = ((api.v5.EditWrapper$a$a) o0).e;
                    i4 = api.i3.b.f0;
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    i19 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i1 = api.i3.j.V0;
                    i20 = ((api.android.content.res.TypedArray) o8).getResourceId(i1, i12);
                    i1 = api.i3.j.U0;
                    i26 = ((api.android.content.res.TypedArray) o8).getResourceId(i1, i12);
                    i1 = api.i3.j.Z0;
                    i15 = ((api.android.content.res.TypedArray) o8).getInt(i1, i15);
                    i1 = api.i3.j.S0;
                    i27 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i12);
                    i1 = api.i3.j.P0;
                    o28 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i1 = api.i3.j.O0;
                    o29 = ((api.android.content.res.TypedArray) o8).getDrawable(i1);
                    i1 = api.i3.j.N0;
                    i30 = ((api.android.content.res.TypedArray) o8).getResourceId(i1, i12);
                    i1 = api.i3.j.Q0;
                    i31 = ((api.android.content.res.TypedArray) o8).getResourceId(i1, i12);
                    i1 = api.i3.j.W0;
                    i1 = ((api.android.content.res.TypedArray) o8).getInt(i1, i12);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = ((api.java.lang.Number) o1).intValue();
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                case 5:
                    i32 = i1;
                    block = 7; continue;
                case 6:
                    i1 = 0x7fffffff;
                    block = 5; continue;
                case 7:
                    i1 = api.i3.j.X0;
                    i21 = ((api.android.content.res.TypedArray) o8).getInt(i1, i12);
                    i1 = api.i3.j.R0;
                    i22 = ((api.android.content.res.TypedArray) o8).getInt(i1, i12);
                    o1 = ((api.v5.EditWrapper$a$a) o0).i;
                    o23 = o1;
                    o1 = ((api.v5.EditWrapper$a$a) o0).j;
                    o24 = o1;
                    o1 = ((api.v5.EditWrapper$a$a) o0).k;
                    o25 = o1;
                    o33 = api.v5.EditWrapper.$allocate();
                    o1 = o33;
                    o2 = arg1;
                    o3 = o9;
                    o4 = o10;
                    o5 = o11;
                    i6 = i13;
                    o7 = o14;
                    i8 = i16;
                    i9 = i17;
                    o10 = o18;
                    i11 = i19;
                    i12 = i20;
                    i13 = i26;
                    i14 = i15;
                    i15 = i27;
                    o16 = o28;
                    o17 = o29;
                    i18 = i30;
                    i19 = i31;
                    i20 = i32;
                    ((api.v5.EditWrapper) o1).$init(o2, o3, o4, o5, i6, o7, i8, i9, o10, Float.intBitsToFloat(i11), i12, i13, i14, i15, o16, o17, i18, i19, i20, i21, i22, o23, o24, o25);
                    return o33;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.res.TypedArray.class);
        arg1 = ((api.v5.EditWrapper$a$a) self).a(arg1);
        return arg1;
    }
}
