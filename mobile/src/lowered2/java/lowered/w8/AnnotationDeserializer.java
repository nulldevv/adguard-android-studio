package lowered.w8;

/** AnnotationDeserializer.kt (w8.e) */
public final class AnnotationDeserializer {
    /** LJ7/H; */
    public Object a;
    /** LJ7/K; */
    public Object b;

    /** <init>(LJ7/H;LJ7/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "notFoundClasses";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w8.AnnotationDeserializer) self).a = arg1;
        ((api.w8.AnnotationDeserializer) self).b = arg2;
        return;
    }

    /** a(Ld8/b;Lf8/c;)LK7/c; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$b) arg1).A();
                    o0 = api.w8.NameResolverUtil.a(arg2, i0);
                    o0 = ((api.w8.AnnotationDeserializer) self).e(o0);
                    o1 = api.f7.L.h();
                    i2 = ((api.d8.ProtoBuf$b) arg1).x();
                    if (i2 == 0) { block = 12; continue; }
                case 1:
                    i2 = api.C8.ErrorUtils.m(o0);
                    if (i2 != 0) { block = 12; continue; }
                case 2:
                    i2 = api.m8.DescriptorUtils.t(o0);
                    if (i2 == 0) { block = 12; continue; }
                case 3:
                    o2 = ((api.J7.ClassDescriptor) o0).g();
                    o3 = "getConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = api.f7.q.N0(o2);
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassConstructorDescriptor.class);
                    if (o2 == null) { block = 12; continue; }
                case 4:
                    o1 = ((api.J7.CallableDescriptor) o2).i();
                    o2 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    i2 = api.f7.L.d(i2);
                    i3 = 16;
                    i2 = api.z7.l.c(i2, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.J7.ValueParameterDescriptor.class);
                    o4 = ((api.J7.Named) o4).getName();
                    ((api.java.util.Map) o3).put(o4, o2);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.d8.ProtoBuf$b) arg1).y();
                    o1 = "getArgumentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.d8.ProtoBuf$b$b$b.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.w8.AnnotationDeserializer) self).d(o2, o3, arg2);
                    if (o2 == null) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 8; continue;
                case 11:
                    o1 = api.f7.L.s(o1);
                case 12:
                    arg1 = api.K7.AnnotationDescriptorImpl.$allocate();
                    arg2 = ((api.J7.ClassDescriptor) o0).r();
                    o0 = api.J7.SourceElement.a;
                    ((api.K7.AnnotationDescriptorImpl) arg1).$init(arg2, o1, o0);
                    return arg1;
            }
        }
    }

    /** b(Lo8/g;LA8/G;Ld8/b$b$c;)Z */
    public static int b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$c$b$b$c) arg3).S();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    o1 = api.w8.AnnotationDeserializer$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 3:
                    i1 = 10;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 4:
                    i1 = 13;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    arg3 = ((api.w8.AnnotationDeserializer) self).a;
                    arg1 = ((api.o8.g) arg1).a(arg3);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    block = 22; continue;
                case 6:
                    i0 = (arg1 instanceof api.o8.b ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 7:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.o8.b.class);
                    o0 = ((api.o8.g) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg3).J();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 != i1) { block = 15; continue; }
                case 8:
                    o0 = ((api.w8.AnnotationDeserializer) self).c();
                    arg2 = ((api.G7.KotlinBuiltIns) o0).k(arg2);
                    o0 = "getArrayElementType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o8.b.class);
                    o0 = ((api.o8.g) arg1).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    o0 = api.f7.q.n(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i2 = i3;
                    block = 22; continue;
                case 11:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 13:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.f7.PrimitiveIterators$I.class);
                    i1 = ((api.f7.PrimitiveIterators$I) o1).nextInt();
                    o4 = ((api.o8.g) arg1).b();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.o8.g.class);
                    o1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg3).H(i1);
                    o5 = "getArrayElement(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    i1 = ((api.w8.AnnotationDeserializer) self).b(o4, arg2, o1);
                    if (i1 != 0) { block = 12; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Deserialized ArrayValue should have the same number of elements as the original array value: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 16:
                    arg1 = ((api.A8.KotlinType$G) arg2).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    iA2 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    block = 19; continue;
                case 18:
                    iA1 = 0;
                    arg1 = null;
                case 19:
                    if (arg1 == null) { block = 10; continue; }
                case 20:
                    iA1 = api.G7.KotlinBuiltIns.l0(arg1);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    block = 10; continue;
                case 22:
                    return i2;
            }
        }
    }

    /** c()LG7/h; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.AnnotationDeserializer) self).a;
        o0 = ((api.J7.ModuleDescriptor) o0).o();
        return o0;
    }

    /** d(Ld8/b$b;Ljava/util/Map;Lf8/c;)Le7/n; */
    public static Object d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$b$b) arg1).w();
                    o0 = api.w8.NameResolverUtil.b(arg3, i0);
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.J7.ValueParameterDescriptor.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.e7.Tuples$n.$allocate();
                    i1 = ((api.d8.ProtoBuf$b$b$b) arg1).w();
                    o1 = api.w8.NameResolverUtil.b(arg3, i1);
                    arg2 = ((api.J7.ValueDescriptor) arg2).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o2);
                    arg1 = ((api.d8.ProtoBuf$b$b$b) arg1).x();
                    o2 = "getValue(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    arg1 = ((api.w8.AnnotationDeserializer) self).g(arg2, arg1, arg3);
                    ((api.e7.Tuples$n) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** e(Li8/b;)LJ7/e; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.w8.AnnotationDeserializer) self).a;
        o1 = ((api.w8.AnnotationDeserializer) self).b;
        arg1 = api.J7.x.c(o0, arg1, o1);
        return arg1;
    }

    /** f(LA8/G;Ld8/b$b$c;Lf8/c;)Lo8/g; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, lA1 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "expectedType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.f8.Flags.P;
                    i1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).O();
                    o0 = ((api.f8.Flags$b) o0).f(i1);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).S();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    block = 3; continue;
                case 2:
                    o2 = api.w8.AnnotationDeserializer$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 3:
                    switch (i1) {
                        case 1: block = 31; continue;
                        case 2: block = 30; continue;
                        case 3: block = 27; continue;
                        case 4: block = 23; continue;
                        case 5: block = 19; continue;
                        case 6: block = 18; continue;
                        case 7: block = 17; continue;
                        case 8: block = 13; continue;
                        case 9: block = 12; continue;
                        case 10: block = 11; continue;
                        case 11: block = 10; continue;
                        case 12: block = 9; continue;
                        case 13: block = 5; continue;
                    }
                case 4:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported annotation argument type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).S();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " (expected ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 5:
                    o0 = api.o8.ConstantValueFactory.a;
                    arg2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).J();
                    o1 = "getArrayElementList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg2, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.d8.ProtoBuf$b$c$b$b$c.class);
                    o3 = ((api.w8.AnnotationDeserializer) self).c();
                    o3 = ((api.G7.KotlinBuiltIns) o3).i();
                    o4 = "getAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.w8.AnnotationDeserializer) self).f(o3, o2, arg3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 6; continue;
                case 8:
                    arg1 = ((api.o8.ConstantValueFactory) o0).a(o1, arg1);
                    block = 34; continue;
                case 9:
                    arg1 = api.o8.a.$allocate();
                    arg2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).F();
                    o0 = "getAnnotation(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.w8.AnnotationDeserializer) self).a(arg2, arg3);
                    ((api.o8.a) arg1).$init(arg2);
                    block = 34; continue;
                case 10:
                    arg1 = api.o8.j.$allocate();
                    i0 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).K();
                    o0 = api.w8.NameResolverUtil.a(arg3, i0);
                    iA2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).N();
                    arg2 = api.w8.NameResolverUtil.b(arg3, iA2);
                    ((api.o8.j) arg1).$init(o0, arg2);
                    block = 34; continue;
                case 11:
                    arg1 = api.o8.q.$allocate();
                    i0 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).K();
                    arg3 = api.w8.NameResolverUtil.a(arg3, i0);
                    iA2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).G();
                    ((api.o8.q) arg1).$init(arg3, iA2);
                    block = 34; continue;
                case 12:
                    arg1 = api.o8.v.$allocate();
                    iA2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).R();
                    arg2 = ((api.f8.NameResolver) arg3).getString(iA2);
                    ((api.o8.v) arg1).$init(arg2);
                    block = 34; continue;
                case 13:
                    arg1 = api.o8.c.$allocate();
                    lA2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    l0 = 0L;
                    iA2 = Long.compare(lA2, l0);
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    iA2 = 1;
                    block = 16; continue;
                case 15:
                    iA2 = 0;
                    arg2 = null;
                case 16:
                    ((api.o8.c) arg1).$init(iA2);
                    block = 34; continue;
                case 17:
                    arg1 = api.o8.i.$allocate();
                    lA2 = Double.doubleToRawLongBits(((api.d8.ProtoBuf$b$c$b$b$c) arg2).M());
                    ((api.o8.i) arg1).$init(Double.longBitsToDouble(lA2));
                    block = 34; continue;
                case 18:
                    arg1 = api.o8.l.$allocate();
                    iA2 = Float.floatToRawIntBits(((api.d8.ProtoBuf$b$c$b$b$c) arg2).P());
                    ((api.o8.l) arg1).$init(Float.intBitsToFloat(iA2));
                    block = 34; continue;
                case 19:
                    lA1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    arg3 = api.o8.z.$allocate();
                    ((api.o8.z) arg3).$init(lA1);
                case 21:
                    arg1 = arg3;
                    block = 34; continue;
                case 22:
                    arg3 = api.o8.r.$allocate();
                    ((api.o8.r) arg3).$init(lA1);
                    block = 21; continue;
                case 23:
                    lA1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    iA1 = (int) lA1;
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    arg2 = api.o8.y.$allocate();
                    ((api.o8.y) arg2).$init(iA1);
                case 25:
                    arg1 = arg2;
                    block = 34; continue;
                case 26:
                    arg2 = api.o8.m.$allocate();
                    ((api.o8.m) arg2).$init(iA1);
                    block = 25; continue;
                case 27:
                    lA1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    iA1 = (int) lA1;
                    iA1 = (short) iA1;
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    arg2 = api.o8.A.$allocate();
                    ((api.o8.A) arg2).$init(iA1);
                    block = 25; continue;
                case 29:
                    arg2 = api.o8.u.$allocate();
                    ((api.o8.u) arg2).$init(iA1);
                    block = 25; continue;
                case 30:
                    arg1 = api.o8.e.$allocate();
                    lA2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    iA2 = (int) lA2;
                    iA2 = (char) iA2;
                    ((api.o8.e) arg1).$init(iA2);
                    block = 34; continue;
                case 31:
                    lA1 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).Q();
                    iA1 = (int) lA1;
                    iA1 = (byte) iA1;
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    arg2 = api.o8.x.$allocate();
                    ((api.o8.x) arg2).$init(iA1);
                    block = 25; continue;
                case 33:
                    arg2 = api.o8.d.$allocate();
                    ((api.o8.d) arg2).$init(iA1);
                    block = 25; continue;
                case 34:
                    return arg1;
            }
        }
    }

    /** g(LA8/G;Ld8/b$b$c;Lf8/c;)Lo8/g; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.w8.AnnotationDeserializer) self).f(arg1, arg2, arg3);
                    i0 = ((api.w8.AnnotationDeserializer) self).b(arg3, arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg3 = api.o8.k.b;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected argument value: actual type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.d8.ProtoBuf$b$c$b$b$c) arg2).S();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " != expected type ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg3 = ((api.o8.k$a) arg3).a(arg1);
                case 5:
                    return arg3;
            }
        }
    }
}
