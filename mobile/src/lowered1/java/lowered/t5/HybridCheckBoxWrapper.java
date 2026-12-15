package lowered.t5;

/** HybridCheckBoxWrapper.kt (t5.k) */
public final class HybridCheckBoxWrapper {
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object A;
    /** Lt5/k$a; */
    public static Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t5.HybridCheckBoxWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t5.HybridCheckBoxWrapper$a) o0).$init(o1);
        api.t5.HybridCheckBoxWrapper.z = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
        api.t5.HybridCheckBoxWrapper.A = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILt7/a;)V */
    public static void initialize(Object self, Object attrs, Object findViewById, int drawableIdRes, Object getParentEnabled) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o8 = null, o14 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        o0 = attrs;
        i1 = api.i3.j.j5;
        i2 = 1;
        i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
        i6 = api.i3.f.d;
        i1 = api.i3.j.g5;
        o8 = ((api.android.content.res.TypedArray) o0).getString(i1);
        i7 = api.i3.f.e;
        i1 = api.i3.j.d5;
        i2 = 0;
        o2 = null;
        i9 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.i3.j.e5;
        i10 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.i3.j.c5;
        i11 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.i3.j.b5;
        i12 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.i3.j.i5;
        i13 = ((api.android.content.res.TypedArray) o0).getInt(i1, i2);
        i1 = api.i3.j.a5;
        o14 = ((api.android.content.res.TypedArray) o0).getDrawable(i1);
        i1 = api.i3.j.a5;
        i15 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
        i1 = api.i3.j.f5;
        i16 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, i2);
        o3 = self;
        i4 = drawableIdRes;
        o17 = findViewById;
        o18 = getParentEnabled;
        ((api.t5.CompoundButtonWrapper) o3).$init(i4, i5, i6, i7, o8, i9, i10, i11, i12, i13, o14, i15, i16, o17, o18);
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.t5.HybridCheckBoxWrapper) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** z()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.t5.HybridCheckBoxWrapper.A;
        return o0;
    }

    /** A()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).getState();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.t5.HybridCheckBoxWrapper.A;
                case 3:
                    return o0;
            }
        }
    }

    /** B(Z)V */
    public static void B(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setIndeterminate(state);
                case 2:
                    return;
            }
        }
    }

    /** C(Lkotlin/jvm/functions/Function1;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setOnStateChangedListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void D(Object self, Object state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setState(state);
                case 2:
                    return;
            }
        }
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void E(Object self, Object state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).setStateQuietly(state);
                case 2:
                    return;
            }
        }
    }

    /** F(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V */
    public static void F(Object self, Object state, Object newListener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = ((api.t5.CompoundButtonWrapper) self).getCompoundButtonView();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o0).b(state, newListener);
                case 2:
                    return;
            }
        }
    }
}
