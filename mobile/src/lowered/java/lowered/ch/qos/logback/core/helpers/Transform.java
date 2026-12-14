package lowered.ch.qos.logback.core.helpers;

/** ch.qos.logback.core.helpers.Transform */
public final class Transform {
    public static final String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    public static final String CDATA_END = "]]>";
    public static final int CDATA_END_LEN = 3;
    public static final String CDATA_PSEUDO_END = "]]&gt;";
    public static final String CDATA_START = "<![CDATA[";
    /** Ljava/util/regex/Pattern; */
    public static Object UNSAFE_XML_CHARS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "[\u0000-\u0008\u000b\u000c\u000e-\u001f<>&\'\"]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.ch.qos.logback.core.helpers.Transform.UNSAFE_XML_CHARS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** appendEscapingCDATA(Ljava/lang/StringBuilder;Ljava/lang/String;)V */
    public static void appendEscapingCDATA(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "]]>";
                    i1 = ((api.java.lang.String) arg2).indexOf(o0);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    i3 = -1;
                    if (i1 <= i3) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.lang.String) arg2).substring(i2, i1);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o2 = "]]>]]&gt;<![CDATA[";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i2 = api.ch.qos.logback.core.helpers.Transform.CDATA_END_LEN;
                    i2 = i2 + i1;
                    i1 = ((api.java.lang.String) arg2).length();
                    if (i2 >= i1) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.String) arg2).indexOf(o0, i2);
                    block = 5; continue;
                case 8:
                    return;
                case 9:
                    arg2 = ((api.java.lang.String) arg2).substring(i2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** escapeTags(Ljava/lang/String;)Ljava/lang/String; */
    public static Object escapeTags(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = api.ch.qos.logback.core.helpers.Transform.UNSAFE_XML_CHARS;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i0 = ((api.java.util.regex.Matcher) o0).find();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init(arg1);
                    arg1 = api.ch.qos.logback.core.helpers.Transform.escapeTags$2(o0);
                case 5:
                    return arg1;
            }
        }
    }

    /** escapeTags(Ljava/lang/StringBuffer;)Ljava/lang/String; */
    public static Object escapeTags$2(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.lang.StringBuffer) arg1).length();
                    if (i0 >= i1) { block = 19; continue; }
                case 2:
                    i1 = ((api.java.lang.StringBuffer) arg1).charAt(i0);
                    i2 = 9;
                    if (i1 == i2) { block = 18; continue; }
                case 3:
                    i2 = 10;
                    if (i1 == i2) { block = 18; continue; }
                case 4:
                    i2 = 13;
                    if (i1 == i2) { block = 18; continue; }
                case 5:
                    i2 = 34;
                    if (i1 == i2) { block = 17; continue; }
                case 6:
                    i2 = 60;
                    if (i1 == i2) { block = 16; continue; }
                case 7:
                    i2 = 62;
                    if (i1 == i2) { block = 15; continue; }
                case 8:
                    i2 = 38;
                    if (i1 == i2) { block = 14; continue; }
                case 9:
                    i2 = 39;
                    if (i1 == i2) { block = 13; continue; }
                case 10:
                    i2 = 32;
                    if (i1 >= i2) { block = 18; continue; }
                case 11:
                    i1 = i0 + 1;
                    o2 = "\ufffd";
                case 12:
                    ((api.java.lang.StringBuffer) arg1).replace(i0, i1, o2);
                    block = 18; continue;
                case 13:
                    i1 = i0 + 1;
                    o2 = "&#39;";
                    block = 12; continue;
                case 14:
                    i1 = i0 + 1;
                    o2 = "&amp;";
                    block = 12; continue;
                case 15:
                    i1 = i0 + 1;
                    o2 = "&gt;";
                    block = 12; continue;
                case 16:
                    i1 = i0 + 1;
                    o2 = "&lt;";
                    block = 12; continue;
                case 17:
                    i1 = i0 + 1;
                    o2 = "&quot;";
                    block = 12; continue;
                case 18:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 19:
                    arg1 = ((api.java.lang.StringBuffer) arg1).$toString();
                    return arg1;
            }
        }
    }
}
