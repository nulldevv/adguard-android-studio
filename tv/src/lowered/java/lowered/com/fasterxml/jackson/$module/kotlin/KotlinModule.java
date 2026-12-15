package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinModule.kt (com.fasterxml.jackson.module.kotlin.KotlinModule) */
public final class KotlinModule {
    /** Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Companion; */
    public static Object Companion;
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Set; */
    public Object ignoredClassesForImplyingJsonCreator;
    public boolean nullIsSameAsDefault;
    public boolean nullToEmptyCollection;
    public boolean nullToEmptyMap;
    public int reflectionCacheSize;
    /** Lcom/fasterxml/jackson/module/kotlin/SingletonSupport; */
    public Object singletonSupport;
    public boolean strictNullChecks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Companion) o0).$init(o1);
        api.com.fasterxml.jackson.$module.kotlin.KotlinModule.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) o0).$init(i1, i2, i3, i4, o5, i6, i7, o8);
        return;
    }

    /** <init>(IZZ)V */
    public static void initialize$2(Object self, int reflectionCacheSize, int nullToEmptyCollection, int nullToEmptyMap) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 48;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = reflectionCacheSize;
        i2 = nullToEmptyCollection;
        i3 = nullToEmptyMap;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) o0).$init(i1, i2, i3, i4, o5, i6, i7, o8);
        return;
    }

    /** <init>(IZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 512;
                case 2:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(IZZZ)V */
    public static void initialize$4(Object self, int reflectionCacheSize, int nullToEmptyCollection, int nullToEmptyMap, int nullIsSameAsDefault) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 48;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = reflectionCacheSize;
        i2 = nullToEmptyCollection;
        i3 = nullToEmptyMap;
        i4 = nullIsSameAsDefault;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) o0).$init(i1, i2, i3, i4, o5, i6, i7, o8);
        return;
    }

    /** <init>(IZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$5(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 512;
                case 2:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = i0;
                case 8:
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** <init>(IZZZLcom/fasterxml/jackson/module/kotlin/SingletonSupport;Z)V */
    public static void initialize$6(Object self, int reflectionCacheSize, int nullToEmptyCollection, int nullToEmptyMap, int nullIsSameAsDefault, Object singletonSupport, int strictNullChecks) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "singletonSupport";
        api.kotlin.jvm.internal.Intrinsics.f(singletonSupport, o0);
        o0 = api.com.fasterxml.jackson.$module.kotlin.PackageVersion.VERSION;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(o0);
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).reflectionCacheSize = reflectionCacheSize;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyCollection = nullToEmptyCollection;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyMap = nullToEmptyMap;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullIsSameAsDefault = nullIsSameAsDefault;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).singletonSupport = singletonSupport;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).strictNullChecks = strictNullChecks;
        oA1 = api.n6.V.d();
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).ignoredClassesForImplyingJsonCreator = oA1;
        return;
    }

    /** <init>(IZZZLcom/fasterxml/jackson/module/kotlin/SingletonSupport;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$7(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o3 = null, oA2 = null, oA7 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 512;
                case 2:
                    iA8 = arg7 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    iA8 = i0;
                    block = 5; continue;
                case 4:
                    iA8 = arg2;
                case 5:
                    arg2 = arg7 & 4;
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i1 = i0;
                    block = 8; continue;
                case 7:
                    i1 = arg3;
                case 8:
                    arg2 = arg7 & 8;
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    i2 = i0;
                    block = 11; continue;
                case 10:
                    i2 = arg4;
                case 11:
                    arg2 = arg7 & 16;
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    arg5 = api.com.fasterxml.jackson.$module.kotlin.SingletonSupport.DISABLED;
                case 13:
                    o3 = arg5;
                    arg2 = arg7 & 32;
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = arg6;
                case 16:
                    oA2 = self;
                    arg3 = arg1;
                    arg4 = iA8;
                    iA5 = i1;
                    arg6 = i2;
                    oA7 = o3;
                    iA8 = i0;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) oA2).$init(arg3, arg4, iA5, arg6, oA7, iA8);
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;)V */
    public static void initialize$8(Object self, Object builder) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        i1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getReflectionCacheSize();
        i2 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getNullToEmptyCollection();
        i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getNullToEmptyMap();
        i4 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getNullIsSameAsDefault();
        o5 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getSingletonSupport();
        i6 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$Builder) builder).getStrictNullChecks();
        o0 = self;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) o0).$init(i1, i2, i3, i4, o5, i6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;Lkotlin/jvm/internal/h;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).$init(arg1);
        return;
    }

    /** getNullIsSameAsDefault()Z */
    public static int getNullIsSameAsDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullIsSameAsDefault;
        return i0;
    }

    /** getNullToEmptyCollection()Z */
    public static int getNullToEmptyCollection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyCollection;
        return i0;
    }

    /** getNullToEmptyMap()Z */
    public static int getNullToEmptyMap(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyMap;
        return i0;
    }

    /** getReflectionCacheSize()I */
    public static int getReflectionCacheSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).reflectionCacheSize;
        return i0;
    }

    /** getSingletonSupport()Lcom/fasterxml/jackson/module/kotlin/SingletonSupport; */
    public static Object getSingletonSupport(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).singletonSupport;
        return o0;
    }

    /** getStrictNullChecks()Z */
    public static int getStrictNullChecks(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).strictNullChecks;
        return i0;
    }

    /** setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V */
    public static void setupModule(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$parent$setupModule(context);
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_ANNOTATIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).isEnabled$2(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.$module.kotlin.ReflectionCache.$allocate();
                    i1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).reflectionCacheSize;
                    ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o0).$init(i1);
                    o7 = api.com.fasterxml.jackson.$module.kotlin.KotlinInstantiators.$allocate();
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyCollection;
                    i4 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyMap;
                    i5 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullIsSameAsDefault;
                    i6 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).strictNullChecks;
                    o1 = o7;
                    o2 = o0;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinInstantiators) o1).$init(o2, i3, i4, i5, i6);
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).addValueInstantiators(o7);
                    o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).singletonSupport;
                    o2 = api.com.fasterxml.jackson.$module.kotlin.KotlinModule$WhenMappings.$EnumSwitchMapping$0;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.com.fasterxml.jackson.$module.kotlin.KotlinBeanDeserializerModifier.INSTANCE;
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).addBeanDeserializerModifier(o1);
                case 4:
                    o7 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.$allocate();
                    i4 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyCollection;
                    i5 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullToEmptyMap;
                    i6 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).nullIsSameAsDefault;
                    o1 = o7;
                    o2 = context;
                    o3 = o0;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) o1).$init(o2, o3, i4, i5, i6);
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).insertAnnotationIntrospector(o7);
                    o1 = api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector.$allocate();
                    o2 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule) self).ignoredClassesForImplyingJsonCreator;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) o1).$init(self, o0, o2);
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).appendAnnotationIntrospector(o1);
                    o0 = api.com.fasterxml.jackson.$module.kotlin.KotlinDeserializers.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinDeserializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).addDeserializers(o0);
                    o0 = api.com.fasterxml.jackson.$module.kotlin.KotlinSerializers.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinSerializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) context).addSerializers(o0);
                    o0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1) o0).$init(context);
                    context = api.H6.PrimitiveRanges$h.class;
                    o1 = api.com.fasterxml.jackson.$module.kotlin.ClosedRangeMixin.class;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1) o0).invoke(context, o1);
                    context = api.H6.PrimitiveRanges$c.class;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1) o0).invoke(context, o1);
                    context = api.H6.PrimitiveRanges$k.class;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1) o0).invoke(context, o1);
                    context = api.H6.Range.class;
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinModule$setupModule$1) o0).invoke(context, o1);
                    return;
                case 5:
                    context = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The Jackson Kotlin module requires USE_ANNOTATIONS to be true or it cannot function";
                    ((api.java.lang.IllegalStateException) context).$init(o0);
                    throw (Throwable) context;
            }
        }
    }
}
