package lowered.androidx.annotation;

/** androidx.annotation.VisibleForTesting */
public abstract class VisibleForTesting {
    /** Landroidx/annotation/VisibleForTesting$Companion; */
    public static Object Companion;
    public static final int NONE = 5;
    public static final int PACKAGE_PRIVATE = 3;
    public static final int PRIVATE = 2;
    public static final int PROTECTED = 4;

    /** otherwise()I */
    public abstract int otherwise();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.annotation.VisibleForTesting$Companion.$$INSTANCE;
        api.androidx.annotation.VisibleForTesting.Companion = o0;
        return;
    }
}
