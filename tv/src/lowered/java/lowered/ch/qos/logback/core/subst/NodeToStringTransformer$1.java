package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.NodeToStringTransformer$1 */
public final class NodeToStringTransformer$1 {
    /** [I */
    public static int[] $SwitchMap$ch$qos$logback$core$subst$Node$Type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.subst.Node$Type.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.ch.qos.logback.core.subst.NodeToStringTransformer$1.$SwitchMap$ch$qos$logback$core$subst$Node$Type = o0;
                case 1:
                    try {
                        o1 = api.ch.qos.logback.core.subst.Node$Type.LITERAL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.subst.NodeToStringTransformer$1.$SwitchMap$ch$qos$logback$core$subst$Node$Type;
                        o1 = api.ch.qos.logback.core.subst.Node$Type.VARIABLE;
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
