package lowered.androidx.work.impl.background.systemjob;

/** androidx.work.impl.background.systemjob.SystemJobInfoConverter$1 */
public final class SystemJobInfoConverter$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$work$NetworkType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.NetworkType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType = o0;
                case 1:
                    try {
                        o1 = api.androidx.work.NetworkType.NOT_REQUIRED;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType;
                        o1 = api.androidx.work.NetworkType.CONNECTED;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType;
                        o1 = api.androidx.work.NetworkType.UNMETERED;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType;
                        o1 = api.androidx.work.NetworkType.NOT_ROAMING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType;
                        o1 = api.androidx.work.NetworkType.METERED;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return;
            }
        }
    }
}
