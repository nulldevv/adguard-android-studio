package p188S7;

import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p129M8.Sequence2;
import p129M8._Sequences;
import p208U7.JavaMethodDescriptor;
import p238X7.RawSubstitution;
import p238X7.RawType2;
import p334f7.Collections4;
import p334f7._Collections;
import p412m8.ExternalOverridabilityCondition;
import p412m8.OverridingUtil;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.l, reason: use source file name */
/* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: S7.l$a */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9503a;

        static {
            int[] iArr = new int[OverridingUtil.i.a.values().length];
            try {
                iArr[OverridingUtil.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f9503a = iArr;
        }
    }

    /* JADX INFO: renamed from: S7.l$b */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public static final class b extends Lambda implements Function1<ValueParameterDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final b f9504e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ValueParameterDescriptor valueParameterDescriptor) {
            return valueParameterDescriptor.getType();
        }
    }

    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.a mo10976a() {
        return ExternalOverridabilityCondition.a.SUCCESS_ONLY;
    }

    @Override // p412m8.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.b mo10977b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(superDescriptor, "superDescriptor");
        Intrinsics3.m34267g(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List<TypeParameterDescriptor> typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            if (!(!typeParameters.isEmpty())) {
                OverridingUtil.i iVarM35249w = OverridingUtil.m35249w(superDescriptor, subDescriptor);
                if ((iVarM35249w != null ? iVarM35249w.m35270c() : null) != null) {
                    return ExternalOverridabilityCondition.b.UNKNOWN;
                }
                List<ValueParameterDescriptor> listMo1444i = javaMethodDescriptor.mo1444i();
                Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                Sequence2 sequence2M8239y = _Sequences.m8239y(_Collections.m28193Z(listMo1444i), b.f9504e);
                KotlinType2 returnType = javaMethodDescriptor.getReturnType();
                Intrinsics3.m34264d(returnType);
                Sequence2 sequence2M8218B = _Sequences.m8218B(sequence2M8239y, returnType);
                ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = javaMethodDescriptor.mo1442e0();
                for (KotlinType2 kotlinType2 : _Sequences.m8217A(sequence2M8218B, Collections4.m28628q(receiverParameterDescriptorMo1442e0 != null ? receiverParameterDescriptorMo1442e0.getType() : null))) {
                    if ((!kotlinType2.mo251H0().isEmpty()) && !(kotlinType2.mo296M0() instanceof RawType2)) {
                        return ExternalOverridabilityCondition.b.UNKNOWN;
                    }
                }
                CallableDescriptor callableDescriptorMo1395c = superDescriptor.mo1395c(new RawSubstitution(null, 1, null).m517c());
                if (callableDescriptorMo1395c == null) {
                    return ExternalOverridabilityCondition.b.UNKNOWN;
                }
                if (callableDescriptorMo1395c instanceof SimpleFunctionDescriptor) {
                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptorMo1395c;
                    List<TypeParameterDescriptor> typeParameters2 = simpleFunctionDescriptor.getTypeParameters();
                    Intrinsics3.m34266f(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        callableDescriptorMo1395c = simpleFunctionDescriptor.mo1401s().mo1414l(Collections4.m28624m()).build();
                        Intrinsics3.m34264d(callableDescriptorMo1395c);
                    }
                }
                OverridingUtil.i.a aVarM35270c = OverridingUtil.f37450f.m35255F(callableDescriptorMo1395c, subDescriptor, false).m35270c();
                Intrinsics3.m34266f(aVarM35270c, "getResult(...)");
                return a.f9503a[aVarM35270c.ordinal()] == 1 ? ExternalOverridabilityCondition.b.OVERRIDABLE : ExternalOverridabilityCondition.b.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.b.UNKNOWN;
    }
}
