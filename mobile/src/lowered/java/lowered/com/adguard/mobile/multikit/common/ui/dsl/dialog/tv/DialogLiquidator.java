package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** DialogLiquidator.kt (com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator) */
public final class DialogLiquidator {
    /** LG4/a; */
    public Object dialog;

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object source, Object event) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    source = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, source);
                    source = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator$a.a;
                    iA2 = ((api.java.lang.Enum) event).ordinal();
                    iA1 = ((int[]) source)[iA2];
                    iA2 = 1;
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    source = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator) self).dialog;
                    ((api.G4.TvDialog) source).dismiss();
                case 2:
                    return;
            }
        }
    }
}
