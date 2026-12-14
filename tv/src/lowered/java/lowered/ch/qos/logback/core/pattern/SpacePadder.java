package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.SpacePadder */
public final class SpacePadder {
    /** [Ljava/lang/String; */
    public static String[] SPACES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "                ";
        o5 = "                                ";
        o0 = " ";
        o1 = "  ";
        o2 = "    ";
        o3 = "        ";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        api.ch.qos.logback.core.pattern.SpacePadder.SPACES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** leftPad(Ljava/lang/StringBuilder;Ljava/lang/String;I)V */
    public static void leftPad(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg2).length();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg3) { block = 5; continue; }
                case 4:
                    arg3 = arg3 - i0;
                    api.ch.qos.logback.core.pattern.SpacePadder.spacePad(arg1, arg3);
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 7:
                    return;
            }
        }
    }

    /** rightPad(Ljava/lang/StringBuilder;Ljava/lang/String;I)V */
    public static void rightPad(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg2).length();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 5:
                    if (i0 >= arg3) { block = 7; continue; }
                case 6:
                    arg3 = arg3 - i0;
                    api.ch.qos.logback.core.pattern.SpacePadder.spacePad(arg1, arg3);
                case 7:
                    return;
            }
        }
    }

    /** spacePad(Ljava/lang/StringBuilder;I)V */
    public static void spacePad(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.pattern.SpacePadder.SPACES;
                    i1 = 5;
                    o0 = ((Object[]) o0)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = arg2 + -32;
                    block = 0; continue;
                case 2:
                    i0 = 4;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    i1 = 1;
                    i1 = i1 << i0;
                    i1 = i1 & arg2;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.ch.qos.logback.core.pattern.SpacePadder.SPACES;
                    o1 = ((Object[]) o1)[i0];
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 6:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }
}
