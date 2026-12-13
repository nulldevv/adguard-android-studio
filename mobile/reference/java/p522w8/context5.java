package p522w8;

import java.util.List;
import p009A8.TypeAttributeTranslator;
import p009A8.TypeAttributeTranslator2;
import p019B8.NewKotlinTypeChecker;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider;
import p108K7.AnnotationDescriptor;
import p118L7.AdditionalClassPartsProvider;
import p118L7.ClassDescriptorFactory;
import p118L7.PlatformDependentDeclarationFilter;
import p178R7.LookupTracker;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.ClassId;
import p390k8.ExtensionRegistryLite2;
import p434o8.AbstractC9874g;
import p478s8.SamConversionResolver;
import p543y8.DeserializedContainerSource2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.k, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context5 {

    /* JADX INFO: renamed from: a */
    public final StorageManager f41600a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f41601b;

    /* JADX INFO: renamed from: c */
    public final DeserializationConfiguration f41602c;

    /* JADX INFO: renamed from: d */
    public final ClassDataFinder f41603d;

    /* JADX INFO: renamed from: e */
    public final AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> f41604e;

    /* JADX INFO: renamed from: f */
    public final PackageFragmentProvider f41605f;

    /* JADX INFO: renamed from: g */
    public final LocalClassifierTypeSettings f41606g;

    /* JADX INFO: renamed from: h */
    public final ErrorReporter f41607h;

    /* JADX INFO: renamed from: i */
    public final LookupTracker f41608i;

    /* JADX INFO: renamed from: j */
    public final FlexibleTypeDeserializer f41609j;

    /* JADX INFO: renamed from: k */
    public final Iterable<ClassDescriptorFactory> f41610k;

    /* JADX INFO: renamed from: l */
    public final NotFoundClasses f41611l;

    /* JADX INFO: renamed from: m */
    public final ContractDeserializer f41612m;

    /* JADX INFO: renamed from: n */
    public final AdditionalClassPartsProvider f41613n;

    /* JADX INFO: renamed from: o */
    public final PlatformDependentDeclarationFilter f41614o;

    /* JADX INFO: renamed from: p */
    public final ExtensionRegistryLite2 f41615p;

    /* JADX INFO: renamed from: q */
    public final NewKotlinTypeChecker f41616q;

    /* JADX INFO: renamed from: r */
    public final SamConversionResolver f41617r;

    /* JADX INFO: renamed from: s */
    public final List<TypeAttributeTranslator> f41618s;

    /* JADX INFO: renamed from: t */
    public final EnumEntriesDeserializationSupport f41619t;

    /* JADX INFO: renamed from: u */
    public final ClassDeserializer f41620u;

    /* JADX WARN: Multi-variable type inference failed */
    public context5(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader<? extends AnnotationDescriptor, ? extends AbstractC9874g<?>> annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable<? extends ClassDescriptorFactory> fictitiousClassDescriptorFactories, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite2 extensionRegistryLite, NewKotlinTypeChecker kotlinTypeChecker, SamConversionResolver samConversionResolver, List<? extends TypeAttributeTranslator> typeAttributeTranslators, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(configuration, "configuration");
        Intrinsics3.m34267g(classDataFinder, "classDataFinder");
        Intrinsics3.m34267g(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics3.m34267g(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics3.m34267g(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics3.m34267g(errorReporter, "errorReporter");
        Intrinsics3.m34267g(lookupTracker, "lookupTracker");
        Intrinsics3.m34267g(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics3.m34267g(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        Intrinsics3.m34267g(contractDeserializer, "contractDeserializer");
        Intrinsics3.m34267g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics3.m34267g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics3.m34267g(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics3.m34267g(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics3.m34267g(samConversionResolver, "samConversionResolver");
        Intrinsics3.m34267g(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics3.m34267g(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f41600a = storageManager;
        this.f41601b = moduleDescriptor;
        this.f41602c = configuration;
        this.f41603d = classDataFinder;
        this.f41604e = annotationAndConstantLoader;
        this.f41605f = packageFragmentProvider;
        this.f41606g = localClassifierTypeSettings;
        this.f41607h = errorReporter;
        this.f41608i = lookupTracker;
        this.f41609j = flexibleTypeDeserializer;
        this.f41610k = fictitiousClassDescriptorFactories;
        this.f41611l = notFoundClasses;
        this.f41612m = contractDeserializer;
        this.f41613n = additionalClassPartsProvider;
        this.f41614o = platformDependentDeclarationFilter;
        this.f41615p = extensionRegistryLite;
        this.f41616q = kotlinTypeChecker;
        this.f41617r = samConversionResolver;
        this.f41618s = typeAttributeTranslators;
        this.f41619t = enumEntriesDeserializationSupport;
        this.f41620u = new ClassDeserializer(this);
    }

    /* JADX INFO: renamed from: a */
    public final context6 m39646a(PackageFragmentDescriptor descriptor, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        return new context6(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, deserializedContainerSource2, null, Collections4.m28624m());
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m39647b(ClassId classId) {
        Intrinsics3.m34267g(classId, "classId");
        return ClassDeserializer.m39637e(this.f41620u, classId, null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final AdditionalClassPartsProvider m39648c() {
        return this.f41613n;
    }

    /* JADX INFO: renamed from: d */
    public final AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> m39649d() {
        return this.f41604e;
    }

    /* JADX INFO: renamed from: e */
    public final ClassDataFinder m39650e() {
        return this.f41603d;
    }

    /* JADX INFO: renamed from: f */
    public final ClassDeserializer m39651f() {
        return this.f41620u;
    }

    /* JADX INFO: renamed from: g */
    public final DeserializationConfiguration m39652g() {
        return this.f41602c;
    }

    /* JADX INFO: renamed from: h */
    public final ContractDeserializer m39653h() {
        return this.f41612m;
    }

    /* JADX INFO: renamed from: i */
    public final EnumEntriesDeserializationSupport m39654i() {
        return this.f41619t;
    }

    /* JADX INFO: renamed from: j */
    public final ErrorReporter m39655j() {
        return this.f41607h;
    }

    /* JADX INFO: renamed from: k */
    public final ExtensionRegistryLite2 m39656k() {
        return this.f41615p;
    }

    /* JADX INFO: renamed from: l */
    public final Iterable<ClassDescriptorFactory> m39657l() {
        return this.f41610k;
    }

    /* JADX INFO: renamed from: m */
    public final FlexibleTypeDeserializer m39658m() {
        return this.f41609j;
    }

    /* JADX INFO: renamed from: n */
    public final NewKotlinTypeChecker m39659n() {
        return this.f41616q;
    }

    /* JADX INFO: renamed from: o */
    public final LocalClassifierTypeSettings m39660o() {
        return this.f41606g;
    }

    /* JADX INFO: renamed from: p */
    public final LookupTracker m39661p() {
        return this.f41608i;
    }

    /* JADX INFO: renamed from: q */
    public final ModuleDescriptor m39662q() {
        return this.f41601b;
    }

    /* JADX INFO: renamed from: r */
    public final NotFoundClasses m39663r() {
        return this.f41611l;
    }

    /* JADX INFO: renamed from: s */
    public final PackageFragmentProvider m39664s() {
        return this.f41605f;
    }

    /* JADX INFO: renamed from: t */
    public final PlatformDependentDeclarationFilter m39665t() {
        return this.f41614o;
    }

    /* JADX INFO: renamed from: u */
    public final StorageManager m39666u() {
        return this.f41600a;
    }

    /* JADX INFO: renamed from: v */
    public final List<TypeAttributeTranslator> m39667v() {
        return this.f41618s;
    }

    public /* synthetic */ context5(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration deserializationConfiguration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable iterable, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite2 extensionRegistryLite2, NewKotlinTypeChecker newKotlinTypeChecker, SamConversionResolver samConversionResolver, List list, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, deserializationConfiguration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, iterable, notFoundClasses, contractDeserializer, (i10 & 8192) != 0 ? AdditionalClassPartsProvider.a.f6685a : additionalClassPartsProvider, (i10 & 16384) != 0 ? PlatformDependentDeclarationFilter.a.f6686a : platformDependentDeclarationFilter, extensionRegistryLite2, (65536 & i10) != 0 ? NewKotlinTypeChecker.f580b.m891a() : newKotlinTypeChecker, samConversionResolver, (262144 & i10) != 0 ? CollectionsJVM.m28616e(TypeAttributeTranslator2.f407a) : list, (i10 & 524288) != 0 ? EnumEntriesDeserializationSupport.a.f41641a : enumEntriesDeserializationSupport);
    }
}
