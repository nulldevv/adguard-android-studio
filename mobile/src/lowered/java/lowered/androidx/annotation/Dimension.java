package lowered.androidx.annotation;

/** androidx.annotation.Dimension */
public abstract class Dimension {
    /** Landroidx/annotation/Dimension$Companion; */
    public static Object Companion;
    public static final int DP = 0;
    public static final int PX = 1;
    public static final int SP = 2;

    /** unit()I */
    public abstract int unit();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.annotation.Dimension$Companion.$$INSTANCE;
        api.androidx.annotation.Dimension.Companion = o0;
        return;
    }
}
