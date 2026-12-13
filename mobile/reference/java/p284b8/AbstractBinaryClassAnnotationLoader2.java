package p284b8;

import p313d8.C7970n;
import p335f8.NameResolver;
import p335f8.ProtoBufUtil;
import p335f8.TypeTable;
import p346g8.JvmProtoBuf;
import p357h8.JvmMemberSignature;
import p357h8.JvmProtoBufUtil;
import p390k8.GeneratedMessageLite2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractBinaryClassAnnotationLoader2 {
    /* JADX INFO: renamed from: a */
    public static final MemberSignature m15762a(C7970n proto, NameResolver nameResolver, TypeTable typeTable, boolean z9, boolean z10, boolean z11) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        GeneratedMessageLite2.f<C7970n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32435d;
        Intrinsics3.m34266f(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m28685a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z9) {
            JvmMemberSignature.a aVarM29630c = JvmProtoBufUtil.f32855a.m29630c(proto, nameResolver, typeTable, z11);
            if (aVarM29630c == null) {
                return null;
            }
            return MemberSignature.f14435b.m15863b(aVarM29630c);
        }
        if (!z10 || !dVar.m29259I()) {
            return null;
        }
        MemberSignature.a aVar = MemberSignature.f14435b;
        JvmProtoBuf.c cVarM29254D = dVar.m29254D();
        Intrinsics3.m34266f(cVarM29254D, "getSyntheticMethod(...)");
        return aVar.m15864c(nameResolver, cVarM29254D);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MemberSignature m15763b(C7970n c7970n, NameResolver nameResolver, TypeTable typeTable, boolean z9, boolean z10, boolean z11, int i10, Object obj) {
        boolean z12 = (i10 & 8) != 0 ? false : z9;
        boolean z13 = (i10 & 16) != 0 ? false : z10;
        if ((i10 & 32) != 0) {
            z11 = true;
        }
        return m15762a(c7970n, nameResolver, typeTable, z12, z13, z11);
    }
}
