package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.Parser */
public final class Parser {
    /** Ljava/util/Map; */
    public static Object DEFAULT_COMPOSITE_CONVERTER_MAP;
    public static final String MISSING_RIGHT_PARENTHESIS = "http://logback.qos.ch/codes.html#missingRightParenthesis";
    public static final String REPLACE_CONVERTER_WORD = "replace";
    public int pointer;
    /** Ljava/util/List; */
    public Object tokenList;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.ch.qos.logback.core.pattern.parser.Parser.DEFAULT_COMPOSITE_CONVERTER_MAP = o0;
        o1 = api.ch.qos.logback.core.pattern.parser.Token.BARE_COMPOSITE_KEYWORD_TOKEN;
        o1 = ((api.ch.qos.logback.core.pattern.parser.Token) o1).getValue();
        o1 = ((api.java.lang.String) o1).$toString();
        o2 = api.ch.qos.logback.core.pattern.IdentityCompositeConverter.class;
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = api.ch.qos.logback.core.pattern.ReplacingCompositeConverter.class;
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "replace";
        ((api.java.util.Map) o0).put(o2, o1);
        return;
    }

    /** <init>(Lch/qos/logback/core/pattern/parser/TokenStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer = i0;
        arg1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) arg1).tokenize();
        ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.util.RegularEscapeUtil.$allocate();
        ((api.ch.qos.logback.core.pattern.util.RegularEscapeUtil) o0).$init();
        ((api.ch.qos.logback.core.pattern.parser.Parser) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lch/qos/logback/core/pattern/util/IEscapeUtil;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer = i0;
                case 1:
                    try {
                        o0 = api.ch.qos.logback.core.pattern.parser.TokenStream.$allocate();
                        ((api.ch.qos.logback.core.pattern.parser.TokenStream) o0).$init(arg1, arg2);
                        arg1 = ((api.ch.qos.logback.core.pattern.parser.TokenStream) o0).tokenize();
                        ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList = arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    o0 = "Failed to initialize Parser";
                    ((api.ch.qos.logback.core.spi.ScanException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** C()Lch/qos/logback/core/pattern/parser/FormattingNode; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    o1 = "a LEFT_PARENTHESIS or KEYWORD";
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).expectNotNull(o0, o1);
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getType();
                    i2 = 1004;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 1005;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getValue();
                    o0 = ((api.java.lang.String) o0).$toString();
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).COMPOSITE(o0);
                    return o0;
                case 3:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unexpected token ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 4:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).SINGLE();
                    return o0;
            }
        }
    }

    /** COMPOSITE(Ljava/lang/String;)Lch/qos/logback/core/pattern/parser/FormattingNode; */
    public static Object COMPOSITE(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.pattern.parser.CompositeNode.$allocate();
                    ((api.ch.qos.logback.core.pattern.parser.CompositeNode) o0).$init(arg1);
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).E();
                    ((api.ch.qos.logback.core.pattern.parser.CompositeNode) o0).setChildNode(arg1);
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getNextToken();
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) arg1).getType();
                    i2 = 41;
                    if (i1 != i2) { block = 6; continue; }
                case 2:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) arg1).getType();
                    i2 = 1006;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Token) arg1).getOptionsList();
                    ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) o0).setOptions(arg1);
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                case 5:
                    return o0;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Expecting RIGHT_PARENTHESIS token but got ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    o0 = "See also http://logback.qos.ch/codes.html#missingRightParenthesis";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    ((api.ch.qos.logback.core.spi.ScanException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** E()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).T();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).Eopt();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.pattern.parser.Node) o0).setNext(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** Eopt()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object Eopt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).E();
                    return o0;
            }
        }
    }

    /** SINGLE()Lch/qos/logback/core/pattern/parser/FormattingNode; */
    public static Object SINGLE(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getNextToken();
                    o1 = api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode.$allocate();
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getValue();
                    ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) o1).$init(o0);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getType();
                    i3 = 1006;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getOptionsList();
                    ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) o1).setOptions(o0);
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                case 3:
                    return o1;
            }
        }
    }

    /** T()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    o1 = "a LITERAL or \'%\'";
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).expectNotNull(o0, o1);
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getType();
                    i2 = 37;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 1000;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                    o1 = api.ch.qos.logback.core.pattern.parser.Node.$allocate();
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getValue();
                    ((api.ch.qos.logback.core.pattern.parser.Node) o1).$init(i2, o0);
                    return o1;
                case 4:
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).getCurentToken();
                    o1 = "a FORMAT_MODIFIER, SIMPLE_KEYWORD or COMPOUND_KEYWORD";
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).expectNotNull(o0, o1);
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getType();
                    i2 = 1002;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) o0).getValue();
                    o0 = api.ch.qos.logback.core.pattern.FormatInfo.valueOf(o0);
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).advanceTokenPointer();
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).C();
                    ((api.ch.qos.logback.core.pattern.parser.FormattingNode) o1).setFormatInfo(o0);
                    block = 7; continue;
                case 6:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).C();
                case 7:
                    return o1;
            }
        }
    }

    /** advanceTokenPointer()V */
    public static void advanceTokenPointer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer;
        i0 = i0 + 1;
        ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer = i0;
        return;
    }

    /** compile(Lch/qos/logback/core/pattern/parser/Node;Ljava/util/Map;)Lch/qos/logback/core/pattern/Converter; */
    public static Object compile(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.parser.Compiler.$allocate();
        ((api.ch.qos.logback.core.pattern.parser.Compiler) o0).$init(arg1, arg2);
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
        arg1 = ((api.ch.qos.logback.core.pattern.parser.Compiler) o0).compile();
        return arg1;
    }

    /** expectNotNull(Lch/qos/logback/core/pattern/parser/Token;Ljava/lang/String;)V */
    public static void expectNotNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "All tokens consumed but was expecting ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCurentToken()Lch/qos/logback/core/pattern/parser/Token; */
    public static Object getCurentToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer;
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList;
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.pattern.parser.Token.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getNextToken()Lch/qos/logback/core/pattern/parser/Token; */
    public static Object getNextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer;
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).tokenList;
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer;
                    i2 = i1 + 1;
                    ((api.ch.qos.logback.core.pattern.parser.Parser) self).pointer = i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.pattern.parser.Token.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** parse()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object parse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.Parser) self).E();
        return o0;
    }
}
