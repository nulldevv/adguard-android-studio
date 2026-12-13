package p128M7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.SpecialTypes2;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p009A8.flexibleTypes2;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeAliasDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p368i8.Name2;
import p368i8.SpecialNames;
import p412m8.DescriptorFactory;
import p488t7.InterfaceC10177a;
import p500u8.ImplicitReceiver;
import p500u8.ReceiverValue;
import p553z8.StorageManager;
import p553z8.storage6;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M7.J, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasConstructorDescriptor2 extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {

    /* JADX INFO: renamed from: L */
    public final StorageManager f6874L;

    /* JADX INFO: renamed from: M */
    public final TypeAliasDescriptor f6875M;

    /* JADX INFO: renamed from: N */
    public final storage6 f6876N;

    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor f6877O;

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ KProperty4<Object>[] f6873Q = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(TypeAliasConstructorDescriptor2.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* JADX INFO: renamed from: P */
    public static final a f6872P = new a(null);

    /* JADX INFO: renamed from: M7.J$a */
    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final TypeAliasConstructorDescriptor m7971b(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor constructor) {
            ClassConstructorDescriptor classConstructorDescriptorMo1395c;
            List<ReceiverParameterDescriptor> listM28624m;
            Intrinsics3.m34267g(storageManager, "storageManager");
            Intrinsics3.m34267g(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics3.m34267g(constructor, "constructor");
            TypeSubstitutor typeSubstitutorM7972c = m7972c(typeAliasDescriptor);
            if (typeSubstitutorM7972c == null || (classConstructorDescriptorMo1395c = constructor.mo1395c(typeSubstitutorM7972c)) == null) {
                return null;
            }
            Annotations3 annotations = constructor.getAnnotations();
            CallableMemberDescriptor.a aVarMo1446j = constructor.mo1446j();
            Intrinsics3.m34266f(aVarMo1446j, "getKind(...)");
            SourceElement source = typeAliasDescriptor.getSource();
            Intrinsics3.m34266f(source, "getSource(...)");
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = new TypeAliasConstructorDescriptor2(storageManager, typeAliasDescriptor, classConstructorDescriptorMo1395c, null, annotations, aVarMo1446j, source, null);
            List<ValueParameterDescriptor> listM8059L0 = FunctionDescriptorImpl.m8059L0(typeAliasConstructorDescriptor2, constructor.mo1444i(), typeSubstitutorM7972c);
            if (listM8059L0 == null) {
                return null;
            }
            KotlinType4 kotlinType4M273c = flexibleTypes2.m273c(classConstructorDescriptorMo1395c.getReturnType().mo296M0());
            KotlinType4 kotlinType4Mo6912r = typeAliasDescriptor.mo6912r();
            Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
            KotlinType4 kotlinType4M342j = SpecialTypes2.m342j(kotlinType4M273c, kotlinType4Mo6912r);
            ReceiverParameterDescriptor receiverParameterDescriptorMo1439Z = constructor.mo1439Z();
            ReceiverParameterDescriptor receiverParameterDescriptorM35156i = receiverParameterDescriptorMo1439Z != null ? DescriptorFactory.m35156i(typeAliasConstructorDescriptor2, typeSubstitutorM7972c.m548n(receiverParameterDescriptorMo1439Z.getType(), Variance.INVARIANT), Annotations3.f6132a.m7218b()) : null;
            ClassDescriptor classDescriptorMo6921q = typeAliasDescriptor.mo6921q();
            if (classDescriptorMo6921q != null) {
                List<ReceiverParameterDescriptor> listMo1447j0 = constructor.mo1447j0();
                Intrinsics3.m34266f(listMo1447j0, "getContextReceiverParameters(...)");
                listM28624m = new ArrayList<>(Iterables2.m28635x(listMo1447j0, 10));
                int i10 = 0;
                for (Object obj : listMo1447j0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        Collections4.m28634w();
                    }
                    ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) obj;
                    KotlinType2 kotlinType2M548n = typeSubstitutorM7972c.m548n(receiverParameterDescriptor.getType(), Variance.INVARIANT);
                    ReceiverValue value = receiverParameterDescriptor.getValue();
                    Intrinsics3.m34265e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listM28624m.add(DescriptorFactory.m35150c(classDescriptorMo6921q, kotlinType2M548n, ((ImplicitReceiver) value).mo38470a(), Annotations3.f6132a.m7218b(), i10));
                    i10 = i11;
                }
            } else {
                listM28624m = Collections4.m28624m();
            }
            typeAliasConstructorDescriptor2.mo7957O0(receiverParameterDescriptorM35156i, null, listM28624m, typeAliasDescriptor.mo4440t(), listM8059L0, kotlinType4M342j, Modality.FINAL, typeAliasDescriptor.getVisibility());
            return typeAliasConstructorDescriptor2;
        }

        /* JADX INFO: renamed from: c */
        public final TypeSubstitutor m7972c(TypeAliasDescriptor typeAliasDescriptor) {
            if (typeAliasDescriptor.mo6921q() == null) {
                return null;
            }
            return TypeSubstitutor.m539f(typeAliasDescriptor.mo6919S());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: M7.J$b */
    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC10177a<TypeAliasConstructorDescriptor2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassConstructorDescriptor f6879i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassConstructorDescriptor classConstructorDescriptor) {
            super(0);
            this.f6879i = classConstructorDescriptor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TypeAliasConstructorDescriptor2 invoke() {
            StorageManager storageManagerM7963b0 = TypeAliasConstructorDescriptor2.this.m7963b0();
            TypeAliasDescriptor typeAliasDescriptorM7968l1 = TypeAliasConstructorDescriptor2.this.m7968l1();
            ClassConstructorDescriptor classConstructorDescriptor = this.f6879i;
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = TypeAliasConstructorDescriptor2.this;
            Annotations3 annotations = classConstructorDescriptor.getAnnotations();
            CallableMemberDescriptor.a aVarMo1446j = this.f6879i.mo1446j();
            Intrinsics3.m34266f(aVarMo1446j, "getKind(...)");
            SourceElement source = TypeAliasConstructorDescriptor2.this.m7968l1().getSource();
            Intrinsics3.m34266f(source, "getSource(...)");
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor3 = new TypeAliasConstructorDescriptor2(storageManagerM7963b0, typeAliasDescriptorM7968l1, classConstructorDescriptor, typeAliasConstructorDescriptor2, annotations, aVarMo1446j, source, null);
            TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor4 = TypeAliasConstructorDescriptor2.this;
            ClassConstructorDescriptor classConstructorDescriptor2 = this.f6879i;
            TypeSubstitutor typeSubstitutorM7972c = TypeAliasConstructorDescriptor2.f6872P.m7972c(typeAliasConstructorDescriptor4.m7968l1());
            if (typeSubstitutorM7972c == null) {
                return null;
            }
            ReceiverParameterDescriptor receiverParameterDescriptorMo1439Z = classConstructorDescriptor2.mo1439Z();
            ReceiverParameterDescriptor receiverParameterDescriptorMo1395c = receiverParameterDescriptorMo1439Z != null ? receiverParameterDescriptorMo1439Z.mo1395c(typeSubstitutorM7972c) : null;
            List<ReceiverParameterDescriptor> listMo1447j0 = classConstructorDescriptor2.mo1447j0();
            Intrinsics3.m34266f(listMo1447j0, "getContextReceiverParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1447j0, 10));
            Iterator<T> it = listMo1447j0.iterator();
            while (it.hasNext()) {
                arrayList.add(((ReceiverParameterDescriptor) it.next()).mo1395c(typeSubstitutorM7972c));
            }
            typeAliasConstructorDescriptor3.mo7957O0(null, receiverParameterDescriptorMo1395c, arrayList, typeAliasConstructorDescriptor4.m7968l1().mo4440t(), typeAliasConstructorDescriptor4.mo1444i(), typeAliasConstructorDescriptor4.getReturnType(), Modality.FINAL, typeAliasConstructorDescriptor4.m7968l1().getVisibility());
            return typeAliasConstructorDescriptor3;
        }
    }

    public /* synthetic */ TypeAliasConstructorDescriptor2(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations3 annotations3, CallableMemberDescriptor.a aVar, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, typeAliasDescriptor, classConstructorDescriptor, typeAliasConstructorDescriptor, annotations3, aVar, sourceElement);
    }

    /* JADX INFO: renamed from: b0 */
    public final StorageManager m7963b0() {
        return this.f6874L;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType2 returnType = super.getReturnType();
        Intrinsics3.m34264d(returnType);
        return returnType;
    }

    @Override // p128M7.TypeAliasConstructorDescriptor
    /* JADX INFO: renamed from: h0 */
    public ClassConstructorDescriptor mo7962h0() {
        return this.f6877O;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo1397H0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility2 visibility, CallableMemberDescriptor.a kind, boolean z9) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(modality, "modality");
        Intrinsics3.m34267g(visibility, "visibility");
        Intrinsics3.m34267g(kind, "kind");
        FunctionDescriptor functionDescriptorBuild = mo1401s().mo1412j(newOwner).mo1419q(modality).mo1413k(visibility).mo1409g(kind).mo1411i(z9).build();
        Intrinsics3.m34265e(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorBuild;
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor2 mo1398I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(source, "source");
        CallableMemberDescriptor.a aVar = CallableMemberDescriptor.a.DECLARATION;
        if (kind != aVar) {
            CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.SYNTHESIZED;
        }
        return new TypeAliasConstructorDescriptor2(this.f6874L, m7968l1(), mo7962h0(), this, annotations, aVar, source);
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo1427b() {
        return m7968l1();
    }

    @Override // p128M7.FunctionDescriptorImpl, p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo7899H0() {
        FunctionDescriptor functionDescriptorMo7899H0 = super.mo7899H0();
        Intrinsics3.m34265e(functionDescriptorMo7899H0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorMo7899H0;
    }

    /* JADX INFO: renamed from: l1 */
    public TypeAliasDescriptor m7968l1() {
        return this.f6875M;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor, p098J7.Substitutable
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo1395c(TypeSubstitutor substitutor) {
        Intrinsics3.m34267g(substitutor, "substitutor");
        FunctionDescriptor functionDescriptorMo1395c = super.mo1395c(substitutor);
        Intrinsics3.m34265e(functionDescriptorMo1395c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        TypeAliasConstructorDescriptor2 typeAliasConstructorDescriptor2 = (TypeAliasConstructorDescriptor2) functionDescriptorMo1395c;
        TypeSubstitutor typeSubstitutorM539f = TypeSubstitutor.m539f(typeAliasConstructorDescriptor2.getReturnType());
        Intrinsics3.m34266f(typeSubstitutorM539f, "create(...)");
        ClassConstructorDescriptor classConstructorDescriptorMo1395c = mo7962h0().mo7899H0().mo1395c(typeSubstitutorM539f);
        if (classConstructorDescriptorMo1395c == null) {
            return null;
        }
        typeAliasConstructorDescriptor2.f6877O = classConstructorDescriptorMo1395c;
        return typeAliasConstructorDescriptor2;
    }

    @Override // p098J7.ConstructorDescriptor
    /* JADX INFO: renamed from: y */
    public boolean mo6938y() {
        return mo7962h0().mo6938y();
    }

    @Override // p098J7.ConstructorDescriptor
    /* JADX INFO: renamed from: z */
    public ClassDescriptor mo6939z() {
        ClassDescriptor classDescriptorMo6939z = mo7962h0().mo6939z();
        Intrinsics3.m34266f(classDescriptorMo6939z, "getConstructedClass(...)");
        return classDescriptorMo6939z;
    }

    public TypeAliasConstructorDescriptor2(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations3 annotations3, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(typeAliasDescriptor, typeAliasConstructorDescriptor, annotations3, SpecialNames.f33782i, aVar, sourceElement);
        this.f6874L = storageManager;
        this.f6875M = typeAliasDescriptor;
        m8067S0(m7968l1().mo1451y0());
        this.f6876N = storageManager.mo40844a(new b(classConstructorDescriptor));
        this.f6877O = classConstructorDescriptor;
    }
}
