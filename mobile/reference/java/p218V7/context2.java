package p218V7;

import p019B8.NewKotlinTypeChecker;
import p068G7.ReflectionTypes;
import p098J7.ModuleDescriptor;
import p098J7.SupertypeLoopChecker;
import p178R7.LookupTracker;
import p188S7.AnnotationTypeQualifierResolver;
import p188S7.JavaClassFinder;
import p188S7.JavaClassesTracker;
import p188S7.JavaModuleAnnotationsProvider;
import p188S7.JavaTypeEnhancementState;
import p198T7.JavaPropertyInitializerEvaluator;
import p198T7.JavaResolverCache;
import p198T7.SignaturePropagator;
import p248Y7.JavaSourceElementFactory2;
import p269a8.signatureEnhancement;
import p284b8.DeserializedDescriptorResolver;
import p284b8.KotlinClassFinder;
import p284b8.PackagePartProvider;
import p467r8.SyntheticJavaPartsProvider2;
import p478s8.SamConversionResolver;
import p522w8.ErrorReporter;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: V7.b, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context2 {

    /* JADX INFO: renamed from: a */
    public final StorageManager f11253a;

    /* JADX INFO: renamed from: b */
    public final JavaClassFinder f11254b;

    /* JADX INFO: renamed from: c */
    public final KotlinClassFinder f11255c;

    /* JADX INFO: renamed from: d */
    public final DeserializedDescriptorResolver f11256d;

    /* JADX INFO: renamed from: e */
    public final SignaturePropagator f11257e;

    /* JADX INFO: renamed from: f */
    public final ErrorReporter f11258f;

    /* JADX INFO: renamed from: g */
    public final JavaResolverCache f11259g;

    /* JADX INFO: renamed from: h */
    public final JavaPropertyInitializerEvaluator f11260h;

    /* JADX INFO: renamed from: i */
    public final SamConversionResolver f11261i;

    /* JADX INFO: renamed from: j */
    public final JavaSourceElementFactory2 f11262j;

    /* JADX INFO: renamed from: k */
    public final ModuleClassResolver f11263k;

    /* JADX INFO: renamed from: l */
    public final PackagePartProvider f11264l;

    /* JADX INFO: renamed from: m */
    public final SupertypeLoopChecker f11265m;

    /* JADX INFO: renamed from: n */
    public final LookupTracker f11266n;

    /* JADX INFO: renamed from: o */
    public final ModuleDescriptor f11267o;

    /* JADX INFO: renamed from: p */
    public final ReflectionTypes f11268p;

    /* JADX INFO: renamed from: q */
    public final AnnotationTypeQualifierResolver f11269q;

    /* JADX INFO: renamed from: r */
    public final signatureEnhancement f11270r;

    /* JADX INFO: renamed from: s */
    public final JavaClassesTracker f11271s;

    /* JADX INFO: renamed from: t */
    public final context3 f11272t;

    /* JADX INFO: renamed from: u */
    public final NewKotlinTypeChecker f11273u;

    /* JADX INFO: renamed from: v */
    public final JavaTypeEnhancementState f11274v;

    /* JADX INFO: renamed from: w */
    public final JavaModuleAnnotationsProvider f11275w;

    /* JADX INFO: renamed from: x */
    public final SyntheticJavaPartsProvider2 f11276x;

    public context2(StorageManager storageManager, JavaClassFinder finder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory2 sourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor module, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, signatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, context3 settings, NewKotlinTypeChecker kotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleResolver, SyntheticJavaPartsProvider2 syntheticPartsProvider) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(finder, "finder");
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics3.m34267g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics3.m34267g(signaturePropagator, "signaturePropagator");
        Intrinsics3.m34267g(errorReporter, "errorReporter");
        Intrinsics3.m34267g(javaResolverCache, "javaResolverCache");
        Intrinsics3.m34267g(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics3.m34267g(samConversionResolver, "samConversionResolver");
        Intrinsics3.m34267g(sourceElementFactory, "sourceElementFactory");
        Intrinsics3.m34267g(moduleClassResolver, "moduleClassResolver");
        Intrinsics3.m34267g(packagePartProvider, "packagePartProvider");
        Intrinsics3.m34267g(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics3.m34267g(lookupTracker, "lookupTracker");
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(reflectionTypes, "reflectionTypes");
        Intrinsics3.m34267g(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics3.m34267g(signatureEnhancement, "signatureEnhancement");
        Intrinsics3.m34267g(javaClassesTracker, "javaClassesTracker");
        Intrinsics3.m34267g(settings, "settings");
        Intrinsics3.m34267g(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics3.m34267g(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics3.m34267g(javaModuleResolver, "javaModuleResolver");
        Intrinsics3.m34267g(syntheticPartsProvider, "syntheticPartsProvider");
        this.f11253a = storageManager;
        this.f11254b = finder;
        this.f11255c = kotlinClassFinder;
        this.f11256d = deserializedDescriptorResolver;
        this.f11257e = signaturePropagator;
        this.f11258f = errorReporter;
        this.f11259g = javaResolverCache;
        this.f11260h = javaPropertyInitializerEvaluator;
        this.f11261i = samConversionResolver;
        this.f11262j = sourceElementFactory;
        this.f11263k = moduleClassResolver;
        this.f11264l = packagePartProvider;
        this.f11265m = supertypeLoopChecker;
        this.f11266n = lookupTracker;
        this.f11267o = module;
        this.f11268p = reflectionTypes;
        this.f11269q = annotationTypeQualifierResolver;
        this.f11270r = signatureEnhancement;
        this.f11271s = javaClassesTracker;
        this.f11272t = settings;
        this.f11273u = kotlinTypeChecker;
        this.f11274v = javaTypeEnhancementState;
        this.f11275w = javaModuleResolver;
        this.f11276x = syntheticPartsProvider;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationTypeQualifierResolver m12716a() {
        return this.f11269q;
    }

    /* JADX INFO: renamed from: b */
    public final DeserializedDescriptorResolver m12717b() {
        return this.f11256d;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorReporter m12718c() {
        return this.f11258f;
    }

    /* JADX INFO: renamed from: d */
    public final JavaClassFinder m12719d() {
        return this.f11254b;
    }

    /* JADX INFO: renamed from: e */
    public final JavaClassesTracker m12720e() {
        return this.f11271s;
    }

    /* JADX INFO: renamed from: f */
    public final JavaModuleAnnotationsProvider m12721f() {
        return this.f11275w;
    }

    /* JADX INFO: renamed from: g */
    public final JavaPropertyInitializerEvaluator m12722g() {
        return this.f11260h;
    }

    /* JADX INFO: renamed from: h */
    public final JavaResolverCache m12723h() {
        return this.f11259g;
    }

    /* JADX INFO: renamed from: i */
    public final JavaTypeEnhancementState m12724i() {
        return this.f11274v;
    }

    /* JADX INFO: renamed from: j */
    public final KotlinClassFinder m12725j() {
        return this.f11255c;
    }

    /* JADX INFO: renamed from: k */
    public final NewKotlinTypeChecker m12726k() {
        return this.f11273u;
    }

    /* JADX INFO: renamed from: l */
    public final LookupTracker m12727l() {
        return this.f11266n;
    }

    /* JADX INFO: renamed from: m */
    public final ModuleDescriptor m12728m() {
        return this.f11267o;
    }

    /* JADX INFO: renamed from: n */
    public final ModuleClassResolver m12729n() {
        return this.f11263k;
    }

    /* JADX INFO: renamed from: o */
    public final PackagePartProvider m12730o() {
        return this.f11264l;
    }

    /* JADX INFO: renamed from: p */
    public final ReflectionTypes m12731p() {
        return this.f11268p;
    }

    /* JADX INFO: renamed from: q */
    public final context3 m12732q() {
        return this.f11272t;
    }

    /* JADX INFO: renamed from: r */
    public final signatureEnhancement m12733r() {
        return this.f11270r;
    }

    /* JADX INFO: renamed from: s */
    public final SignaturePropagator m12734s() {
        return this.f11257e;
    }

    /* JADX INFO: renamed from: t */
    public final JavaSourceElementFactory2 m12735t() {
        return this.f11262j;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m12736u() {
        return this.f11253a;
    }

    /* JADX INFO: renamed from: v */
    public final SupertypeLoopChecker m12737v() {
        return this.f11265m;
    }

    /* JADX INFO: renamed from: w */
    public final SyntheticJavaPartsProvider2 m12738w() {
        return this.f11276x;
    }

    /* JADX INFO: renamed from: x */
    public final context2 m12739x(JavaResolverCache javaResolverCache) {
        Intrinsics3.m34267g(javaResolverCache, "javaResolverCache");
        return new context2(this.f11253a, this.f11254b, this.f11255c, this.f11256d, this.f11257e, this.f11258f, javaResolverCache, this.f11260h, this.f11261i, this.f11262j, this.f11263k, this.f11264l, this.f11265m, this.f11266n, this.f11267o, this.f11268p, this.f11269q, this.f11270r, this.f11271s, this.f11272t, this.f11273u, this.f11274v, this.f11275w, null, 8388608, null);
    }

    public /* synthetic */ context2(StorageManager storageManager, JavaClassFinder javaClassFinder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory2 javaSourceElementFactory2, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor moduleDescriptor, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, signatureEnhancement signatureenhancement, JavaClassesTracker javaClassesTracker, context3 context3Var, NewKotlinTypeChecker newKotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleAnnotationsProvider, SyntheticJavaPartsProvider2 syntheticJavaPartsProvider2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, javaPropertyInitializerEvaluator, samConversionResolver, javaSourceElementFactory2, moduleClassResolver, packagePartProvider, supertypeLoopChecker, lookupTracker, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, signatureenhancement, javaClassesTracker, context3Var, newKotlinTypeChecker, javaTypeEnhancementState, javaModuleAnnotationsProvider, (i10 & 8388608) != 0 ? SyntheticJavaPartsProvider2.f39588a.m37802a() : syntheticJavaPartsProvider2);
    }
}
