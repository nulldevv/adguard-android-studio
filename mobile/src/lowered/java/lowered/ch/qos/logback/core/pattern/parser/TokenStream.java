package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.TokenStream */
public final class TokenStream {
    /** Lch/qos/logback/core/pattern/util/IEscapeUtil; */
    public Object escapeUtil;
    /** Lch/qos/logback/core/pattern/util/IEscapeUtil; */
    public Object optionEscapeUtil;
    public String pattern;
    public int patternLength;
    public int pointer;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public Object state;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.util.RegularEscapeUtil.$allocate();
        ((api.ch.qos.logback.core.pattern.util.RegularEscapeUtil) o0).$init();
        ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lch/qos/logback/core/pattern/util/IEscapeUtil;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.ch.qos.logback.core.pattern.util.RestrictedEscapeUtil.$allocate();
                    ((api.ch.qos.logback.core.pattern.util.RestrictedEscapeUtil) o0).$init();
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).optionEscapeUtil = o0;
                    o0 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer = i0;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pattern = arg1;
                    iA1 = ((api.java.lang.String) arg1).length();
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).patternLength = iA1;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).escapeUtil = arg2;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "null or empty pattern string not allowed";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addValuedToken(ILjava/lang/StringBuffer;Ljava/util/List;)V */
    public static void addValuedToken(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuffer) arg2).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
                    o1 = ((api.java.lang.StringBuffer) arg2).$toString();
                    ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init$2(arg1, o1);
                    ((api.java.util.List) arg3).add(o0);
                    arg1 = 0;
                    oA1 = null;
                    ((api.java.lang.StringBuffer) arg2).setLength(arg1);
                case 2:
                    return;
            }
        }
    }

    /** handleFormatModifierState(CLjava/util/List;Ljava/lang/StringBuffer;)V */
    public static void handleFormatModifierState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 40;
                    i1 = 1002;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    oA1 = api.ch.qos.logback.core.pattern.parser.Token.BARE_COMPOSITE_KEYWORD_TOKEN;
                    ((api.java.util.List) arg2).add(oA1);
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = oA1;
                    block = 5; continue;
                case 2:
                    i0 = api.java.lang.Character.isJavaIdentifierStart(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    arg2 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.KEYWORD_STATE;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = arg2;
                case 4:
                    ((api.java.lang.StringBuffer) arg3).append(arg1);
                case 5:
                    return;
            }
        }
    }

    /** handleKeywordState(CLjava/util/List;Ljava/lang/StringBuffer;)V */
    public static void handleKeywordState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Character.isJavaIdentifierPart(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) arg3).append(arg1);
                    block = 16; continue;
                case 2:
                    i0 = 123;
                    i1 = 1004;
                    if (arg1 != i0) { block = 5; continue; }
                case 3:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.OPTION_STATE;
                case 4:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = oA1;
                    block = 16; continue;
                case 5:
                    i0 = 40;
                    if (arg1 != i0) { block = 8; continue; }
                case 6:
                    arg1 = 1005;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(arg1, arg3, arg2);
                case 7:
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE;
                    block = 4; continue;
                case 8:
                    i0 = 37;
                    if (arg1 != i0) { block = 10; continue; }
                case 9:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    oA1 = api.ch.qos.logback.core.pattern.parser.Token.PERCENT_TOKEN;
                    ((api.java.util.List) arg2).add(oA1);
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.FORMAT_MODIFIER_STATE;
                    block = 4; continue;
                case 10:
                    i0 = 41;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    if (arg1 != i0) { block = 12; continue; }
                case 11:
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.RIGHT_PARENTHESIS_STATE;
                    block = 4; continue;
                case 12:
                    iA2 = 92;
                    if (arg1 != iA2) { block = 15; continue; }
                case 13:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    iA2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).patternLength;
                    if (arg1 >= iA2) { block = 7; continue; }
                case 14:
                    arg2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pattern;
                    i0 = arg1 + 1;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer = i0;
                    arg1 = ((api.java.lang.String) arg2).charAt(arg1);
                    arg2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).escapeUtil;
                    o0 = "%()";
                    i1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    ((api.ch.qos.logback.core.pattern.util.IEscapeUtil) arg2).escape(o0, arg3, arg1, i1);
                    block = 7; continue;
                case 15:
                    ((api.java.lang.StringBuffer) arg3).append(arg1);
                    block = 7; continue;
                case 16:
                    return;
            }
        }
    }

    /** handleLiteralState(CLjava/util/List;Ljava/lang/StringBuffer;)V */
    public static void handleLiteralState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 37;
                    i1 = 1000;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 41;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    iA2 = 92;
                    if (arg1 == iA2) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) arg3).append(arg1);
                    block = 8; continue;
                case 4:
                    oA1 = "%()";
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).escape(oA1, arg3);
                    block = 8; continue;
                case 5:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.RIGHT_PARENTHESIS_STATE;
                case 6:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = oA1;
                    block = 8; continue;
                case 7:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i1, arg3, arg2);
                    oA1 = api.ch.qos.logback.core.pattern.parser.Token.PERCENT_TOKEN;
                    ((api.java.util.List) arg2).add(oA1);
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.FORMAT_MODIFIER_STATE;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** handleRightParenthesisState(CLjava/util/List;Ljava/lang/StringBuffer;)V */
    public static void handleRightParenthesisState(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.pattern.parser.Token.RIGHT_PARENTHESIS_TOKEN;
                    ((api.java.util.List) arg2).add(o0);
                    iA2 = 41;
                    if (arg1 == iA2) { block = 8; continue; }
                case 1:
                    iA2 = 92;
                    if (arg1 == iA2) { block = 7; continue; }
                case 2:
                    iA2 = 123;
                    if (arg1 == iA2) { block = 6; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) arg3).append(arg1);
                case 4:
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE;
                case 5:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state = oA1;
                    block = 8; continue;
                case 6:
                    oA1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.OPTION_STATE;
                    block = 5; continue;
                case 7:
                    oA1 = "%{}";
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).escape(oA1, arg3);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** processOption(CLjava/util/List;Ljava/lang/StringBuffer;)V */
    public static void processOption(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = api.ch.qos.logback.core.pattern.parser.OptionTokenizer.$allocate();
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) arg3).$init(self);
        ((api.ch.qos.logback.core.pattern.parser.OptionTokenizer) arg3).tokenize(arg1, arg2);
        return;
    }

    /** escape(Ljava/lang/String;Ljava/lang/StringBuffer;)V */
    public static void escape(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    i1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).patternLength;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pattern;
                    i2 = i0 + 1;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer = i2;
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).escapeUtil;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    ((api.ch.qos.logback.core.pattern.util.IEscapeUtil) o1).escape(arg1, arg2, i0, i2);
                case 2:
                    return;
            }
        }
    }

    /** optionEscape(Ljava/lang/String;Ljava/lang/StringBuffer;)V */
    public static void optionEscape(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    i1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).patternLength;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pattern;
                    i2 = i0 + 1;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer = i2;
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).optionEscapeUtil;
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    ((api.ch.qos.logback.core.pattern.util.IEscapeUtil) o1).escape(arg1, arg2, i0, i2);
                case 2:
                    return;
            }
        }
    }

    /** tokenize()Ljava/util/List; */
    public static Object tokenize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                case 1:
                    i2 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    i3 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).patternLength;
                    i4 = 5;
                    i5 = 4;
                    i6 = 3;
                    i7 = 2;
                    i8 = 1;
                    if (i2 >= i3) { block = 13; continue; }
                case 2:
                    o3 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pattern;
                    i2 = ((api.java.lang.String) o3).charAt(i2);
                    i3 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer;
                    i3 = i3 + i8;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).pointer = i3;
                    o3 = api.ch.qos.logback.core.pattern.parser.TokenStream$1.$SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState;
                    o9 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state;
                    i9 = ((api.java.lang.Enum) o9).ordinal();
                    i3 = ((int[]) o3)[i9];
                    if (i3 == i8) { block = 12; continue; }
                case 3:
                    if (i3 == i7) { block = 11; continue; }
                case 4:
                    if (i3 == i6) { block = 10; continue; }
                case 5:
                    if (i3 == i5) { block = 9; continue; }
                case 6:
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).handleRightParenthesisState(i2, o0, o1);
                    block = 1; continue;
                case 9:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).handleKeywordState(i2, o0, o1);
                    block = 1; continue;
                case 10:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).processOption(i2, o0, o1);
                    block = 1; continue;
                case 11:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).handleFormatModifierState(i2, o0, o1);
                    block = 1; continue;
                case 12:
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).handleLiteralState(i2, o0, o1);
                    block = 1; continue;
                case 13:
                    o2 = api.ch.qos.logback.core.pattern.parser.TokenStream$1.$SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState;
                    o3 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).state;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i2 = ((int[]) o2)[i3];
                    if (i2 == i8) { block = 22; continue; }
                case 14:
                    if (i2 == i7) { block = 21; continue; }
                case 15:
                    if (i2 == i6) { block = 21; continue; }
                case 16:
                    if (i2 == i5) { block = 20; continue; }
                case 17:
                    if (i2 == i4) { block = 19; continue; }
                case 18:
                    block = 23; continue;
                case 19:
                    o1 = api.ch.qos.logback.core.pattern.parser.Token.RIGHT_PARENTHESIS_TOKEN;
                    ((api.java.util.List) o0).add(o1);
                    block = 23; continue;
                case 20:
                    o2 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
                    i3 = 1004;
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.ch.qos.logback.core.pattern.parser.Token) o2).$init$2(i3, o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 23; continue;
                case 21:
                    o0 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    o1 = "Unexpected end of pattern string";
                    ((api.ch.qos.logback.core.spi.ScanException) o0).$init(o1);
                    throw (Throwable) o0;
                case 22:
                    i2 = 1000;
                    ((api.ch.qos.logback.core.pattern.parser.TokenStream) self).addValuedToken(i2, o1, o0);
                case 23:
                    return o0;
            }
        }
    }
}
