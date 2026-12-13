package p098J7;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: J7.y, reason: use source file name */
/* JADX INFO: compiled from: FunctionDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface FunctionDescriptor extends CallableMemberDescriptor {

    /* JADX INFO: renamed from: J7.y$a */
    /* JADX INFO: compiled from: FunctionDescriptor.java */
    public interface a<D extends FunctionDescriptor> {
        /* JADX INFO: renamed from: a */
        a<D> mo1403a();

        /* JADX INFO: renamed from: b */
        a<D> mo1404b(TypeSubstitution3 typeSubstitution3);

        D build();

        /* JADX INFO: renamed from: c */
        a<D> mo1405c(List<ValueParameterDescriptor> list);

        /* JADX INFO: renamed from: d */
        a<D> mo1406d(ReceiverParameterDescriptor receiverParameterDescriptor);

        /* JADX INFO: renamed from: e */
        a<D> mo1407e();

        /* JADX INFO: renamed from: f */
        <V> a<D> mo1408f(CallableDescriptor.a<V> aVar, V v10);

        /* JADX INFO: renamed from: g */
        a<D> mo1409g(CallableMemberDescriptor.a aVar);

        /* JADX INFO: renamed from: h */
        a<D> mo1410h();

        /* JADX INFO: renamed from: i */
        a<D> mo1411i(boolean z9);

        /* JADX INFO: renamed from: j */
        a<D> mo1412j(DeclarationDescriptor declarationDescriptor);

        /* JADX INFO: renamed from: k */
        a<D> mo1413k(DescriptorVisibility2 descriptorVisibility2);

        /* JADX INFO: renamed from: l */
        a<D> mo1414l(List<TypeParameterDescriptor> list);

        /* JADX INFO: renamed from: m */
        a<D> mo1415m(ReceiverParameterDescriptor receiverParameterDescriptor);

        /* JADX INFO: renamed from: n */
        a<D> mo1416n(Annotations3 annotations3);

        /* JADX INFO: renamed from: o */
        a<D> mo1417o();

        /* JADX INFO: renamed from: p */
        a<D> mo1418p(Name2 name2);

        /* JADX INFO: renamed from: q */
        a<D> mo1419q(Modality modality);

        /* JADX INFO: renamed from: r */
        a<D> mo1420r(CallableMemberDescriptor callableMemberDescriptor);

        /* JADX INFO: renamed from: s */
        a<D> mo1421s(KotlinType2 kotlinType2);

        /* JADX INFO: renamed from: t */
        a<D> mo1422t();
    }

    /* JADX INFO: renamed from: M */
    boolean mo4447M();

    /* JADX INFO: renamed from: Y */
    FunctionDescriptor mo6993Y();

    @Override // p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    FunctionDescriptor mo1426a();

    @Override // p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo1427b();

    /* JADX INFO: renamed from: c */
    FunctionDescriptor mo1395c(TypeSubstitutor typeSubstitutor);

    @Override // p098J7.CallableMemberDescriptor, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends FunctionDescriptor> mo1441e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    /* JADX INFO: renamed from: q0 */
    boolean mo6994q0();

    /* JADX INFO: renamed from: s */
    a<? extends FunctionDescriptor> mo1401s();

    /* JADX INFO: renamed from: w0 */
    boolean mo6995w0();
}
