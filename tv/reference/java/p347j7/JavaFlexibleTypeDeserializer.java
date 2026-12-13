package p347j7;

import p044E7.FlexibleTypeDeserializer;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p307f7.RawType2;
import p367l7.C6543q;
import p397o7.JvmProtoBuf;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.l, reason: use source file name */
/* JADX INFO: compiled from: JavaFlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {

    /* JADX INFO: renamed from: a */
    public static final JavaFlexibleTypeDeserializer f16370a = new JavaFlexibleTypeDeserializer();

    @Override // p044E7.FlexibleTypeDeserializer
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo1334a(C6543q proto, String flexibleId, KotlinType4 lowerBound, KotlinType4 upperBound) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(flexibleId, "flexibleId");
        Intrinsics.m19859f(lowerBound, "lowerBound");
        Intrinsics.m19859f(upperBound, "upperBound");
        if (Intrinsics.m19854a(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.m24138x(JvmProtoBuf.f19180g) ? new RawType2(lowerBound, upperBound) : KotlinTypeFactory.m2529d(lowerBound, upperBound);
        }
        return ErrorUtils.m3455d(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
