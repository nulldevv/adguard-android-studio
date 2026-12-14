package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase */
public abstract class ConstructBase {
    public String e;
    /** Lt7/a; */
    public Object i;
    /** Landroid/view/View$OnClickListener; */
    public Object j;

    /** p(Landroid/util/AttributeSet;II)V */
    public abstract void p(Object arg1, int arg2, int arg3);

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public abstract void q(Object arg1, Object arg2);

    /** <init>(ILandroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.android.widget.LinearLayout) self).$init(arg2, arg3, arg4, arg5);
        arg2 = api.android.view.LayoutInflater.from(arg2);
        ((api.android.view.LayoutInflater) arg2).inflate(arg1, self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).p(arg3, arg4, arg5);
        oA1 = api.o5.b.$allocate();
        ((api.o5.b) oA1).$init(self);
        ((api.android.view.View) self).$parent$setOnClickListener(oA1);
        return;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase.o(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).i;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.android.view.View) arg1).isEnabled();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).i;
                    if (arg1 == null) { block = 11; continue; }
                case 4:
                    ((api.t7.a) arg1).invoke();
                    block = 11; continue;
                case 5:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).e;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i0 = ((api.android.view.View) arg1).isEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.a5.h.$allocate();
                    api.kotlin.jvm.internal.p.d(arg2);
                    ((api.a5.h) o0).$init(arg2);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).e;
                    api.kotlin.jvm.internal.p.d(arg1);
                    arg1 = ((api.a5.b) o0).v(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).j;
                    api.kotlin.jvm.internal.p.d(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).q(o0, arg2);
                case 11:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.widget.LinearLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                case 6:
                    return;
                case 7:
                    arg1 = ((api.androidx.customview.view.AbsSavedState) o0).getSuperState();
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                case 9:
                    iA1 = api.i3.f.i;
                    arg1 = ((api.android.view.View) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState) o0).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) arg1).setTextQuietly(o1);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState) o0).a();
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState) o0).b();
                    i0 = ((api.java.lang.String) o0).length();
                    i0 = api.z7.l.f(i1, i0);
                    ((api.android.widget.EditText) arg1).setSelection(i0);
                case 13:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.customview.view.AbsSavedState.EMPTY_STATE;
                case 2:
                    i1 = api.i3.f.i;
                    o1 = ((api.android.view.View) self).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o2 = ((api.androidx.appcompat.widget.AppCompatEditText) o1).getText();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.lang.Object) o2).$toString();
                    block = 7; continue;
                case 6:
                    o2 = o3;
                case 7:
                    o2 = api.x3.v.d(o2);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    api.kotlin.jvm.internal.p.d(o0);
                    i1 = ((api.android.widget.TextView) o1).getSelectionEnd();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i4 = ((api.java.lang.Number) o1).intValue();
                    if (i4 < 0) { block = 11; continue; }
                case 10:
                    o3 = o1;
                case 11:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState) o1).$init(o0, o2, o3);
                    return o1;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).e = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).i = o0;
                case 2:
                    if (arg1 != 0) { block = 8; continue; }
                case 3:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).e;
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    arg1 = api.N8.o.y(oA1);
                    if (arg1 == 0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).i;
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    block = 9; continue;
                case 8:
                    arg1 = 1;
                case 9:
                    ((api.android.view.View) self).$parent$setEnabled(arg1);
                    return;
            }
        }
    }

    /** setOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnClickListener(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).j = arg1;
        return;
    }

    /** setOnLayoutChangedListener(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase$a;)V */
    public static void setOnLayoutChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        return;
    }
}
