package p128M7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeSubstitutor;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p108K7.Annotations3;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Iterables2;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p477s7.JvmPlatformAnnotations;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M7.L, reason: use source file name */
/* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {

    /* JADX INFO: renamed from: s */
    public static final a f6883s = new a(null);

    /* JADX INFO: renamed from: m */
    public final int f6884m;

    /* JADX INFO: renamed from: n */
    public final boolean f6885n;

    /* JADX INFO: renamed from: o */
    public final boolean f6886o;

    /* JADX INFO: renamed from: p */
    public final boolean f6887p;

    /* JADX INFO: renamed from: q */
    public final KotlinType2 f6888q;

    /* JADX INFO: renamed from: r */
    public final ValueParameterDescriptor f6889r;

    /* JADX INFO: renamed from: M7.L$a */
    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final ValueParameterDescriptorImpl m7990a(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i10, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source, InterfaceC10177a<? extends List<? extends VariableDescriptor>> interfaceC10177a) {
            Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
            Intrinsics3.m34267g(annotations, "annotations");
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(outType, "outType");
            Intrinsics3.m34267g(source, "source");
            return interfaceC10177a == null ? new ValueParameterDescriptorImpl(containingDeclaration, valueParameterDescriptor, i10, annotations, name, outType, z9, z10, z11, kotlinType2, source) : new b(containingDeclaration, valueParameterDescriptor, i10, annotations, name, outType, z9, z10, z11, kotlinType2, source, interfaceC10177a);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: M7.L$b */
    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class b extends ValueParameterDescriptorImpl {

        /* JADX INFO: renamed from: t */
        public final Lazy5 f6890t;

        /* JADX INFO: renamed from: M7.L$b$a */
        /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends VariableDescriptor>> {
            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends VariableDescriptor> invoke() {
                return b.this.m7991K0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i10, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source, InterfaceC10177a<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            super(containingDeclaration, valueParameterDescriptor, i10, annotations, name, outType, z9, z10, z11, kotlinType2, source);
            Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
            Intrinsics3.m34267g(annotations, "annotations");
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(outType, "outType");
            Intrinsics3.m34267g(source, "source");
            Intrinsics3.m34267g(destructuringVariables, "destructuringVariables");
            this.f6890t = LazyJVM.m27662b(destructuringVariables);
        }

        @Override // p128M7.ValueParameterDescriptorImpl, p098J7.ValueParameterDescriptor
        /* JADX INFO: renamed from: B0 */
        public ValueParameterDescriptor mo6932B0(CallableDescriptor newOwner, Name2 newName, int i10) {
            Intrinsics3.m34267g(newOwner, "newOwner");
            Intrinsics3.m34267g(newName, "newName");
            Annotations3 annotations = getAnnotations();
            Intrinsics3.m34266f(annotations, "<get-annotations>(...)");
            KotlinType2 type = getType();
            Intrinsics3.m34266f(type, "getType(...)");
            boolean zMo6937m0 = mo6937m0();
            boolean zMo6934W = mo6934W();
            boolean zMo6933U = mo6933U();
            KotlinType2 kotlinType2Mo6935d0 = mo6935d0();
            SourceElement NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
            return new b(newOwner, null, i10, annotations, newName, type, zMo6937m0, zMo6934W, zMo6933U, kotlinType2Mo6935d0, NO_SOURCE, new a());
        }

        /* JADX INFO: renamed from: K0 */
        public final List<VariableDescriptor> m7991K0() {
            return (List) this.f6890t.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueParameterDescriptorImpl(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i10, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(outType, "outType");
        Intrinsics3.m34267g(source, "source");
        this.f6884m = i10;
        this.f6885n = z9;
        this.f6886o = z10;
        this.f6887p = z11;
        this.f6888q = kotlinType2;
        this.f6889r = valueParameterDescriptor == null ? this : valueParameterDescriptor;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: H0 */
    public static final ValueParameterDescriptorImpl m7987H0(CallableDescriptor callableDescriptor, ValueParameterDescriptor valueParameterDescriptor, int i10, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType3, SourceElement sourceElement, InterfaceC10177a<? extends List<? extends VariableDescriptor>> interfaceC10177a) {
        return f6883s.m7990a(callableDescriptor, valueParameterDescriptor, i10, annotations3, name2, kotlinType2, z9, z10, z11, kotlinType3, sourceElement, interfaceC10177a);
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: B0 */
    public ValueParameterDescriptor mo6932B0(CallableDescriptor newOwner, Name2 newName, int i10) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(newName, "newName");
        Annotations3 annotations = getAnnotations();
        Intrinsics3.m34266f(annotations, "<get-annotations>(...)");
        KotlinType2 type = getType();
        Intrinsics3.m34266f(type, "getType(...)");
        boolean zMo6937m0 = mo6937m0();
        boolean zMo6934W = mo6934W();
        boolean zMo6933U = mo6933U();
        KotlinType2 kotlinType2Mo6935d0 = mo6935d0();
        SourceElement NO_SOURCE = SourceElement.f5860a;
        Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, null, i10, annotations, newName, type, zMo6937m0, zMo6934W, zMo6933U, kotlinType2Mo6935d0, NO_SOURCE);
    }

    /* JADX INFO: renamed from: I0 */
    public Void m7988I0() {
        return null;
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ValueParameterDescriptor mo1395c(TypeSubstitutor substitutor) {
        Intrinsics3.m34267g(substitutor, "substitutor");
        if (substitutor.m546k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: T */
    public /* bridge */ /* synthetic */ AbstractC9874g mo1438T() {
        return (AbstractC9874g) m7988I0();
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: U */
    public boolean mo6933U() {
        return this.f6887p;
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: W */
    public boolean mo6934W() {
        return this.f6886o;
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: c0 */
    public boolean mo1440c0() {
        return false;
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: d0 */
    public KotlinType2 mo6935d0() {
        return this.f6888q;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<ValueParameterDescriptor> mo1441e() {
        Collection<? extends CallableDescriptor> collectionMo1441e = mo1427b().mo1441e();
        Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo1441e, 10));
        Iterator<T> it = collectionMo1441e.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallableDescriptor) it.next()).mo1444i().get(mo6936f()));
        }
        return arrayList;
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo6936f() {
        return this.f6884m;
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 LOCAL = DescriptorVisibilities.f5890f;
        Intrinsics3.m34266f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p098J7.ValueParameterDescriptor
    /* JADX INFO: renamed from: m0 */
    public boolean mo6937m0() {
        if (this.f6885n) {
            CallableDescriptor callableDescriptorMo1427b = mo1427b();
            Intrinsics3.m34265e(callableDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            if (((CallableMemberDescriptor) callableDescriptorMo1427b).mo1446j().isReal()) {
                return true;
            }
        }
        return false;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> visitor, D d10) {
        Intrinsics3.m34267g(visitor, "visitor");
        return visitor.mo6950j(this, d10);
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public CallableDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptorMo1427b = super.mo1427b();
        Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (CallableDescriptor) declarationDescriptorMo1427b;
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ValueParameterDescriptor mo1426a() {
        ValueParameterDescriptor valueParameterDescriptor = this.f6889r;
        return valueParameterDescriptor == this ? this : valueParameterDescriptor.mo1426a();
    }
}
