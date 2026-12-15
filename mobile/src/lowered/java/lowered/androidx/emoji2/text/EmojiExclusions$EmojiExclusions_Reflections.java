package lowered.androidx.emoji2.text;

/** EmojiExclusions.java (androidx.emoji2.text.EmojiExclusions$EmojiExclusions_Reflections) */
public final class EmojiExclusions$EmojiExclusions_Reflections {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getExclusions()Ljava/util/Set; */
    public static Object getExclusions() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "android.text.EmojiConsistency";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = "getEmojiConsistencySet";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o2, o2);
                        if (o0 != null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    try {
                        o0 = api.java.util.Collections.emptySet();
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                        o1 = ((api.java.util.Set) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        i2 = (o2 instanceof int[] ? 1 : 0);
                        if (i2 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.util.Collections.emptySet();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return o0;
                case 7:
                    o0 = api.java.util.Collections.emptySet();
                    return o0;
            }
        }
    }
}
