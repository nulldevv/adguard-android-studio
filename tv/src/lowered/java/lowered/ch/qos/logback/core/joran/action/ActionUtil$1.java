package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.ActionUtil$1 */
public final class ActionUtil$1 {
    /** [I */
    public static int[] $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.ch.qos.logback.core.joran.action.ActionUtil$1.$SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope = o0;
                case 1:
                    try {
                        o1 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.LOCAL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.core.joran.action.ActionUtil$1.$SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;
                        o1 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.CONTEXT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.ch.qos.logback.core.joran.action.ActionUtil$1.$SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope;
                        o1 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.SYSTEM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    return;
            }
        }
    }
}
