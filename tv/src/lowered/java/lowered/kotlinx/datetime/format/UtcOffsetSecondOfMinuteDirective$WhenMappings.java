package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective$WhenMappings */
public final class UtcOffsetSecondOfMinuteDirective$WhenMappings {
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
                    o0 = api.kotlinx.datetime.format.Padding.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.kotlinx.datetime.format.Padding.NONE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective$WhenMappings.$EnumSwitchMapping$0 = o0;
                    return;
            }
        }
    }
}
