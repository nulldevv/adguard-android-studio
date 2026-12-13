package p160R6;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p071H7.StorageManager;
import p071H7.storage3;
import p080I7.ClassTypeConstructorImpl;
import p080I7.KotlinType4;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p169S6.Annotations3;
import p187U6.ClassDescriptorBase;
import p187U6.EmptyPackageFragmentDesciptor;
import p187U6.TypeParameterDescriptorImpl;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.PrimitiveIterators;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R6.K, reason: use source file name */
/* JADX INFO: compiled from: NotFoundClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NotFoundClasses {

    /* JADX INFO: renamed from: a */
    public final StorageManager f5071a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f5072b;

    /* JADX INFO: renamed from: c */
    public final storage3<FqName, PackageFragmentDescriptor> f5073c;

    /* JADX INFO: renamed from: d */
    public final storage3<a, ClassDescriptor> f5074d;

    /* JADX INFO: renamed from: R6.K$a */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f5075a;

        /* JADX INFO: renamed from: b */
        public final List<Integer> f5076b;

        public a(ClassId classId, List<Integer> typeParametersCount) {
            Intrinsics.m19859f(classId, "classId");
            Intrinsics.m19859f(typeParametersCount, "typeParametersCount");
            this.f5075a = classId;
            this.f5076b = typeParametersCount;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m5760a() {
            return this.f5075a;
        }

        /* JADX INFO: renamed from: b */
        public final List<Integer> m5761b() {
            return this.f5076b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m19854a(this.f5075a, aVar.f5075a) && Intrinsics.m19854a(this.f5076b, aVar.f5076b);
        }

        public int hashCode() {
            return (this.f5075a.hashCode() * 31) + this.f5076b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f5075a + ", typeParametersCount=" + this.f5076b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: R6.K$b */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class b extends ClassDescriptorBase {

        /* JADX INFO: renamed from: p */
        public final boolean f5077p;

        /* JADX INFO: renamed from: q */
        public final List<TypeParameterDescriptor> f5078q;

        /* JADX INFO: renamed from: r */
        public final ClassTypeConstructorImpl f5079r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageManager storageManager, DeclarationDescriptor container, Name2 name, boolean z9, int i9) {
            super(storageManager, container, name, SourceElement.f5097a, false);
            Intrinsics.m19859f(storageManager, "storageManager");
            Intrinsics.m19859f(container, "container");
            Intrinsics.m19859f(name, "name");
            this.f5077p = z9;
            PrimitiveRanges2 primitiveRanges2M2291o = _Ranges.m2291o(0, i9);
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(primitiveRanges2M2291o, 10));
            Iterator<Integer> it = primitiveRanges2M2291o.iterator();
            while (it.hasNext()) {
                int iNextInt = ((PrimitiveIterators) it).nextInt();
                Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
                Variance variance = Variance.INVARIANT;
                StringBuilder sb = new StringBuilder();
                sb.append('T');
                sb.append(iNextInt);
                arrayList.add(TypeParameterDescriptorImpl.m6675O0(this, annotations3M6144b, false, variance, Name2.m23594j(sb.toString()), iNextInt, storageManager));
            }
            this.f5078q = arrayList;
            this.f5079r = new ClassTypeConstructorImpl(this, typeParameterUtils3.m5804d(this), SetsJVM.m22028c(DescriptorUtils2.m26268p(this).mo3424n().m4926i()), storageManager);
        }

        @Override // p160R6.MemberDescriptor
        /* JADX INFO: renamed from: C0 */
        public boolean mo1786C0() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: E0 */
        public boolean mo1788E0() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: G */
        public boolean mo1789G() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo1793P() {
            return MemberScope3.b.f336b;
        }

        @Override // p160R6.MemberDescriptor
        /* JADX INFO: renamed from: I */
        public boolean mo1790I() {
            return false;
        }

        @Override // p160R6.ClassifierDescriptor
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public ClassTypeConstructorImpl mo1811h() {
            return this.f5079r;
        }

        @Override // p160R6.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: J */
        public boolean mo1791J() {
            return this.f5077p;
        }

        @Override // p187U6.ModuleAwareClassDescriptor
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope3.b.f336b;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: O */
        public ClassConstructorDescriptor mo1792O() {
            return null;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: R */
        public ClassDescriptor mo1795R() {
            return null;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: g */
        public Collection<ClassConstructorDescriptor> mo1810g() {
            return Sets2.m22029d();
        }

        @Override // p169S6.Annotations2
        public Annotations3 getAnnotations() {
            return Annotations3.f5341b.m6144b();
        }

        @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
        public DescriptorVisibility2 getVisibility() {
            DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5126e;
            Intrinsics.m19858e(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // p187U6.ClassDescriptorBase, p160R6.MemberDescriptor
        public boolean isExternal() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        public boolean isInline() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: j */
        public ClassKind mo1812j() {
            return ClassKind.CLASS;
        }

        @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
        /* JADX INFO: renamed from: k */
        public Modality mo1813k() {
            return Modality.FINAL;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: l */
        public Collection<ClassDescriptor> mo1814l() {
            return Collections5.m22325m();
        }

        @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: t */
        public List<TypeParameterDescriptor> mo1816t() {
            return this.f5078q;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: v */
        public boolean mo1817v() {
            return false;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: x0 */
        public ValueClassRepresentation<KotlinType4> mo1818x0() {
            return null;
        }

        @Override // p160R6.ClassDescriptor
        /* JADX INFO: renamed from: z */
        public boolean mo1819z() {
            return false;
        }
    }

    /* JADX INFO: renamed from: R6.K$c */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a aVar) {
            DeclarationDescriptor declarationDescriptorM5759d;
            Intrinsics.m19859f(aVar, "<name for destructuring parameter 0>");
            ClassId classIdM5760a = aVar.m5760a();
            List<Integer> listM5761b = aVar.m5761b();
            if (classIdM5760a.m23558k()) {
                throw new UnsupportedOperationException("Unresolved local class: " + classIdM5760a);
            }
            ClassId classIdM23554g = classIdM5760a.m23554g();
            if (classIdM23554g == null || (declarationDescriptorM5759d = NotFoundClasses.this.m5759d(classIdM23554g, _Collections.m21909d0(listM5761b, 1))) == null) {
                storage3 storage3Var = NotFoundClasses.this.f5073c;
                FqName fqNameM23555h = classIdM5760a.m23555h();
                Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
                declarationDescriptorM5759d = (ClassOrPackageFragmentDescriptor) storage3Var.invoke(fqNameM23555h);
            }
            DeclarationDescriptor declarationDescriptor = declarationDescriptorM5759d;
            boolean zM23559l = classIdM5760a.m23559l();
            StorageManager storageManager = NotFoundClasses.this.f5071a;
            Name2 name2M23557j = classIdM5760a.m23557j();
            Intrinsics.m19858e(name2M23557j, "getShortClassName(...)");
            Integer num = (Integer) _Collections.m21925o0(listM5761b);
            return new b(storageManager, declarationDescriptor, name2M23557j, zM23559l, num != null ? num.intValue() : 0);
        }
    }

    /* JADX INFO: renamed from: R6.K$d */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class d extends Lambda implements Function1<FqName, PackageFragmentDescriptor> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageFragmentDescriptor invoke(FqName fqName) {
            Intrinsics.m19859f(fqName, "fqName");
            return new EmptyPackageFragmentDesciptor(NotFoundClasses.this.f5072b, fqName);
        }
    }

    public NotFoundClasses(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(module, "module");
        this.f5071a = storageManager;
        this.f5072b = module;
        this.f5073c = storageManager.mo2308g(new d());
        this.f5074d = storageManager.mo2308g(new c());
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m5759d(ClassId classId, List<Integer> typeParametersCount) {
        Intrinsics.m19859f(classId, "classId");
        Intrinsics.m19859f(typeParametersCount, "typeParametersCount");
        return this.f5074d.invoke(new a(classId, typeParametersCount));
    }
}
