package lowered.com.squareup.wire;

/** KotlinConstructorBuilder.kt (com.squareup.wire.h) */
public final class KotlinConstructorBuilder$h {
    /** Ljava/lang/Class; */
    public Object messageType;
    /** Ljava/util/Map; */
    public Object fieldValueMap;
    /** Ljava/util/Map; */
    public Object repeatedFieldValueMap;
    /** Ljava/util/Map; */
    public Object mapFieldKeyValueMap;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object messageType) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "messageType";
        api.kotlin.jvm.internal.Intrinsics.f(messageType, o0);
        ((api.com.squareup.wire.Message$a) self).$init();
        ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).messageType = messageType;
        messageType = ((api.java.lang.Class) messageType).getDeclaredFields();
        iA1 = java.lang.reflect.Array.getLength(messageType);
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).fieldValueMap = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).repeatedFieldValueMap = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).mapFieldKeyValueMap = o0;
        return;
    }

    /** b()Lcom/squareup/wire/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).messageType;
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).g(o0);
                    o1 = api.n6.ArrayDeque.$allocate();
                    ((api.n6.ArrayDeque) o1).$init();
                    o2 = ((api.java.util.List) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.squareup.wire.KotlinConstructorBuilder$a.class);
                    ((api.n6.ArrayDeque) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.com.squareup.wire.KotlinConstructorBuilder$a.class);
                    o5 = ((api.com.squareup.wire.KotlinConstructorBuilder$a) o5).a();
                    ((api.java.util.Collection) o2).add(o5);
                    block = 4; continue;
                case 6:
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Class[i4];
                    o2 = ((api.java.util.Collection) o2).toArray(o5);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class[].class);
                    o5 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).messageType;
                    o6 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i7 = 2;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o6).$init(i7);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o6).b(o2);
                    o7 = api.h8.ByteString.class;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o6).a(o7);
                    i7 = ((api.kotlin.jvm.internal.SpreadBuilder) o6).c();
                    o7 = new api.java.lang.Class[i7];
                    o6 = ((api.kotlin.jvm.internal.SpreadBuilder) o6).d(o7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Class[].class);
                    o5 = ((api.java.lang.Class) o5).getDeclaredConstructor(o6);
                    o6 = api.H6.PrimitiveRanges$h.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.H6.PrimitiveRanges$h) o6).$init(i4, i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o6, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.java.lang.Iterable) o6).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.n6.PrimitiveIterators$I.class);
                    i6 = ((api.n6.PrimitiveIterators$I) o6).nextInt();
                    i7 = ((api.java.util.List) o0).size();
                    if (i6 != i7) { block = 10; continue; }
                case 9:
                    o6 = ((api.com.squareup.wire.Message$a) self).c();
                    block = 11; continue;
                case 10:
                    o6 = ((api.n6.ArrayDeque) o1).removeFirst();
                    o6 = bridge.Runtime.cast(o6, api.com.squareup.wire.KotlinConstructorBuilder$a.class);
                    o6 = ((api.com.squareup.wire.KotlinConstructorBuilder$a) o6).b();
                    o6 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).h(o6);
                case 11:
                    ((api.java.util.Collection) o2).add(o6);
                    block = 7; continue;
                case 12:
                    o0 = new api.java.lang.Object[i4];
                    o0 = ((api.java.util.Collection) o2).toArray(o0);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = ((api.java.lang.reflect.Constructor) o5).newInstance(o0);
                    o1 = "null cannot be cast to non-null type M of com.squareup.wire.KotlinConstructorBuilder";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.Message.class);
                    return o0;
            }
        }
    }

    /** f(Lcom/squareup/wire/A;)V */
    public static void f(Object self, Object field) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).fieldValueMap;
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.com.squareup.wire.WireField.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.squareup.wire.WireField.class);
                    o4 = ((api.com.squareup.wire.WireField) o3).oneofName();
                    o5 = ((api.com.squareup.wire.WireField) field).oneofName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    i3 = ((api.com.squareup.wire.WireField) o3).tag();
                    i4 = ((api.com.squareup.wire.WireField) field).tag();
                    if (i3 == i4) { block = 4; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 8:
                    field = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) field).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) field).next();
                    o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.WireField.class);
                    o1 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).fieldValueMap;
                    i0 = ((api.com.squareup.wire.WireField) o0).tag();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.Map) o1).remove(o0);
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** g(Ljava/lang/Class;)Ljava/util/List; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    o0 = "getDeclaredFields(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 13; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.java.lang.reflect.Field) o4).getDeclaredAnnotations();
                    o6 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    i7 = java.lang.reflect.Array.getLength(o5);
                    i8 = i2;
                case 3:
                    if (i8 >= i7) { block = 7; continue; }
                case 4:
                    o9 = ((Object[]) o5)[i8];
                    i10 = (o9 instanceof api.com.squareup.wire.WireField ? 1 : 0);
                    if (i10 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.Collection) o6).add(o9);
                case 6:
                    i8 = i8 + 1;
                    block = 3; continue;
                case 7:
                    o5 = api.n6.q.o0(o6);
                    o5 = bridge.Runtime.cast(o5, api.com.squareup.wire.WireField.class);
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o6 = api.com.squareup.wire.KotlinConstructorBuilder$a.$allocate();
                    o4 = ((api.java.lang.reflect.Field) o4).getType();
                    o7 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o7);
                    ((api.com.squareup.wire.KotlinConstructorBuilder$a) o6).$init(o4, o5);
                    block = 10; continue;
                case 9:
                    i6 = 0;
                    o6 = null;
                case 10:
                    if (o6 == null) { block = 12; continue; }
                case 11:
                    ((api.java.util.Collection) o0).add(o6);
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    arg1 = api.com.squareup.wire.Comparisons$b.$allocate();
                    ((api.com.squareup.wire.Comparisons$b) arg1).$init();
                    arg1 = api.n6.q.S0(o0, arg1);
                    return arg1;
            }
        }
    }

    /** h(Lcom/squareup/wire/A;)Ljava/lang/Object; */
    public static Object h(Object self, Object field) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.Intrinsics.f(field, o0);
                    i0 = api.com.squareup.wire.KotlinConstructorBuilder$i.a(field);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).mapFieldKeyValueMap;
                    iA1 = ((api.com.squareup.wire.WireField) field).tag();
                    field = api.java.lang.Integer.valueOf(iA1);
                    field = ((api.java.util.Map) o0).get(field);
                    field = bridge.Runtime.cast(field, api.m6.Tuples$n.class);
                    if (field == null) { block = 3; continue; }
                case 2:
                    field = ((api.m6.Tuples$n) field).d();
                    field = bridge.Runtime.cast(field, api.java.util.Map.class);
                    if (field != null) { block = 15; continue; }
                case 3:
                    field = api.n6.L.h();
                    block = 15; continue;
                case 4:
                    o0 = ((api.com.squareup.wire.WireField) field).label();
                    i0 = ((api.com.squareup.wire.WireField$a) o0).isRepeated();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).repeatedFieldValueMap;
                    iA1 = ((api.com.squareup.wire.WireField) field).tag();
                    field = api.java.lang.Integer.valueOf(iA1);
                    field = ((api.java.util.Map) o0).get(field);
                    field = bridge.Runtime.cast(field, api.m6.Tuples$n.class);
                    if (field == null) { block = 7; continue; }
                case 6:
                    field = ((api.m6.Tuples$n) field).d();
                    field = bridge.Runtime.cast(field, api.java.util.List.class);
                    if (field != null) { block = 15; continue; }
                case 7:
                    field = api.n6.q.m();
                    block = 15; continue;
                case 8:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).fieldValueMap;
                    i1 = ((api.com.squareup.wire.WireField) field).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.m6.Tuples$n.class);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.m6.Tuples$n) o0).d();
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    o1 = ((api.com.squareup.wire.WireField) field).label();
                    o2 = api.com.squareup.wire.WireField$a.OMIT_IDENTITY;
                    if (o1 != o2) { block = 14; continue; }
                case 13:
                    o0 = api.com.squareup.wire.q.Companion;
                    field = ((api.com.squareup.wire.WireField) field).adapter();
                    field = ((api.com.squareup.wire.ProtoAdapter$a$q$a) o0).c(field);
                    field = ((api.com.squareup.wire.q) field).getIdentity();
                    block = 15; continue;
                case 14:
                    field = o0;
                case 15:
                    return field;
            }
        }
    }

    /** i(Lcom/squareup/wire/A;Ljava/lang/Object;)V */
    public static void i(Object self, Object field, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.Intrinsics.f(field, o0);
                    i0 = api.com.squareup.wire.KotlinConstructorBuilder$i.a(field);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).mapFieldKeyValueMap;
                    i1 = ((api.com.squareup.wire.WireField) field).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>";
                    api.kotlin.jvm.internal.Intrinsics.d(value, o2);
                    value = api.kotlin.jvm.internal.TypeIntrinsics.d(value);
                    field = api.m6.Tuples$t.a(field, value);
                    ((api.java.util.Map) o0).put(o1, field);
                    block = 7; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.WireField) field).label();
                    i0 = ((api.com.squareup.wire.WireField$a) o0).isRepeated();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).repeatedFieldValueMap;
                    i1 = ((api.com.squareup.wire.WireField) field).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = "null cannot be cast to non-null type kotlin.collections.MutableList<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(value, o2);
                    value = api.kotlin.jvm.internal.TypeIntrinsics.c(value);
                    field = api.m6.Tuples$t.a(field, value);
                    ((api.java.util.Map) o0).put(o1, field);
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).fieldValueMap;
                    i1 = ((api.com.squareup.wire.WireField) field).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.m6.Tuples$t.a(field, value);
                    ((api.java.util.Map) o0).put(o1, o2);
                    if (value == null) { block = 7; continue; }
                case 5:
                    value = ((api.com.squareup.wire.WireField) field).label();
                    iA2 = ((api.com.squareup.wire.WireField$a) value).isOneOf();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.squareup.wire.KotlinConstructorBuilder$h) self).f(field);
                case 7:
                    return;
            }
        }
    }
}
