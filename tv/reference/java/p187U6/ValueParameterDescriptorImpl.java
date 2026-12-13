package p187U6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmPlatformAnnotations;
import p016B6.InterfaceC0107a;
import p080I7.KotlinType2;
import p080I7.TypeSubstitutor;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p169S6.Annotations3;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Iterables2;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U6.L, reason: use source file name */
/* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {

    /* JADX INFO: renamed from: s */
    public static final a f5686s = new a(null);

    /* JADX INFO: renamed from: m */
    public final int f5687m;

    /* JADX INFO: renamed from: n */
    public final boolean f5688n;

    /* JADX INFO: renamed from: o */
    public final boolean f5689o;

    /* JADX INFO: renamed from: p */
    public final boolean f5690p;

    /* JADX INFO: renamed from: q */
    public final KotlinType2 f5691q;

    /* JADX INFO: renamed from: r */
    public final ValueParameterDescriptor f5692r;

    /* JADX INFO: renamed from: U6.L$a */
    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final ValueParameterDescriptorImpl m6686a(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i9, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source, InterfaceC0107a<? extends List<? extends VariableDescriptor>> interfaceC0107a) {
            Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
            Intrinsics.m19859f(annotations, "annotations");
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(outType, "outType");
            Intrinsics.m19859f(source, "source");
            return interfaceC0107a == null ? new ValueParameterDescriptorImpl(containingDeclaration, valueParameterDescriptor, i9, annotations, name, outType, z9, z10, z11, kotlinType2, source) : new b(containingDeclaration, valueParameterDescriptor, i9, annotations, name, outType, z9, z10, z11, kotlinType2, source, interfaceC0107a);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: U6.L$b */
    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class b extends ValueParameterDescriptorImpl {

        /* JADX INFO: renamed from: t */
        public final Lazy5 f5693t;

        /* JADX INFO: renamed from: U6.L$b$a */
        /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends VariableDescriptor>> {
            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends VariableDescriptor> invoke() {
                return b.this.m6687K0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i9, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source, InterfaceC0107a<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            super(containingDeclaration, valueParameterDescriptor, i9, annotations, name, outType, z9, z10, z11, kotlinType2, source);
            Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
            Intrinsics.m19859f(annotations, "annotations");
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(outType, "outType");
            Intrinsics.m19859f(source, "source");
            Intrinsics.m19859f(destructuringVariables, "destructuringVariables");
            this.f5693t = LazyJVM.m21605a(destructuringVariables);
        }

        /* JADX INFO: renamed from: K0 */
        public final List<VariableDescriptor> m6687K0() {
            return (List) this.f5693t.getValue();
        }

        @Override // p187U6.ValueParameterDescriptorImpl, p160R6.ValueParameterDescriptor
        /* JADX INFO: renamed from: c0 */
        public ValueParameterDescriptor mo5813c0(CallableDescriptor newOwner, Name2 newName, int i9) {
            Intrinsics.m19859f(newOwner, "newOwner");
            Intrinsics.m19859f(newName, "newName");
            Annotations3 annotations = getAnnotations();
            Intrinsics.m19858e(annotations, "<get-annotations>(...)");
            KotlinType2 type = getType();
            Intrinsics.m19858e(type, "getType(...)");
            boolean zMo5816q0 = mo5816q0();
            boolean zMo5812Y = mo5812Y();
            boolean zMo5811V = mo5811V();
            KotlinType2 kotlinType2Mo5815g0 = mo5815g0();
            SourceElement NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
            return new b(newOwner, null, i9, annotations, newName, type, zMo5816q0, zMo5812Y, zMo5811V, kotlinType2Mo5815g0, NO_SOURCE, new a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueParameterDescriptorImpl(CallableDescriptor containingDeclaration, ValueParameterDescriptor valueParameterDescriptor, int i9, Annotations3 annotations, Name2 name, KotlinType2 outType, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType2, SourceElement source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(outType, "outType");
        Intrinsics.m19859f(source, "source");
        this.f5687m = i9;
        this.f5688n = z9;
        this.f5689o = z10;
        this.f5690p = z11;
        this.f5691q = kotlinType2;
        this.f5692r = valueParameterDescriptor == null ? this : valueParameterDescriptor;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: H0 */
    public static final ValueParameterDescriptorImpl m6683H0(CallableDescriptor callableDescriptor, ValueParameterDescriptor valueParameterDescriptor, int i9, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, boolean z9, boolean z10, boolean z11, KotlinType2 kotlinType3, SourceElement sourceElement, InterfaceC0107a<? extends List<? extends VariableDescriptor>> interfaceC0107a) {
        return f5686s.m6686a(callableDescriptor, valueParameterDescriptor, i9, annotations3, name2, kotlinType2, z9, z10, z11, kotlinType3, sourceElement, interfaceC0107a);
    }

    /* JADX INFO: renamed from: I0 */
    public Void m6684I0() {
        return null;
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ValueParameterDescriptor mo1933c(TypeSubstitutor substitutor) {
        Intrinsics.m19859f(substitutor, "substitutor");
        if (substitutor.m2773k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> visitor, D d9) {
        Intrinsics.m19859f(visitor, "visitor");
        return visitor.mo5829k(this, d9);
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: U */
    public /* bridge */ /* synthetic */ AbstractC7384g mo3432U() {
        return (AbstractC7384g) m6684I0();
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: V */
    public boolean mo5811V() {
        return this.f5690p;
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: Y */
    public boolean mo5812Y() {
        return this.f5689o;
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: c0 */
    public ValueParameterDescriptor mo5813c0(CallableDescriptor newOwner, Name2 newName, int i9) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(newName, "newName");
        Annotations3 annotations = getAnnotations();
        Intrinsics.m19858e(annotations, "<get-annotations>(...)");
        KotlinType2 type = getType();
        Intrinsics.m19858e(type, "getType(...)");
        boolean zMo5816q0 = mo5816q0();
        boolean zMo5812Y = mo5812Y();
        boolean zMo5811V = mo5811V();
        KotlinType2 kotlinType2Mo5815g0 = mo5815g0();
        SourceElement NO_SOURCE = SourceElement.f5097a;
        Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, null, i9, annotations, newName, type, zMo5816q0, zMo5812Y, zMo5811V, kotlinType2Mo5815g0, NO_SOURCE);
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<ValueParameterDescriptor> mo3434e() {
        Collection<? extends CallableDescriptor> collectionMo3434e = mo1806b().mo3434e();
        Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo3434e, 10));
        Iterator<T> it = collectionMo3434e.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallableDescriptor) it.next()).mo3437i().get(mo5814f()));
        }
        return arrayList;
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: f */
    public int mo5814f() {
        return this.f5687m;
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: f0 */
    public boolean mo3435f0() {
        return false;
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: g0 */
    public KotlinType2 mo5815g0() {
        return this.f5691q;
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 LOCAL = DescriptorVisibilities.f5127f;
        Intrinsics.m19858e(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p160R6.ValueParameterDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo5816q0() {
        if (this.f5688n) {
            CallableDescriptor callableDescriptorMo1806b = mo1806b();
            Intrinsics.m19857d(callableDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            if (((CallableMemberDescriptor) callableDescriptorMo1806b).mo3439j().isReal()) {
                return true;
            }
        }
        return false;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public CallableDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptorMo1806b = super.mo1806b();
        Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (CallableDescriptor) declarationDescriptorMo1806b;
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public ValueParameterDescriptor mo3423a() {
        ValueParameterDescriptor valueParameterDescriptor = this.f5692r;
        return valueParameterDescriptor == this ? this : valueParameterDescriptor.mo3423a();
    }
}
