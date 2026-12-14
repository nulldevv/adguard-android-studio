package lowered.androidx.transition;

/** androidx.transition.ChangeImageTransform$3 */
public final class ChangeImageTransform$3 {
    /** [I */
    public static int[] $SwitchMap$android$widget$ImageView$ScaleType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.widget.ImageView$ScaleType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.transition.ChangeImageTransform$3.$SwitchMap$android$widget$ImageView$ScaleType = o0;
                case 1:
                    try {
                        o1 = api.android.widget.ImageView$ScaleType.FIT_XY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.transition.ChangeImageTransform$3.$SwitchMap$android$widget$ImageView$ScaleType;
                        o1 = api.android.widget.ImageView$ScaleType.CENTER_CROP;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }
}
