package ch.qos.logback.classic;

public class PatternLayout extends ch.qos.logback.core.pattern.PatternLayoutBase {
    public static final java.util.Map defaultConverterMap;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        defaultConverterMap = hashMap;
        java.util.Map map = ch.qos.logback.core.pattern.parser.Parser.DEFAULT_COMPOSITE_CONVERTER_MAP;
        ((java.util.Map) hashMap).putAll(map);
        Class type = ch.qos.logback.classic.pattern.DateConverter.class;
        String text = type.getName();
        ((java.util.Map) hashMap).put((Object) "d", (Object) text);
        String text2 = type.getName();
        ((java.util.Map) hashMap).put((Object) "date", (Object) text2);
        Class type2 = ch.qos.logback.classic.pattern.RelativeTimeConverter.class;
        String text3 = type2.getName();
        ((java.util.Map) hashMap).put((Object) "r", (Object) text3);
        String text4 = type2.getName();
        ((java.util.Map) hashMap).put((Object) "relative", (Object) text4);
        Class type3 = ch.qos.logback.classic.pattern.LevelConverter.class;
        String text5 = type3.getName();
        ((java.util.Map) hashMap).put((Object) "level", (Object) text5);
        String text6 = type3.getName();
        ((java.util.Map) hashMap).put((Object) "le", (Object) text6);
        String text7 = type3.getName();
        ((java.util.Map) hashMap).put((Object) "p", (Object) text7);
        Class type4 = ch.qos.logback.classic.pattern.ThreadConverter.class;
        String text8 = type4.getName();
        ((java.util.Map) hashMap).put((Object) "t", (Object) text8);
        String text9 = type4.getName();
        ((java.util.Map) hashMap).put((Object) "thread", (Object) text9);
        Class type5 = ch.qos.logback.classic.pattern.LoggerConverter.class;
        String text10 = type5.getName();
        ((java.util.Map) hashMap).put((Object) "lo", (Object) text10);
        String text11 = type5.getName();
        ((java.util.Map) hashMap).put((Object) "logger", (Object) text11);
        String text12 = type5.getName();
        ((java.util.Map) hashMap).put((Object) "c", (Object) text12);
        Class type6 = ch.qos.logback.classic.pattern.MessageConverter.class;
        String text13 = type6.getName();
        ((java.util.Map) hashMap).put((Object) "m", (Object) text13);
        String text14 = type6.getName();
        ((java.util.Map) hashMap).put((Object) "msg", (Object) text14);
        String text15 = type6.getName();
        ((java.util.Map) hashMap).put((Object) "message", (Object) text15);
        Class type7 = ch.qos.logback.classic.pattern.ClassOfCallerConverter.class;
        String text16 = type7.getName();
        ((java.util.Map) hashMap).put((Object) "C", (Object) text16);
        String text17 = type7.getName();
        ((java.util.Map) hashMap).put((Object) "class", (Object) text17);
        Class type8 = ch.qos.logback.classic.pattern.MethodOfCallerConverter.class;
        String text18 = type8.getName();
        ((java.util.Map) hashMap).put((Object) "M", (Object) text18);
        String text19 = type8.getName();
        ((java.util.Map) hashMap).put((Object) "method", (Object) text19);
        Class type9 = ch.qos.logback.classic.pattern.LineOfCallerConverter.class;
        String text20 = type9.getName();
        ((java.util.Map) hashMap).put((Object) "L", (Object) text20);
        String text21 = type9.getName();
        ((java.util.Map) hashMap).put((Object) "line", (Object) text21);
        Class type10 = ch.qos.logback.classic.pattern.FileOfCallerConverter.class;
        String text22 = type10.getName();
        ((java.util.Map) hashMap).put((Object) "F", (Object) text22);
        String text23 = type10.getName();
        ((java.util.Map) hashMap).put((Object) "file", (Object) text23);
        Class type11 = ch.qos.logback.classic.pattern.MDCConverter.class;
        String text24 = type11.getName();
        ((java.util.Map) hashMap).put((Object) "X", (Object) text24);
        String text25 = type11.getName();
        ((java.util.Map) hashMap).put((Object) "mdc", (Object) text25);
        Class type12 = ch.qos.logback.classic.pattern.ThrowableProxyConverter.class;
        String text26 = type12.getName();
        ((java.util.Map) hashMap).put((Object) "ex", (Object) text26);
        String text27 = type12.getName();
        ((java.util.Map) hashMap).put((Object) "exception", (Object) text27);
        Class type13 = ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter.class;
        String text28 = type13.getName();
        ((java.util.Map) hashMap).put((Object) "rEx", (Object) text28);
        String text29 = type13.getName();
        ((java.util.Map) hashMap).put((Object) "rootException", (Object) text29);
        String text30 = type12.getName();
        ((java.util.Map) hashMap).put((Object) "throwable", (Object) text30);
        Class type14 = ch.qos.logback.classic.pattern.ExtendedThrowableProxyConverter.class;
        String text31 = type14.getName();
        ((java.util.Map) hashMap).put((Object) "xEx", (Object) text31);
        String text32 = type14.getName();
        ((java.util.Map) hashMap).put((Object) "xException", (Object) text32);
        String text33 = type14.getName();
        ((java.util.Map) hashMap).put((Object) "xThrowable", (Object) text33);
        Class type15 = ch.qos.logback.classic.pattern.NopThrowableInformationConverter.class;
        String text34 = type15.getName();
        ((java.util.Map) hashMap).put((Object) "nopex", (Object) text34);
        String text35 = type15.getName();
        ((java.util.Map) hashMap).put((Object) "nopexception", (Object) text35);
        Class type16 = ch.qos.logback.classic.pattern.ContextNameConverter.class;
        String text36 = type16.getName();
        ((java.util.Map) hashMap).put((Object) "cn", (Object) text36);
        String text37 = type16.getName();
        ((java.util.Map) hashMap).put((Object) "contextName", (Object) text37);
        Class type17 = ch.qos.logback.classic.pattern.CallerDataConverter.class;
        String text38 = type17.getName();
        ((java.util.Map) hashMap).put((Object) "caller", (Object) text38);
        Class type18 = ch.qos.logback.classic.pattern.MarkerConverter.class;
        String text39 = type18.getName();
        ((java.util.Map) hashMap).put((Object) "marker", (Object) text39);
        Class type19 = ch.qos.logback.classic.pattern.PropertyConverter.class;
        String text40 = type19.getName();
        ((java.util.Map) hashMap).put((Object) "property", (Object) text40);
        Class type20 = ch.qos.logback.classic.pattern.LineSeparatorConverter.class;
        String text41 = type20.getName();
        ((java.util.Map) hashMap).put((Object) "n", (Object) text41);
        Class type21 = ch.qos.logback.classic.pattern.LocalSequenceNumberConverter.class;
        String text42 = type21.getName();
        ((java.util.Map) hashMap).put((Object) "lsn", (Object) text42);
    }

    public PatternLayout() {
        super();
        ch.qos.logback.classic.pattern.EnsureExceptionHandling ensureExceptionHandling = new ch.qos.logback.classic.pattern.EnsureExceptionHandling();
        this.postCompileProcessor = ensureExceptionHandling;
    }

    public String doLayout(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.isStarted();
        if (flag) {
            return this.writeLoopOnConverters((Object) iLoggingEvent);
        }
        return "";
    }

    public String doLayout(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.doLayout(iLoggingEvent);
    }

    public java.util.Map getDefaultConverterMap() {
        return ch.qos.logback.classic.PatternLayout.defaultConverterMap;
    }
}
