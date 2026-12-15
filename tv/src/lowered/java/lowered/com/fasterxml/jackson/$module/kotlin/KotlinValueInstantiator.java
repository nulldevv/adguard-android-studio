package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinValueInstantiator.kt (com.fasterxml.jackson.module.kotlin.KotlinValueInstantiator) */
public final class KotlinValueInstantiator {
    /** Lcom/fasterxml/jackson/module/kotlin/ReflectionCache; */
    public Object cache;
    public boolean nullIsSameAsDefault;
    public boolean nullToEmptyCollection;
    public boolean nullToEmptyMap;
    public boolean strictNullChecks;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V */
    public static void initialize(Object self, Object src, Object cache, int nullToEmptyCollection, int nullToEmptyMap, int nullIsSameAsDefault, int strictNullChecks) throws Throwable {
        Object o0 = null;
        o0 = "src";
        api.kotlin.jvm.internal.Intrinsics.f(src, o0);
        o0 = "cache";
        api.kotlin.jvm.internal.Intrinsics.f(cache, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).$init(src);
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) self).cache = cache;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) self).nullToEmptyCollection = nullToEmptyCollection;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) self).nullToEmptyMap = nullToEmptyMap;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) self).nullIsSameAsDefault = nullIsSameAsDefault;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) self).strictNullChecks = strictNullChecks;
        return;
    }

    /** hasInjectableValueId(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Z */
    public static int hasInjectableValueId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getInjectableValueId();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isPrimitive(LI6/j;)Z */
    public static int isPrimitive(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I6.KParameter) arg1).getType();
                    arg1 = api.K6.ReflectJvmMapping.getJavaType(arg1);
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    iA1 = ((api.java.lang.Class) arg1).isPrimitive();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** createFromObjectWith(Lcom/fasterxml/jackson/databind/DeserializationContext;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;)Ljava/lang/Object; */
    public static Object createFromObjectWith(Object self, Object ctxt, Object props, Object buffer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o20 = null, o21 = null, o22 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i19 = 0, i20 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = ctxt;
                    o3 = props;
                    o4 = buffer;
                    o0 = "ctxt";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    o0 = "props";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o1)._withArgsCreator;
                    i5 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    o6 = "_withArgsCreator";
                    if (i5 == 0) { block = 5; continue; }
                case 1:
                    o5 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).cache;
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o6);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getAnnotated();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o5).kotlinFromJava$2(o0);
                case 3:
                    o5 = o0;
                    block = 8; continue;
                case 4:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o2 = "null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>";
                    ((api.java.lang.NullPointerException) o0).$init(o2);
                    throw (Throwable) o0;
                case 5:
                    i5 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i5 == 0) { block = 134; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).cache;
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o6);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getAnnotated();
                    if (o0 == null) { block = 133; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o5).kotlinFromJava$3(o0);
                    block = 3; continue;
                case 8:
                    if (o5 == null) { block = 132; continue; }
                case 9:
                    o0 = api.J6.KCallables.getExtensionReceiverParameter(o5);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromObjectWith(ctxt, props, buffer);
                    return o0;
                case 11:
                    i0 = java.lang.reflect.Array.getLength(o3);
                    o6 = api.J6.KCallables.getInstanceParameter(o5);
                    i8 = 1;
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    i6 = i8;
                    block = 14; continue;
                case 13:
                    i6 = 0;
                    o6 = null;
                case 14:
                    i6 = i6 + i0;
                    o9 = new api.I6.KParameter[i6];
                    o10 = new api.java.lang.Object[i6];
                    o0 = api.J6.KCallables.getInstanceParameter(o5);
                    if (o0 == null) { block = 37; continue; }
                case 15:
                    o0 = api.J6.KCallables.getInstanceParameter(o5);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = ((api.I6.KParameter) o0).getType();
                    o0 = api.com.fasterxml.jackson.$module.kotlin.TypesKt.erasedType(o0);
                    o12 = api.A6.JvmClassMapping.e(o0);
                    i0 = ((api.kotlin.reflect.KClass) o12).isCompanion();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromObjectWith(ctxt, props, buffer);
                    return o0;
                case 17:
                    try {
                        o0 = ((api.kotlin.reflect.KClass) o12).getObjectInstance();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    i7 = 0;
                    o7 = null;
                case 19:
                    i11 = 0;
                    o11 = null;
                    block = 34; continue;
                case 20:
                    o0 = caughtError;
                    o13 = o0;
                    o0 = api.A6.JvmClassMapping.b(o12);
                    o0 = ((api.java.lang.Class) o0).getEnclosingClass();
                    o12 = "possibleCompanion.java.enclosingClass";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o12);
                    o0 = ((api.java.lang.Class) o0).getFields();
                    o12 = "possibleCompanion.java.enclosingClass.fields";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o12);
                    i12 = java.lang.reflect.Array.getLength(o0);
                    i14 = 0;
                    o14 = null;
                case 21:
                    if (i14 >= i12) { block = 25; continue; }
                case 22:
                    o15 = ((Object[]) o0)[i14];
                    o7 = "it";
                    api.kotlin.jvm.internal.Intrinsics.e(o15, o7);
                    o7 = ((api.java.lang.reflect.Field) o15).getName();
                    o11 = "Companion";
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o11);
                    if (i7 == 0) { block = 24; continue; }
                case 23:
                    block = 26; continue;
                case 24:
                    i14 = i14 + 1;
                    block = 21; continue;
                case 25:
                    i15 = 0;
                    o15 = null;
                case 26:
                    if (o15 == null) { block = 36; continue; }
                case 27:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o15).isAccessible();
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    o7 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getConfig();
                    o11 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
                    i7 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o7).isEnabled(o11);
                    if (i7 != 0) { block = 31; continue; }
                case 29:
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getConfig();
                    o7 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o7);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    ((api.java.lang.reflect.AccessibleObject) o15).setAccessible(i8);
                case 32:
                    i7 = 0;
                    o7 = null;
                    o0 = ((api.java.lang.reflect.Field) o15).get(o7);
                    if (o0 == null) { block = 35; continue; }
                case 33:
                    block = 19; continue;
                case 34:
                    ((Object[]) o10)[i11] = o0;
                    o0 = api.J6.KCallables.getInstanceParameter(o5);
                    ((Object[]) o9)[i11] = o0;
                    i0 = i8;
                    block = 38; continue;
                case 35:
                    throw (Throwable) o13;
                case 36:
                    throw (Throwable) o13;
                case 37:
                    i7 = 0;
                    o7 = null;
                    i0 = 0;
                    o0 = null;
                case 38:
                    o11 = api.J6.KCallables.getValueParameters(o5);
                    o11 = ((api.java.lang.Iterable) o11).iterator();
                    i12 = 0;
                    o12 = null;
                case 39:
                    i13 = ((api.java.util.Iterator) o11).hasNext();
                    if (i13 == 0) { block = 114; continue; }
                case 40:
                    o13 = ((api.java.util.Iterator) o11).next();
                    i14 = i12 + 1;
                    if (i12 >= 0) { block = 42; continue; }
                case 41:
                    api.n6.q.w();
                case 42:
                    o13 = bridge.Runtime.cast(o13, api.I6.KParameter.class);
                    o12 = ((Object[]) o3)[i12];
                    i15 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o4).hasParameter(o12);
                    i15 = i15 ^ i8;
                    if (i15 == 0) { block = 45; continue; }
                case 43:
                    i17 = ((api.I6.KParameter) o13).s();
                    if (i17 == 0) { block = 45; continue; }
                case 44:
                    block = 55; continue;
                case 45:
                    if (i15 == 0) { block = 52; continue; }
                case 46:
                    i17 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).isPrimitive(o13);
                    if (i17 != 0) { block = 52; continue; }
                case 47:
                    i17 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).hasInjectableValueId(o12);
                    if (i17 == 0) { block = 49; continue; }
                case 48:
                    block = 52; continue;
                case 49:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getValueDeserializer();
                    if (o7 == null) { block = 51; continue; }
                case 50:
                    o7 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o7).getNullValue(o2);
                    block = 57; continue;
                case 51:
                    i7 = 0;
                    o7 = null;
                    block = 57; continue;
                case 52:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o4).getParameter(o12);
                    i8 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).nullIsSameAsDefault;
                    if (i8 == 0) { block = 57; continue; }
                case 53:
                    if (o7 != null) { block = 57; continue; }
                case 54:
                    i8 = ((api.I6.KParameter) o13).s();
                    if (i8 == 0) { block = 57; continue; }
                case 55:
                    i12 = i14;
                case 56:
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    block = 39; continue;
                case 57:
                    o8 = "jsonProp.type";
                    if (o7 != null) { block = 63; continue; }
                case 58:
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).nullToEmptyCollection;
                    if (i3 == 0) { block = 60; continue; }
                case 59:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isCollectionLikeType();
                    if (i3 != 0) { block = 62; continue; }
                case 60:
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).nullToEmptyMap;
                    if (i3 == 0) { block = 63; continue; }
                case 61:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isMapLikeType();
                    if (i3 == 0) { block = 63; continue; }
                case 62:
                    o3 = api.com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getValueDeserializer();
                    ((api.com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider) o3).$init(o7);
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider) o3).getNullValue(o2);
                case 63:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = api.K6.ReflectJvmMapping.getJavaType(o3);
                    i3 = (o3 instanceof api.java.lang.reflect.TypeVariable ? 1 : 0);
                    o4 = "MissingKotlinParameterEx\u2026alueClass, jsonProp.name)";
                    o18 = o11;
                    o11 = "jsonProp.name";
                    i19 = i14;
                    o14 = "Instantiation of ";
                    if (o7 != null) { block = 66; continue; }
                case 64:
                    if (i15 == 0) { block = 66; continue; }
                case 65:
                    i15 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) o12).isRequired();
                    if (i15 != 0) { block = 70; continue; }
                case 66:
                    if (i3 != 0) { block = 71; continue; }
                case 67:
                    if (o7 != null) { block = 71; continue; }
                case 68:
                    o3 = ((api.I6.KParameter) o13).getType();
                    i3 = ((api.I6.KType) o3).k();
                    if (i3 == 0) { block = 70; continue; }
                case 69:
                    block = 71; continue;
                case 70:
                    o0 = api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getParser();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o14);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueTypeDesc();
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = " value failed for JSON property ";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getName();
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = " due to missing (therefore NULL) value for creator parameter ";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = ((api.I6.KParameter) o13).getName();
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o5 = " which is a non-nullable type";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) o0).$init(o13, o2, o3);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getName();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o11);
                    o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.wrapWithPath(o0, o2, o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    throw (Throwable) o0;
                case 71:
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinValueInstantiator) o1).strictNullChecks;
                    if (i3 == 0) { block = 112; continue; }
                case 72:
                    if (o7 == null) { block = 112; continue; }
                case 73:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isCollectionLikeType();
                    if (i3 == 0) { block = 83; continue; }
                case 74:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    i15 = 0;
                    o15 = null;
                    o3 = api.n6.q.p0(o3, i15);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    if (o3 == null) { block = 83; continue; }
                case 75:
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    if (o3 == null) { block = 83; continue; }
                case 76:
                    i3 = ((api.I6.KType) o3).k();
                    if (i3 != 0) { block = 83; continue; }
                case 77:
                    o3 = o7;
                    o3 = bridge.Runtime.cast(o3, api.java.util.Collection.class);
                    i15 = ((api.java.util.Collection) o3).isEmpty();
                    if (i15 == 0) { block = 79; continue; }
                case 78:
                    block = 83; continue;
                case 79:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 80:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 83; continue; }
                case 81:
                    o15 = ((api.java.util.Iterator) o3).next();
                    if (o15 != null) { block = 80; continue; }
                case 82:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    i15 = 0;
                    o15 = null;
                    o3 = ((api.java.util.List) o3).get(i15);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    o15 = "collection";
                    o20 = o3;
                    block = 84; continue;
                case 83:
                    i15 = 0;
                    o15 = null;
                    i20 = 0;
                    o20 = null;
                case 84:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isMapLikeType();
                    if (i3 == 0) { block = 94; continue; }
                case 85:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    o21 = o15;
                    i15 = 1;
                    o3 = api.n6.q.p0(o3, i15);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    if (o3 == null) { block = 95; continue; }
                case 86:
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    if (o3 == null) { block = 95; continue; }
                case 87:
                    i3 = ((api.I6.KType) o3).k();
                    if (i3 != 0) { block = 95; continue; }
                case 88:
                    o3 = o7;
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    i15 = ((api.java.util.Map) o3).isEmpty();
                    if (i15 == 0) { block = 90; continue; }
                case 89:
                    block = 95; continue;
                case 90:
                    o3 = ((api.java.util.Map) o3).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 91:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 95; continue; }
                case 92:
                    o15 = ((api.java.util.Iterator) o3).next();
                    o15 = bridge.Runtime.cast(o15, api.java.util.Map$Entry.class);
                    o15 = ((api.java.util.Map$Entry) o15).getValue();
                    if (o15 != null) { block = 91; continue; }
                case 93:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    i15 = 1;
                    o3 = ((api.java.util.List) o3).get(i15);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    o15 = "map";
                    o20 = o3;
                    block = 96; continue;
                case 94:
                    o21 = o15;
                case 95:
                    o15 = o21;
                case 96:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isArrayType();
                    if (i3 == 0) { block = 106; continue; }
                case 97:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    i8 = 0;
                    o8 = null;
                    o3 = api.n6.q.p0(o3, i8);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    if (o3 == null) { block = 106; continue; }
                case 98:
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    if (o3 == null) { block = 106; continue; }
                case 99:
                    i3 = ((api.I6.KType) o3).k();
                    if (i3 != 0) { block = 106; continue; }
                case 100:
                    o3 = o7;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    i8 = java.lang.reflect.Array.getLength(o3);
                    o21 = o15;
                    i15 = 0;
                    o15 = null;
                case 101:
                    if (i15 >= i8) { block = 105; continue; }
                case 102:
                    o22 = ((Object[]) o3)[i15];
                    if (o22 != null) { block = 104; continue; }
                case 103:
                    o3 = ((api.I6.KParameter) o13).getType();
                    o3 = ((api.I6.KType) o3).getArguments();
                    i8 = 0;
                    o8 = null;
                    o3 = ((api.java.util.List) o3).get(i8);
                    o3 = bridge.Runtime.cast(o3, api.I6.KTypeProjection.class);
                    o3 = ((api.I6.KTypeProjection) o3).c();
                    o15 = "array";
                    i16 = i8;
                    block = 108; continue;
                case 104:
                    i16 = 0;
                    o16 = null;
                    i15 = i15 + 1;
                    block = 101; continue;
                case 105:
                    i16 = 0;
                    o16 = null;
                    block = 107; continue;
                case 106:
                    o21 = o15;
                    block = 105; continue;
                case 107:
                    o3 = o20;
                    o15 = o21;
                case 108:
                    if (o15 == null) { block = 113; continue; }
                case 109:
                    if (o3 != null) { block = 111; continue; }
                case 110:
                    block = 113; continue;
                case 111:
                    o0 = api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getParser();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o14);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    i3 = 32;
                    ((api.java.lang.StringBuilder) o5).append$2(i3);
                    ((api.java.lang.StringBuilder) o5).append(o15);
                    o3 = " failed for JSON property ";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getName();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = " due to null value in a ";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o15);
                    o3 = " that does not allow null values";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.com.fasterxml.jackson.$module.kotlin.MissingKotlinParameterException) o0).$init(o13, o2, o3);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o12).getName();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o11);
                    o0 = api.com.fasterxml.jackson.$module.kotlin.ExtensionsKt.wrapWithPath(o0, o2, o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    throw (Throwable) o0;
                case 112:
                    i16 = 0;
                    o16 = null;
                case 113:
                    ((Object[]) o10)[i0] = o7;
                    ((Object[]) o9)[i0] = o13;
                    i0 = i0 + 1;
                    o3 = props;
                    o4 = buffer;
                    o11 = o18;
                    i12 = i19;
                    block = 56; continue;
                case 114:
                    i16 = 0;
                    o16 = null;
                    if (i0 != i6) { block = 117; continue; }
                case 115:
                    o0 = api.J6.KCallables.getInstanceParameter(o5);
                    if (o0 != null) { block = 117; continue; }
                case 116:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o1).$parent$createFromObjectWith(o2, o10);
                    block = 131; continue;
                case 117:
                    i0 = api.K6.KCallablesJvm.isAccessible(o5);
                    if (i0 != 0) { block = 121; continue; }
                case 118:
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getConfig();
                    o4 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o3).isEnabled(o4);
                    if (i3 != 0) { block = 120; continue; }
                case 119:
                    block = 121; continue;
                case 120:
                    i2 = 1;
                    block = 124; continue;
                case 121:
                    if (i0 == 0) { block = 125; continue; }
                case 122:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) ctxt).getConfig();
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o2);
                    if (i0 == 0) { block = 125; continue; }
                case 123:
                    block = 120; continue;
                case 124:
                    api.K6.KCallablesJvm.setIsAccessible(o5, i2);
                case 125:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i6);
                    i7 = i16;
                case 126:
                    if (i7 >= i6) { block = 130; continue; }
                case 127:
                    o3 = ((Object[]) o9)[i7];
                    i4 = i16 + 1;
                    if (o3 == null) { block = 129; continue; }
                case 128:
                    o8 = ((Object[]) o10)[i16];
                    ((api.java.util.Map) o0).put(o3, o8);
                case 129:
                    o3 = api.m6.Unit.a;
                    ((api.java.util.Collection) o2).add(o3);
                    i7 = i7 + 1;
                    i16 = i4;
                    block = 126; continue;
                case 130:
                    o0 = ((api.I6.KCallable) o5).callBy(o0);
                case 131:
                    return o0;
                case 132:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromObjectWith(ctxt, props, buffer);
                    return o0;
                case 133:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o2 = "null cannot be cast to non-null type java.lang.reflect.Method";
                    ((api.java.lang.NullPointerException) o0).$init(o2);
                    throw (Throwable) o0;
                case 134:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Expected a constructor or method to create a Kotlin object, instead found ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o1)._withArgsCreator;
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o6);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o3).getAnnotated();
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o2);
                    throw (Throwable) o0;
            }
        }
    }
}
