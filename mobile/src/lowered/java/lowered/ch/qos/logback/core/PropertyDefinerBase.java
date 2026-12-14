package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.PropertyDefinerBase */
public final class PropertyDefinerBase {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** booleanAsStr(Z)Ljava/lang/String; */
    public static Object booleanAsStr(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA0 = api.java.lang.Boolean.TRUE;
                case 2:
                    oA0 = ((api.java.lang.Boolean) oA0).$toString();
                    block = 4; continue;
                case 3:
                    oA0 = api.java.lang.Boolean.FALSE;
                    block = 2; continue;
                case 4:
                    return oA0;
            }
        }
    }
}
