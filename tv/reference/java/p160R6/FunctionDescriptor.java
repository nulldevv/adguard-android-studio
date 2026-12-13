package p160R6;

import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: R6.y, reason: use source file name */
/* JADX INFO: compiled from: FunctionDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface FunctionDescriptor extends CallableMemberDescriptor {

    /* JADX INFO: renamed from: R6.y$a */
    /* JADX INFO: compiled from: FunctionDescriptor.java */
    public interface a<D extends FunctionDescriptor> {
        /* JADX INFO: renamed from: a */
        a<D> mo3399a();

        /* JADX INFO: renamed from: b */
        <V> a<D> mo3400b(CallableDescriptor.a<V> aVar, V v9);

        D build();

        /* JADX INFO: renamed from: c */
        a<D> mo3401c(DescriptorVisibility2 descriptorVisibility2);

        /* JADX INFO: renamed from: d */
        a<D> mo3402d(List<ValueParameterDescriptor> list);

        /* JADX INFO: renamed from: e */
        a<D> mo3403e(Modality modality);

        /* JADX INFO: renamed from: f */
        a<D> mo3404f(TypeSubstitution3 typeSubstitution3);

        /* JADX INFO: renamed from: g */
        a<D> mo3405g(CallableMemberDescriptor callableMemberDescriptor);

        /* JADX INFO: renamed from: h */
        a<D> mo3406h();

        /* JADX INFO: renamed from: i */
        a<D> mo3407i(KotlinType2 kotlinType2);

        /* JADX INFO: renamed from: j */
        a<D> mo3408j(Annotations3 annotations3);

        /* JADX INFO: renamed from: k */
        a<D> mo3409k();

        /* JADX INFO: renamed from: l */
        a<D> mo3410l(boolean z9);

        /* JADX INFO: renamed from: m */
        a<D> mo3411m(DeclarationDescriptor declarationDescriptor);

        /* JADX INFO: renamed from: n */
        a<D> mo3412n(ReceiverParameterDescriptor receiverParameterDescriptor);

        /* JADX INFO: renamed from: o */
        a<D> mo3413o(List<TypeParameterDescriptor> list);

        /* JADX INFO: renamed from: p */
        a<D> mo3414p();

        /* JADX INFO: renamed from: q */
        a<D> mo3415q(Name2 name2);

        /* JADX INFO: renamed from: r */
        a<D> mo3416r(CallableMemberDescriptor.a aVar);

        /* JADX INFO: renamed from: s */
        a<D> mo3417s(ReceiverParameterDescriptor receiverParameterDescriptor);

        /* JADX INFO: renamed from: t */
        a<D> mo3418t();
    }

    /* JADX INFO: renamed from: A0 */
    boolean mo5872A0();

    /* JADX INFO: renamed from: M */
    boolean mo1769M();

    @Override // p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    FunctionDescriptor mo3423a();

    /* JADX INFO: renamed from: a0 */
    FunctionDescriptor mo5873a0();

    @Override // p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo1806b();

    /* JADX INFO: renamed from: c */
    FunctionDescriptor mo1933c(TypeSubstitutor typeSubstitutor);

    @Override // p160R6.CallableMemberDescriptor, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends FunctionDescriptor> mo3434e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    /* JADX INFO: renamed from: s */
    a<? extends FunctionDescriptor> mo3396s();

    /* JADX INFO: renamed from: u0 */
    boolean mo5874u0();
}
