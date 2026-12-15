package lowered.com.fasterxml.jackson.core.util;

/** DefaultIndenter.java (com.fasterxml.jackson.core.util.DefaultIndenter) */
public final class DefaultIndenter {
    public static final int INDENT_LEVELS = 16;
    /** Lcom/fasterxml/jackson/core/util/DefaultIndenter; */
    public static Object SYSTEM_LINEFEED_INSTANCE;
    public static String SYS_LF;
    public static final long serialVersionUID = 1L;
    public int charsPerLevel;
    public String eol;
    /** [C */
    public char[] indents;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "line.separator";
                        o0 = api.java.lang.System.getProperty(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = "\n";
                case 3:
                    api.com.fasterxml.jackson.core.util.DefaultIndenter.SYS_LF = o0;
                    o1 = api.com.fasterxml.jackson.core.util.DefaultIndenter.$allocate();
                    o2 = "  ";
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) o1).$init(o2, o0);
                    api.com.fasterxml.jackson.core.util.DefaultIndenter.SYSTEM_LINEFEED_INSTANCE = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "  ";
        o1 = api.com.fasterxml.jackson.core.util.DefaultIndenter.SYS_LF;
        ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter) self).$init();
                    i0 = ((api.java.lang.String) arg1).length();
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).charsPerLevel = i0;
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 16;
                    i0 = i0 * i1;
                    o0 = new char[i0];
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).indents = o0;
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i4 = ((api.java.lang.String) arg1).length();
                    o5 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).indents;
                    ((api.java.lang.String) arg1).getChars(i0, i4, o5, i3);
                    i4 = ((api.java.lang.String) arg1).length();
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).eol = arg2;
                    return;
            }
        }
    }

    /** getEol()Ljava/lang/String; */
    public static Object getEol(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).eol;
        return o0;
    }

    /** getIndent()Ljava/lang/String; */
    public static Object getIndent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.java.lang.String.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).indents;
        i2 = 0;
        o2 = null;
        i3 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).charsPerLevel;
        ((api.java.lang.String) o0).$init(o1, i2, i3);
        return o0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** withIndent(Ljava/lang/String;)Lcom/fasterxml/jackson/core/util/DefaultIndenter; */
    public static Object withIndent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).getIndent();
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultIndenter.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).eol;
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** withLinefeed(Ljava/lang/String;)Lcom/fasterxml/jackson/core/util/DefaultIndenter; */
    public static Object withLinefeed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).eol;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultIndenter.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).getIndent();
                    ((api.com.fasterxml.jackson.core.util.DefaultIndenter) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** writeIndentation(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public static void writeIndentation(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).eol;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(o0);
                    if (arg2 <= 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).charsPerLevel;
                    arg2 = arg2 * i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).indents;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    if (arg2 <= i1) { block = 4; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw$2(o0, i2, i1);
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultIndenter) self).indents;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg2 = arg2 - i0;
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw$2(o0, i2, arg2);
                case 5:
                    return;
            }
        }
    }
}
