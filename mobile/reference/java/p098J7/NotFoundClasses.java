package p098J7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.ClassTypeConstructorImpl;
import p009A8.KotlinType4;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p108K7.Annotations3;
import p128M7.ClassDescriptorBase;
import p128M7.EmptyPackageFragmentDesciptor;
import p128M7.TypeParameterDescriptorImpl;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p489t8.MemberScope3;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p553z8.StorageManager;
import p553z8.storage3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J7.K, reason: use source file name */
/* JADX INFO: compiled from: NotFoundClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NotFoundClasses {

    /* JADX INFO: renamed from: a */
    public final StorageManager f5834a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f5835b;

    /* JADX INFO: renamed from: c */
    public final storage3<FqName, PackageFragmentDescriptor> f5836c;

    /* JADX INFO: renamed from: d */
    public final storage3<a, ClassDescriptor> f5837d;

    /* JADX INFO: renamed from: J7.K$a */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f5838a;

        /* JADX INFO: renamed from: b */
        public final List<Integer> f5839b;

        public a(ClassId classId, List<Integer> typeParametersCount) {
            Intrinsics3.m34267g(classId, "classId");
            Intrinsics3.m34267g(typeParametersCount, "typeParametersCount");
            this.f5838a = classId;
            this.f5839b = typeParametersCount;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m6872a() {
            return this.f5838a;
        }

        /* JADX INFO: renamed from: b */
        public final List<Integer> m6873b() {
            return this.f5839b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics3.m34262b(this.f5838a, aVar.f5838a) && Intrinsics3.m34262b(this.f5839b, aVar.f5839b);
        }

        public int hashCode() {
            return (this.f5838a.hashCode() * 31) + this.f5839b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f5838a + ", typeParametersCount=" + this.f5839b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: J7.K$b */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class b extends ClassDescriptorBase {

        /* JADX INFO: renamed from: p */
        public final boolean f5840p;

        /* JADX INFO: renamed from: q */
        public final List<TypeParameterDescriptor> f5841q;

        /* JADX INFO: renamed from: r */
        public final ClassTypeConstructorImpl f5842r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageManager storageManager, DeclarationDescriptor container, Name2 name, boolean z9, int i10) {
            super(storageManager, container, name, SourceElement.f5860a, false);
            Intrinsics3.m34267g(storageManager, "storageManager");
            Intrinsics3.m34267g(container, "container");
            Intrinsics3.m34267g(name, "name");
            this.f5840p = z9;
            PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, i10);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(primitiveRanges2M40833q, 10));
            Iterator<Integer> it = primitiveRanges2M40833q.iterator();
            while (it.hasNext()) {
                int iNextInt = ((PrimitiveIterators) it).nextInt();
                Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
                Variance variance = Variance.INVARIANT;
                StringBuilder sb = new StringBuilder();
                sb.append('T');
                sb.append(iNextInt);
                arrayList.add(TypeParameterDescriptorImpl.m7977O0(this, annotations3M7218b, false, variance, Name2.m29897j(sb.toString()), iNextInt, storageManager));
            }
            this.f5841q = arrayList;
            this.f5842r = new ClassTypeConstructorImpl(this, typeParameterUtils3.m6925d(this), SetsJVM.m28320c(DescriptorUtils2.m37643p(this).mo1431o().m3985i()), storageManager);
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: B */
        public boolean mo4420B() {
            return false;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: E0 */
        public boolean mo4421E0() {
            return false;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo4426O() {
            return MemberScope3.b.f40053b;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: I */
        public boolean mo4422I() {
            return false;
        }

        @Override // p098J7.ClassifierDescriptor
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public ClassTypeConstructorImpl mo4437h() {
            return this.f5842r;
        }

        @Override // p098J7.MemberDescriptor
        /* JADX INFO: renamed from: J */
        public boolean mo1436J() {
            return false;
        }

        @Override // p128M7.ModuleAwareClassDescriptor
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public MemberScope3.b mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope3.b.f40053b;
        }

        @Override // p098J7.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: K */
        public boolean mo4423K() {
            return this.f5840p;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: N */
        public ClassConstructorDescriptor mo4424N() {
            return null;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: Q */
        public ClassDescriptor mo4429Q() {
            return null;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: g */
        public Collection<ClassConstructorDescriptor> mo4436g() {
            return Sets2.m28321d();
        }

        @Override // p108K7.Annotations2
        public Annotations3 getAnnotations() {
            return Annotations3.f6132a.m7218b();
        }

        @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
        public DescriptorVisibility2 getVisibility() {
            DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5889e;
            Intrinsics3.m34266f(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // p128M7.ClassDescriptorBase, p098J7.MemberDescriptor
        public boolean isExternal() {
            return false;
        }

        @Override // p098J7.ClassDescriptor
        public boolean isInline() {
            return false;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: j */
        public ClassKind mo4438j() {
            return ClassKind.CLASS;
        }

        @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
        /* JADX INFO: renamed from: k */
        public Modality mo1448k() {
            return Modality.FINAL;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: m */
        public Collection<ClassDescriptor> mo4439m() {
            return Collections4.m28624m();
        }

        @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
        /* JADX INFO: renamed from: t */
        public List<TypeParameterDescriptor> mo4440t() {
            return this.f5841q;
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: t0 */
        public ValueClassRepresentation<KotlinType4> mo4441t0() {
            return null;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p098J7.ClassDescriptor
        /* JADX INFO: renamed from: w */
        public boolean mo4443w() {
            return false;
        }

        @Override // p098J7.MemberDescriptor
        /* JADX INFO: renamed from: y0 */
        public boolean mo1451y0() {
            return false;
        }
    }

    /* JADX INFO: renamed from: J7.K$c */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a aVar) {
            DeclarationDescriptor declarationDescriptorM6871d;
            Intrinsics3.m34267g(aVar, "<name for destructuring parameter 0>");
            ClassId classIdM6872a = aVar.m6872a();
            List<Integer> listM6873b = aVar.m6873b();
            if (classIdM6872a.m29861k()) {
                throw new UnsupportedOperationException("Unresolved local class: " + classIdM6872a);
            }
            ClassId classIdM29857g = classIdM6872a.m29857g();
            if (classIdM29857g == null || (declarationDescriptorM6871d = NotFoundClasses.this.m6871d(classIdM29857g, _Collections.m28201d0(listM6873b, 1))) == null) {
                storage3 storage3Var = NotFoundClasses.this.f5836c;
                FqName fqNameM29858h = classIdM6872a.m29858h();
                Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
                declarationDescriptorM6871d = (ClassOrPackageFragmentDescriptor) storage3Var.invoke(fqNameM29858h);
            }
            DeclarationDescriptor declarationDescriptor = declarationDescriptorM6871d;
            boolean zM29862l = classIdM6872a.m29862l();
            StorageManager storageManager = NotFoundClasses.this.f5834a;
            Name2 name2M29860j = classIdM6872a.m29860j();
            Intrinsics3.m34266f(name2M29860j, "getShortClassName(...)");
            Integer num = (Integer) _Collections.m28216n0(listM6873b);
            return new b(storageManager, declarationDescriptor, name2M29860j, zM29862l, num != null ? num.intValue() : 0);
        }
    }

    /* JADX INFO: renamed from: J7.K$d */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class d extends Lambda implements Function1<FqName, PackageFragmentDescriptor> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PackageFragmentDescriptor invoke(FqName fqName) {
            Intrinsics3.m34267g(fqName, "fqName");
            return new EmptyPackageFragmentDesciptor(NotFoundClasses.this.f5835b, fqName);
        }
    }

    public NotFoundClasses(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(module, "module");
        this.f5834a = storageManager;
        this.f5835b = module;
        this.f5836c = storageManager.mo40851h(new d());
        this.f5837d = storageManager.mo40851h(new c());
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m6871d(ClassId classId, List<Integer> typeParametersCount) {
        Intrinsics3.m34267g(classId, "classId");
        Intrinsics3.m34267g(typeParametersCount, "typeParametersCount");
        return this.f5837d.invoke(new a(classId, typeParametersCount));
    }
}
