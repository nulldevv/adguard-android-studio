package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.OptionTokenizer */
public final class OptionTokenizer {
    public static final int EXPECTING_STATE = 0;
    public static final int QUOTED_COLLECTING_STATE = 2;
    public static final int RAW_COLLECTING_STATE = 1;
    /** Lch/qos/logback/core/pattern/util/IEscapeUtil; */
    public Object escapeUtil;
    public String pattern;
    public int patternLength;
    public char quoteChar;
    public int state;
    /** Lch/qos/logback/core/pattern/parser/TokenStream; */
    public Object tokenStream;

    /** <init>(Lch/qos/logback/core/pattern/parser/TokenStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.util.AsIsEscapeUtil.$allocate();
        ((api.ch.qos.logback.core.pattern.util.AsIsEscapeUtil) o0).$init();
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lch/qos/logback/core/pattern/parser/TokenStream;Lch/qos/logback/core/pattern/util/IEscapeUtil;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state = i0;
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream = arg1;
        o0 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) arg1).pattern;
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).pattern = o0;
        iA1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) arg1).patternLength;
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).patternLength = iA1;
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).escapeUtil = arg2;
        return;
    }

    /** emitOptionToken(Ljava/util/List;Ljava/util/List;)V */
    public static void emitOptionToken(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
        i1 = 1006;
        ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init(i1, arg2);
        ((api.java.util.List) arg1).add(o0);
        arg1 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
        arg2 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream) arg1).state = arg2;
        return;
    }

    /** escape(Ljava/lang/String;Ljava/lang/StringBuffer;)V */
    public static void escape(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
                    i1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o0).pointer;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).patternLength;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    o2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).pattern;
                    i3 = i1 + 1;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) o0).pointer = i3;
                    i0 = ((api.java.lang.String) o2).charAt(i1);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).escapeUtil;
                    o2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o2).pointer;
                    ((api.ch.qos.logback.core.pattern.util.IEscapeUtil) o1).escape(arg1, arg2, i0, i2);
                case 2:
                    return;
            }
        }
    }

    /** tokenize(CLjava/util/List;)V */
    public static void tokenize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 1:
                    o2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o2).pointer;
                    i3 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).patternLength;
                    i4 = 125;
                    i5 = 1;
                    if (i2 >= i3) { block = 29; continue; }
                case 2:
                    i2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state;
                    i3 = 44;
                    i6 = 2;
                    if (i2 == 0) { block = 17; continue; }
                case 3:
                    i7 = 0;
                    o7 = null;
                    if (i2 == i5) { block = 12; continue; }
                case 4:
                    if (i2 == i6) { block = 6; continue; }
                case 5:
                    block = 28; continue;
                case 6:
                    i2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).quoteChar;
                    if (arg1 != i2) { block = 9; continue; }
                case 7:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                case 8:
                    ((api.java.util.List) o1).add(oA1);
                    ((api.java.lang.StringBuffer) o0).setLength(i7);
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state = i7;
                    block = 28; continue;
                case 9:
                    i3 = 92;
                    if (arg1 != i3) { block = 11; continue; }
                case 10:
                    oA1 = api.java.lang.String.valueOf$2(i2);
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).escape(oA1, o0);
                    block = 28; continue;
                case 11:
                    ((api.java.lang.StringBuffer) o0).append(arg1);
                    block = 28; continue;
                case 12:
                    if (arg1 == i3) { block = 16; continue; }
                case 13:
                    if (arg1 == i4) { block = 15; continue; }
                case 14:
                    block = 11; continue;
                case 15:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                    oA1 = ((api.java.lang.String) oA1).trim();
                    ((api.java.util.List) o1).add(oA1);
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).emitOptionToken(arg2, o1);
                    return;
                case 16:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                    oA1 = ((api.java.lang.String) oA1).trim();
                    block = 8; continue;
                case 17:
                    i2 = 9;
                    if (arg1 == i2) { block = 28; continue; }
                case 18:
                    i2 = 10;
                    if (arg1 == i2) { block = 28; continue; }
                case 19:
                    i2 = 13;
                    if (arg1 == i2) { block = 28; continue; }
                case 20:
                    i2 = 32;
                    if (arg1 == i2) { block = 28; continue; }
                case 21:
                    i2 = 34;
                    if (arg1 == i2) { block = 27; continue; }
                case 22:
                    i2 = 39;
                    if (arg1 == i2) { block = 27; continue; }
                case 23:
                    if (arg1 == i3) { block = 28; continue; }
                case 24:
                    if (arg1 == i4) { block = 26; continue; }
                case 25:
                    ((api.java.lang.StringBuffer) o0).append(arg1);
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state = i5;
                    block = 28; continue;
                case 26:
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).emitOptionToken(arg2, o1);
                    return;
                case 27:
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state = i6;
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).quoteChar = arg1;
                case 28:
                    oA1 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).pattern;
                    o2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o2).pointer;
                    arg1 = ((api.java.lang.String) oA1).charAt(i2);
                    o2 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).tokenStream;
                    i3 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o2).pointer;
                    i3 = i3 + i5;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) o2).pointer = i3;
                    block = 1; continue;
                case 29:
                    o2 = "Unexpected end of pattern string in OptionTokenizer";
                    if (arg1 != i4) { block = 36; continue; }
                case 30:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).state;
                    if (arg1 != 0) { block = 32; continue; }
                case 31:
                    ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) self).emitOptionToken(arg2, o1);
                    block = 34; continue;
                case 32:
                    if (arg1 != i5) { block = 35; continue; }
                case 33:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                    oA1 = ((api.java.lang.String) oA1).trim();
                    ((api.java.util.List) o1).add(oA1);
                    block = 31; continue;
                case 34:
                    return;
                case 35:
                    oA1 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    ((api.ch.qos.logback.core.spi.ScanException) oA1).$init(o2);
                    throw (Throwable) oA1;
                case 36:
                    oA1 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    ((api.ch.qos.logback.core.spi.ScanException) oA1).$init(o2);
                    throw (Throwable) oA1;
            }
        }
    }
}
