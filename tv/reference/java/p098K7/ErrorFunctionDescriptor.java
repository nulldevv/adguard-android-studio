package p098K7;

import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution3;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p187U6.FunctionDescriptorImpl;
import p187U6.SimpleFunctionDescriptorImpl;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.c, reason: use source file name */
/* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorFunctionDescriptor extends SimpleFunctionDescriptorImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorFunctionDescriptor(ClassDescriptor containingDeclaration) {
        super(containingDeclaration, null, Annotations3.f5341b.m6144b(), Name2.m23596m(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor.a.DECLARATION, SourceElement.f5097a);
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        mo6655O0(null, null, Collections5.m22325m(), Collections5.m22325m(), Collections5.m22325m(), ErrorUtils.m3455d(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, DescriptorVisibilities.f5126e);
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1768I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(source, "source");
        return this;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> key) {
        Intrinsics.m19859f(key, "key");
        return null;
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo3397t0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility2 visibility, CallableMemberDescriptor.a kind, boolean z9) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(modality, "modality");
        Intrinsics.m19859f(visibility, "visibility");
        Intrinsics.m19859f(kind, "kind");
        return this;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor, p160R6.SimpleFunctionDescriptor
    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3396s() {
        return new a();
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics.m19859f(overriddenDescriptors, "overriddenDescriptors");
    }

    /* JADX INFO: renamed from: K7.c$a */
    /* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
    public static final class a implements FunctionDescriptor.a<SimpleFunctionDescriptor> {
        public a() {
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: b */
        public <V> FunctionDescriptor.a<SimpleFunctionDescriptor> mo3400b(CallableDescriptor.a<V> userDataKey, V v9) {
            Intrinsics.m19859f(userDataKey, "userDataKey");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: c */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3401c(DescriptorVisibility2 visibility) {
            Intrinsics.m19859f(visibility, "visibility");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: d */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3402d(List<? extends ValueParameterDescriptor> parameters) {
            Intrinsics.m19859f(parameters, "parameters");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: e */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3403e(Modality modality) {
            Intrinsics.m19859f(modality, "modality");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: f */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3404f(TypeSubstitution3 substitution) {
            Intrinsics.m19859f(substitution, "substitution");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: i */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3407i(KotlinType2 type) {
            Intrinsics.m19859f(type, "type");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: j */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3408j(Annotations3 additionalAnnotations) {
            Intrinsics.m19859f(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: m */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3411m(DeclarationDescriptor owner) {
            Intrinsics.m19859f(owner, "owner");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: o */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3413o(List<? extends TypeParameterDescriptor> parameters) {
            Intrinsics.m19859f(parameters, "parameters");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: q */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3415q(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: r */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3416r(CallableMemberDescriptor.a kind) {
            Intrinsics.m19859f(kind, "kind");
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public SimpleFunctionDescriptor build() {
            return ErrorFunctionDescriptor.this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: a */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3399a() {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: h */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3406h() {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: k */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3409k() {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: p */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3414p() {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: t */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3418t() {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: g */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3405g(CallableMemberDescriptor callableMemberDescriptor) {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: l */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3410l(boolean z9) {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: n */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3412n(ReceiverParameterDescriptor receiverParameterDescriptor) {
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: s */
        public FunctionDescriptor.a<SimpleFunctionDescriptor> mo3417s(ReceiverParameterDescriptor receiverParameterDescriptor) {
            return this;
        }
    }
}
