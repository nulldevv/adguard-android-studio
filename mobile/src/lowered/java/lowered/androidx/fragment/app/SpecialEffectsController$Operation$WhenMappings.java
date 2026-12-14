package lowered.androidx.fragment.app;

/** androidx.fragment.app.SpecialEffectsController$Operation$WhenMappings */
public final class SpecialEffectsController$Operation$WhenMappings {
    /** [I */
    public static int[] $EnumSwitchMapping$0;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.NONE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    api.androidx.fragment.app.SpecialEffectsController$Operation$WhenMappings.$EnumSwitchMapping$0 = o0;
                    return;
            }
        }
    }
}
