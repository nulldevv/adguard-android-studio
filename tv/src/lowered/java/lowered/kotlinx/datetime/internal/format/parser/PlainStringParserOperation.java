package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.PlainStringParserOperation */
public final class PlainStringParserOperation {
    public String string;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string = arg1;
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 6; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i0 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i0);
                    i0 = i0 ^ 1;
                    o1 = "String \'";
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + -1;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i0 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\' ends with a digit";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\' starts with a digit";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Empty string is not allowed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** consume-FANa98k(Ljava/lang/Object;Ljava/lang/CharSequence;I)Ljava/lang/Object; */
    public static Object consume$u002dFANa98k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "input";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
                    iA1 = ((api.java.lang.String) arg1).length();
                    iA1 = iA1 + arg3;
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                    if (iA1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg2 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$1) arg2).$init(self);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Error$u002dRg3Co2E(arg3, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= iA1) { block = 7; continue; }
                case 4:
                    i1 = arg3 + i0;
                    i1 = ((api.java.lang.CharSequence) arg2).charAt(i1);
                    o2 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
                    i2 = ((api.java.lang.String) o2).charAt(i0);
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o1 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$2.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$2) o1).$init(self, arg2, arg3, i0);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Error$u002dRg3Co2E(arg3, o1);
                    return arg1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
                    iA2 = ((api.java.lang.String) arg2).length();
                    arg3 = arg3 + iA2;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg3);
                    return arg1;
            }
        }
    }

    /** getString()Ljava/lang/String; */
    public static Object getString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 39;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) self).string;
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
