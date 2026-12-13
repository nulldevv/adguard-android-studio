package p029C8;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeSubstitution3;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p128M7.FunctionDescriptorImpl;
import p128M7.SimpleFunctionDescriptorImpl;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.c, reason: use source file name */
/* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorFunctionDescriptor extends SimpleFunctionDescriptorImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorFunctionDescriptor(ClassDescriptor containingDeclaration) {
        super(containingDeclaration, null, Annotations3.f6132a.m7218b(), Name2.m29899m(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor.a.DECLARATION, SourceElement.f5860a);
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        mo7957O0(null, null, Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), ErrorUtils.m1470d(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, DescriptorVisibilities.f5889e);
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1398I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(source, "source");
        return this;
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo1397H0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility2 visibility, CallableMemberDescriptor.a kind, boolean z9) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(modality, "modality");
        Intrinsics3.m34267g(visibility, "visibility");
        Intrinsics3.m34267g(kind, "kind");
        return this;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics3.m34267g(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor, p098J7.SimpleFunctionDescriptor
    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1401s() {
        return new a();
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    /* JADX INFO: renamed from: C8.c$a */
    /* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
    public static final class a implements FunctionDescriptor.a<SimpleFunctionDescriptor> {
        public a() {
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: b */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1404b(TypeSubstitution3 substitution) {
            Intrinsics3.m34267g(substitution, "substitution");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: c */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1405c(List<? extends ValueParameterDescriptor> parameters) {
            Intrinsics3.m34267g(parameters, "parameters");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: f */
        public <V> FunctionDescriptor.a<SimpleFunctionDescriptor> mo1408f(CallableDescriptor.a<V> userDataKey, V v10) {
            Intrinsics3.m34267g(userDataKey, "userDataKey");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: g */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1409g(CallableMemberDescriptor.a kind) {
            Intrinsics3.m34267g(kind, "kind");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: j */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1412j(DeclarationDescriptor owner) {
            Intrinsics3.m34267g(owner, "owner");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: k */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1413k(DescriptorVisibility2 visibility) {
            Intrinsics3.m34267g(visibility, "visibility");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: l */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1414l(List<? extends TypeParameterDescriptor> parameters) {
            Intrinsics3.m34267g(parameters, "parameters");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: n */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1416n(Annotations3 additionalAnnotations) {
            Intrinsics3.m34267g(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: p */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1418p(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: q */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1419q(Modality modality) {
            Intrinsics3.m34267g(modality, "modality");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: s */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1421s(KotlinType2 type) {
            Intrinsics3.m34267g(type, "type");
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public SimpleFunctionDescriptor build() {
            return ErrorFunctionDescriptor.this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: a */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1403a() {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: e */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1407e() {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: h */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1410h() {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: o */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1417o() {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: t */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1422t() {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: d */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1406d(ReceiverParameterDescriptor receiverParameterDescriptor) {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: i */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1411i(boolean z9) {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: m */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1415m(ReceiverParameterDescriptor receiverParameterDescriptor) {
            return this;
        }

        @Override // p098J7.FunctionDescriptor.a
        /* JADX INFO: renamed from: r */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo1420r(CallableMemberDescriptor callableMemberDescriptor) {
            return this;
        }
    }
}
