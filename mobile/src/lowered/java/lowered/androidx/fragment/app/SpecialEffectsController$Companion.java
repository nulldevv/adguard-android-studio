package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController$Companion) */
public final class SpecialEffectsController$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.SpecialEffectsController$Companion) self).$init();
        return;
    }

    /** getOrCreateController(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/SpecialEffectsController; */
    public static Object getOrCreateController(Object self, Object container, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = ((api.androidx.fragment.app.FragmentManager) arg2).getSpecialEffectsControllerFactory();
        o0 = "fragmentManager.specialEffectsControllerFactory";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        container = ((api.androidx.fragment.app.SpecialEffectsController$Companion) self).getOrCreateController2(container, arg2);
        return container;
    }

    /** getOrCreateController(Landroid/view/ViewGroup;Landroidx/fragment/app/SpecialEffectsControllerFactory;)Landroidx/fragment/app/SpecialEffectsController; */
    public static Object getOrCreateController2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "factory";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.androidx.fragment.R$id.special_effects_controller_view_tag;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    i1 = (o0 instanceof api.androidx.fragment.app.SpecialEffectsController ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.SpecialEffectsController.class);
                    return o0;
                case 2:
                    arg2 = ((api.androidx.fragment.app.SpecialEffectsControllerFactory) arg2).createController(arg1);
                    o0 = "factory.createController(container)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.androidx.fragment.R$id.special_effects_controller_view_tag;
                    ((api.android.view.View) arg1).setTag(i0, arg2);
                    return arg2;
            }
        }
    }
}
