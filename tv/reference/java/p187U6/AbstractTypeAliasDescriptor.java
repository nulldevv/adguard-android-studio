package p187U6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p071H7.StorageManager;
import p071H7.storage5;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.TypeConstructor;
import p080I7.TypeUtils;
import p089J7.KotlinTypeRefiner;
import p133O6.KotlinBuiltIns;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DeclarationDescriptorWithSource;
import p160R6.DescriptorVisibility2;
import p160R6.SourceElement;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p386n6.Collections5;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U6.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ KProperty4<Object>[] f5707q = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(AbstractTypeAliasDescriptor.class), "constructors", "getConstructors()Ljava/util/Collection;"))};

    /* JADX INFO: renamed from: l */
    public final StorageManager f5708l;

    /* JADX INFO: renamed from: m */
    public final DescriptorVisibility2 f5709m;

    /* JADX INFO: renamed from: n */
    public final storage5 f5710n;

    /* JADX INFO: renamed from: o */
    public List<? extends TypeParameterDescriptor> f5711o;

    /* JADX INFO: renamed from: p */
    public final d f5712p;

    /* JADX INFO: renamed from: U6.d$a */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class a extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            ClassifierDescriptor classifierDescriptorMo3054f = kotlinTypeRefiner.mo3054f(AbstractTypeAliasDescriptor.this);
            if (classifierDescriptorMo3054f != null) {
                return classifierDescriptorMo3054f.mo1936r();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: U6.d$b */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC0107a<Collection<? extends TypeAliasConstructorDescriptor>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<TypeAliasConstructorDescriptor> invoke() {
            return AbstractTypeAliasDescriptor.this.m6703I0();
        }
    }

    /* JADX INFO: renamed from: U6.d$c */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class c extends Lambda implements Function1<KotlinType5, Boolean> {
        public c() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0025  */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            boolean z9;
            Intrinsics.m19856c(kotlinType5);
            if (KotlinType3.m2544a(kotlinType5)) {
                z9 = false;
            } else {
                AbstractTypeAliasDescriptor abstractTypeAliasDescriptor = AbstractTypeAliasDescriptor.this;
                ClassifierDescriptor classifierDescriptorMo1839w = kotlinType5.mo2485J0().mo1839w();
                if (!(classifierDescriptorMo1839w instanceof TypeParameterDescriptor) || Intrinsics.m19854a(((TypeParameterDescriptor) classifierDescriptorMo1839w).mo1806b(), abstractTypeAliasDescriptor)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: U6.d$d */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class d implements TypeConstructor {
        public d() {
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public TypeAliasDescriptor mo1839w() {
            return AbstractTypeAliasDescriptor.this;
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return AbstractTypeAliasDescriptor.this.mo1927J0();
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: n */
        public KotlinBuiltIns mo2519n() {
            return DescriptorUtils2.m26262j(mo1839w());
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: o */
        public Collection<KotlinType2> mo2520o() {
            Collection<KotlinType2> collectionMo2520o = mo1839w().mo1934d0().mo2485J0().mo2520o();
            Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
            return collectionMo2520o;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: p */
        public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return true;
        }

        public String toString() {
            return "[typealias " + mo1839w().getName().m23597e() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeAliasDescriptor(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations3 annotations, Name2 name, SourceElement sourceElement, DescriptorVisibility2 visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(sourceElement, "sourceElement");
        Intrinsics.m19859f(visibilityImpl, "visibilityImpl");
        this.f5708l = storageManager;
        this.f5709m = visibilityImpl;
        this.f5710n = storageManager.mo2302a(new b());
        this.f5712p = new d();
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    public final KotlinType4 m6701G0() {
        MemberScope3 memberScope3Mo5796B0;
        ClassDescriptor classDescriptorMo1935p = mo1935p();
        if (classDescriptorMo1935p == null || (memberScope3Mo5796B0 = classDescriptorMo1935p.mo5796B0()) == null) {
            memberScope3Mo5796B0 = MemberScope3.b.f336b;
        }
        KotlinType4 kotlinType4M2817v = TypeUtils.m2817v(this, memberScope3Mo5796B0, new a());
        Intrinsics.m19858e(kotlinType4M2817v, "makeUnsubstitutedType(...)");
        return kotlinType4M2817v;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo3423a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSourceMo3423a = super.mo3423a();
        Intrinsics.m19857d(declarationDescriptorWithSourceMo3423a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor) declarationDescriptorWithSourceMo3423a;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    /* JADX INFO: renamed from: I0 */
    public final Collection<TypeAliasConstructorDescriptor> m6703I0() {
        ClassDescriptor classDescriptorMo1935p = mo1935p();
        if (classDescriptorMo1935p == null) {
            return Collections5.m22325m();
        }
        Collection<ClassConstructorDescriptor> collectionMo1810g = classDescriptorMo1935p.mo1810g();
        Intrinsics.m19858e(collectionMo1810g, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo1810g) {
            TypeAliasConstructorDescriptor2.a aVar = TypeAliasConstructorDescriptor2.f5675P;
            StorageManager storageManager = this.f5708l;
            Intrinsics.m19856c(classConstructorDescriptor);
            TypeAliasConstructorDescriptor typeAliasConstructorDescriptorM6669b = aVar.m6669b(storageManager, this, classConstructorDescriptor);
            if (typeAliasConstructorDescriptorM6669b != null) {
                arrayList.add(typeAliasConstructorDescriptorM6669b);
            }
        }
        return arrayList;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return TypeUtils.m2798c(mo1934d0(), new c());
    }

    /* JADX INFO: renamed from: J0 */
    public abstract List<TypeParameterDescriptor> mo1927J0();

    /* JADX INFO: renamed from: K0 */
    public final void m6704K0(List<? extends TypeParameterDescriptor> declaredTypeParameters) {
        Intrinsics.m19859f(declaredTypeParameters, "declaredTypeParameters");
        this.f5711o = declaredTypeParameters;
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> visitor, D d9) {
        Intrinsics.m19859f(visitor, "visitor");
        return visitor.mo5827h(this, d9);
    }

    /* JADX INFO: renamed from: e0 */
    public final StorageManager m6705e0() {
        return this.f5708l;
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f5709m;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        return this.f5712p;
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        List list = this.f5711o;
        if (list != null) {
            return list;
        }
        Intrinsics.m19876w("declaredTypeParametersImpl");
        return null;
    }

    @Override // p187U6.DeclarationDescriptorImpl
    public String toString() {
        return "typealias " + getName().m23597e();
    }
}
