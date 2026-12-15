package lowered.com.fasterxml.jackson.databind.util;

/** ISO8601DateFormat.java (com.fasterxml.jackson.databind.util.ISO8601DateFormat) */
public final class ISO8601DateFormat {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.text.DateFormat) self).$init();
        o0 = api.java.text.DecimalFormat.$allocate();
        ((api.java.text.DecimalFormat) o0).$init();
        ((api.java.text.DateFormat) self).numberFormat = o0;
        o0 = api.java.util.GregorianCalendar.$allocate();
        ((api.java.util.GregorianCalendar) o0).$init();
        ((api.java.text.DateFormat) self).calendar = o0;
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        return self;
    }

    /** format(Ljava/util/Date;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer; */
    public static Object format(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.format(arg1);
        ((api.java.lang.StringBuffer) arg2).append(arg1);
        return arg2;
    }

    /** parse(Ljava/lang/String;)Ljava/util/Date; */
    public static Object parse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.text.ParsePosition.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.text.ParsePosition) o0).$init(i1);
        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parse(arg1, o0);
        return arg1;
    }

    /** parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object parse$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parse(arg1, arg2);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
