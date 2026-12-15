package lowered.kotlin.jvm.internal;

/** ClassReference.kt (kotlin.jvm.internal.f) */
public final class ClassReference {
    /** Lkotlin/jvm/internal/f$a; */
    public static Object i;
    /** Ljava/util/Map; */
    public static Object j;
    /** Ljava/util/HashMap; */
    public static Object k;
    /** Ljava/util/HashMap; */
    public static Object l;
    /** Ljava/util/HashMap; */
    public static Object m;
    /** Ljava/util/Map; */
    public static Object n;
    /** Ljava/lang/Class; */
    public Object jClass;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.ClassReference$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.kotlin.jvm.internal.ClassReference$a) o0).$init(o1);
                    api.kotlin.jvm.internal.ClassReference.i = o0;
                    o23 = api.B6.Functions$m.class;
                    o24 = api.B6.Functions$n.class;
                    o2 = api.B6.Functions$a.class;
                    o3 = api.kotlin.jvm.functions.Function1.class;
                    o4 = api.kotlin.jvm.functions.Function2.class;
                    o5 = api.B6.Functions$o.class;
                    o6 = api.B6.Functions$p.class;
                    o7 = api.B6.Functions$q.class;
                    o8 = api.B6.Functions$r.class;
                    o9 = api.B6.Functions$s.class;
                    o10 = api.B6.Functions$t.class;
                    o11 = api.B6.Functions$u.class;
                    o12 = api.B6.Functions$b.class;
                    o13 = api.B6.Functions$c.class;
                    o14 = api.B6.Functions$d.class;
                    o15 = api.B6.Functions$e.class;
                    o16 = api.B6.Functions$f.class;
                    o17 = api.B6.Functions$g.class;
                    o18 = api.B6.Functions$h.class;
                    o19 = api.B6.Functions$i.class;
                    o20 = api.B6.Functions$j.class;
                    o21 = api.B6.Functions$k.class;
                    o22 = api.B6.Functions$l.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10, (api.java.lang.Class) o11, (api.java.lang.Class) o12, (api.java.lang.Class) o13, (api.java.lang.Class) o14, (api.java.lang.Class) o15, (api.java.lang.Class) o16, (api.java.lang.Class) o17, (api.java.lang.Class) o18, (api.java.lang.Class) o19, (api.java.lang.Class) o20, (api.java.lang.Class) o21, (api.java.lang.Class) o22, (api.java.lang.Class) o23, (api.java.lang.Class) o24};
                    o0 = api.n6.q.p(o0);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = api.m6.Tuples$t.a(o4, o3);
                    ((api.java.util.Collection) o2).add(o3);
                    i3 = i5;
                    block = 1; continue;
                case 5:
                    o0 = api.n6.L.s(o2);
                    api.kotlin.jvm.internal.ClassReference.j = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o2 = "boolean";
                    o3 = "kotlin.Boolean";
                    ((api.java.util.HashMap) o0).put(o2, o3);
                    o2 = "char";
                    o4 = "kotlin.Char";
                    ((api.java.util.HashMap) o0).put(o2, o4);
                    o2 = "byte";
                    o5 = "kotlin.Byte";
                    ((api.java.util.HashMap) o0).put(o2, o5);
                    o2 = "short";
                    o6 = "kotlin.Short";
                    ((api.java.util.HashMap) o0).put(o2, o6);
                    o2 = "int";
                    o7 = "kotlin.Int";
                    ((api.java.util.HashMap) o0).put(o2, o7);
                    o2 = "float";
                    o8 = "kotlin.Float";
                    ((api.java.util.HashMap) o0).put(o2, o8);
                    o2 = "long";
                    o9 = "kotlin.Long";
                    ((api.java.util.HashMap) o0).put(o2, o9);
                    o2 = "double";
                    o10 = "kotlin.Double";
                    ((api.java.util.HashMap) o0).put(o2, o10);
                    api.kotlin.jvm.internal.ClassReference.k = o0;
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o11 = "java.lang.Boolean";
                    ((api.java.util.HashMap) o2).put(o11, o3);
                    o3 = "java.lang.Character";
                    ((api.java.util.HashMap) o2).put(o3, o4);
                    o3 = "java.lang.Byte";
                    ((api.java.util.HashMap) o2).put(o3, o5);
                    o3 = "java.lang.Short";
                    ((api.java.util.HashMap) o2).put(o3, o6);
                    o3 = "java.lang.Integer";
                    ((api.java.util.HashMap) o2).put(o3, o7);
                    o3 = "java.lang.Float";
                    ((api.java.util.HashMap) o2).put(o3, o8);
                    o3 = "java.lang.Long";
                    ((api.java.util.HashMap) o2).put(o3, o9);
                    o3 = "java.lang.Double";
                    ((api.java.util.HashMap) o2).put(o3, o10);
                    api.kotlin.jvm.internal.ClassReference.l = o2;
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = "java.lang.Object";
                    o5 = "kotlin.Any";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.String";
                    o5 = "kotlin.String";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.CharSequence";
                    o5 = "kotlin.CharSequence";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Throwable";
                    o5 = "kotlin.Throwable";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Cloneable";
                    o5 = "kotlin.Cloneable";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Number";
                    o5 = "kotlin.Number";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Comparable";
                    o5 = "kotlin.Comparable";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Enum";
                    o5 = "kotlin.Enum";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.annotation.Annotation";
                    o5 = "kotlin.Annotation";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.lang.Iterable";
                    o5 = "kotlin.collections.Iterable";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.Iterator";
                    o5 = "kotlin.collections.Iterator";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.Collection";
                    o5 = "kotlin.collections.Collection";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.List";
                    o5 = "kotlin.collections.List";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.Set";
                    o5 = "kotlin.collections.Set";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.ListIterator";
                    o5 = "kotlin.collections.ListIterator";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.Map";
                    o5 = "kotlin.collections.Map";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "java.util.Map$Entry";
                    o5 = "kotlin.collections.Map.Entry";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "kotlin.jvm.internal.StringCompanionObject";
                    o5 = "kotlin.String.Companion";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    o4 = "kotlin.jvm.internal.EnumCompanionObject";
                    o5 = "kotlin.Enum.Companion";
                    ((api.java.util.HashMap) o3).put(o4, o5);
                    ((api.java.util.HashMap) o3).putAll(o0);
                    ((api.java.util.HashMap) o3).putAll(o2);
                    o0 = ((api.java.util.HashMap) o0).values();
                    o2 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 2;
                    i5 = 46;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "kotlin.jvm.internal.";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o4 = api.V7.o.T0(o2, i5, o1, i4, o1);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = "CompanionObject";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ".Companion";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = api.m6.Tuples$t.a(o4, o2);
                    o4 = ((api.m6.Tuples$n) o2).c();
                    o2 = ((api.m6.Tuples$n) o2).d();
                    ((api.java.util.Map) o3).put(o4, o2);
                    block = 6; continue;
                case 8:
                    o0 = api.kotlin.jvm.internal.ClassReference.j;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o2).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Class.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o6 = ((api.java.lang.Class) o6).getName();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "kotlin.Function";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.util.HashMap) o3).put(o6, o2);
                    block = 9; continue;
                case 11:
                    api.kotlin.jvm.internal.ClassReference.m = o3;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o3).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o0).$init(i2);
                    o2 = ((api.java.util.Map) o3).entrySet();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.V7.o.T0(o3, i5, o1, i4, o1);
                    ((api.java.util.Map) o0).put(o6, o3);
                    block = 12; continue;
                case 14:
                    api.kotlin.jvm.internal.ClassReference.n = o0;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object jClass) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlin.jvm.internal.ClassReference) self).jClass = jClass;
        return;
    }

    /** n()Ljava/util/HashMap; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.ClassReference.m;
        return o0;
    }

    /** t()Ljava/util/Map; */
    public static Object t() throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.ClassReference.n;
        return o0;
    }

    /** a()Ljava/util/Collection; */
    public static Object getMembers(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getQualifiedName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlin.jvm.internal.ClassReference.i;
        o1 = ((api.kotlin.jvm.internal.ClassReference) self).getJClass();
        o0 = ((api.kotlin.jvm.internal.ClassReference$a) o0).a(o1);
        return o0;
    }

    /** c()Z */
    public static int isSealed(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** d()Ljava/util/Collection; */
    public static Object getNestedClasses(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlin.jvm.internal.ClassReference ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.A6.JvmClassMapping.c(self);
                    other = bridge.Runtime.cast(other, api.kotlin.reflect.KClass.class);
                    other = api.A6.JvmClassMapping.c(other);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object getConstructors(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.A6.JvmClassMapping.c(self);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** i()Ljava/lang/Class; */
    public static Object getJClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.ClassReference) self).jClass;
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object getSealedSubclasses(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** o()Ljava/lang/String; */
    public static Object getSimpleName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlin.jvm.internal.ClassReference.i;
        o1 = ((api.kotlin.jvm.internal.ClassReference) self).getJClass();
        o0 = ((api.kotlin.jvm.internal.ClassReference$a) o0).b(o1);
        return o0;
    }

    /** p()Ljava/lang/Object; */
    public static Object getObjectInstance(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** r()Z */
    public static int isCompanion(Object self) throws Throwable {
        Object o0 = null;
        ((api.kotlin.jvm.internal.ClassReference) self).u();
        o0 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) o0).$init();
        throw (Throwable) o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.kotlin.jvm.internal.ClassReference) self).getJClass();
        o1 = ((api.java.lang.Class) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " (Kotlin reflection is not available)";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Ljava/lang/Void; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.A6.KotlinReflectionNotSupportedError.$allocate();
        ((api.A6.KotlinReflectionNotSupportedError) o0).$init();
        throw (Throwable) o0;
    }
}
