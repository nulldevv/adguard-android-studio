package lowered.C4;

/** SingleChoiceDialogPackager.kt (C4.k) */
public final class SingleChoiceDialogPackager$k {
    /** LD4/p; */
    public Object recyclerConfig;

    /** <init>(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object activity, Object name, Object themeStrategy, Object bus, Object dialogLaunchGuard, Object sourceViewHash) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o0 = "activity";
        o2 = activity;
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "name";
        o5 = name;
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "themeStrategy";
        o9 = themeStrategy;
        api.kotlin.jvm.internal.Intrinsics.g(themeStrategy, o0);
        o0 = "bus";
        o3 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "dialogLaunchGuard";
        o4 = dialogLaunchGuard;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = api.I4.DialogViewModel$n.class;
        o6 = api.kotlin.jvm.internal.Reflection.b(o0);
        o7 = api.I4.DialogViewModel$m.$allocate();
        ((api.I4.DialogViewModel$m) o7).$init();
        o8 = api.y4.DialogType.SingleChoice;
        o1 = self;
        o10 = sourceViewHash;
        ((api.C4.AbstractDialogPackager) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10);
        return;
    }

    /** A(Lkotlin/jvm/functions/Function1;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Recycler$q.$allocate();
        ((api.D4.Recycler$q) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.D4.Recycler$q) o0).b();
        ((api.C4.SingleChoiceDialogPackager$k) self).recyclerConfig = arg1;
        return;
    }

    /** i()LC4/j; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.SingleChoiceDialogPackager$k) self).z();
        return o0;
    }

    /** z()LC4/m; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i2 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = ((api.C4.SingleChoiceDialogPackager$k) self).recyclerConfig;
                    if (o11 == null) { block = 2; continue; }
                case 1:
                    o12 = api.C4.SettingsBundle$m.$allocate();
                    o1 = ((api.C4.AbstractDialogPackager) self).t();
                    ((api.C4.AbstractDialogPackager) self).r();
                    o3 = ((api.C4.AbstractDialogPackager) self).q();
                    o4 = ((api.C4.AbstractDialogPackager) self).p();
                    o5 = ((api.C4.AbstractDialogPackager) self).s();
                    o6 = ((api.C4.AbstractDialogPackager) self).v();
                    o0 = ((api.C4.AbstractDialogPackager) self).o();
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.C4.MessageViewPackager$e.class);
                    i8 = ((api.C4.AbstractDialogPackager) self).u();
                    i9 = ((api.C4.AbstractDialogPackager) self).n();
                    i10 = ((api.C4.AbstractDialogPackager) self).l();
                    i2 = 0;
                    o2 = null;
                    o0 = o12;
                    ((api.C4.SettingsBundle$m) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, i9, i10, o11);
                    return o12;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Adapter is not configured";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
