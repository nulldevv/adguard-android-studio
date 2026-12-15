package lowered.com.adguard.mobile.multikit.common.ui.view;

/** ConstructSwitch.kt (com.adguard.mobile.multikit.common.ui.view.ConstructSwitch) */
public final class ConstructSwitch {

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).$init(context, attrs, defStyleAttr);
        context = api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$a) context).$init();
        ((api.android.view.View) self).setOnTouchListener(context);
        context = api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$b) context).$init();
        ((api.android.view.View) self).setOnLongClickListener(context);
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
                    arg3 = api.com.google.android.material.R$attr.switchStyle;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object container) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (container == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getId();
                    ((api.android.util.SparseArray) container).remove(i0);
                case 2:
                    ((api.android.view.View) self).$parent$dispatchRestoreInstanceState(container);
                    return;
            }
        }
    }
}
