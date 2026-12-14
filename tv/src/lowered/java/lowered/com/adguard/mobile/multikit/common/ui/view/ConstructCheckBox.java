package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox */
public final class ConstructCheckBox {
    /** LB6/a; */
    public Object e;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getRootView();
        arg2 = "";
        api.androidx.core.view.ViewCompat.setStateDescription(arg1, arg2);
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
                    arg3 = api.l2.b.f;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getId();
                    ((api.android.util.SparseArray) arg1).remove(i0);
                case 2:
                    ((api.android.view.View) self).$parent$dispatchRestoreInstanceState(arg1);
                    return;
            }
        }
    }

    /** setOnToggleListener(LB6/a;)V */
    public static void setOnToggleListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) self).e = arg1;
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.B6.a) o0).invoke();
                    o0 = api.m6.E.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$parent$toggle();
                case 5:
                    return;
            }
        }
    }
}
