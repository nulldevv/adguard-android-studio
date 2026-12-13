package p165S2;

import java.io.IOException;
import p376m6.UninitializedPropertyAccessException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S2.b */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LS2/b;", "Ljava/io/IOException;", "Lm6/D;", "e", "<init>", "(Lm6/D;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C1371b extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1371b(UninitializedPropertyAccessException e9) {
        super("Base url was not specified: " + e9);
        Intrinsics.m19859f(e9, "e");
    }
}
