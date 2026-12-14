package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TypedValues$Custom */
public final class TypedValues$Custom {
    /** [Ljava/lang/String; */
    public static String[] KEY_WORDS;
    public static final String S_BOOLEAN = "boolean";
    public static final String S_COLOR = "color";
    public static final String S_DIMENSION = "dimension";
    public static final String S_FLOAT = "float";
    public static final String S_INT = "integer";
    public static final String S_REFERENCE = "refrence";
    public static final String S_STRING = "string";
    public static final int TYPE_BOOLEAN = 904;
    public static final int TYPE_COLOR = 902;
    public static final int TYPE_DIMENSION = 905;
    public static final int TYPE_FLOAT = 901;
    public static final int TYPE_INT = 900;
    public static final int TYPE_REFERENCE = 906;
    public static final int TYPE_STRING = 903;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "dimension";
        o5 = "refrence";
        o0 = "float";
        o1 = "color";
        o2 = "string";
        o3 = "boolean";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        api.androidx.constraintlayout.core.motion.utils.TypedValues$Custom.KEY_WORDS = o0;
        return;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1095013018: block = 20; continue;
                        case -891985903: block = 17; continue;
                        case -710953590: block = 14; continue;
                        case 64711720: block = 11; continue;
                        case 94842723: block = 8; continue;
                        case 97526364: block = 5; continue;
                        case 1958052158: block = 2; continue;
                    }
                case 1:
                    iA0 = i1;
                    block = 23; continue;
                case 2:
                    o0 = "integer";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA0 = 6;
                    block = 23; continue;
                case 5:
                    o0 = "float";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA0 = 5;
                    block = 23; continue;
                case 8:
                    o0 = "color";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA0 = 4;
                    block = 23; continue;
                case 11:
                    o0 = "boolean";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA0 = 3;
                    block = 23; continue;
                case 14:
                    o0 = "refrence";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA0 = 2;
                    block = 23; continue;
                case 17:
                    o0 = "string";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA0 = 1;
                    block = 23; continue;
                case 20:
                    o0 = "dimension";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA0 = 0;
                    arg1 = null;
                case 23:
                    switch (iA0) {
                        case 0: block = 31; continue;
                        case 1: block = 30; continue;
                        case 2: block = 29; continue;
                        case 3: block = 28; continue;
                        case 4: block = 27; continue;
                        case 5: block = 26; continue;
                        case 6: block = 25; continue;
                    }
                case 24:
                    return i1;
                case 25:
                    iA0 = 900;
                    return iA0;
                case 26:
                    iA0 = 901;
                    return iA0;
                case 27:
                    iA0 = 902;
                    return iA0;
                case 28:
                    iA0 = 904;
                    return iA0;
                case 29:
                    iA0 = 906;
                    return iA0;
                case 30:
                    iA0 = 903;
                    return iA0;
                case 31:
                    iA0 = 905;
                    return iA0;
            }
        }
    }
}
