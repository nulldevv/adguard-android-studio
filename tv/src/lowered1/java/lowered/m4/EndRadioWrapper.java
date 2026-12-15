package lowered.m4;

/** EndRadioWrapper.kt (m4.b) */
public final class EndRadioWrapper {
    /** Lm4/b$a; */
    public static Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m4.EndRadioWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m4.EndRadioWrapper$a) o0).$init(o1);
        api.m4.EndRadioWrapper.z = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V */
    public static void initialize(Object self, Object attrs, Object findViewById, int drawableIdRes, Object getParentEnabled) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o8 = null, o14 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        o0 = attrs;
        i1 = api.l2.i.N0;
        i2 = 1;
        i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
        i6 = api.l2.e.d;
        i1 = api.l2.i.K0;
        o8 = ((api.android.content.res.TypedArray) o0).getString(i1);
        i7 = api.l2.e.e;
        i1 = api.l2.i.H0;
        i2 = 0;
        o2 = null;
        i9 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.I0;
        i10 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.G0;
        i11 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.F0;
        i12 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.M0;
        i3 = 48;
        i13 = ((api.android.content.res.TypedArray) o0).getInt(i1, i3);
        i1 = api.l2.i.E0;
        o14 = ((api.android.content.res.TypedArray) o0).getDrawable(i1);
        i1 = api.l2.i.L0;
        i15 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.J0;
        i16 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, i2);
        o3 = self;
        i4 = drawableIdRes;
        o17 = findViewById;
        o18 = getParentEnabled;
        ((api.o4.CompoundButtonWrapper) o3).$init(i4, i5, i6, i7, o8, i9, i10, i11, i12, i13, o14, i15, i16, o17, o18);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.m4.EndRadioWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructRadioButton.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructRadioButton) o0).performClick();
                case 2:
                    return;
            }
        }
    }

    /** o(Landroid/view/View$OnClickListener;)V */
    public static void o(Object self, Object listener) throws Throwable {
        ((api.o4.CompoundButtonWrapper) self).$parent$o(listener);
        return;
    }
}
