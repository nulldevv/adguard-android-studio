package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt (com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b) */
public final class SuperBottomSheetBehavior$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b) self).$init();
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b) arg1).getLOG();
        return arg1;
    }

    /** b(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        view = api.com.adguard.mobile.multikit.common.ui.behavior.Extensions.a(view);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.class);
        return view;
    }

    /** c()LC3/a; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.c();
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C3.AsyncLoggerDecorator.class);
        return o0;
    }
}
