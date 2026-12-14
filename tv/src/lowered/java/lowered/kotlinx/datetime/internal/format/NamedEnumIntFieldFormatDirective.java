package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective */
public final class NamedEnumIntFieldFormatDirective {
    /** Lkotlinx/datetime/internal/format/FieldSpec; */
    public Object field;
    /** Ljava/util/Map; */
    public Object mapping;
    public String name;
    /** Ljava/util/Map; */
    public Object reverseMapping;

    /** <init>(Lkotlinx/datetime/internal/format/FieldSpec;Ljava/util/Map;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "mapping";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field = arg1;
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping = arg2;
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).name = arg3;
                    arg1 = ((api.java.util.Map) arg2).entrySet();
                    iA2 = 10;
                    iA2 = api.n6.q.x(arg1, iA2);
                    iA2 = api.n6.L.d(iA2);
                    iA3 = 16;
                    iA2 = api.H6.l.c(iA2, iA3);
                    arg3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg3).$init(iA2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = ((api.java.util.Map$Entry) arg2).getKey();
                    arg2 = api.m6.t.a(o0, arg2);
                    o0 = ((api.m6.n) arg2).c();
                    arg2 = ((api.m6.n) arg2).d();
                    ((api.java.util.Map) arg3).put(o0, arg2);
                    block = 1; continue;
                case 3:
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).reverseMapping = arg3;
                    return;
            }
        }
    }

    /** access$getMapping$p(Lkotlinx/datetime/internal/format/NamedEnumIntFieldFormatDirective;)Ljava/util/Map; */
    public static Object access$getMapping$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) arg1).mapping;
        return arg1;
    }

    /** access$getName$p(Lkotlinx/datetime/internal/format/NamedEnumIntFieldFormatDirective;)Ljava/lang/String; */
    public static Object access$getName$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) arg1).name;
        return arg1;
    }

    /** access$getReverseMapping$p(Lkotlinx/datetime/internal/format/NamedEnumIntFieldFormatDirective;)Ljava/util/Map; */
    public static Object access$getReverseMapping$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) arg1).reverseMapping;
        return arg1;
    }

    /** access$getStringValue(Lkotlinx/datetime/internal/format/NamedEnumIntFieldFormatDirective;Ljava/lang/Object;)Ljava/lang/String; */
    public static Object access$getStringValue(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) arg1).getStringValue(arg2);
        return arg1;
    }

    /** getStringValue(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getStringValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o0 = ((api.kotlinx.datetime.internal.format.FieldSpec) o0).getAccessor();
                    o0 = ((api.kotlinx.datetime.internal.format.Accessor) o0).getterNotNull(arg1);
                    o1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping;
                    o2 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o2 = ((api.kotlinx.datetime.internal.format.FieldSpec) o2).getAccessor();
                    arg1 = ((api.kotlinx.datetime.internal.format.Accessor) o2).getterNotNull(arg1);
                    arg1 = ((api.java.util.Map) o1).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "The value ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = " of ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o0 = ((api.kotlinx.datetime.internal.format.FieldSpec) o0).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " does not have a corresponding string representation";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 2:
                    return arg1;
            }
        }
    }

    /** formatter()Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public static Object formatter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure.$allocate();
        o1 = api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective$formatter$1.$allocate();
        ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective$formatter$1) o1).$init(self);
        ((api.kotlinx.datetime.internal.format.formatter.StringFormatterStructure) o0).$init(o1);
        return o0;
    }

    /** getField()Lkotlinx/datetime/internal/format/FieldSpec; */
    public static Object getField(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
        return o0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o1 = api.kotlinx.datetime.internal.format.parser.StringSetParserOperation.$allocate();
        o2 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping;
        o2 = ((api.java.util.Map) o2).values();
        o3 = api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective$AssignableString.$allocate();
        ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective$AssignableString) o3).$init(self);
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "one of ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        o5 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping;
        o5 = ((api.java.util.Map) o5).values();
        ((api.java.lang.StringBuilder) o4).append$2(o5);
        o5 = " for ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        o5 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).name;
        ((api.java.lang.StringBuilder) o4).append(o5);
        o4 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation) o1).$init(o2, o3, o4);
        o1 = api.n6.q.e(o1);
        o2 = api.n6.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(o1, o2);
        return o0;
    }
}
