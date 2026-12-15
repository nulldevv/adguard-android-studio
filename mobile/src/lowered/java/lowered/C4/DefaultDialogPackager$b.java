package lowered.C4;

/** DefaultDialogPackager.kt (C4.b) */
public final class DefaultDialogPackager$b {
    /** LD4/g; */
    public Object buttons;
    /** LD4/r; */
    public Object preview;
    /** LD4/r; */
    public Object customView;

    /** <init>(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object activity, Object name, Object themeStrategy, Object bus, Object dialogLaunchGuard, Object sourceViewHash) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o10 = activity;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "name";
        o4 = name;
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "themeStrategy";
        o8 = themeStrategy;
        api.kotlin.jvm.internal.Intrinsics.g(themeStrategy, o0);
        o0 = "bus";
        o2 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "dialogLaunchGuard";
        o3 = dialogLaunchGuard;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = api.I4.DialogViewModel$c.class;
        o5 = api.kotlin.jvm.internal.Reflection.b(o0);
        o6 = api.I4.b.$allocate();
        ((api.I4.b) o6).$init();
        o7 = api.y4.DialogType.Default;
        o0 = self;
        o1 = activity;
        o9 = sourceViewHash;
        ((api.C4.AbstractDialogPackager) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o0 = api.D4.Buttons$g.$allocate();
        ((api.D4.Buttons$g) o0).$init(activity);
        o1 = self;
        ((api.C4.DefaultDialogPackager$b) o1).buttons = o0;
        return;
    }

    /** E(LC4/b;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void E(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.C4.DefaultDialogPackager$b) arg1).D(arg2, arg3);
                    return;
            }
        }
    }

    /** A(Lkotlin/jvm/functions/Function1;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Buttons$g.$allocate();
        o1 = ((api.C4.AbstractDialogPackager) self).j();
        ((api.D4.Buttons$g) o0).$init(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.C4.DefaultDialogPackager$b) self).buttons = o0;
        return;
    }

    /** B(I)V */
    public static void B(Object self, int layoutId) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.D4.ViewConfiguration$s.$allocate();
        ((api.D4.ViewConfiguration$s) o0).$init(layoutId);
        oA1 = ((api.D4.ViewConfiguration$s) o0).b();
        ((api.C4.DefaultDialogPackager$b) self).customView = oA1;
        return;
    }

    /** C(ILkotlin/jvm/functions/Function1;)V */
    public static void C(Object self, int layoutId, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D4.ViewConfiguration$s.$allocate();
                    ((api.D4.ViewConfiguration$s) o0).$init(layoutId);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                case 2:
                    oA1 = ((api.D4.ViewConfiguration$s) o0).b();
                    ((api.C4.DefaultDialogPackager$b) self).customView = oA1;
                    return;
            }
        }
    }

    /** D(ILkotlin/jvm/functions/Function1;)V */
    public static void D(Object self, int layoutId, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D4.ViewConfiguration$s.$allocate();
                    ((api.D4.ViewConfiguration$s) o0).$init(layoutId);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                case 2:
                    oA1 = ((api.D4.ViewConfiguration$s) o0).b();
                    ((api.C4.DefaultDialogPackager$b) self).preview = oA1;
                    return;
            }
        }
    }

    /** i()LC4/j; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.DefaultDialogPackager$b) self).z();
        return o0;
    }

    /** z()LC4/d; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i2 = 0, i8 = 0, i9 = 0, i10 = 0;
        o14 = api.C4.SettingsBundle$d.$allocate();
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
        o11 = ((api.C4.DefaultDialogPackager$b) self).preview;
        o12 = ((api.C4.DefaultDialogPackager$b) self).customView;
        o13 = ((api.C4.DefaultDialogPackager$b) self).buttons;
        i2 = 0;
        o2 = null;
        o0 = o14;
        ((api.C4.SettingsBundle$d) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, i9, i10, o11, o12, o13);
        return o14;
    }
}
