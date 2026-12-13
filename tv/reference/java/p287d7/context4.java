package p287d7;

import p008A7.SamConversionResolver;
import p044E7.ErrorReporter;
import p071H7.StorageManager;
import p089J7.NewKotlinTypeChecker;
import p133O6.ReflectionTypes;
import p160R6.ModuleDescriptor;
import p160R6.SupertypeLoopChecker;
import p232Z6.LookupTracker;
import p242a7.AnnotationTypeQualifierResolver;
import p242a7.JavaClassFinder;
import p242a7.JavaClassesTracker;
import p242a7.JavaModuleAnnotationsProvider;
import p242a7.JavaTypeEnhancementState;
import p256b7.JavaPropertyInitializerEvaluator;
import p256b7.JavaResolverCache;
import p256b7.SignaturePropagator;
import p317g7.JavaSourceElementFactory2;
import p337i7.signatureEnhancement;
import p347j7.DeserializedDescriptorResolver;
import p347j7.KotlinClassFinder;
import p347j7.PackagePartProvider;
import p507z7.SyntheticJavaPartsProvider2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.b, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context4 {

    /* JADX INFO: renamed from: a */
    public final StorageManager f12143a;

    /* JADX INFO: renamed from: b */
    public final JavaClassFinder f12144b;

    /* JADX INFO: renamed from: c */
    public final KotlinClassFinder f12145c;

    /* JADX INFO: renamed from: d */
    public final DeserializedDescriptorResolver f12146d;

    /* JADX INFO: renamed from: e */
    public final SignaturePropagator f12147e;

    /* JADX INFO: renamed from: f */
    public final ErrorReporter f12148f;

    /* JADX INFO: renamed from: g */
    public final JavaResolverCache f12149g;

    /* JADX INFO: renamed from: h */
    public final JavaPropertyInitializerEvaluator f12150h;

    /* JADX INFO: renamed from: i */
    public final SamConversionResolver f12151i;

    /* JADX INFO: renamed from: j */
    public final JavaSourceElementFactory2 f12152j;

    /* JADX INFO: renamed from: k */
    public final ModuleClassResolver f12153k;

    /* JADX INFO: renamed from: l */
    public final PackagePartProvider f12154l;

    /* JADX INFO: renamed from: m */
    public final SupertypeLoopChecker f12155m;

    /* JADX INFO: renamed from: n */
    public final LookupTracker f12156n;

    /* JADX INFO: renamed from: o */
    public final ModuleDescriptor f12157o;

    /* JADX INFO: renamed from: p */
    public final ReflectionTypes f12158p;

    /* JADX INFO: renamed from: q */
    public final AnnotationTypeQualifierResolver f12159q;

    /* JADX INFO: renamed from: r */
    public final signatureEnhancement f12160r;

    /* JADX INFO: renamed from: s */
    public final JavaClassesTracker f12161s;

    /* JADX INFO: renamed from: t */
    public final context5 f12162t;

    /* JADX INFO: renamed from: u */
    public final NewKotlinTypeChecker f12163u;

    /* JADX INFO: renamed from: v */
    public final JavaTypeEnhancementState f12164v;

    /* JADX INFO: renamed from: w */
    public final JavaModuleAnnotationsProvider f12165w;

    /* JADX INFO: renamed from: x */
    public final SyntheticJavaPartsProvider2 f12166x;

    public context4(StorageManager storageManager, JavaClassFinder finder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory2 sourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor module, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, signatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, context5 settings, NewKotlinTypeChecker kotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleResolver, SyntheticJavaPartsProvider2 syntheticPartsProvider) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(finder, "finder");
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m19859f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.m19859f(signaturePropagator, "signaturePropagator");
        Intrinsics.m19859f(errorReporter, "errorReporter");
        Intrinsics.m19859f(javaResolverCache, "javaResolverCache");
        Intrinsics.m19859f(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics.m19859f(samConversionResolver, "samConversionResolver");
        Intrinsics.m19859f(sourceElementFactory, "sourceElementFactory");
        Intrinsics.m19859f(moduleClassResolver, "moduleClassResolver");
        Intrinsics.m19859f(packagePartProvider, "packagePartProvider");
        Intrinsics.m19859f(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics.m19859f(lookupTracker, "lookupTracker");
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(reflectionTypes, "reflectionTypes");
        Intrinsics.m19859f(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.m19859f(signatureEnhancement, "signatureEnhancement");
        Intrinsics.m19859f(javaClassesTracker, "javaClassesTracker");
        Intrinsics.m19859f(settings, "settings");
        Intrinsics.m19859f(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.m19859f(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.m19859f(javaModuleResolver, "javaModuleResolver");
        Intrinsics.m19859f(syntheticPartsProvider, "syntheticPartsProvider");
        this.f12143a = storageManager;
        this.f12144b = finder;
        this.f12145c = kotlinClassFinder;
        this.f12146d = deserializedDescriptorResolver;
        this.f12147e = signaturePropagator;
        this.f12148f = errorReporter;
        this.f12149g = javaResolverCache;
        this.f12150h = javaPropertyInitializerEvaluator;
        this.f12151i = samConversionResolver;
        this.f12152j = sourceElementFactory;
        this.f12153k = moduleClassResolver;
        this.f12154l = packagePartProvider;
        this.f12155m = supertypeLoopChecker;
        this.f12156n = lookupTracker;
        this.f12157o = module;
        this.f12158p = reflectionTypes;
        this.f12159q = annotationTypeQualifierResolver;
        this.f12160r = signatureEnhancement;
        this.f12161s = javaClassesTracker;
        this.f12162t = settings;
        this.f12163u = kotlinTypeChecker;
        this.f12164v = javaTypeEnhancementState;
        this.f12165w = javaModuleResolver;
        this.f12166x = syntheticPartsProvider;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationTypeQualifierResolver m14376a() {
        return this.f12159q;
    }

    /* JADX INFO: renamed from: b */
    public final DeserializedDescriptorResolver m14377b() {
        return this.f12146d;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorReporter m14378c() {
        return this.f12148f;
    }

    /* JADX INFO: renamed from: d */
    public final JavaClassFinder m14379d() {
        return this.f12144b;
    }

    /* JADX INFO: renamed from: e */
    public final JavaClassesTracker m14380e() {
        return this.f12161s;
    }

    /* JADX INFO: renamed from: f */
    public final JavaModuleAnnotationsProvider m14381f() {
        return this.f12165w;
    }

    /* JADX INFO: renamed from: g */
    public final JavaPropertyInitializerEvaluator m14382g() {
        return this.f12150h;
    }

    /* JADX INFO: renamed from: h */
    public final JavaResolverCache m14383h() {
        return this.f12149g;
    }

    /* JADX INFO: renamed from: i */
    public final JavaTypeEnhancementState m14384i() {
        return this.f12164v;
    }

    /* JADX INFO: renamed from: j */
    public final KotlinClassFinder m14385j() {
        return this.f12145c;
    }

    /* JADX INFO: renamed from: k */
    public final NewKotlinTypeChecker m14386k() {
        return this.f12163u;
    }

    /* JADX INFO: renamed from: l */
    public final LookupTracker m14387l() {
        return this.f12156n;
    }

    /* JADX INFO: renamed from: m */
    public final ModuleDescriptor m14388m() {
        return this.f12157o;
    }

    /* JADX INFO: renamed from: n */
    public final ModuleClassResolver m14389n() {
        return this.f12153k;
    }

    /* JADX INFO: renamed from: o */
    public final PackagePartProvider m14390o() {
        return this.f12154l;
    }

    /* JADX INFO: renamed from: p */
    public final ReflectionTypes m14391p() {
        return this.f12158p;
    }

    /* JADX INFO: renamed from: q */
    public final context5 m14392q() {
        return this.f12162t;
    }

    /* JADX INFO: renamed from: r */
    public final signatureEnhancement m14393r() {
        return this.f12160r;
    }

    /* JADX INFO: renamed from: s */
    public final SignaturePropagator m14394s() {
        return this.f12147e;
    }

    /* JADX INFO: renamed from: t */
    public final JavaSourceElementFactory2 m14395t() {
        return this.f12152j;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m14396u() {
        return this.f12143a;
    }

    /* JADX INFO: renamed from: v */
    public final SupertypeLoopChecker m14397v() {
        return this.f12155m;
    }

    /* JADX INFO: renamed from: w */
    public final SyntheticJavaPartsProvider2 m14398w() {
        return this.f12166x;
    }

    /* JADX INFO: renamed from: x */
    public final context4 m14399x(JavaResolverCache javaResolverCache) {
        Intrinsics.m19859f(javaResolverCache, "javaResolverCache");
        return new context4(this.f12143a, this.f12144b, this.f12145c, this.f12146d, this.f12147e, this.f12148f, javaResolverCache, this.f12150h, this.f12151i, this.f12152j, this.f12153k, this.f12154l, this.f12155m, this.f12156n, this.f12157o, this.f12158p, this.f12159q, this.f12160r, this.f12161s, this.f12162t, this.f12163u, this.f12164v, this.f12165w, null, 8388608, null);
    }

    public /* synthetic */ context4(StorageManager storageManager, JavaClassFinder javaClassFinder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory2 javaSourceElementFactory2, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor moduleDescriptor, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, signatureEnhancement signatureenhancement, JavaClassesTracker javaClassesTracker, context5 context5Var, NewKotlinTypeChecker newKotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleAnnotationsProvider, SyntheticJavaPartsProvider2 syntheticJavaPartsProvider2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, javaPropertyInitializerEvaluator, samConversionResolver, javaSourceElementFactory2, moduleClassResolver, packagePartProvider, supertypeLoopChecker, lookupTracker, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, signatureenhancement, javaClassesTracker, context5Var, newKotlinTypeChecker, javaTypeEnhancementState, javaModuleAnnotationsProvider, (i9 & 8388608) != 0 ? SyntheticJavaPartsProvider2.f21998a.m26407a() : syntheticJavaPartsProvider2);
    }
}
