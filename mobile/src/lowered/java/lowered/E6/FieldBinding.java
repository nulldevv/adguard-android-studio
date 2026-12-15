package lowered.E6;

/** FieldBinding.kt (E6.a) */
public final class FieldBinding {
    /** LE6/a$a; */
    public static Object p;
    /** LN8/k; */
    public static Object q;
    /** Ljava/lang/reflect/Field; */
    public Object messageField;
    public boolean writeIdentityValues;
    /** Ljava/lang/ClassLoader; */
    public Object classLoader;
    /** Lcom/squareup/wire/A$a; */
    public Object label;
    public String name;
    public String wireFieldJsonName;
    public String declaredName;
    public int tag;
    public String keyAdapterString;
    public String adapterString;
    public boolean redacted;
    /** Lkotlin/jvm/functions/Function2; */
    public Object builderSetter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object builderGetter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object instanceGetter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E6.FieldBinding$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E6.FieldBinding$a) o0).$init(o1);
        api.E6.FieldBinding.p = o0;
        o0 = api.N8.Regex$k.$allocate();
        o1 = "^is[^a-z].*$";
        ((api.N8.Regex$k) o0).$init(o1);
        api.E6.FieldBinding.q = o0;
        return;
    }

    /** <init>(Lcom/squareup/wire/A;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/Class;ZLjava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object wireField, Object messageType, Object messageField, Object builderType, int writeIdentityValues, Object classLoader) throws Throwable {
        Object o0 = null, oA5 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "wireField";
                    api.kotlin.jvm.internal.Intrinsics.g(wireField, o0);
                    o0 = "messageType";
                    api.kotlin.jvm.internal.Intrinsics.g(messageType, o0);
                    o0 = "messageField";
                    api.kotlin.jvm.internal.Intrinsics.g(messageField, o0);
                    o0 = "builderType";
                    api.kotlin.jvm.internal.Intrinsics.g(builderType, o0);
                    ((api.E6.FieldOrOneOfBinding) self).$init();
                    ((api.E6.FieldBinding) self).messageField = messageField;
                    ((api.E6.FieldBinding) self).writeIdentityValues = writeIdentityValues;
                    ((api.E6.FieldBinding) self).classLoader = classLoader;
                    oA5 = ((api.com.squareup.wire.WireField) wireField).label();
                    ((api.E6.FieldBinding) self).label = oA5;
                    oA5 = ((api.java.lang.reflect.Field) messageField).getName();
                    classLoader = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA5, classLoader);
                    ((api.E6.FieldBinding) self).name = oA5;
                    oA5 = ((api.com.squareup.wire.WireField) wireField).jsonName();
                    ((api.E6.FieldBinding) self).wireFieldJsonName = oA5;
                    oA5 = ((api.com.squareup.wire.WireField) wireField).declaredName();
                    writeIdentityValues = ((api.java.lang.CharSequence) oA5).length();
                    if (writeIdentityValues != 0) { block = 2; continue; }
                case 1:
                    messageField = ((api.java.lang.reflect.Field) messageField).getName();
                    api.kotlin.jvm.internal.Intrinsics.f(messageField, classLoader);
                    block = 3; continue;
                case 2:
                    messageField = ((api.com.squareup.wire.WireField) wireField).declaredName();
                case 3:
                    ((api.E6.FieldBinding) self).declaredName = messageField;
                    iA3 = ((api.com.squareup.wire.WireField) wireField).tag();
                    ((api.E6.FieldBinding) self).tag = iA3;
                    messageField = ((api.com.squareup.wire.WireField) wireField).keyAdapter();
                    ((api.E6.FieldBinding) self).keyAdapterString = messageField;
                    messageField = ((api.com.squareup.wire.WireField) wireField).adapter();
                    ((api.E6.FieldBinding) self).adapterString = messageField;
                    iA3 = ((api.com.squareup.wire.WireField) wireField).redacted();
                    ((api.E6.FieldBinding) self).redacted = iA3;
                    messageField = ((api.E6.FieldBinding) self).s(builderType, wireField);
                    ((api.E6.FieldBinding) self).builderSetter = messageField;
                    wireField = ((api.E6.FieldBinding) self).r(builderType, wireField);
                    ((api.E6.FieldBinding) self).builderGetter = wireField;
                    wireField = ((api.E6.FieldBinding) self).u(messageType);
                    ((api.E6.FieldBinding) self).instanceGetter = wireField;
                    return;
            }
        }
    }

    /** p(LE6/a;)Ljava/lang/reflect/Field; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.E6.FieldBinding) arg1).messageField;
        return arg1;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message.class);
        arg1 = ((api.E6.FieldBinding) self).q(arg1);
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object getDeclaredName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.FieldBinding) self).declaredName;
        return o0;
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        arg1 = ((api.E6.FieldBinding) self).t(arg1);
        return arg1;
    }

    /** e()Lcom/squareup/wire/q; */
    public static Object getKeyAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.squareup.wire.q.Companion;
        o1 = ((api.E6.FieldBinding) self).keyAdapterString;
        o2 = ((api.E6.FieldBinding) self).classLoader;
        o0 = ((api.com.squareup.wire.ProtoAdapter$a$q$a) o0).d(o1, o2);
        return o0;
    }

    /** f()Lcom/squareup/wire/A$a; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.FieldBinding) self).label;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.FieldBinding) self).name;
        return o0;
    }

    /** h()Z */
    public static int getRedacted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E6.FieldBinding) self).redacted;
        return i0;
    }

    /** i()Lcom/squareup/wire/q; */
    public static Object getSingleAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.squareup.wire.q.Companion;
        o1 = ((api.E6.FieldBinding) self).adapterString;
        o2 = ((api.E6.FieldBinding) self).classLoader;
        o0 = ((api.com.squareup.wire.ProtoAdapter$a$q$a) o0).d(o1, o2);
        return o0;
    }

    /** j()I */
    public static int getTag(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E6.FieldBinding) self).tag;
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object getWireFieldJsonName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.FieldBinding) self).wireFieldJsonName;
        return o0;
    }

    /** l()Z */
    public static int isMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.FieldBinding) self).keyAdapterString;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m()Z */
    public static int isMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.FieldBinding) self).getSingleAdapter();
                    o0 = ((api.com.squareup.wire.q) o0).getType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.s7.JvmClassMapping.c(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.com.squareup.wire.Message.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.E6.FieldBinding) self).v(arg1, arg2);
        return;
    }

    /** o(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.E6.FieldBinding) self).w(arg1, arg2);
        return;
    }

    /** q(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object q(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = ((api.E6.FieldBinding) self).instanceGetter;
        message = ((api.kotlin.jvm.functions.Function1) o0).invoke(message);
        return message;
    }

    /** r(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function1; */
    public static Object r(Object self, Object builderType, Object wireField) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.KotlinConstructorBuilder$h.class;
                    i0 = ((api.java.lang.Class) builderType).isAssignableFrom(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    builderType = api.E6.FieldBinding$b.$allocate();
                    ((api.E6.FieldBinding$b) builderType).$init(wireField);
                    block = 4; continue;
                case 2:
                    try {
                        wireField = ((api.E6.FieldBinding) self).getName();
                        builderType = ((api.java.lang.Class) builderType).getField(wireField);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    wireField = api.E6.FieldBinding$c.$allocate();
                    ((api.E6.FieldBinding$c) wireField).$init(builderType);
                    builderType = wireField;
                case 4:
                    return builderType;
                case 5:
                    wireField = api.java.lang.AssertionError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No builder field ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    builderType = ((api.java.lang.Class) builderType).getName();
                    ((api.java.lang.StringBuilder) o0).append(builderType);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    builderType = ((api.E6.FieldBinding) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(builderType);
                    builderType = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.AssertionError) wireField).$init(builderType);
                    throw (Throwable) wireField;
            }
        }
    }

    /** s(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function2; */
    public static Object s(Object self, Object builderType, Object wireField) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.KotlinConstructorBuilder$h.class;
                    i0 = ((api.java.lang.Class) builderType).isAssignableFrom(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    builderType = api.E6.FieldBinding$d.$allocate();
                    ((api.E6.FieldBinding$d) builderType).$init(wireField);
                    block = 10; continue;
                case 2:
                    wireField = ((api.com.squareup.wire.WireField) wireField).label();
                    iA2 = ((api.com.squareup.wire.WireField$a) wireField).isOneOf();
                    i0 = 46;
                    if (iA2 == 0) { block = 8; continue; }
                case 3:
                    wireField = ((api.E6.FieldBinding) self).messageField;
                    wireField = ((api.java.lang.reflect.Field) wireField).getType();
                case 4:
                    try {
                        o1 = ((api.E6.FieldBinding) self).getName();
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) wireField};
                        builderType = ((api.java.lang.Class) builderType).getMethod(o1, o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    wireField = api.E6.FieldBinding$e.$allocate();
                    ((api.E6.FieldBinding$e) wireField).$init(builderType);
                case 6:
                    builderType = wireField;
                    block = 10; continue;
                case 7:
                    o1 = api.java.lang.AssertionError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No builder method ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    builderType = ((api.java.lang.Class) builderType).getName();
                    ((api.java.lang.StringBuilder) o2).append(builderType);
                    ((api.java.lang.StringBuilder) o2).append$3(i0);
                    builderType = ((api.E6.FieldBinding) self).getName();
                    ((api.java.lang.StringBuilder) o2).append(builderType);
                    iA1 = 40;
                    ((api.java.lang.StringBuilder) o2).append$3(iA1);
                    builderType = ((api.java.lang.Class) wireField).getName();
                    ((api.java.lang.StringBuilder) o2).append(builderType);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o2).append$3(iA1);
                    builderType = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.AssertionError) o1).$init(builderType);
                    throw (Throwable) o1;
                case 8:
                    try {
                        wireField = ((api.E6.FieldBinding) self).getName();
                        builderType = ((api.java.lang.Class) builderType).getField(wireField);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    wireField = api.E6.FieldBinding$f.$allocate();
                    ((api.E6.FieldBinding$f) wireField).$init(builderType);
                    block = 6; continue;
                case 10:
                    return builderType;
                case 11:
                    wireField = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No builder field ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    builderType = ((api.java.lang.Class) builderType).getName();
                    ((api.java.lang.StringBuilder) o1).append(builderType);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    builderType = ((api.E6.FieldBinding) self).getName();
                    ((api.java.lang.StringBuilder) o1).append(builderType);
                    builderType = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) wireField).$init(builderType);
                    throw (Throwable) wireField;
            }
        }
    }

    /** t(Lcom/squareup/wire/m$a;)Ljava/lang/Object; */
    public static Object t(Object self, Object builder) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o0 = ((api.E6.FieldBinding) self).builderGetter;
        builder = ((api.kotlin.jvm.functions.Function1) o0).invoke(builder);
        return builder;
    }

    /** u(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1; */
    public static Object u(Object self, Object messageType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.FieldBinding) self).messageField;
                    i0 = ((api.java.lang.reflect.Field) o0).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isPrivate(i0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.E6.FieldBinding) self).messageField;
                    o0 = ((api.java.lang.reflect.Field) o0).getName();
                    o1 = api.E6.FieldBinding.q;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.N8.Regex$k) o1).e(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "get";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 5; continue; }
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i3 = 0;
                    o3 = null;
                    i3 = ((api.java.lang.String) o0).charAt(i3);
                    o3 = api.java.lang.String.valueOf$2(i3);
                    o4 = "null cannot be cast to non-null type java.lang.String";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toUpperCase(o4);
                    o4 = "toUpperCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    i3 = 1;
                    o0 = ((api.java.lang.String) o0).substring(i3);
                    o3 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 6:
                    i1 = 0;
                    o1 = null;
                    messageType = ((api.java.lang.Class) messageType).getMethod(o0, o1);
                    o0 = api.E6.FieldBinding$g.$allocate();
                    ((api.E6.FieldBinding$g) o0).$init(messageType);
                    return o0;
                case 7:
                    messageType = api.E6.FieldBinding$h.$allocate();
                    ((api.E6.FieldBinding$h) messageType).$init(self);
                    return messageType;
            }
        }
    }

    /** v(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void v(Object self, Object builder, Object value) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o0 = ((api.E6.FieldBinding) self).builderSetter;
        ((api.kotlin.jvm.functions.Function2) o0).invoke(builder, value);
        return;
    }

    /** w(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void w(Object self, Object builder, Object value) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.E6.FieldBinding) self).getLabel();
                    i0 = ((api.com.squareup.wire.WireField$a) o0).isRepeated();
                    i1 = 46;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.E6.FieldBinding) self).t(builder);
                    i3 = api.kotlin.jvm.internal.TypeIntrinsics.n(o0);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    builder = "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, builder);
                    builder = api.kotlin.jvm.internal.TypeIntrinsics.c(o0);
                    ((api.java.util.List) builder).add(value);
                    block = 17; continue;
                case 3:
                    i3 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    o0 = api.f7.q.b1(o0);
                    ((api.java.util.List) o0).add(value);
                    ((api.E6.FieldBinding) self).v(builder, o0);
                    block = 17; continue;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.lang.Object) o0).$getClass();
                case 7:
                    builder = api.java.lang.ClassCastException.$allocate();
                    value = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) value).$init();
                    o0 = "Expected a list type, got ";
                    ((api.java.lang.StringBuilder) value).append(o0);
                    ((api.java.lang.StringBuilder) value).append$2(o2);
                    ((api.java.lang.StringBuilder) value).append$3(i1);
                    value = ((api.java.lang.StringBuilder) value).$toString();
                    ((api.java.lang.ClassCastException) builder).$init(value);
                    throw (Throwable) builder;
                case 8:
                    o0 = ((api.E6.FieldBinding) self).keyAdapterString;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 16; continue; }
                case 9:
                    o0 = ((api.E6.FieldBinding) self).t(builder);
                    i3 = api.kotlin.jvm.internal.TypeIntrinsics.o(o0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    value = bridge.Runtime.cast(value, api.java.util.Map.class);
                    ((api.java.util.Map) o0).putAll(value);
                    block = 17; continue;
                case 11:
                    i3 = (o0 instanceof api.java.util.Map ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    o0 = api.f7.L.w(o0);
                    value = bridge.Runtime.cast(value, api.java.util.Map.class);
                    ((api.java.util.Map) o0).putAll(value);
                    ((api.E6.FieldBinding) self).v(builder, o0);
                    block = 17; continue;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.lang.Object) o0).$getClass();
                case 15:
                    builder = api.java.lang.ClassCastException.$allocate();
                    value = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) value).$init();
                    o0 = "Expected a map type, got ";
                    ((api.java.lang.StringBuilder) value).append(o0);
                    ((api.java.lang.StringBuilder) value).append$2(o2);
                    ((api.java.lang.StringBuilder) value).append$3(i1);
                    value = ((api.java.lang.StringBuilder) value).$toString();
                    ((api.java.lang.ClassCastException) builder).$init(value);
                    throw (Throwable) builder;
                case 16:
                    ((api.E6.FieldBinding) self).v(builder, value);
                case 17:
                    return;
            }
        }
    }
}
