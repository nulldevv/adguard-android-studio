package lowered.kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt (kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) */
public final class NamedEnumIntFieldFormatDirective {
    /** Lkotlinx/datetime/internal/format/FieldSpec; */
    public Object field;
    /** Ljava/util/Map; */
    public Object mapping;
    public String name;
    /** Ljava/util/Map; */
    public Object reverseMapping;

    /** <init>(Lkotlinx/datetime/internal/format/FieldSpec;Ljava/util/Map;Ljava/lang/String;)V */
    public static void initialize(Object self, Object field, Object mapping, Object name) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.Intrinsics.g(field, o0);
                    o0 = "mapping";
                    api.kotlin.jvm.internal.Intrinsics.g(mapping, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field = field;
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping = mapping;
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).name = name;
                    field = ((api.java.util.Map) mapping).entrySet();
                    iA2 = 10;
                    iA2 = api.f7.q.x(field, iA2);
                    iA2 = api.f7.L.d(iA2);
                    iA3 = 16;
                    iA2 = api.z7.l.c(iA2, iA3);
                    name = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) name).$init(iA2);
                    field = ((api.java.lang.Iterable) field).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) field).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    mapping = ((api.java.util.Iterator) field).next();
                    mapping = bridge.Runtime.cast(mapping, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) mapping).getValue();
                    mapping = ((api.java.util.Map$Entry) mapping).getKey();
                    mapping = api.e7.Tuples$t.a(o0, mapping);
                    o0 = ((api.e7.Tuples$n) mapping).c();
                    mapping = ((api.e7.Tuples$n) mapping).d();
                    ((api.java.util.Map) name).put(o0, mapping);
                    block = 1; continue;
                case 3:
                    ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).reverseMapping = name;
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
    public static Object getStringValue(Object self, Object target) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o0 = ((api.kotlinx.datetime.internal.format.FieldSpec) o0).getAccessor();
                    o0 = ((api.kotlinx.datetime.internal.format.Accessor) o0).getterNotNull(target);
                    o1 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).mapping;
                    o2 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o2 = ((api.kotlinx.datetime.internal.format.FieldSpec) o2).getAccessor();
                    target = ((api.kotlinx.datetime.internal.format.Accessor) o2).getterNotNull(target);
                    target = ((api.java.util.Map) o1).get(target);
                    target = bridge.Runtime.cast(target, api.java.lang.String.class);
                    if (target != null) { block = 2; continue; }
                case 1:
                    target = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) target).$init();
                    o1 = "The value ";
                    ((api.java.lang.StringBuilder) target).append(o1);
                    ((api.java.lang.StringBuilder) target).append$2(o0);
                    o0 = " of ";
                    ((api.java.lang.StringBuilder) target).append(o0);
                    o0 = ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).field;
                    o0 = ((api.kotlinx.datetime.internal.format.FieldSpec) o0).getName();
                    ((api.java.lang.StringBuilder) target).append(o0);
                    o0 = " does not have a corresponding string representation";
                    ((api.java.lang.StringBuilder) target).append(o0);
                    target = ((api.java.lang.StringBuilder) target).$toString();
                case 2:
                    return target;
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
        o1 = api.f7.q.e(o1);
        o2 = api.f7.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(o1, o2);
        return o0;
    }
}
