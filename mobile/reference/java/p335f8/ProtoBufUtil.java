package p335f8;

import java.util.List;
import p390k8.GeneratedMessageLite2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.e, reason: use source file name */
/* JADX INFO: compiled from: ProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBufUtil {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <M extends GeneratedMessageLite2.d<M>, T> T m28685a(GeneratedMessageLite2.d<M> dVar, GeneratedMessageLite2.f<M, T> extension) {
        Intrinsics3.m34267g(dVar, "<this>");
        Intrinsics3.m34267g(extension, "extension");
        if (dVar.m34078x(extension)) {
            return (T) dVar.m34075u(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <M extends GeneratedMessageLite2.d<M>, T> T m28686b(GeneratedMessageLite2.d<M> dVar, GeneratedMessageLite2.f<M, List<T>> extension, int i10) {
        Intrinsics3.m34267g(dVar, "<this>");
        Intrinsics3.m34267g(extension, "extension");
        if (i10 < dVar.m34077w(extension)) {
            return (T) dVar.m34076v(extension, i10);
        }
        return null;
    }
}
