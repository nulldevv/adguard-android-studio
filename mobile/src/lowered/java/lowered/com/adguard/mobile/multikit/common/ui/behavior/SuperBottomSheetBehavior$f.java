package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f */
public final class SuperBottomSheetBehavior$f {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public Object a;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f.b(arg1, arg2);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** onStateChanged(Landroid/view/View;I)V */
    public static void onStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bottomSheet";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = 3;
                    o0 = "content";
                    o1 = "preview";
                    i2 = 0;
                    o2 = null;
                    if (arg2 == iA1) { block = 13; continue; }
                case 1:
                    iA1 = 4;
                    if (arg2 == iA1) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).m();
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(oA2);
                    if (oA2 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.x(o1);
                    oA2 = o2;
                case 6:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA2);
                case 7:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).j();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(oA2);
                    if (oA2 != null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.p.x(o0);
                    oA2 = o2;
                case 10:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA2);
                case 11:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.e(arg1);
                    if (arg1 == null) { block = 26; continue; }
                case 12:
                    ((api.android.view.View) arg1).setOnClickListener(o2);
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.view.View) arg1).setClickable(arg2);
                    block = 26; continue;
                case 13:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).n();
                    if (arg1 == null) { block = 17; continue; }
                case 14:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(oA2);
                    if (oA2 != null) { block = 16; continue; }
                case 15:
                    api.kotlin.jvm.internal.p.x(o1);
                    oA2 = o2;
                case 16:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA2);
                case 17:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).k();
                    if (arg1 == null) { block = 21; continue; }
                case 18:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(oA2);
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    api.kotlin.jvm.internal.p.x(o0);
                    oA2 = o2;
                case 20:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA2);
                case 21:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).o();
                    if (arg1 == null) { block = 26; continue; }
                case 22:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).a;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.e(arg1);
                    if (oA2 == null) { block = 26; continue; }
                case 23:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).o();
                    if (arg1 == null) { block = 25; continue; }
                case 24:
                    o2 = api.com.adguard.mobile.multikit.common.ui.behavior.c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.c) o2).$init(arg1);
                case 25:
                    ((api.android.view.View) oA2).setOnClickListener(o2);
                case 26:
                    return;
            }
        }
    }
}
