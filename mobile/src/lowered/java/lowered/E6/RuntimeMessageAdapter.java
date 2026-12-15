package lowered.E6;

/** RuntimeMessageAdapter.kt (E6.k) */
public final class RuntimeMessageAdapter {
    /** LE6/k$a; */
    public static Object g;
    /** LE6/g; */
    public Object binding;
    /** Lkotlin/reflect/KClass; */
    public Object messageType;
    /** Ljava/util/Map; */
    public Object fields;
    /** [LE6/b; */
    public Object[] fieldBindingsArray;
    /** Ljava/util/List; */
    public Object jsonNames;
    /** Ljava/util/List; */
    public Object jsonAlternateNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E6.RuntimeMessageAdapter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E6.RuntimeMessageAdapter$a) o0).$init(o1);
        api.E6.RuntimeMessageAdapter.g = o0;
        return;
    }

    /** <init>(LE6/g;)V */
    public static void initialize(Object self, Object binding) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "binding";
                    api.kotlin.jvm.internal.Intrinsics.g(binding, o0);
                    o0 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
                    o1 = ((api.E6.MessageBinding) binding).g();
                    o2 = ((api.E6.MessageBinding) binding).i();
                    o3 = ((api.E6.MessageBinding) binding).c();
                    ((api.com.squareup.wire.q) self).$init(o0, o1, o2, o3);
                    ((api.E6.RuntimeMessageAdapter) self).binding = binding;
                    o0 = ((api.E6.MessageBinding) binding).g();
                    ((api.E6.RuntimeMessageAdapter) self).messageType = o0;
                    binding = ((api.E6.MessageBinding) binding).b();
                    ((api.E6.RuntimeMessageAdapter) self).fields = binding;
                    binding = ((api.java.util.Map) binding).values();
                    i0 = 0;
                    o0 = null;
                    o1 = new api.E6.FieldOrOneOfBinding[i0];
                    binding = ((api.java.util.Collection) binding).toArray(o1);
                    binding = bridge.Runtime.cast(binding, api.E6.FieldOrOneOfBinding[].class);
                    ((api.E6.RuntimeMessageAdapter) self).fieldBindingsArray = binding;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(binding);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(binding);
                    i3 = i0;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) binding)[i3];
                    o4 = ((api.E6.RuntimeMessageAdapter) self).getJsonName(o4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.E6.RuntimeMessageAdapter) self).jsonNames = o1;
                    binding = ((api.E6.RuntimeMessageAdapter) self).fieldBindingsArray;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(binding);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(binding);
                    i3 = i0;
                case 4:
                    if (i3 >= i2) { block = 6; continue; }
                case 5:
                    o4 = ((Object[]) binding)[i3];
                    o4 = ((api.E6.RuntimeMessageAdapter) self).getJsonName(o4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    binding = ((api.E6.RuntimeMessageAdapter) self).fieldBindingsArray;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = java.lang.reflect.Array.getLength(binding);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    i3 = java.lang.reflect.Array.getLength(binding);
                    i4 = i0;
                case 7:
                    if (i4 >= i3) { block = 17; continue; }
                case 8:
                    o5 = ((Object[]) binding)[i4];
                    o6 = ((api.E6.RuntimeMessageAdapter) self).getJsonName(o5);
                    o7 = ((api.E6.FieldOrOneOfBinding) o5).c();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 != 0) { block = 10; continue; }
                case 9:
                    o5 = ((api.E6.FieldOrOneOfBinding) o5).c();
                    block = 16; continue;
                case 10:
                    o6 = ((api.E6.RuntimeMessageAdapter) self).getJsonName(o5);
                    o7 = ((api.E6.FieldOrOneOfBinding) o5).g();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    o5 = ((api.E6.FieldOrOneOfBinding) o5).g();
                    block = 16; continue;
                case 12:
                    o6 = ((api.E6.FieldOrOneOfBinding) o5).c();
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    o6 = api.E6.m.b(o6, i0, i7, o8);
                    o5 = ((api.E6.RuntimeMessageAdapter) self).getJsonName(o5);
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 15; continue; }
                case 13:
                    i5 = ((api.java.util.List) o1).contains(o6);
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    o5 = o6;
                    block = 16; continue;
                case 15:
                    o5 = o8;
                case 16:
                    ((api.java.util.Collection) o2).add(o5);
                    i4 = i4 + 1;
                    block = 7; continue;
                case 17:
                    ((api.E6.RuntimeMessageAdapter) self).jsonAlternateNames = o2;
                    return;
            }
        }
    }

    /** a(LE6/b;)Ljava/lang/String; */
    public static Object getJsonName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E6.FieldOrOneOfBinding) arg1).k();
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E6.FieldOrOneOfBinding) arg1).c();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.E6.FieldOrOneOfBinding) arg1).k();
                case 3:
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
        o0 = ((api.E6.MessageBinding) o0).f();
        return o0;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object reader) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.Intrinsics.g(reader, o0);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).b();
                    l1 = ((api.com.squareup.wire.ProtoReader) reader).e();
                case 1:
                    i3 = ((api.com.squareup.wire.ProtoReader) reader).j();
                    i4 = -1;
                    if (i3 == i4) { block = 11; continue; }
                case 2:
                    o4 = ((api.E6.RuntimeMessageAdapter) self).fields;
                    o5 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.E6.FieldOrOneOfBinding.class);
                    if (o4 == null) { block = 8; continue; }
                case 3:
                    try {
                        i5 = ((api.E6.FieldOrOneOfBinding) o4).l();
                        if (i5 == 0) { block = 6; continue; }
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.E6.FieldOrOneOfBinding) o4).b();
                        block = 7; continue;
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o4 = caughtError;
                        block = 10; continue;
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.E6.FieldOrOneOfBinding) o4).i();
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.com.squareup.wire.q) o5).decode(reader);
                        api.kotlin.jvm.internal.Intrinsics.d(o5);
                        ((api.E6.FieldOrOneOfBinding) o4).o(o0, o5);
                        block = 1; continue;
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.com.squareup.wire.ProtoReader) reader).k();
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
                        o5 = ((api.com.squareup.wire.FieldEncoding) o4).rawProtoAdapter();
                        o5 = ((api.com.squareup.wire.q) o5).decode(reader);
                        o6 = ((api.E6.RuntimeMessageAdapter) self).binding;
                        ((api.E6.MessageBinding) o6).k(o0, i3, o4, o5);
                    } catch (caught.com.squareup.wire.ProtoAdapter$b$q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 1; continue;
                case 10:
                    o5 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    o6 = api.com.squareup.wire.FieldEncoding.VARINT;
                    i4 = ((api.com.squareup.wire.ProtoAdapter$b$q$b) o4).value;
                    l7 = (long) i4;
                    o4 = api.java.lang.Long.valueOf(l7);
                    ((api.E6.MessageBinding) o5).k(o0, i3, o6, o4);
                    block = 1; continue;
                case 11:
                    ((api.com.squareup.wire.ProtoReader) reader).f(l1);
                    reader = ((api.E6.RuntimeMessageAdapter) self).binding;
                    reader = ((api.E6.MessageBinding) reader).l(o0);
                    return reader;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).fields;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E6.FieldOrOneOfBinding.class);
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).a(value);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.E6.FieldOrOneOfBinding) o1).b();
                    i1 = ((api.E6.FieldOrOneOfBinding) o1).j();
                    ((api.com.squareup.wire.q) o3).encodeWithTag(writer, i1, o2);
                    block = 1; continue;
                case 5:
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    value = ((api.E6.MessageBinding) o0).h(value);
                    ((api.com.squareup.wire.ProtoWriter) writer).a(value);
                    return;
            }
        }
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode2(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    o0 = ((api.E6.MessageBinding) o0).h(value);
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).g(o0);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).fieldBindingsArray;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o1 = ((api.E6.RuntimeMessageAdapter) self).fieldBindingsArray;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).a(value);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = ((api.E6.FieldOrOneOfBinding) o1).b();
                    i1 = ((api.E6.FieldOrOneOfBinding) o1).j();
                    ((api.com.squareup.wire.q) o3).encodeWithTag2(writer, i1, o2);
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    i0 = ((api.E6.MessageBinding) o0).e(value);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.E6.RuntimeMessageAdapter) self).fields;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.E6.FieldOrOneOfBinding.class);
                    o3 = ((api.E6.FieldOrOneOfBinding) o2).a(value);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o4 = ((api.E6.FieldOrOneOfBinding) o2).b();
                    i2 = ((api.E6.FieldOrOneOfBinding) o2).j();
                    i2 = ((api.com.squareup.wire.q) o4).encodedSizeWithTag(i2, o3);
                    i1 = i1 + i2;
                    block = 3; continue;
                case 7:
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    o0 = ((api.E6.MessageBinding) o0).h(value);
                    i0 = ((api.Z8.ByteString) o0).getSize();
                    i1 = i1 + i0;
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    ((api.E6.MessageBinding) o0).d(value, i1);
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.E6.RuntimeMessageAdapter ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    other = bridge.Runtime.cast(other, api.E6.RuntimeMessageAdapter.class);
                    other = ((api.E6.RuntimeMessageAdapter) other).messageType;
                    o0 = ((api.E6.RuntimeMessageAdapter) self).messageType;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(other, o0);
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

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E6.RuntimeMessageAdapter) self).messageType;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    value = ((api.E6.RuntimeMessageAdapter) self).binding;
                    value = ((api.E6.MessageBinding) value).f();
                    o0 = ((api.E6.RuntimeMessageAdapter) self).fields;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E6.FieldOrOneOfBinding.class);
                    i2 = ((api.E6.FieldOrOneOfBinding) o1).h();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).f();
                    o3 = api.com.squareup.wire.WireField$a.REQUIRED;
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    value = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Field \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.E6.FieldOrOneOfBinding) o1).g();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\' in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.squareup.wire.q) self).getType();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " is required and cannot be redacted.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) value).$init(o0);
                    throw (Throwable) value;
                case 6:
                    i2 = ((api.E6.FieldOrOneOfBinding) o1).m();
                    i3 = ((api.E6.FieldOrOneOfBinding) o1).h();
                    if (i3 != 0) { block = 13; continue; }
                case 7:
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.E6.FieldOrOneOfBinding) o1).f();
                    i3 = ((api.com.squareup.wire.WireField$a) o3).isRepeated();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    if (i2 == 0) { block = 1; continue; }
                case 11:
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).f();
                    i2 = ((api.com.squareup.wire.WireField$a) o2).isRepeated();
                    if (i2 == 0) { block = 1; continue; }
                case 12:
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).d(value);
                    o3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o3 = ((api.E6.FieldOrOneOfBinding) o1).i();
                    o4 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o2 = api.E6.d.a(o2, o3);
                    ((api.E6.FieldOrOneOfBinding) o1).n(value, o2);
                    block = 1; continue;
                case 13:
                    o2 = ((api.E6.FieldOrOneOfBinding) o1).d(value);
                    if (o2 == null) { block = 1; continue; }
                case 14:
                    o3 = ((api.E6.FieldOrOneOfBinding) o1).b();
                    o2 = ((api.com.squareup.wire.q) o3).redact(o2);
                    ((api.E6.FieldOrOneOfBinding) o1).n(value, o2);
                    block = 1; continue;
                case 15:
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    ((api.E6.MessageBinding) o0).j(value);
                    o0 = ((api.E6.RuntimeMessageAdapter) self).binding;
                    value = ((api.E6.MessageBinding) o0).l(value);
                    return value;
            }
        }
    }

    /** toString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object $toString(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.E6.RuntimeMessageAdapter) self).messageType;
                    o1 = ((api.kotlin.reflect.KClass) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.E6.RuntimeMessageAdapter) self).fields;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                    i2 = 1;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.E6.FieldOrOneOfBinding.class);
                    o4 = ((api.E6.FieldOrOneOfBinding) o3).a(value);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    o2 = ((api.E6.FieldOrOneOfBinding) o3).g();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = 61;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    i2 = ((api.E6.FieldOrOneOfBinding) o3).h();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o4 = "\u2588\u2588";
                case 8:
                    ((api.java.lang.StringBuilder) o0).append$2(o4);
                    i2 = 0;
                    o2 = null;
                    block = 1; continue;
                case 9:
                    iA1 = 125;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    value = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(value, o0);
                    return value;
            }
        }
    }
}
