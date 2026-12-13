package p284b8;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p238X7.RawType2;
import p313d8.C7973q;
import p346g8.JvmProtoBuf;
import p522w8.FlexibleTypeDeserializer;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.l, reason: use source file name */
/* JADX INFO: compiled from: JavaFlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {

    /* JADX INFO: renamed from: a */
    public static final JavaFlexibleTypeDeserializer f14405a = new JavaFlexibleTypeDeserializer();

    @Override // p522w8.FlexibleTypeDeserializer
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo15817a(C7973q proto, String flexibleId, KotlinType4 lowerBound, KotlinType4 upperBound) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(flexibleId, "flexibleId");
        Intrinsics3.m34267g(lowerBound, "lowerBound");
        Intrinsics3.m34267g(upperBound, "upperBound");
        if (Intrinsics3.m34262b(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.m34078x(JvmProtoBuf.f32438g) ? new RawType2(lowerBound, upperBound) : KotlinTypeFactory.m299d(lowerBound, upperBound);
        }
        return ErrorUtils.m1470d(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
