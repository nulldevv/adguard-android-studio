package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.IntegerTokenConverter */
public final class IntegerTokenConverter {
    public static final String CONVERTER_KEY = "i";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$init();
        return;
    }

    /** convert(I)Ljava/lang/String; */
    public static Object convert(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.java.lang.Integer.$toString(arg1);
                    o0 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).getFormattingInfo();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return oA1;
                case 2:
                    i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) o0).getMin();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = ((api.java.lang.String) oA1).length();
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    i3 = 48;
                    ((api.java.lang.StringBuilder) o1).append$3(i3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return oA1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.IntegerTokenConverter) self).convert(iA1);
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = " of type";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Null argument forbidden";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isApplicable(Ljava/lang/Object;)Z */
    public static int isApplicable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
        return iA1;
    }
}
