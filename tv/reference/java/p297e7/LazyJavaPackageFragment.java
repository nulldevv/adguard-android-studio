package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p160R6.ClassDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p170S7.deserializationHelpers;
import p187U6.PackageFragmentDescriptorImpl;
import p287d7.LazyJavaAnnotations2;
import p287d7.context3;
import p287d7.context6;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5544u;
import p347j7.KotlinClassFinder2;
import p347j7.KotlinJvmBinaryClass;
import p347j7.KotlinJvmBinaryPackageSourceElement;
import p347j7.PackagePartProvider;
import p357k7.KotlinClassHeader;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.FqName;
import p507z7.JvmClassName;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e7.h, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ KProperty4<Object>[] f13001v = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: n */
    public final InterfaceC5544u f13002n;

    /* JADX INFO: renamed from: o */
    public final context6 f13003o;

    /* JADX INFO: renamed from: p */
    public final JvmMetadataVersion f13004p;

    /* JADX INFO: renamed from: q */
    public final storage5 f13005q;

    /* JADX INFO: renamed from: r */
    public final JvmPackageScope f13006r;

    /* JADX INFO: renamed from: s */
    public final storage5<List<FqName>> f13007s;

    /* JADX INFO: renamed from: t */
    public final Annotations3 f13008t;

    /* JADX INFO: renamed from: u */
    public final storage5 f13009u;

    /* JADX INFO: renamed from: e7.h$a */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Map<String, ? extends KotlinJvmBinaryClass>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<String, ? extends KotlinJvmBinaryClass> invoke() {
            PackagePartProvider packagePartProviderM14390o = LazyJavaPackageFragment.this.f13003o.m14412a().m14390o();
            String strM23562b = LazyJavaPackageFragment.this.mo5767d().m23562b();
            Intrinsics.m19858e(strM23562b, "asString(...)");
            List<String> listMo19032a = packagePartProviderM14390o.mo19032a(strM23562b);
            LazyJavaPackageFragment lazyJavaPackageFragment = LazyJavaPackageFragment.this;
            ArrayList arrayList = new ArrayList();
            for (String str : listMo19032a) {
                ClassId classIdM23550m = ClassId.m23550m(JvmClassName.m26403d(str).m26404e());
                Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
                KotlinJvmBinaryClass kotlinJvmBinaryClassM19016b = KotlinClassFinder2.m19016b(lazyJavaPackageFragment.f13003o.m14412a().m14385j(), classIdM23550m, lazyJavaPackageFragment.f13004p);
                Tuples tuplesM21624a = kotlinJvmBinaryClassM19016b != null ? Tuples3.m21624a(str, kotlinJvmBinaryClassM19016b) : null;
                if (tuplesM21624a != null) {
                    arrayList.add(tuplesM21624a);
                }
            }
            return Maps2.m21997s(arrayList);
        }
    }

    /* JADX INFO: renamed from: e7.h$b */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class b extends Lambda implements InterfaceC0107a<HashMap<JvmClassName, JvmClassName>> {

        /* JADX INFO: renamed from: e7.h$b$a */
        /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13012a;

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
                f13012a = iArr;
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<JvmClassName, JvmClassName> invoke() {
            HashMap<JvmClassName, JvmClassName> map = new HashMap<>();
            for (Map.Entry<String, KotlinJvmBinaryClass> entry : LazyJavaPackageFragment.this.m14658K0().entrySet()) {
                String key = entry.getKey();
                KotlinJvmBinaryClass value = entry.getValue();
                JvmClassName jvmClassNameM26403d = JvmClassName.m26403d(key);
                Intrinsics.m19858e(jvmClassNameM26403d, "byInternalName(...)");
                KotlinClassHeader kotlinClassHeaderMo7375b = value.mo7375b();
                int i9 = a.f13012a[kotlinClassHeaderMo7375b.m19763c().ordinal()];
                if (i9 == 1) {
                    String strM19765e = kotlinClassHeaderMo7375b.m19765e();
                    if (strM19765e != null) {
                        JvmClassName jvmClassNameM26403d2 = JvmClassName.m26403d(strM19765e);
                        Intrinsics.m19858e(jvmClassNameM26403d2, "byInternalName(...)");
                        map.put(jvmClassNameM26403d, jvmClassNameM26403d2);
                    }
                } else if (i9 == 2) {
                    map.put(jvmClassNameM26403d, jvmClassNameM26403d);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: e7.h$c */
    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final class c extends Lambda implements InterfaceC0107a<List<? extends FqName>> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends FqName> invoke() {
            Collection<InterfaceC5544u> collectionMo7798B = LazyJavaPackageFragment.this.f13002n.mo7798B();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo7798B, 10));
            Iterator<T> it = collectionMo7798B.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC5544u) it.next()).mo7799d());
            }
            return arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(context6 outerContext, InterfaceC5544u jPackage) {
        super(outerContext.m14415d(), jPackage.mo7799d());
        Intrinsics.m19859f(outerContext, "outerContext");
        Intrinsics.m19859f(jPackage, "jPackage");
        this.f13002n = jPackage;
        context6 context6VarM14368d = context3.m14368d(outerContext, this, null, 0, 6, null);
        this.f13003o = context6VarM14368d;
        this.f13004p = deserializationHelpers.m6170a(outerContext.m14412a().m14377b().m18963d().m1288g());
        this.f13005q = context6VarM14368d.m14416e().mo2302a(new a());
        this.f13006r = new JvmPackageScope(context6VarM14368d, jPackage, this);
        this.f13007s = context6VarM14368d.m14416e().mo2307f(new c(), Collections5.m22325m());
        this.f13008t = context6VarM14368d.m14412a().m14384i().m8890b() ? Annotations3.f5341b.m6144b() : LazyJavaAnnotations2.m14407a(context6VarM14368d, jPackage);
        this.f13009u = context6VarM14368d.m14416e().mo2302a(new b());
    }

    /* JADX INFO: renamed from: J0 */
    public final ClassDescriptor m14657J0(InterfaceC5530g jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        return this.f13006r.m14549j().m14665P(jClass);
    }

    /* JADX INFO: renamed from: K0 */
    public final Map<String, KotlinJvmBinaryClass> m14658K0() {
        return (Map) storage7.m2346a(this.f13005q, this, f13001v[0]);
    }

    @Override // p160R6.PackageFragmentDescriptor
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope mo1327o() {
        return this.f13006r;
    }

    /* JADX INFO: renamed from: M0 */
    public final List<FqName> m14660M0() {
        return this.f13007s.invoke();
    }

    @Override // p169S6.AnnotatedImpl, p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return this.f13008t;
    }

    @Override // p187U6.PackageFragmentDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    @Override // p187U6.PackageFragmentDescriptorImpl, p187U6.DeclarationDescriptorImpl
    public String toString() {
        return "Lazy Java package fragment: " + mo5767d() + " of module " + this.f13003o.m14412a().m14388m();
    }
}
