package lowered.I2;

/** ExtensionEditorViewModel.kt (I2.v$l) */
public final class ExtensionEditorViewModel$l {
    /** LI2/v; */
    public Object e;
    /** LC/a; */
    public Object i;

    /** <init>(LI2/v;LC/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionEditorViewModel$l) self).e = arg1;
        ((api.I2.ExtensionEditorViewModel$l) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionEditorViewModel$l) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.I2.ExtensionEditorViewModel$l) self).e;
        o0 = api.I2.ExtensionEditorViewModel.s(o0);
        o1 = api.I2.ExtensionEditorViewModel$l$a.$allocate();
        o2 = ((api.I2.ExtensionEditorViewModel$l) self).i;
        o3 = ((api.I2.ExtensionEditorViewModel$l) self).e;
        ((api.I2.ExtensionEditorViewModel$l$a) o1).$init(o2, o3);
        ((api.f5.DataModelUiAdapter) o0).d(o1);
        return;
    }
}
