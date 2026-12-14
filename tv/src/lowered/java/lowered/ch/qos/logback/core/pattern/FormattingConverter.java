package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.FormattingConverter */
public final class FormattingConverter {
    public static final int INITIAL_BUF_SIZE = 256;
    public static final int MAX_CAPACITY = 1024;
    /** Lch/qos/logback/core/pattern/FormatInfo; */
    public Object formattingInfo;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.pattern.Converter) self).$init();
        return;
    }

    /** getFormattingInfo()Lch/qos/logback/core/pattern/FormatInfo; */
    public static Object getFormattingInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
        return o0;
    }

    /** setFormattingInfo(Lch/qos/logback/core/pattern/FormatInfo;)V */
    public static void setFormattingInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "FormattingInfo has been already set";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** write(Ljava/lang/StringBuilder;Ljava/lang/Object;)V */
    public static void write(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.ch.qos.logback.core.pattern.Converter) self).convert(arg2);
                    o0 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) o0).getMin();
                    o1 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) o1).getMax();
                    if (arg2 != null) { block = 6; continue; }
                case 3:
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    api.ch.qos.logback.core.pattern.SpacePadder.spacePad(arg1, i0);
                case 5:
                    return;
                case 6:
                    i2 = ((api.java.lang.String) arg2).length();
                    if (i2 <= i1) { block = 11; continue; }
                case 7:
                    o0 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    i0 = ((api.ch.qos.logback.core.pattern.FormatInfo) o0).isLeftTruncate();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    i2 = i2 - i1;
                    arg2 = ((api.java.lang.String) arg2).substring(i2);
                case 9:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    block = 15; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.java.lang.String) arg2).substring(i0, i1);
                    block = 9; continue;
                case 11:
                    if (i2 >= i0) { block = 9; continue; }
                case 12:
                    o1 = ((api.ch.qos.logback.core.pattern.FormattingConverter) self).formattingInfo;
                    i1 = ((api.ch.qos.logback.core.pattern.FormatInfo) o1).isLeftPad();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    api.ch.qos.logback.core.pattern.SpacePadder.leftPad(arg1, arg2, i0);
                    block = 15; continue;
                case 14:
                    api.ch.qos.logback.core.pattern.SpacePadder.rightPad(arg1, arg2, i0);
                case 15:
                    return;
            }
        }
    }
}
