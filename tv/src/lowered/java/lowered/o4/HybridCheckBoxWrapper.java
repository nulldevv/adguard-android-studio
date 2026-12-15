package lowered.o4;

/** HybridCheckBoxWrapper.kt (o4.j) */
public final class HybridCheckBoxWrapper {
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object A;
    /** Lo4/j$a; */
    public static Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.HybridCheckBoxWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.HybridCheckBoxWrapper$a) o0).$init(o1);
        api.o4.HybridCheckBoxWrapper.z = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
        api.o4.HybridCheckBoxWrapper.A = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V */
    public static void initialize(Object self, Object attrs, Object findViewById, int drawableIdRes, Object getParentEnabled) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o8 = null, o14 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        o0 = attrs;
        i1 = api.l2.i.W4;
        i2 = 1;
        i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
        i6 = api.l2.e.g;
        i1 = api.l2.i.T4;
        o8 = ((api.android.content.res.TypedArray) o0).getString(i1);
        i7 = api.l2.e.h;
        i1 = api.l2.i.Q4;
        i2 = 0;
        o2 = null;
        i9 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.R4;
        i10 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.P4;
        i11 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.O4;
        i12 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.V4;
        i13 = ((api.android.content.res.TypedArray) o0).getInt(i1, i2);
        i1 = api.l2.i.N4;
        o14 = ((api.android.content.res.TypedArray) o0).getDrawable(i1);
        i1 = api.l2.i.N4;
        i15 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.l2.i.S4;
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
        ((api.o4.HybridCheckBoxWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** B()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object B() throws Throwable {
        Object o0 = null;
        o0 = api.o4.HybridCheckBoxWrapper.A;
        return o0;
    }

    /** C()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).getState();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.o4.HybridCheckBoxWrapper.A;
                case 3:
                    return o0;
            }
        }
    }

    /** D(Z)V */
    public static void D(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setIndeterminate(state);
                case 2:
                    return;
            }
        }
    }

    /** E(Lkotlin/jvm/functions/Function1;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setOnStateChangedListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** F(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void F(Object self, Object state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setState(state);
                case 2:
                    return;
            }
        }
    }

    /** G(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void G(Object self, Object state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = ((api.o4.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setStateQuietly(state);
                case 2:
                    return;
            }
        }
    }
}
