package p179T7;

import java.util.concurrent.ConcurrentHashMap;
import p016B6.InterfaceC0107a;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T7.a, reason: use source file name */
/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class addToStdlib {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<InterfaceC0107a<?>, Object> f5514a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Void m6384a(String message) {
        Intrinsics.m19859f(message, "message");
        throw new IllegalStateException(message.toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m6385b(String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = "should not be called";
        }
        return m6384a(str);
    }
}
