package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.NameTransformer$1 */
public final class NameTransformer$1 {
    public String val$prefix;
    public String val$suffix;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$prefix = arg1;
        ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$suffix = arg2;
        ((api.com.fasterxml.jackson.databind.util.NameTransformer) self).$init();
        return;
    }

    /** reverse(Ljava/lang/String;)Ljava/lang/String; */
    public static Object reverse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$prefix;
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$prefix;
                    i0 = ((api.java.lang.String) o0).length();
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    o0 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$suffix;
                    i0 = ((api.java.lang.String) arg1).endsWith(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$suffix;
                    i1 = ((api.java.lang.String) o1).length();
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[PreAndSuffixTransformer(\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$prefix;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\',\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$suffix;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\')]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** transform(Ljava/lang/String;)Ljava/lang/String; */
    public static Object transform(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$prefix;
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) self).val$suffix;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }
}
