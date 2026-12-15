package lowered.androidx.work;

/** InputMergerFactory.kt (androidx.work.NoOpInputMergerFactory) */
public final class NoOpInputMergerFactory {
    /** Landroidx/work/NoOpInputMergerFactory; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.NoOpInputMergerFactory.$allocate();
        ((api.androidx.work.NoOpInputMergerFactory) o0).$init();
        api.androidx.work.NoOpInputMergerFactory.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.work.InputMergerFactory) self).$init();
        return;
    }

    /** createInputMerger(Ljava/lang/String;)Landroidx/work/InputMerger; */
    public static Object createInputMerger(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.NoOpInputMergerFactory) self).createInputMerger(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.InputMerger.class);
        return arg1;
    }

    /** createInputMerger(Ljava/lang/String;)Ljava/lang/Void; */
    public static Object createInputMerger2(Object self, Object className) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "className";
        api.kotlin.jvm.internal.Intrinsics.f(className, o0);
        iA1 = 0;
        className = null;
        return className;
    }
}
