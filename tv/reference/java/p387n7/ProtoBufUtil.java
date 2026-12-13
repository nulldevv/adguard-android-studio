package p387n7;

import java.util.List;
import p437s7.GeneratedMessageLite2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.e, reason: use source file name */
/* JADX INFO: compiled from: ProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBufUtil {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <M extends GeneratedMessageLite2.d<M>, T> T m22386a(GeneratedMessageLite2.d<M> dVar, GeneratedMessageLite2.f<M, T> extension) {
        Intrinsics.m19859f(dVar, "<this>");
        Intrinsics.m19859f(extension, "extension");
        if (dVar.m24138x(extension)) {
            return (T) dVar.m24135u(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <M extends GeneratedMessageLite2.d<M>, T> T m22387b(GeneratedMessageLite2.d<M> dVar, GeneratedMessageLite2.f<M, List<T>> extension, int i9) {
        Intrinsics.m19859f(dVar, "<this>");
        Intrinsics.m19859f(extension, "extension");
        if (i9 < dVar.m24137w(extension)) {
            return (T) dVar.m24136v(extension, i9);
        }
        return null;
    }
}
