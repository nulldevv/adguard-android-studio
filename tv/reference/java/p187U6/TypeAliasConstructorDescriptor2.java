package p187U6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p026C7.ImplicitReceiver;
import p026C7.ReceiverValue;
import p071H7.StorageManager;
import p071H7.storage6;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.SpecialTypes2;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p080I7.flexibleTypes2;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeAliasDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p417q7.Name2;
import p417q7.SpecialNames;
import p457u7.DescriptorFactory;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U6.J, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasConstructorDescriptor2 extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {

    /* JADX INFO: renamed from: L */
    public final StorageManager f5677L;

    /* JADX INFO: renamed from: M */
    public final TypeAliasDescriptor f5678M;

    /* JADX INFO: renamed from: N */
    public final storage6 f5679N;

    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor f5680O;

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ KProperty4<Object>[] f5676Q = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(TypeAliasConstructorDescriptor2.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* JADX INFO: renamed from: P */
    public static final a f5675P = new a(null);

    /* JADX INFO: renamed from: U6.J$a */
    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final TypeAliasConstructorDescriptor m6669b(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor constructor) {
            ClassConstructorDescriptor classConstructorDescriptorMo1933c;
            List<ReceiverParameterDescriptor> listM22325m;
            Intrinsics.m19859f(storageManager, "storageManager");
            Intrinsics.m19859f(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.m19859f(constructor, "constructor");
            TypeSubstitutor typeSubstitutorM6670c = m6670c(typeAliasDescriptor);
            if (typeSubstitutorM6670c == null || (classConstructorDescriptorMo1933c = constructor.mo1933c(typeSubstitutorM6670c)) == null) {
                return null;
            }
            Annotations3 annotations = constructor.getAnnotations();
            CallableMemberDescriptor.a aVarMo3439j = constructor.mo3439j();
            Intrinsics.m19858e(aVarMo3439j, "getKind(...)");
            SourceElement source = typeAliasDescriptor.getSource();
            Intrinsics.m19858e(source, "getSource(...)");
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = new TypeAliasConstructorDescriptor2(storageManager, typeAliasDescriptor, classConstructorDescriptorMo1933c, null, annotations, aVarMo3439j, source, null);
            List<ValueParameterDescriptor> listM6751L0 = FunctionDescriptorImpl.m6751L0(typeAliasConstructorDescriptor2, constructor.mo3437i(), typeSubstitutorM6670c);
            if (listM6751L0 == null) {
                return null;
            }
            KotlinType4 kotlinType4M2505c = flexibleTypes2.m2505c(classConstructorDescriptorMo1933c.getReturnType().mo2526M0());
            KotlinType4 kotlinType4Mo1936r = typeAliasDescriptor.mo1936r();
            Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
            KotlinType4 kotlinType4M2572j = SpecialTypes2.m2572j(kotlinType4M2505c, kotlinType4Mo1936r);
            ReceiverParameterDescriptor receiverParameterDescriptorMo3433b0 = constructor.mo3433b0();
            ReceiverParameterDescriptor receiverParameterDescriptorM25283i = receiverParameterDescriptorMo3433b0 != null ? DescriptorFactory.m25283i(typeAliasConstructorDescriptor2, typeSubstitutorM6670c.m2775n(receiverParameterDescriptorMo3433b0.getType(), Variance.INVARIANT), Annotations3.f5341b.m6144b()) : null;
            ClassDescriptor classDescriptorMo1935p = typeAliasDescriptor.mo1935p();
            if (classDescriptorMo1935p != null) {
                List<ReceiverParameterDescriptor> listMo3441m0 = constructor.mo3441m0();
                Intrinsics.m19858e(listMo3441m0, "getContextReceiverParameters(...)");
                listM22325m = new ArrayList<>(Iterables2.m22336x(listMo3441m0, 10));
                int i9 = 0;
                for (Object obj : listMo3441m0) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        Collections5.m22335w();
                    }
                    ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) obj;
                    KotlinType2 kotlinType2M2775n = typeSubstitutorM6670c.m2775n(receiverParameterDescriptor.getType(), Variance.INVARIANT);
                    ReceiverValue value = receiverParameterDescriptor.getValue();
                    Intrinsics.m19857d(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listM22325m.add(DescriptorFactory.m25277c(classDescriptorMo1935p, kotlinType2M2775n, ((ImplicitReceiver) value).mo673a(), Annotations3.f5341b.m6144b(), i9));
                    i9 = i10;
                }
            } else {
                listM22325m = Collections5.m22325m();
            }
            typeAliasConstructorDescriptor2.mo6655O0(receiverParameterDescriptorM25283i, null, listM22325m, typeAliasDescriptor.mo1816t(), listM6751L0, kotlinType4M2572j, Modality.FINAL, typeAliasDescriptor.getVisibility());
            return typeAliasConstructorDescriptor2;
        }

        /* JADX INFO: renamed from: c */
        public final TypeSubstitutor m6670c(TypeAliasDescriptor typeAliasDescriptor) {
            if (typeAliasDescriptor.mo1935p() == null) {
                return null;
            }
            return TypeSubstitutor.m2766f(typeAliasDescriptor.mo1932T());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: U6.J$b */
    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC0107a<TypeAliasConstructorDescriptor2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassConstructorDescriptor f5682i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassConstructorDescriptor classConstructorDescriptor) {
            super(0);
            this.f5682i = classConstructorDescriptor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TypeAliasConstructorDescriptor2 invoke() {
            StorageManager storageManagerM6661e0 = TypeAliasConstructorDescriptor2.this.m6661e0();
            TypeAliasDescriptor typeAliasDescriptorM6666l1 = TypeAliasConstructorDescriptor2.this.m6666l1();
            ClassConstructorDescriptor classConstructorDescriptor = this.f5682i;
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = TypeAliasConstructorDescriptor2.this;
            Annotations3 annotations = classConstructorDescriptor.getAnnotations();
            CallableMemberDescriptor.a aVarMo3439j = this.f5682i.mo3439j();
            Intrinsics.m19858e(aVarMo3439j, "getKind(...)");
            SourceElement source = TypeAliasConstructorDescriptor2.this.m6666l1().getSource();
            Intrinsics.m19858e(source, "getSource(...)");
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor3 = new TypeAliasConstructorDescriptor2(storageManagerM6661e0, typeAliasDescriptorM6666l1, classConstructorDescriptor, typeAliasConstructorDescriptor2, annotations, aVarMo3439j, source, null);
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor4 = TypeAliasConstructorDescriptor2.this;
            ClassConstructorDescriptor classConstructorDescriptor2 = this.f5682i;
            TypeSubstitutor typeSubstitutorM6670c = TypeAliasConstructorDescriptor2.f5675P.m6670c(typeAliasConstructorDescriptor4.m6666l1());
            if (typeSubstitutorM6670c == null) {
                return null;
            }
            ReceiverParameterDescriptor receiverParameterDescriptorMo3433b0 = classConstructorDescriptor2.mo3433b0();
            ReceiverParameterDescriptor receiverParameterDescriptorMo1933c = receiverParameterDescriptorMo3433b0 != null ? receiverParameterDescriptorMo3433b0.mo1933c(typeSubstitutorM6670c) : null;
            List<ReceiverParameterDescriptor> listMo3441m0 = classConstructorDescriptor2.mo3441m0();
            Intrinsics.m19858e(listMo3441m0, "getContextReceiverParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3441m0, 10));
            Iterator<T> it = listMo3441m0.iterator();
            while (it.hasNext()) {
                arrayList.add(((ReceiverParameterDescriptor) it.next()).mo1933c(typeSubstitutorM6670c));
            }
            typeAliasConstructorDescriptor3.mo6655O0(null, receiverParameterDescriptorMo1933c, arrayList, typeAliasConstructorDescriptor4.m6666l1().mo1816t(), typeAliasConstructorDescriptor4.mo3437i(), typeAliasConstructorDescriptor4.getReturnType(), Modality.FINAL, typeAliasConstructorDescriptor4.m6666l1().getVisibility());
            return typeAliasConstructorDescriptor3;
        }
    }

    public /* synthetic */ TypeAliasConstructorDescriptor2(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations3 annotations3, CallableMemberDescriptor.a aVar, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, typeAliasDescriptor, classConstructorDescriptor, typeAliasConstructorDescriptor, annotations3, aVar, sourceElement);
    }

    /* JADX INFO: renamed from: e0 */
    public final StorageManager m6661e0() {
        return this.f5677L;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType2 returnType = super.getReturnType();
        Intrinsics.m19856c(returnType);
        return returnType;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo3397t0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility2 visibility, CallableMemberDescriptor.a kind, boolean z9) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(modality, "modality");
        Intrinsics.m19859f(visibility, "visibility");
        Intrinsics.m19859f(kind, "kind");
        FunctionDescriptor functionDescriptorBuild = mo3396s().mo3411m(newOwner).mo3403e(modality).mo3401c(visibility).mo3416r(kind).mo3410l(z9).build();
        Intrinsics.m19857d(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorBuild;
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor2 mo1768I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(source, "source");
        CallableMemberDescriptor.a aVar = CallableMemberDescriptor.a.DECLARATION;
        if (kind != aVar) {
            CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.SYNTHESIZED;
        }
        return new TypeAliasConstructorDescriptor2(this.f5677L, m6666l1(), mo6660k0(), this, annotations, aVar, source);
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo1806b() {
        return m6666l1();
    }

    @Override // p187U6.TypeAliasConstructorDescriptor
    /* JADX INFO: renamed from: k0 */
    public ClassConstructorDescriptor mo6660k0() {
        return this.f5680O;
    }

    @Override // p187U6.FunctionDescriptorImpl, p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo3423a() {
        FunctionDescriptor functionDescriptorMo3423a = super.mo3423a();
        Intrinsics.m19857d(functionDescriptorMo3423a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorMo3423a;
    }

    /* JADX INFO: renamed from: l1 */
    public TypeAliasDescriptor m6666l1() {
        return this.f5678M;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor, p160R6.Substitutable
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo1933c(TypeSubstitutor substitutor) {
        Intrinsics.m19859f(substitutor, "substitutor");
        FunctionDescriptor functionDescriptorMo1933c = super.mo1933c(substitutor);
        Intrinsics.m19857d(functionDescriptorMo1933c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = (TypeAliasConstructorDescriptor2) functionDescriptorMo1933c;
        TypeSubstitutor typeSubstitutorM2766f = TypeSubstitutor.m2766f(typeAliasConstructorDescriptor2.getReturnType());
        Intrinsics.m19858e(typeSubstitutorM2766f, "create(...)");
        ClassConstructorDescriptor classConstructorDescriptorMo1933c = mo6660k0().mo3423a().mo1933c(typeSubstitutorM2766f);
        if (classConstructorDescriptorMo1933c == null) {
            return null;
        }
        typeAliasConstructorDescriptor2.f5680O = classConstructorDescriptorMo1933c;
        return typeAliasConstructorDescriptor2;
    }

    @Override // p160R6.ConstructorDescriptor
    /* JADX INFO: renamed from: x */
    public boolean mo5817x() {
        return mo6660k0().mo5817x();
    }

    @Override // p160R6.ConstructorDescriptor
    /* JADX INFO: renamed from: y */
    public ClassDescriptor mo5818y() {
        ClassDescriptor classDescriptorMo5818y = mo6660k0().mo5818y();
        Intrinsics.m19858e(classDescriptorMo5818y, "getConstructedClass(...)");
        return classDescriptorMo5818y;
    }

    public TypeAliasConstructorDescriptor2(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations3 annotations3, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(typeAliasDescriptor, typeAliasConstructorDescriptor, annotations3, SpecialNames.f19920i, aVar, sourceElement);
        this.f5677L = storageManager;
        this.f5678M = typeAliasDescriptor;
        m6759S0(m6666l1().mo1786C0());
        this.f5679N = storageManager.mo2305d(new b(classConstructorDescriptor));
        this.f5680O = classConstructorDescriptor;
    }
}
