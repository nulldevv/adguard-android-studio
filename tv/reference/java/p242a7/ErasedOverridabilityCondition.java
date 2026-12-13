package p242a7;

import java.util.List;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p188U7.Sequence2;
import p188U7._Sequences;
import p266c7.JavaMethodDescriptor;
import p307f7.RawSubstitution;
import p307f7.RawType2;
import p386n6.Collections5;
import p386n6._Collections;
import p457u7.ExternalOverridabilityCondition;
import p457u7.OverridingUtil;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.l, reason: use source file name */
/* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a7.l$a */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7067a;

        static {
            int[] iArr = new int[OverridingUtil.i.a.values().length];
            try {
                iArr[OverridingUtil.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7067a = iArr;
        }
    }

    /* JADX INFO: renamed from: a7.l$b */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public static final class b extends Lambda implements Function1<ValueParameterDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final b f7068e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ValueParameterDescriptor valueParameterDescriptor) {
            return valueParameterDescriptor.getType();
        }
    }

    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.b mo8847a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(superDescriptor, "superDescriptor");
        Intrinsics.m19859f(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List<TypeParameterDescriptor> typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            if (!(!typeParameters.isEmpty())) {
                OverridingUtil.i iVarM25376w = OverridingUtil.m25376w(superDescriptor, subDescriptor);
                if ((iVarM25376w != null ? iVarM25376w.m25397c() : null) != null) {
                    return ExternalOverridabilityCondition.b.UNKNOWN;
                }
                List<ValueParameterDescriptor> listMo3437i = javaMethodDescriptor.mo3437i();
                Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                Sequence2 sequence2M6927y = _Sequences.m6927y(_Collections.m21901Z(listMo3437i), b.f7068e);
                KotlinType2 returnType = javaMethodDescriptor.getReturnType();
                Intrinsics.m19856c(returnType);
                Sequence2 sequence2M6907B = _Sequences.m6907B(sequence2M6927y, returnType);
                ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = javaMethodDescriptor.mo3436h0();
                for (KotlinType2 kotlinType2 : _Sequences.m6906A(sequence2M6907B, Collections5.m22329q(receiverParameterDescriptorMo3436h0 != null ? receiverParameterDescriptorMo3436h0.getType() : null))) {
                    if ((!kotlinType2.mo2483H0().isEmpty()) && !(kotlinType2.mo2526M0() instanceof RawType2)) {
                        return ExternalOverridabilityCondition.b.UNKNOWN;
                    }
                }
                CallableDescriptor callableDescriptorMo1933c = superDescriptor.mo1933c(new RawSubstitution(null, 1, null).m2744c());
                if (callableDescriptorMo1933c == null) {
                    return ExternalOverridabilityCondition.b.UNKNOWN;
                }
                if (callableDescriptorMo1933c instanceof SimpleFunctionDescriptor) {
                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptorMo1933c;
                    List<TypeParameterDescriptor> typeParameters2 = simpleFunctionDescriptor.getTypeParameters();
                    Intrinsics.m19858e(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        callableDescriptorMo1933c = simpleFunctionDescriptor.mo3396s().mo3413o(Collections5.m22325m()).build();
                        Intrinsics.m19856c(callableDescriptorMo1933c);
                    }
                }
                OverridingUtil.i.a aVarM25397c = OverridingUtil.f21024f.m25382F(callableDescriptorMo1933c, subDescriptor, false).m25397c();
                Intrinsics.m19858e(aVarM25397c, "getResult(...)");
                return a.f7067a[aVarM25397c.ordinal()] == 1 ? ExternalOverridabilityCondition.b.OVERRIDABLE : ExternalOverridabilityCondition.b.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.b.UNKNOWN;
    }

    @Override // p457u7.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.a mo8848b() {
        return ExternalOverridabilityCondition.a.SUCCESS_ONLY;
    }
}
