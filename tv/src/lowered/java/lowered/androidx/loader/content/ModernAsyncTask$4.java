package lowered.androidx.loader.content;

/** androidx.loader.content.ModernAsyncTask$4 */
public final class ModernAsyncTask$4 {
    /** [I */
    public static int[] $SwitchMap$androidx$loader$content$ModernAsyncTask$Status;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.loader.content.ModernAsyncTask$Status.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status = o0;
                case 1:
                    try {
                        o1 = api.androidx.loader.content.ModernAsyncTask$Status.RUNNING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status;
                        o1 = api.androidx.loader.content.ModernAsyncTask$Status.FINISHED;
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
