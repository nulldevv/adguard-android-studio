package lowered.com.adguard.mobile.multikit.common.ui.view;

/** ConstructHybridCheckBox.kt (com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) */
public final class ConstructHybridCheckBox {
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$b; */
    public static Object k;
    /** [I */
    public static int[] l;
    public boolean indeterminateState;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onStateChangedListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.k = o0;
        i0 = api.l2.b.o0;
        o0 = new int[] {i0};
        api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) self).$init(context, attrs, defStyleAttr);
        context = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$a) context).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) self).setOnToggleListener(context);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$attr.checkboxStyle;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) arg1).indeterminateState;
        return iA0;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V */
    public static void b(Object self, Object state, Object newListener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(state, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).setState(state);
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener = newListener;
        return;
    }

    /** getState()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).indeterminateState;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    block = 5; continue;
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
                case 5:
                    return o0;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int extraSpace) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    extraSpace = extraSpace + 1;
                    oA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$parent$onCreateDrawableState(extraSpace);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).indeterminateState;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.l;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.c(oA1);
                    return oA1;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).indeterminateState = i0;
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isChecked();
                    if (checked != i0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).refreshDrawableState();
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$parent$setChecked(checked);
                case 3:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener;
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).getState();
                    ((api.kotlin.jvm.functions.Function1) oA1).invoke(o0);
                case 5:
                    return;
            }
        }
    }

    /** setIndeterminate(Z)V */
    public static void setIndeterminate(Object self, int state) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).indeterminateState = state;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                    ((api.kotlin.jvm.functions.Function1) oA1).invoke(o0);
                case 2:
                    ((api.android.view.View) self).refreshDrawableState();
                    return;
            }
        }
    }

    /** setOnStateChangedListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener = arg1;
        return;
    }

    /** setState(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void setState(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$d.a;
                    iA1 = ((api.java.lang.Enum) state).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 != i1) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).setChecked(i0);
                    block = 7; continue;
                case 4:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).setIndeterminate(i0);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    state = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).setChecked(iA1);
                case 7:
                    return;
            }
        }
    }

    /** setStateQuietly(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V */
    public static void setStateQuietly(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(state, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).onStateChangedListener;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox) self).b(state, o0);
        return;
    }
}
