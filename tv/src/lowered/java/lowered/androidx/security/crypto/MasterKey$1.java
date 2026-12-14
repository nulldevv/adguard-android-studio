package lowered.androidx.security.crypto;

/** androidx.security.crypto.MasterKey$1 */
public final class MasterKey$1 {
    /** [I */
    public static int[] $SwitchMap$androidx$security$crypto$MasterKey$KeyScheme;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.security.crypto.MasterKey$KeyScheme.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.security.crypto.MasterKey$1.$SwitchMap$androidx$security$crypto$MasterKey$KeyScheme = o0;
                case 1:
                    try {
                        o1 = api.androidx.security.crypto.MasterKey$KeyScheme.AES256_GCM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }
}
