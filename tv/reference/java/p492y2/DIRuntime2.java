package p492y2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y2.j, reason: use source file name */
/* JADX INFO: compiled from: DIRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"T", "Ly2/h;", "", "lock", "Lkotlin/Function0;", "block", "a", "(Ly2/h;Ljava/lang/Object;LB6/a;)Ljava/lang/Object;", "di_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DIRuntime2 {
    /* JADX INFO: renamed from: a */
    public static final <T> T m26177a(DIRuntime dIRuntime, Object lock, InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(dIRuntime, "<this>");
        Intrinsics.m19859f(lock, "lock");
        Intrinsics.m19859f(block, "block");
        return (T) dIRuntime.m26172a().mo26418invoke(lock, block);
    }
}
