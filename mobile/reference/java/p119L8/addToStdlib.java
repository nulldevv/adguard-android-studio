package p119L8;

import java.util.concurrent.ConcurrentHashMap;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L8.a, reason: use source file name */
/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class addToStdlib {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<InterfaceC10177a<?>, Object> f6689a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Void m7727a(String message) {
        Intrinsics3.m34267g(message, "message");
        throw new IllegalStateException(message.toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m7728b(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "should not be called";
        }
        return m7727a(str);
    }
}
