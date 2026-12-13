package com.fasterxml.jackson.module.kotlin;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.util.Set;
import p323e7.Unit;
import p334f7.Sets2;
import p552z7.PrimitiveRanges;
import p552z7.PrimitiveRanges2;
import p552z7.PrimitiveRanges3;
import p552z7.Range3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: KotlinModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 '2\u00020\u0001:\u0002('BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB'\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\rB1\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0012\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000b\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b&\u0010 ¨\u0006)"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "", "reflectionCacheSize", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "singletonSupport", "strictNullChecks", "<init>", "(IZZZLcom/fasterxml/jackson/module/kotlin/SingletonSupport;Z)V", "(IZZ)V", "(IZZZ)V", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "builder", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;)V", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "setupModule", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V", "", "Lkotlin/reflect/KClass;", "ignoredClassesForImplyingJsonCreator", "Ljava/util/Set;", "I", "getReflectionCacheSize", "()I", "Z", "getNullToEmptyCollection", "()Z", "getNullToEmptyMap", "getNullIsSameAsDefault", "Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "getSingletonSupport", "()Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "getStrictNullChecks", "Companion", "Builder", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class KotlinModule extends SimpleModule {
    public static final long serialVersionUID = 1;
    private final Set<KClass<?>> ignoredClassesForImplyingJsonCreator;
    private final boolean nullIsSameAsDefault;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;
    private final int reflectionCacheSize;
    private final SingletonSupport singletonSupport;
    private final boolean strictNullChecks;

    /* JADX INFO: compiled from: KotlinModule.kt */
    @Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0018"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "", "()V", "<set-?>", "", "nullIsSameAsDefault", "getNullIsSameAsDefault", "()Z", "nullToEmptyCollection", "getNullToEmptyCollection", "nullToEmptyMap", "getNullToEmptyMap", "", "reflectionCacheSize", "getReflectionCacheSize", "()I", "Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "singletonSupport", "getSingletonSupport", "()Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "strictNullChecks", "getStrictNullChecks", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
    public static final class Builder {
        private boolean nullIsSameAsDefault;
        private boolean nullToEmptyCollection;
        private boolean nullToEmptyMap;
        private int reflectionCacheSize = 512;
        private SingletonSupport singletonSupport = SingletonSupport.DISABLED;
        private boolean strictNullChecks;

        public final KotlinModule build() {
            return new KotlinModule(this, null);
        }

        public final boolean getNullIsSameAsDefault() {
            return this.nullIsSameAsDefault;
        }

        public final boolean getNullToEmptyCollection() {
            return this.nullToEmptyCollection;
        }

        public final boolean getNullToEmptyMap() {
            return this.nullToEmptyMap;
        }

        public final int getReflectionCacheSize() {
            return this.reflectionCacheSize;
        }

        public final SingletonSupport getSingletonSupport() {
            return this.singletonSupport;
        }

        public final boolean getStrictNullChecks() {
            return this.strictNullChecks;
        }

        public final Builder nullIsSameAsDefault(boolean nullIsSameAsDefault) {
            this.nullIsSameAsDefault = nullIsSameAsDefault;
            return this;
        }

        public final Builder nullToEmptyCollection(boolean nullToEmptyCollection) {
            this.nullToEmptyCollection = nullToEmptyCollection;
            return this;
        }

        public final Builder nullToEmptyMap(boolean nullToEmptyMap) {
            this.nullToEmptyMap = nullToEmptyMap;
            return this;
        }

        public final Builder reflectionCacheSize(int reflectionCacheSize) {
            this.reflectionCacheSize = reflectionCacheSize;
            return this;
        }

        public final Builder singletonSupport(SingletonSupport singletonSupport) {
            Intrinsics3.m34267g(singletonSupport, "singletonSupport");
            this.singletonSupport = singletonSupport;
            return this;
        }

        public final Builder strictNullChecks(boolean strictNullChecks) {
            this.strictNullChecks = strictNullChecks;
            return this;
        }
    }

    @Metadata(m34207bv = {1, 0, 3}, m34210k = 3, m34211mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SingletonSupport.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[SingletonSupport.DISABLED.ordinal()] = 1;
            iArr[SingletonSupport.CANONICALIZE.ordinal()] = 2;
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinModule$setupModule$1 */
    /* JADX INFO: compiled from: KotlinModule.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/lang/Class;", "clazz", "mixin", "Le7/E;", "invoke", "(Ljava/lang/Class;Ljava/lang/Class;)V", "addMixIn"}, m34210k = 3, m34211mv = {1, 4, 0})
    public static final class C72021 extends Lambda implements Function2<Class<?>, Class<?>, Unit> {
        final /* synthetic */ Module.SetupContext $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C72021(Module.SetupContext setupContext) {
            super(2);
            this.$context = setupContext;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Class<?> cls, Class<?> cls2) {
            invoke2(cls, cls2);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Class<?> clazz, Class<?> mixin) {
            Intrinsics3.m34267g(clazz, "clazz");
            Intrinsics3.m34267g(mixin, "mixin");
            this.$context.setMixInAnnotations(clazz, mixin);
        }
    }

    public KotlinModule() {
        this(0, false, false, false, null, false, 63, null);
    }

    public final boolean getNullIsSameAsDefault() {
        return this.nullIsSameAsDefault;
    }

    public final boolean getNullToEmptyCollection() {
        return this.nullToEmptyCollection;
    }

    public final boolean getNullToEmptyMap() {
        return this.nullToEmptyMap;
    }

    public final int getReflectionCacheSize() {
        return this.reflectionCacheSize;
    }

    public final SingletonSupport getSingletonSupport() {
        return this.singletonSupport;
    }

    public final boolean getStrictNullChecks() {
        return this.strictNullChecks;
    }

    @Override // com.fasterxml.jackson.databind.module.SimpleModule, com.fasterxml.jackson.databind.Module
    public void setupModule(Module.SetupContext context) {
        Intrinsics3.m34267g(context, "context");
        super.setupModule(context);
        if (!context.isEnabled(MapperFeature.USE_ANNOTATIONS)) {
            throw new IllegalStateException("The Jackson Kotlin module requires USE_ANNOTATIONS to be true or it cannot function");
        }
        ReflectionCache reflectionCache = new ReflectionCache(this.reflectionCacheSize);
        context.addValueInstantiators(new KotlinValueInstantiator2(reflectionCache, this.nullToEmptyCollection, this.nullToEmptyMap, this.nullIsSameAsDefault, this.strictNullChecks));
        if (WhenMappings.$EnumSwitchMapping$0[this.singletonSupport.ordinal()] == 2) {
            context.addBeanDeserializerModifier(KotlinBeanDeserializerModifier.INSTANCE);
        }
        context.insertAnnotationIntrospector(new KotlinAnnotationIntrospector(context, reflectionCache, this.nullToEmptyCollection, this.nullToEmptyMap, this.nullIsSameAsDefault));
        context.appendAnnotationIntrospector(new KotlinNamesAnnotationIntrospector(this, reflectionCache, this.ignoredClassesForImplyingJsonCreator));
        context.addDeserializers(new KotlinDeserializers());
        context.addSerializers(new KotlinSerializers());
        C72021 c72021 = new C72021(context);
        c72021.invoke2(PrimitiveRanges2.class, KotlinMixins.class);
        c72021.invoke2(PrimitiveRanges.class, KotlinMixins.class);
        c72021.invoke2(PrimitiveRanges3.class, KotlinMixins.class);
        c72021.invoke2(Range3.class, KotlinMixins.class);
    }

    public /* synthetic */ KotlinModule(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public /* synthetic */ KotlinModule(int i10, boolean z9, boolean z10, boolean z11, SingletonSupport singletonSupport, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 512 : i10, (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? SingletonSupport.DISABLED : singletonSupport, (i11 & 32) == 0 ? z12 : false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinModule(int i10, boolean z9, boolean z10, boolean z11, SingletonSupport singletonSupport, boolean z12) {
        super(PackageVersion.VERSION);
        Intrinsics3.m34267g(singletonSupport, "singletonSupport");
        this.reflectionCacheSize = i10;
        this.nullToEmptyCollection = z9;
        this.nullToEmptyMap = z10;
        this.nullIsSameAsDefault = z11;
        this.singletonSupport = singletonSupport;
        this.strictNullChecks = z12;
        this.ignoredClassesForImplyingJsonCreator = Sets2.m28321d();
    }

    public /* synthetic */ KotlinModule(int i10, boolean z9, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 512 : i10, (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? false : z10);
    }

    public /* synthetic */ KotlinModule(int i10, boolean z9, boolean z10) {
        this(i10, z9, z10, false, null, false, 48, null);
    }

    public /* synthetic */ KotlinModule(int i10, boolean z9, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 512 : i10, (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11);
    }

    public /* synthetic */ KotlinModule(int i10, boolean z9, boolean z10, boolean z11) {
        this(i10, z9, z10, z11, null, false, 48, null);
    }

    private KotlinModule(Builder builder) {
        this(builder.getReflectionCacheSize(), builder.getNullToEmptyCollection(), builder.getNullToEmptyMap(), builder.getNullIsSameAsDefault(), builder.getSingletonSupport(), builder.getStrictNullChecks());
    }
}
