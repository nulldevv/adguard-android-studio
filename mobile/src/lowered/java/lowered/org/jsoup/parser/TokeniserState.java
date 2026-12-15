package lowered.org.jsoup.parser;

/** TokeniserState.java (org.jsoup.parser.l) */
public abstract class TokeniserState {
    /** [Lorg/jsoup/parser/l; */
    public static Object[] $VALUES;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterAttributeName;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterAttributeValue_quoted;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterDoctypeName;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterDoctypePublicIdentifier;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterDoctypePublicKeyword;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterDoctypeSystemIdentifier;
    /** Lorg/jsoup/parser/l; */
    public static Object AfterDoctypeSystemKeyword;
    /** Lorg/jsoup/parser/l; */
    public static Object AttributeName;
    /** Lorg/jsoup/parser/l; */
    public static Object AttributeValue_doubleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object AttributeValue_singleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object AttributeValue_unquoted;
    /** Lorg/jsoup/parser/l; */
    public static Object BeforeAttributeName;
    /** Lorg/jsoup/parser/l; */
    public static Object BeforeAttributeValue;
    /** Lorg/jsoup/parser/l; */
    public static Object BeforeDoctypeName;
    /** Lorg/jsoup/parser/l; */
    public static Object BeforeDoctypePublicIdentifier;
    /** Lorg/jsoup/parser/l; */
    public static Object BeforeDoctypeSystemIdentifier;
    /** Lorg/jsoup/parser/l; */
    public static Object BetweenDoctypePublicAndSystemIdentifiers;
    /** Lorg/jsoup/parser/l; */
    public static Object BogusComment;
    /** Lorg/jsoup/parser/l; */
    public static Object BogusDoctype;
    /** Lorg/jsoup/parser/l; */
    public static Object CdataSection;
    /** Lorg/jsoup/parser/l; */
    public static Object CharacterReferenceInData;
    /** Lorg/jsoup/parser/l; */
    public static Object CharacterReferenceInRcdata;
    /** Lorg/jsoup/parser/l; */
    public static Object Comment;
    /** Lorg/jsoup/parser/l; */
    public static Object CommentEnd;
    /** Lorg/jsoup/parser/l; */
    public static Object CommentEndBang;
    /** Lorg/jsoup/parser/l; */
    public static Object CommentEndDash;
    /** Lorg/jsoup/parser/l; */
    public static Object CommentStart;
    /** Lorg/jsoup/parser/l; */
    public static Object CommentStartDash;
    /** Lorg/jsoup/parser/l; */
    public static Object Data;
    /** Lorg/jsoup/parser/l; */
    public static Object Doctype;
    /** Lorg/jsoup/parser/l; */
    public static Object DoctypeName;
    /** Lorg/jsoup/parser/l; */
    public static Object DoctypePublicIdentifier_doubleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object DoctypePublicIdentifier_singleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object DoctypeSystemIdentifier_doubleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object DoctypeSystemIdentifier_singleQuoted;
    /** Lorg/jsoup/parser/l; */
    public static Object EndTagOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object MarkupDeclarationOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object PLAINTEXT;
    /** Lorg/jsoup/parser/l; */
    public static Object RCDATAEndTagName;
    /** Lorg/jsoup/parser/l; */
    public static Object RCDATAEndTagOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object Rawtext;
    /** Lorg/jsoup/parser/l; */
    public static Object RawtextEndTagName;
    /** Lorg/jsoup/parser/l; */
    public static Object RawtextEndTagOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object RawtextLessthanSign;
    /** Lorg/jsoup/parser/l; */
    public static Object Rcdata;
    /** Lorg/jsoup/parser/l; */
    public static Object RcdataLessthanSign;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptData;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscapeEnd;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscapeStart;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscaped;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscapedDash;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscapedDashDash;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataDoubleEscapedLessthanSign;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEndTagName;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEndTagOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapeStart;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapeStartDash;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscaped;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapedDash;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapedDashDash;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapedEndTagName;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapedEndTagOpen;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataEscapedLessthanSign;
    /** Lorg/jsoup/parser/l; */
    public static Object ScriptDataLessthanSign;
    /** Lorg/jsoup/parser/l; */
    public static Object SelfClosingStartTag;
    /** Lorg/jsoup/parser/l; */
    public static Object TagName;
    /** Lorg/jsoup/parser/l; */
    public static Object TagOpen;
    /** [C */
    public static char[] attributeDoubleValueCharsSorted;
    /** [C */
    public static char[] attributeNameCharsSorted;
    /** [C */
    public static char[] attributeSingleValueCharsSorted;
    /** [C */
    public static char[] attributeValueUnquoted;
    public static final char eof = 65535;
    public static final char nullChar = 0;
    public static final char replacementChar = 65533;
    public static String replacementStr;

    /** read(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;)V */
    public abstract void read(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null, o64 = null, o65 = null, o66 = null, o67 = null, o68 = null;
        int i0 = 0, i2 = 0, i4 = 0, i6 = 0, i8 = 0, i10 = 0, i12 = 0, i14 = 0;
        o0 = api.org.jsoup.parser.TokeniserState$k.$allocate();
        o1 = "Data";
        i2 = 0;
        o2 = null;
        ((api.org.jsoup.parser.TokeniserState$k) o0).$init(o1, i2);
        api.org.jsoup.parser.TokeniserState.Data = o0;
        o1 = api.org.jsoup.parser.TokeniserState$v.$allocate();
        o3 = "CharacterReferenceInData";
        i4 = 1;
        ((api.org.jsoup.parser.TokeniserState$v) o1).$init(o3, i4);
        api.org.jsoup.parser.TokeniserState.CharacterReferenceInData = o1;
        o3 = api.org.jsoup.parser.TokeniserState$G.$allocate();
        o5 = "Rcdata";
        i6 = 2;
        ((api.org.jsoup.parser.TokeniserState$G) o3).$init(o5, i6);
        api.org.jsoup.parser.TokeniserState.Rcdata = o3;
        o5 = api.org.jsoup.parser.TokeniserState$R.$allocate();
        o7 = "CharacterReferenceInRcdata";
        i8 = 3;
        ((api.org.jsoup.parser.TokeniserState$R) o5).$init(o7, i8);
        api.org.jsoup.parser.TokeniserState.CharacterReferenceInRcdata = o5;
        o7 = api.org.jsoup.parser.TokeniserState$c0.$allocate();
        o9 = "Rawtext";
        i10 = 4;
        ((api.org.jsoup.parser.TokeniserState$c0) o7).$init(o9, i10);
        api.org.jsoup.parser.TokeniserState.Rawtext = o7;
        o9 = api.org.jsoup.parser.TokeniserState$l0.$allocate();
        o11 = "ScriptData";
        i12 = 5;
        ((api.org.jsoup.parser.TokeniserState$l0) o9).$init(o11, i12);
        api.org.jsoup.parser.TokeniserState.ScriptData = o9;
        o11 = api.org.jsoup.parser.TokeniserState$m0.$allocate();
        o13 = "PLAINTEXT";
        i14 = 6;
        ((api.org.jsoup.parser.TokeniserState$m0) o11).$init(o13, i14);
        api.org.jsoup.parser.TokeniserState.PLAINTEXT = o11;
        o13 = api.org.jsoup.parser.TokeniserState$n0.$allocate();
        o15 = "TagOpen";
        i14 = 7;
        ((api.org.jsoup.parser.TokeniserState$n0) o13).$init(o15, i14);
        api.org.jsoup.parser.TokeniserState.TagOpen = o13;
        o15 = api.org.jsoup.parser.TokeniserState$o0.$allocate();
        o14 = "EndTagOpen";
        i12 = 8;
        ((api.org.jsoup.parser.TokeniserState$o0) o15).$init(o14, i12);
        api.org.jsoup.parser.TokeniserState.EndTagOpen = o15;
        o14 = api.org.jsoup.parser.TokeniserState$a.$allocate();
        o12 = "TagName";
        i10 = 9;
        ((api.org.jsoup.parser.TokeniserState$a) o14).$init(o12, i10);
        api.org.jsoup.parser.TokeniserState.TagName = o14;
        o12 = api.org.jsoup.parser.TokeniserState$b.$allocate();
        o10 = "RcdataLessthanSign";
        i8 = 10;
        ((api.org.jsoup.parser.TokeniserState$b) o12).$init(o10, i8);
        api.org.jsoup.parser.TokeniserState.RcdataLessthanSign = o12;
        o10 = api.org.jsoup.parser.TokeniserState$c.$allocate();
        o8 = "RCDATAEndTagOpen";
        i6 = 11;
        ((api.org.jsoup.parser.TokeniserState$c) o10).$init(o8, i6);
        api.org.jsoup.parser.TokeniserState.RCDATAEndTagOpen = o10;
        o8 = api.org.jsoup.parser.TokeniserState$d.$allocate();
        o6 = "RCDATAEndTagName";
        i4 = 12;
        ((api.org.jsoup.parser.TokeniserState$d) o8).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.RCDATAEndTagName = o8;
        o6 = api.org.jsoup.parser.TokeniserState$e.$allocate();
        o4 = "RawtextLessthanSign";
        i2 = 13;
        ((api.org.jsoup.parser.TokeniserState$e) o6).$init(o4, i2);
        api.org.jsoup.parser.TokeniserState.RawtextLessthanSign = o6;
        o4 = api.org.jsoup.parser.TokeniserState$f.$allocate();
        o2 = "RawtextEndTagOpen";
        o16 = o6;
        i6 = 14;
        ((api.org.jsoup.parser.TokeniserState$f) o4).$init(o2, i6);
        api.org.jsoup.parser.TokeniserState.RawtextEndTagOpen = o4;
        o2 = api.org.jsoup.parser.TokeniserState$g.$allocate();
        o6 = "RawtextEndTagName";
        o17 = o4;
        i4 = 15;
        ((api.org.jsoup.parser.TokeniserState$g) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.RawtextEndTagName = o2;
        o4 = api.org.jsoup.parser.TokeniserState$h.$allocate();
        o6 = "ScriptDataLessthanSign";
        o18 = o2;
        i2 = 16;
        ((api.org.jsoup.parser.TokeniserState$h) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataLessthanSign = o4;
        o2 = api.org.jsoup.parser.TokeniserState$i.$allocate();
        o6 = "ScriptDataEndTagOpen";
        o19 = o4;
        i4 = 17;
        ((api.org.jsoup.parser.TokeniserState$i) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataEndTagOpen = o2;
        o4 = api.org.jsoup.parser.TokeniserState$j.$allocate();
        o6 = "ScriptDataEndTagName";
        o20 = o2;
        i2 = 18;
        ((api.org.jsoup.parser.TokeniserState$j) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataEndTagName = o4;
        o2 = api.org.jsoup.parser.TokeniserState$l.$allocate();
        o6 = "ScriptDataEscapeStart";
        o21 = o4;
        i4 = 19;
        ((api.org.jsoup.parser.TokeniserState$l) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapeStart = o2;
        o4 = api.org.jsoup.parser.TokeniserState$m.$allocate();
        o6 = "ScriptDataEscapeStartDash";
        o22 = o2;
        i2 = 20;
        ((api.org.jsoup.parser.TokeniserState$m) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapeStartDash = o4;
        o2 = api.org.jsoup.parser.TokeniserState$n.$allocate();
        o6 = "ScriptDataEscaped";
        o23 = o4;
        i4 = 21;
        ((api.org.jsoup.parser.TokeniserState$n) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscaped = o2;
        o4 = api.org.jsoup.parser.TokeniserState$o.$allocate();
        o6 = "ScriptDataEscapedDash";
        o24 = o2;
        i2 = 22;
        ((api.org.jsoup.parser.TokeniserState$o) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapedDash = o4;
        o2 = api.org.jsoup.parser.TokeniserState$p.$allocate();
        o6 = "ScriptDataEscapedDashDash";
        o25 = o4;
        i4 = 23;
        ((api.org.jsoup.parser.TokeniserState$p) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapedDashDash = o2;
        o4 = api.org.jsoup.parser.TokeniserState$q.$allocate();
        o6 = "ScriptDataEscapedLessthanSign";
        o26 = o2;
        i2 = 24;
        ((api.org.jsoup.parser.TokeniserState$q) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapedLessthanSign = o4;
        o2 = api.org.jsoup.parser.TokeniserState$r.$allocate();
        o6 = "ScriptDataEscapedEndTagOpen";
        o27 = o4;
        i4 = 25;
        ((api.org.jsoup.parser.TokeniserState$r) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapedEndTagOpen = o2;
        o4 = api.org.jsoup.parser.TokeniserState$s.$allocate();
        o6 = "ScriptDataEscapedEndTagName";
        o28 = o2;
        i2 = 26;
        ((api.org.jsoup.parser.TokeniserState$s) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataEscapedEndTagName = o4;
        o2 = api.org.jsoup.parser.TokeniserState$t.$allocate();
        o6 = "ScriptDataDoubleEscapeStart";
        o29 = o4;
        i4 = 27;
        ((api.org.jsoup.parser.TokeniserState$t) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapeStart = o2;
        o4 = api.org.jsoup.parser.TokeniserState$u.$allocate();
        o6 = "ScriptDataDoubleEscaped";
        o30 = o2;
        i2 = 28;
        ((api.org.jsoup.parser.TokeniserState$u) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscaped = o4;
        o2 = api.org.jsoup.parser.TokeniserState$w.$allocate();
        o6 = "ScriptDataDoubleEscapedDash";
        o31 = o4;
        i4 = 29;
        ((api.org.jsoup.parser.TokeniserState$w) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapedDash = o2;
        o4 = api.org.jsoup.parser.TokeniserState$x.$allocate();
        o6 = "ScriptDataDoubleEscapedDashDash";
        o32 = o2;
        i2 = 30;
        ((api.org.jsoup.parser.TokeniserState$x) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapedDashDash = o4;
        o2 = api.org.jsoup.parser.TokeniserState$y.$allocate();
        o6 = "ScriptDataDoubleEscapedLessthanSign";
        o33 = o4;
        i4 = 31;
        ((api.org.jsoup.parser.TokeniserState$y) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapedLessthanSign = o2;
        o4 = api.org.jsoup.parser.TokeniserState$z.$allocate();
        o6 = "ScriptDataDoubleEscapeEnd";
        o34 = o2;
        i2 = 32;
        ((api.org.jsoup.parser.TokeniserState$z) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.ScriptDataDoubleEscapeEnd = o4;
        o6 = api.org.jsoup.parser.TokeniserState$A.$allocate();
        o2 = "BeforeAttributeName";
        o35 = o4;
        i4 = 33;
        ((api.org.jsoup.parser.TokeniserState$A) o6).$init(o2, i4);
        api.org.jsoup.parser.TokeniserState.BeforeAttributeName = o6;
        o2 = api.org.jsoup.parser.TokeniserState$B.$allocate();
        o4 = "AttributeName";
        o36 = o6;
        i6 = 34;
        ((api.org.jsoup.parser.TokeniserState$B) o2).$init(o4, i6);
        api.org.jsoup.parser.TokeniserState.AttributeName = o2;
        o4 = api.org.jsoup.parser.TokeniserState$C.$allocate();
        o6 = "AfterAttributeName";
        o37 = o2;
        i2 = 35;
        ((api.org.jsoup.parser.TokeniserState$C) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.AfterAttributeName = o4;
        o2 = api.org.jsoup.parser.TokeniserState$D.$allocate();
        o6 = "BeforeAttributeValue";
        o38 = o4;
        i4 = 36;
        ((api.org.jsoup.parser.TokeniserState$D) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.BeforeAttributeValue = o2;
        o4 = api.org.jsoup.parser.TokeniserState$E.$allocate();
        o6 = "AttributeValue_doubleQuoted";
        o39 = o2;
        i2 = 37;
        ((api.org.jsoup.parser.TokeniserState$E) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.AttributeValue_doubleQuoted = o4;
        o2 = api.org.jsoup.parser.TokeniserState$F.$allocate();
        o6 = "AttributeValue_singleQuoted";
        o40 = o4;
        i4 = 38;
        ((api.org.jsoup.parser.TokeniserState$F) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.AttributeValue_singleQuoted = o2;
        o6 = api.org.jsoup.parser.TokeniserState$H.$allocate();
        o4 = "AttributeValue_unquoted";
        o41 = o2;
        i2 = 39;
        ((api.org.jsoup.parser.TokeniserState$H) o6).$init(o4, i2);
        api.org.jsoup.parser.TokeniserState.AttributeValue_unquoted = o6;
        o4 = api.org.jsoup.parser.TokeniserState$I.$allocate();
        o2 = "AfterAttributeValue_quoted";
        o42 = o6;
        i6 = 40;
        ((api.org.jsoup.parser.TokeniserState$I) o4).$init(o2, i6);
        api.org.jsoup.parser.TokeniserState.AfterAttributeValue_quoted = o4;
        o2 = api.org.jsoup.parser.TokeniserState$J.$allocate();
        o6 = "SelfClosingStartTag";
        o43 = o4;
        i4 = 41;
        ((api.org.jsoup.parser.TokeniserState$J) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.SelfClosingStartTag = o2;
        o4 = api.org.jsoup.parser.TokeniserState$K.$allocate();
        o6 = "BogusComment";
        o44 = o2;
        i2 = 42;
        ((api.org.jsoup.parser.TokeniserState$K) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.BogusComment = o4;
        o2 = api.org.jsoup.parser.TokeniserState$L.$allocate();
        o6 = "MarkupDeclarationOpen";
        o45 = o4;
        i4 = 43;
        ((api.org.jsoup.parser.TokeniserState$L) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.MarkupDeclarationOpen = o2;
        o4 = api.org.jsoup.parser.TokeniserState$M.$allocate();
        o6 = "CommentStart";
        o46 = o2;
        i2 = 44;
        ((api.org.jsoup.parser.TokeniserState$M) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.CommentStart = o4;
        o2 = api.org.jsoup.parser.TokeniserState$N.$allocate();
        o6 = "CommentStartDash";
        o47 = o4;
        i4 = 45;
        ((api.org.jsoup.parser.TokeniserState$N) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.CommentStartDash = o2;
        o4 = api.org.jsoup.parser.TokeniserState$O.$allocate();
        o6 = "Comment";
        o48 = o2;
        i2 = 46;
        ((api.org.jsoup.parser.TokeniserState$O) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.Comment = o4;
        o2 = api.org.jsoup.parser.TokeniserState$P.$allocate();
        o6 = "CommentEndDash";
        o49 = o4;
        i4 = 47;
        ((api.org.jsoup.parser.TokeniserState$P) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.CommentEndDash = o2;
        o6 = api.org.jsoup.parser.TokeniserState$Q.$allocate();
        o4 = "CommentEnd";
        o50 = o2;
        i2 = 48;
        ((api.org.jsoup.parser.TokeniserState$Q) o6).$init(o4, i2);
        api.org.jsoup.parser.TokeniserState.CommentEnd = o6;
        o2 = api.org.jsoup.parser.TokeniserState$S.$allocate();
        o4 = "CommentEndBang";
        o51 = o6;
        i6 = 49;
        ((api.org.jsoup.parser.TokeniserState$S) o2).$init(o4, i6);
        api.org.jsoup.parser.TokeniserState.CommentEndBang = o2;
        o4 = api.org.jsoup.parser.TokeniserState$T.$allocate();
        o6 = "Doctype";
        o52 = o2;
        i2 = 50;
        ((api.org.jsoup.parser.TokeniserState$T) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.Doctype = o4;
        o2 = api.org.jsoup.parser.TokeniserState$U.$allocate();
        o6 = "BeforeDoctypeName";
        o53 = o4;
        i4 = 51;
        ((api.org.jsoup.parser.TokeniserState$U) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.BeforeDoctypeName = o2;
        o4 = api.org.jsoup.parser.TokeniserState$V.$allocate();
        o6 = "DoctypeName";
        o54 = o2;
        i2 = 52;
        ((api.org.jsoup.parser.TokeniserState$V) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.DoctypeName = o4;
        o2 = api.org.jsoup.parser.TokeniserState$W.$allocate();
        o6 = "AfterDoctypeName";
        o55 = o4;
        i4 = 53;
        ((api.org.jsoup.parser.TokeniserState$W) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.AfterDoctypeName = o2;
        o4 = api.org.jsoup.parser.TokeniserState$X.$allocate();
        o6 = "AfterDoctypePublicKeyword";
        o56 = o2;
        i2 = 54;
        ((api.org.jsoup.parser.TokeniserState$X) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.AfterDoctypePublicKeyword = o4;
        o2 = api.org.jsoup.parser.TokeniserState$Y.$allocate();
        o6 = "BeforeDoctypePublicIdentifier";
        o57 = o4;
        i4 = 55;
        ((api.org.jsoup.parser.TokeniserState$Y) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.BeforeDoctypePublicIdentifier = o2;
        o4 = api.org.jsoup.parser.TokeniserState$Z.$allocate();
        o6 = "DoctypePublicIdentifier_doubleQuoted";
        o58 = o2;
        i2 = 56;
        ((api.org.jsoup.parser.TokeniserState$Z) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.DoctypePublicIdentifier_doubleQuoted = o4;
        o2 = api.org.jsoup.parser.TokeniserState$a0.$allocate();
        o6 = "DoctypePublicIdentifier_singleQuoted";
        o59 = o4;
        i4 = 57;
        ((api.org.jsoup.parser.TokeniserState$a0) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.DoctypePublicIdentifier_singleQuoted = o2;
        o4 = api.org.jsoup.parser.TokeniserState$b0.$allocate();
        o6 = "AfterDoctypePublicIdentifier";
        o60 = o2;
        i2 = 58;
        ((api.org.jsoup.parser.TokeniserState$b0) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.AfterDoctypePublicIdentifier = o4;
        o2 = api.org.jsoup.parser.TokeniserState$d0.$allocate();
        o6 = "BetweenDoctypePublicAndSystemIdentifiers";
        o61 = o4;
        i4 = 59;
        ((api.org.jsoup.parser.TokeniserState$d0) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.BetweenDoctypePublicAndSystemIdentifiers = o2;
        o4 = api.org.jsoup.parser.TokeniserState$e0.$allocate();
        o6 = "AfterDoctypeSystemKeyword";
        o62 = o2;
        i2 = 60;
        ((api.org.jsoup.parser.TokeniserState$e0) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.AfterDoctypeSystemKeyword = o4;
        o6 = api.org.jsoup.parser.TokeniserState$f0.$allocate();
        o2 = "BeforeDoctypeSystemIdentifier";
        o63 = o4;
        i4 = 61;
        ((api.org.jsoup.parser.TokeniserState$f0) o6).$init(o2, i4);
        api.org.jsoup.parser.TokeniserState.BeforeDoctypeSystemIdentifier = o6;
        o2 = api.org.jsoup.parser.TokeniserState$g0.$allocate();
        o4 = "DoctypeSystemIdentifier_doubleQuoted";
        o64 = o6;
        i6 = 62;
        ((api.org.jsoup.parser.TokeniserState$g0) o2).$init(o4, i6);
        api.org.jsoup.parser.TokeniserState.DoctypeSystemIdentifier_doubleQuoted = o2;
        o4 = api.org.jsoup.parser.TokeniserState$h0.$allocate();
        o6 = "DoctypeSystemIdentifier_singleQuoted";
        o65 = o2;
        i2 = 63;
        ((api.org.jsoup.parser.TokeniserState$h0) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.DoctypeSystemIdentifier_singleQuoted = o4;
        o2 = api.org.jsoup.parser.TokeniserState$i0.$allocate();
        o6 = "AfterDoctypeSystemIdentifier";
        o66 = o4;
        i4 = 64;
        ((api.org.jsoup.parser.TokeniserState$i0) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.AfterDoctypeSystemIdentifier = o2;
        o4 = api.org.jsoup.parser.TokeniserState$j0.$allocate();
        o6 = "BogusDoctype";
        o67 = o2;
        i2 = 65;
        ((api.org.jsoup.parser.TokeniserState$j0) o4).$init(o6, i2);
        api.org.jsoup.parser.TokeniserState.BogusDoctype = o4;
        o2 = api.org.jsoup.parser.TokeniserState$k0.$allocate();
        o6 = "CdataSection";
        o68 = o4;
        i4 = 66;
        ((api.org.jsoup.parser.TokeniserState$k0) o2).$init(o6, i4);
        api.org.jsoup.parser.TokeniserState.CdataSection = o2;
        i4 = 67;
        o4 = new api.org.jsoup.parser.TokeniserState[i4];
        i6 = 0;
        o6 = null;
        ((Object[]) o4)[i6] = o0;
        i0 = 1;
        ((Object[]) o4)[i0] = o1;
        i0 = 2;
        ((Object[]) o4)[i0] = o3;
        i0 = 3;
        ((Object[]) o4)[i0] = o5;
        i0 = 4;
        ((Object[]) o4)[i0] = o7;
        i0 = 5;
        ((Object[]) o4)[i0] = o9;
        i0 = 6;
        ((Object[]) o4)[i0] = o11;
        i0 = 7;
        ((Object[]) o4)[i0] = o13;
        i0 = 8;
        ((Object[]) o4)[i0] = o15;
        i0 = 9;
        ((Object[]) o4)[i0] = o14;
        i0 = 10;
        ((Object[]) o4)[i0] = o12;
        i0 = 11;
        ((Object[]) o4)[i0] = o10;
        i0 = 12;
        ((Object[]) o4)[i0] = o8;
        i0 = 13;
        ((Object[]) o4)[i0] = o16;
        i0 = 14;
        ((Object[]) o4)[i0] = o17;
        i0 = 15;
        ((Object[]) o4)[i0] = o18;
        i0 = 16;
        ((Object[]) o4)[i0] = o19;
        i0 = 17;
        ((Object[]) o4)[i0] = o20;
        i0 = 18;
        ((Object[]) o4)[i0] = o21;
        i0 = 19;
        ((Object[]) o4)[i0] = o22;
        i0 = 20;
        ((Object[]) o4)[i0] = o23;
        i0 = 21;
        ((Object[]) o4)[i0] = o24;
        i0 = 22;
        ((Object[]) o4)[i0] = o25;
        i0 = 23;
        ((Object[]) o4)[i0] = o26;
        i0 = 24;
        ((Object[]) o4)[i0] = o27;
        i0 = 25;
        ((Object[]) o4)[i0] = o28;
        i0 = 26;
        ((Object[]) o4)[i0] = o29;
        i0 = 27;
        ((Object[]) o4)[i0] = o30;
        i0 = 28;
        ((Object[]) o4)[i0] = o31;
        i0 = 29;
        ((Object[]) o4)[i0] = o32;
        i0 = 30;
        ((Object[]) o4)[i0] = o33;
        i0 = 31;
        ((Object[]) o4)[i0] = o34;
        i0 = 32;
        ((Object[]) o4)[i0] = o35;
        i0 = 33;
        ((Object[]) o4)[i0] = o36;
        i0 = 34;
        ((Object[]) o4)[i0] = o37;
        i0 = 35;
        ((Object[]) o4)[i0] = o38;
        i0 = 36;
        ((Object[]) o4)[i0] = o39;
        i0 = 37;
        ((Object[]) o4)[i0] = o40;
        i0 = 38;
        ((Object[]) o4)[i0] = o41;
        i0 = 39;
        ((Object[]) o4)[i0] = o42;
        i0 = 40;
        ((Object[]) o4)[i0] = o43;
        i0 = 41;
        ((Object[]) o4)[i0] = o44;
        i0 = 42;
        ((Object[]) o4)[i0] = o45;
        i0 = 43;
        ((Object[]) o4)[i0] = o46;
        i0 = 44;
        ((Object[]) o4)[i0] = o47;
        i0 = 45;
        ((Object[]) o4)[i0] = o48;
        i0 = 46;
        ((Object[]) o4)[i0] = o49;
        i0 = 47;
        ((Object[]) o4)[i0] = o50;
        i0 = 48;
        ((Object[]) o4)[i0] = o51;
        i0 = 49;
        ((Object[]) o4)[i0] = o52;
        i0 = 50;
        ((Object[]) o4)[i0] = o53;
        i0 = 51;
        ((Object[]) o4)[i0] = o54;
        i0 = 52;
        ((Object[]) o4)[i0] = o55;
        i0 = 53;
        ((Object[]) o4)[i0] = o56;
        i0 = 54;
        ((Object[]) o4)[i0] = o57;
        i0 = 55;
        ((Object[]) o4)[i0] = o58;
        i0 = 56;
        ((Object[]) o4)[i0] = o59;
        i0 = 57;
        ((Object[]) o4)[i0] = o60;
        i0 = 58;
        ((Object[]) o4)[i0] = o61;
        i0 = 59;
        ((Object[]) o4)[i0] = o62;
        i0 = 60;
        ((Object[]) o4)[i0] = o63;
        i0 = 61;
        ((Object[]) o4)[i0] = o64;
        i0 = 62;
        ((Object[]) o4)[i0] = o65;
        i0 = 63;
        ((Object[]) o4)[i0] = o66;
        i0 = 64;
        ((Object[]) o4)[i0] = o67;
        i0 = 65;
        ((Object[]) o4)[i0] = o68;
        i0 = 66;
        ((Object[]) o4)[i0] = o2;
        api.org.jsoup.parser.TokeniserState.$VALUES = o4;
        i0 = 3;
        o1 = new char[i0];
        ((char[]) o1)[0] = (char) 0;
        ((char[]) o1)[1] = (char) 38;
        ((char[]) o1)[2] = (char) 39;
        api.org.jsoup.parser.TokeniserState.attributeSingleValueCharsSorted = o1;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 0;
        ((char[]) o0)[1] = (char) 34;
        ((char[]) o0)[2] = (char) 38;
        api.org.jsoup.parser.TokeniserState.attributeDoubleValueCharsSorted = o0;
        i0 = 12;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 0;
        ((char[]) o0)[1] = (char) 9;
        ((char[]) o0)[2] = (char) 10;
        ((char[]) o0)[3] = (char) 12;
        ((char[]) o0)[4] = (char) 13;
        ((char[]) o0)[5] = (char) 32;
        ((char[]) o0)[6] = (char) 34;
        ((char[]) o0)[7] = (char) 39;
        ((char[]) o0)[8] = (char) 47;
        ((char[]) o0)[9] = (char) 60;
        ((char[]) o0)[10] = (char) 61;
        ((char[]) o0)[11] = (char) 62;
        api.org.jsoup.parser.TokeniserState.attributeNameCharsSorted = o0;
        i0 = 13;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 0;
        ((char[]) o0)[1] = (char) 9;
        ((char[]) o0)[2] = (char) 10;
        ((char[]) o0)[3] = (char) 12;
        ((char[]) o0)[4] = (char) 13;
        ((char[]) o0)[5] = (char) 32;
        ((char[]) o0)[6] = (char) 34;
        ((char[]) o0)[7] = (char) 38;
        ((char[]) o0)[8] = (char) 39;
        ((char[]) o0)[9] = (char) 60;
        ((char[]) o0)[10] = (char) 61;
        ((char[]) o0)[11] = (char) 62;
        ((char[]) o0)[12] = (char) 96;
        api.org.jsoup.parser.TokeniserState.attributeValueUnquoted = o0;
        i0 = 65533;
        o0 = api.java.lang.String.valueOf$2(i0);
        api.org.jsoup.parser.TokeniserState.replacementStr = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILorg/jsoup/parser/l$k;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.org.jsoup.parser.TokeniserState) self).$init(arg1, arg2);
        return;
    }

    /** access$100(Lorg/jsoup/parser/k;Lorg/jsoup/parser/l;)V */
    public static void access$100(Object arg1, Object arg2) throws Throwable {
        api.org.jsoup.parser.TokeniserState.readCharRef(arg1, arg2);
        return;
    }

    /** access$200(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void access$200(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.org.jsoup.parser.TokeniserState.readRawData(arg1, arg2, arg3, arg4);
        return;
    }

    /** access$300()Ljava/lang/String; */
    public static Object access$300() throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.TokeniserState.replacementStr;
        return o0;
    }

    /** access$400(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void access$400(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.org.jsoup.parser.TokeniserState.readEndTag(arg1, arg2, arg3, arg4);
        return;
    }

    /** access$500(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;)V */
    public static void access$500(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.org.jsoup.parser.TokeniserState.handleDataEndTag(arg1, arg2, arg3);
        return;
    }

    /** access$600(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void access$600(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.org.jsoup.parser.TokeniserState.handleDataDoubleEscapeTag(arg1, arg2, arg3, arg4);
        return;
    }

    /** handleDataDoubleEscapeTag(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void handleDataDoubleEscapeTag(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.org.jsoup.parser.CharacterReader) arg2).i();
                    arg3 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    return;
                case 2:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i1 = 9;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 10;
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    i1 = 12;
                    if (i0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 13;
                    if (i0 == i1) { block = 10; continue; }
                case 6:
                    i1 = 32;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 47;
                    if (i0 == i1) { block = 10; continue; }
                case 8:
                    i1 = 62;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    ((api.org.jsoup.parser.CharacterReader) arg2).K();
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg4);
                    block = 14; continue;
                case 10:
                    arg2 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    o1 = "script";
                    iA1 = ((api.java.lang.String) arg2).$equals(o1);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg3);
                    block = 13; continue;
                case 12:
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg4);
                case 13:
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(i0);
                case 14:
                    return;
            }
        }
    }

    /** handleDataEndTag(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;)V */
    public static void handleDataEndTag(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.org.jsoup.parser.CharacterReader) arg2).i();
                    arg3 = ((api.org.jsoup.parser.Tokeniser) arg1).i;
                    ((api.org.jsoup.parser.Token$i) arg3).v(arg2);
                    arg1 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    i0 = ((api.org.jsoup.parser.Tokeniser) arg1).t();
                    if (i0 == 0) { block = 15; continue; }
                case 3:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).t();
                    if (i0 != 0) { block = 15; continue; }
                case 4:
                    iA1 = ((api.org.jsoup.parser.CharacterReader) arg2).e();
                    i0 = 9;
                    if (iA1 == i0) { block = 14; continue; }
                case 5:
                    i0 = 10;
                    if (iA1 == i0) { block = 14; continue; }
                case 6:
                    i0 = 12;
                    if (iA1 == i0) { block = 14; continue; }
                case 7:
                    i0 = 13;
                    if (iA1 == i0) { block = 14; continue; }
                case 8:
                    i0 = 32;
                    if (iA1 == i0) { block = 14; continue; }
                case 9:
                    i0 = 47;
                    if (iA1 == i0) { block = 13; continue; }
                case 10:
                    i0 = 62;
                    if (iA1 == i0) { block = 12; continue; }
                case 11:
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    block = 15; continue;
                case 12:
                    ((api.org.jsoup.parser.Tokeniser) arg1).p();
                    arg2 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 16; continue;
                case 13:
                    arg2 = api.org.jsoup.parser.TokeniserState.SelfClosingStartTag;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 16; continue;
                case 14:
                    arg2 = api.org.jsoup.parser.TokeniserState.BeforeAttributeName;
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    block = 16; continue;
                case 15:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "</";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).h;
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg3);
                case 16:
                    return;
            }
        }
    }

    /** readCharRef(Lorg/jsoup/parser/k;Lorg/jsoup/parser/l;)V */
    public static void readCharRef(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.org.jsoup.parser.Tokeniser) arg1).d(o0, i1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 38;
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(i0);
                    block = 3; continue;
                case 2:
                    ((api.org.jsoup.parser.Tokeniser) arg1).m(o0);
                case 3:
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg2);
                    return;
            }
        }
    }

    /** readEndTag(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void readEndTag(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.org.jsoup.parser.CharacterReader) arg2).E();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                    ((api.org.jsoup.parser.Tokeniser) arg1).h(iA1);
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg3);
                    block = 3; continue;
                case 2:
                    arg2 = "</";
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    ((api.org.jsoup.parser.Tokeniser) arg1).v(arg4);
                case 3:
                    return;
            }
        }
    }

    /** readRawData(Lorg/jsoup/parser/k;Lorg/jsoup/parser/a;Lorg/jsoup/parser/l;Lorg/jsoup/parser/l;)V */
    public static void readRawData(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.CharacterReader) arg2).s();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    iA2 = 60;
                    if (i0 == iA2) { block = 5; continue; }
                case 2:
                    iA2 = 65535;
                    if (i0 == iA2) { block = 4; continue; }
                case 3:
                    arg2 = ((api.org.jsoup.parser.CharacterReader) arg2).k();
                    ((api.org.jsoup.parser.Tokeniser) arg1).k(arg2);
                    block = 7; continue;
                case 4:
                    arg2 = api.org.jsoup.parser.Token$f.$allocate();
                    ((api.org.jsoup.parser.Token$f) arg2).$init();
                    ((api.org.jsoup.parser.Tokeniser) arg1).l(arg2);
                    block = 7; continue;
                case 5:
                    ((api.org.jsoup.parser.Tokeniser) arg1).a(arg4);
                    block = 7; continue;
                case 6:
                    ((api.org.jsoup.parser.Tokeniser) arg1).s(arg3);
                    ((api.org.jsoup.parser.CharacterReader) arg2).a();
                    iA1 = 65533;
                    ((api.org.jsoup.parser.Tokeniser) arg1).j(iA1);
                case 7:
                    return;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lorg/jsoup/parser/l; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.TokeniserState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.TokeniserState.class);
        return arg1;
    }

    /** values()[Lorg/jsoup/parser/l; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.TokeniserState.$VALUES;
        o0 = ((api.arrays.api_org_jsoup_parser_l$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.org.jsoup.parser.TokeniserState[].class);
        return o0;
    }
}
