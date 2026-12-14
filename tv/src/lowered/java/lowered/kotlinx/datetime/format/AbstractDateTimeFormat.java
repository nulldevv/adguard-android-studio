package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.AbstractDateTimeFormat */
public abstract class AbstractDateTimeFormat {

    /** getActualFormat()Lkotlinx/datetime/internal/format/CachedFormatStructure; */
    public abstract Object getActualFormat();

    /** getEmptyIntermediate()Lkotlinx/datetime/internal/format/parser/Copyable; */
    public abstract Object getEmptyIntermediate();

    /** intermediateFromValue(Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/Copyable; */
    public abstract Object intermediateFromValue(Object arg1);

    /** valueFromIntermediate(Lkotlinx/datetime/internal/format/parser/Copyable;)Ljava/lang/Object; */
    public abstract Object valueFromIntermediate(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).$init();
        return;
    }

    /** format(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object format(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o0 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getActualFormat();
        o0 = ((api.kotlinx.datetime.internal.format.CachedFormatStructure) o0).formatter();
        o1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).intermediateFromValue(arg1);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o2 = o6;
        api.kotlinx.datetime.internal.format.formatter.FormatterStructure$DefaultImpls.format$default(o0, o1, o2, i3, i4, o5);
        arg1 = ((api.java.lang.StringBuilder) o6).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** formatTo(Ljava/lang/Appendable;Ljava/lang/Object;)Ljava/lang/Appendable; */
    public static Object formatTo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "appendable";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getActualFormat();
        o1 = ((api.kotlinx.datetime.internal.format.CachedFormatStructure) o0).formatter();
        o2 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).intermediateFromValue(arg2);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o3 = arg1;
        api.kotlinx.datetime.internal.format.formatter.FormatterStructure$DefaultImpls.format$default(o1, o2, o3, i4, i5, o6);
        return arg1;
    }

    /** parse(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public static Object parse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getActualFormat();
                        o0 = ((api.kotlinx.datetime.internal.format.CachedFormatStructure) o0).parser();
                        o1 = api.kotlinx.datetime.internal.format.parser.Parser.constructor$u002dimpl(o0);
                        o3 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getEmptyIntermediate();
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = arg1;
                        o0 = api.kotlinx.datetime.internal.format.parser.Parser.match$u002dimpl$default(o1, o2, o3, i4, i5, o6);
                    } catch (caught.api.kotlinx.datetime.internal.format.parser.ParseException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).valueFromIntermediate(o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    o1 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o2 = ((api.java.lang.Throwable) o0).getMessage();
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The value parsed from \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = "\' is invalid";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 7; continue;
                case 6:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " (when parsing \'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = "\')";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 7:
                    ((api.kotlinx.datetime.DateTimeFormatException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 8:
                    o0 = caughtError;
                    o1 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to parse value from \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    iA1 = 39;
                    ((api.java.lang.StringBuilder) o2).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** parseOrNull(Ljava/lang/CharSequence;)Ljava/lang/Object; */
    public static Object parseOrNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getActualFormat();
                    o0 = ((api.kotlinx.datetime.internal.format.CachedFormatStructure) o0).parser();
                    o1 = api.kotlinx.datetime.internal.format.parser.Parser.constructor$u002dimpl(o0);
                    o3 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).getEmptyIntermediate();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    arg1 = api.kotlinx.datetime.internal.format.parser.Parser.matchOrNull$u002dimpl$default(o1, o2, o3, i4, i5, o6);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).valueFromIntermediateOrNull(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** valueFromIntermediateOrNull(Lkotlinx/datetime/internal/format/parser/Copyable;)Ljava/lang/Object; */
    public static Object valueFromIntermediateOrNull(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intermediate";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormat) self).valueFromIntermediate(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
