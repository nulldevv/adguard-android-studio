package p128M7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.TypeConstructor;
import p009A8.TypeUtils;
import p019B8.KotlinTypeRefiner;
import p068G7.KotlinBuiltIns;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DeclarationDescriptorWithSource;
import p098J7.DescriptorVisibility2;
import p098J7.SourceElement;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p334f7.Collections4;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p553z8.StorageManager;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M7.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ KProperty4<Object>[] f6904q = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(AbstractTypeAliasDescriptor.class), "constructors", "getConstructors()Ljava/util/Collection;"))};

    /* JADX INFO: renamed from: l */
    public final StorageManager f6905l;

    /* JADX INFO: renamed from: m */
    public final DescriptorVisibility2 f6906m;

    /* JADX INFO: renamed from: n */
    public final storage5 f6907n;

    /* JADX INFO: renamed from: o */
    public List<? extends TypeParameterDescriptor> f6908o;

    /* JADX INFO: renamed from: p */
    public final d f6909p;

    /* JADX INFO: renamed from: M7.d$a */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class a extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            ClassifierDescriptor classifierDescriptorMo868f = kotlinTypeRefiner.mo868f(AbstractTypeAliasDescriptor.this);
            if (classifierDescriptorMo868f != null) {
                return classifierDescriptorMo868f.mo6912r();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: M7.d$b */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC10177a<Collection<? extends TypeAliasConstructorDescriptor>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<TypeAliasConstructorDescriptor> invoke() {
            return AbstractTypeAliasDescriptor.this.m8007I0();
        }
    }

    /* JADX INFO: renamed from: M7.d$c */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class c extends Lambda implements Function1<KotlinType5, Boolean> {
        public c() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0025  */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            boolean z9;
            Intrinsics3.m34264d(kotlinType5);
            if (KotlinType3.m314a(kotlinType5)) {
                z9 = false;
            } else {
                AbstractTypeAliasDescriptor abstractTypeAliasDescriptor = AbstractTypeAliasDescriptor.this;
                ClassifierDescriptor classifierDescriptorMo290r = kotlinType5.mo253J0().mo290r();
                if (!(classifierDescriptorMo290r instanceof TypeParameterDescriptor) || Intrinsics3.m34262b(((TypeParameterDescriptor) classifierDescriptorMo290r).mo1427b(), abstractTypeAliasDescriptor)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: M7.d$d */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class d implements TypeConstructor {
        public d() {
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public TypeAliasDescriptor mo290r() {
            return AbstractTypeAliasDescriptor.this;
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return AbstractTypeAliasDescriptor.this.mo8008J0();
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: o */
        public KotlinBuiltIns mo287o() {
            return DescriptorUtils2.m37637j(mo290r());
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: p */
        public Collection<KotlinType2> mo288p() {
            Collection<KotlinType2> collectionMo288p = mo290r().mo6920a0().mo253J0().mo288p();
            Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
            return collectionMo288p;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: q */
        public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return true;
        }

        public String toString() {
            return "[typealias " + mo290r().getName().m29900d() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeAliasDescriptor(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations3 annotations, Name2 name, SourceElement sourceElement, DescriptorVisibility2 visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(sourceElement, "sourceElement");
        Intrinsics3.m34267g(visibilityImpl, "visibilityImpl");
        this.f6905l = storageManager;
        this.f6906m = visibilityImpl;
        this.f6907n = storageManager.mo40849f(new b());
        this.f6909p = new d();
    }

    /* JADX INFO: renamed from: G0 */
    public final KotlinType4 m8005G0() {
        MemberScope3 memberScope3Mo6917x0;
        ClassDescriptor classDescriptorMo6921q = mo6921q();
        if (classDescriptorMo6921q == null || (memberScope3Mo6917x0 = classDescriptorMo6921q.mo6917x0()) == null) {
            memberScope3Mo6917x0 = MemberScope3.b.f40053b;
        }
        KotlinType4 kotlinType4M590v = TypeUtils.m590v(this, memberScope3Mo6917x0, new a());
        Intrinsics3.m34266f(kotlinType4M590v, "makeUnsubstitutedType(...)");
        return kotlinType4M590v;
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo7899H0() {
        DeclarationDescriptorWithSource declarationDescriptorWithSourceMo7899H0 = super.mo7899H0();
        Intrinsics3.m34265e(declarationDescriptorWithSourceMo7899H0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor) declarationDescriptorWithSourceMo7899H0;
    }

    /* JADX INFO: renamed from: I0 */
    public final Collection<TypeAliasConstructorDescriptor> m8007I0() {
        ClassDescriptor classDescriptorMo6921q = mo6921q();
        if (classDescriptorMo6921q == null) {
            return Collections4.m28624m();
        }
        Collection<ClassConstructorDescriptor> collectionMo4436g = classDescriptorMo6921q.mo4436g();
        Intrinsics3.m34266f(collectionMo4436g, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo4436g) {
            TypeAliasConstructorDescriptor2.a aVar = TypeAliasConstructorDescriptor2.f6872P;
            StorageManager storageManager = this.f6905l;
            Intrinsics3.m34264d(classConstructorDescriptor);
            TypeAliasConstructorDescriptor typeAliasConstructorDescriptorM7971b = aVar.m7971b(storageManager, this, classConstructorDescriptor);
            if (typeAliasConstructorDescriptorM7971b != null) {
                arrayList.add(typeAliasConstructorDescriptorM7971b);
            }
        }
        return arrayList;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    /* JADX INFO: renamed from: J0 */
    public abstract List<TypeParameterDescriptor> mo8008J0();

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return TypeUtils.m571c(mo6920a0(), new c());
    }

    /* JADX INFO: renamed from: K0 */
    public final void m8009K0(List<? extends TypeParameterDescriptor> declaredTypeParameters) {
        Intrinsics3.m34267g(declaredTypeParameters, "declaredTypeParameters");
        this.f6908o = declaredTypeParameters;
    }

    /* JADX INFO: renamed from: b0 */
    public final StorageManager m8010b0() {
        return this.f6905l;
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f6906m;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        return this.f6909p;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> visitor, D d10) {
        Intrinsics3.m34267g(visitor, "visitor");
        return visitor.mo6946e(this, d10);
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        List list = this.f6908o;
        if (list != null) {
            return list;
        }
        Intrinsics3.m34284x("declaredTypeParametersImpl");
        return null;
    }

    @Override // p128M7.DeclarationDescriptorImpl
    public String toString() {
        return "typealias " + getName().m29900d();
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}
