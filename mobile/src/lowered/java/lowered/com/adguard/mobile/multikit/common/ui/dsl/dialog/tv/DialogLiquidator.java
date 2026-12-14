package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator */
public final class DialogLiquidator {
    /** LG4/a; */
    public Object e;

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator$a.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    iA2 = 1;
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator) self).e;
                    ((api.G4.a) arg1).dismiss();
                case 2:
                    return;
            }
        }
    }
}
