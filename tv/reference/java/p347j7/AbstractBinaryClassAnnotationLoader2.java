package p347j7;

import p367l7.C6540n;
import p387n7.NameResolver;
import p387n7.ProtoBufUtil;
import p387n7.TypeTable;
import p397o7.JvmProtoBuf;
import p407p7.JvmMemberSignature;
import p407p7.JvmProtoBufUtil;
import p437s7.GeneratedMessageLite2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractBinaryClassAnnotationLoader2 {
    /* JADX INFO: renamed from: a */
    public static final MemberSignature m18922a(C6540n proto, NameResolver nameResolver, TypeTable typeTable, boolean z9, boolean z10, boolean z11) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        GeneratedMessageLite2.f<C6540n, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f19177d;
        Intrinsics.m19858e(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) ProtoBufUtil.m22386a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z9) {
            JvmMemberSignature.a aVarM23230c = JvmProtoBufUtil.f19526a.m23230c(proto, nameResolver, typeTable, z11);
            if (aVarM23230c == null) {
                return null;
            }
            return MemberSignature.f16400b.m19020b(aVarM23230c);
        }
        if (!z10 || !dVar.m22803I()) {
            return null;
        }
        MemberSignature.a aVar = MemberSignature.f16400b;
        JvmProtoBuf.c cVarM22798D = dVar.m22798D();
        Intrinsics.m19858e(cVarM22798D, "getSyntheticMethod(...)");
        return aVar.m19021c(nameResolver, cVarM22798D);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MemberSignature m18923b(C6540n c6540n, NameResolver nameResolver, TypeTable typeTable, boolean z9, boolean z10, boolean z11, int i9, Object obj) {
        boolean z12 = (i9 & 8) != 0 ? false : z9;
        boolean z13 = (i9 & 16) != 0 ? false : z10;
        if ((i9 & 32) != 0) {
            z11 = true;
        }
        return m18922a(c6540n, nameResolver, typeTable, z12, z13, z11);
    }
}
