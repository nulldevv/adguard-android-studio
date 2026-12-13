package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p008A7.KProperty4;
import p098J7.ClassDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p109K8.deserializationHelpers;
import p128M7.PackageFragmentDescriptorImpl;
import p218V7.LazyJavaAnnotations2;
import p218V7.context;
import p218V7.context4;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2695u;
import p284b8.KotlinClassFinder2;
import p284b8.KotlinJvmBinaryClass;
import p284b8.KotlinJvmBinaryPackageSourceElement;
import p284b8.PackagePartProvider;
import p295c8.KotlinClassHeader;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.FqName;
import p467r8.JvmClassName;
import p488t7.InterfaceC10177a;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W7.h, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ KProperty4<Object>[] f11899v = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: n */
    public final InterfaceC2695u f11900n;

    /* JADX INFO: renamed from: o */
    public final context4 f11901o;

    /* JADX INFO: renamed from: p */
    public final JvmMetadataVersion f11902p;

    /* JADX INFO: renamed from: q */
    public final storage5 f11903q;

    /* JADX INFO: renamed from: r */
    public final JvmPackageScope f11904r;

    /* JADX INFO: renamed from: s */
    public final storage5<List<FqName>> f11905s;

    /* JADX INFO: renamed from: t */
    public final Annotations3 f11906t;

    /* JADX INFO: renamed from: u */
    public final storage5 f11907u;

    /* JADX INFO: renamed from: W7.h$a */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Map<String, ? extends KotlinJvmBinaryClass>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends KotlinJvmBinaryClass> invoke() {
            PackagePartProvider packagePartProviderM12730o = LazyJavaPackageFragment.this.f11901o.m12752a().m12730o();
            String strM29865b = LazyJavaPackageFragment.this.mo6879d().m29865b();
            Intrinsics3.m34266f(strM29865b, "asString(...)");
            List<String> listMo15875a = packagePartProviderM12730o.mo15875a(strM29865b);
            LazyJavaPackageFragment lazyJavaPackageFragment = LazyJavaPackageFragment.this;
            ArrayList arrayList = new ArrayList();
            for (String str : listMo15875a) {
                ClassId classIdM29853m = ClassId.m29853m(JvmClassName.m37798d(str).m37799e());
                Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
                KotlinJvmBinaryClass kotlinJvmBinaryClassM15859b = KotlinClassFinder2.m15859b(lazyJavaPackageFragment.f11901o.m12752a().m12725j(), classIdM29853m, lazyJavaPackageFragment.f11902p);
                Tuples tuplesM27680a = kotlinJvmBinaryClassM15859b != null ? Tuples3.m27680a(str, kotlinJvmBinaryClassM15859b) : null;
                if (tuplesM27680a != null) {
                    arrayList.add(tuplesM27680a);
                }
            }
            return Maps2.m28289s(arrayList);
        }
    }

    /* JADX INFO: renamed from: W7.h$b */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class b extends Lambda implements InterfaceC10177a<HashMap<JvmClassName, JvmClassName>> {

        /* JADX INFO: renamed from: W7.h$b$a */
        /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11910a;

            static {
                int[] iArr = new int[KotlinClassHeader.a.values().length];
                try {
                    iArr[KotlinClassHeader.a.MULTIFILE_CLASS_PART.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[KotlinClassHeader.a.FILE_FACADE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f11910a = iArr;
            }
        }

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<JvmClassName, JvmClassName> invoke() {
            HashMap<JvmClassName, JvmClassName> map = new HashMap<>();
            for (Map.Entry<String, KotlinJvmBinaryClass> entry : LazyJavaPackageFragment.this.m13250K0().entrySet()) {
                String key = entry.getKey();
                KotlinJvmBinaryClass value = entry.getValue();
                JvmClassName jvmClassNameM37798d = JvmClassName.m37798d(key);
                Intrinsics3.m34266f(jvmClassNameM37798d, "byInternalName(...)");
                KotlinClassHeader kotlinClassHeaderMo9306b = value.mo9306b();
                int i10 = a.f11910a[kotlinClassHeaderMo9306b.m16393c().ordinal()];
                if (i10 == 1) {
                    String strM16395e = kotlinClassHeaderMo9306b.m16395e();
                    if (strM16395e != null) {
                        JvmClassName jvmClassNameM37798d2 = JvmClassName.m37798d(strM16395e);
                        Intrinsics3.m34266f(jvmClassNameM37798d2, "byInternalName(...)");
                        map.put(jvmClassNameM37798d, jvmClassNameM37798d2);
                    }
                } else if (i10 == 2) {
                    map.put(jvmClassNameM37798d, jvmClassNameM37798d);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: W7.h$c */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class c extends Lambda implements InterfaceC10177a<List<? extends FqName>> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends FqName> invoke() {
            Collection<InterfaceC2695u> collectionMo9809B = LazyJavaPackageFragment.this.f11900n.mo9809B();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo9809B, 10));
            Iterator<T> it = collectionMo9809B.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC2695u) it.next()).mo9810d());
            }
            return arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(context4 outerContext, InterfaceC2695u jPackage) {
        super(outerContext.m12755d(), jPackage.mo9810d());
        Intrinsics3.m34267g(outerContext, "outerContext");
        Intrinsics3.m34267g(jPackage, "jPackage");
        this.f11900n = jPackage;
        context4 context4VarM12708d = context.m12708d(outerContext, this, null, 0, 6, null);
        this.f11901o = context4VarM12708d;
        this.f11902p = deserializationHelpers.m7244a(outerContext.m12752a().m12717b().m15803d().m39652g());
        this.f11903q = context4VarM12708d.m12756e().mo40849f(new a());
        this.f11904r = new JvmPackageScope(context4VarM12708d, jPackage, this);
        this.f11905s = context4VarM12708d.m12756e().mo40850g(new c(), Collections4.m28624m());
        this.f11906t = context4VarM12708d.m12752a().m12724i().m11019b() ? Annotations3.f6132a.m7218b() : LazyJavaAnnotations2.m12747a(context4VarM12708d, jPackage);
        this.f11907u = context4VarM12708d.m12756e().mo40849f(new b());
    }

    /* JADX INFO: renamed from: J0 */
    public final ClassDescriptor m13249J0(InterfaceC2681g jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        return this.f11904r.m13141j().m13257P(jClass);
    }

    /* JADX INFO: renamed from: K0 */
    public final Map<String, KotlinJvmBinaryClass> m13250K0() {
        return (Map) storage7.m40888a(this.f11903q, this, f11899v[0]);
    }

    @Override // p098J7.PackageFragmentDescriptor
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope mo6451p() {
        return this.f11904r;
    }

    /* JADX INFO: renamed from: M0 */
    public final List<FqName> m13252M0() {
        return this.f11905s.invoke();
    }

    @Override // p108K7.AnnotatedImpl, p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return this.f11906t;
    }

    @Override // p128M7.PackageFragmentDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    @Override // p128M7.PackageFragmentDescriptorImpl, p128M7.DeclarationDescriptorImpl
    public String toString() {
        return "Lazy Java package fragment: " + mo6879d() + " of module " + this.f11901o.m12752a().m12728m();
    }
}
