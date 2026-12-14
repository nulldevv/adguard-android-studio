package lowered.ch.qos.logback.core.pattern.util;

/** ch.qos.logback.core.pattern.util.RestrictedEscapeUtil */
public final class RestrictedEscapeUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** escape(Ljava/lang/String;Ljava/lang/StringBuffer;CI)V */
    public static void escape(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.lang.String) arg1).indexOf(arg3);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) arg2).append(arg3);
                    block = 3; continue;
                case 2:
                    arg1 = "\\";
                    ((api.java.lang.StringBuffer) arg2).append(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
