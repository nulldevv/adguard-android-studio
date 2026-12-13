package androidx.core.os;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.HandlerKt, reason: use source file name */
/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a8\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, m34209d2 = {"Landroid/os/Handler;", "", "delayInMillis", "", "token", "Lkotlin/Function0;", "Le7/E;", "action", "Ljava/lang/Runnable;", "postDelayed", "(Landroid/os/Handler;JLjava/lang/Object;Lt7/a;)Ljava/lang/Runnable;", "uptimeMillis", "postAtTime", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Handler {
    public static final Runnable postAtTime(android.os.Handler handler, long j10, Object obj, InterfaceC10177a<Unit> interfaceC10177a) {
        Handler2 handler2 = new Handler2(interfaceC10177a);
        handler.postAtTime(handler2, obj, j10);
        return handler2;
    }

    public static /* synthetic */ Runnable postAtTime$default(android.os.Handler handler, long j10, Object obj, InterfaceC10177a interfaceC10177a, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        Handler2 handler2 = new Handler2(interfaceC10177a);
        handler.postAtTime(handler2, obj, j10);
        return handler2;
    }

    public static final Runnable postDelayed(android.os.Handler handler, long j10, Object obj, InterfaceC10177a<Unit> interfaceC10177a) {
        Handler3 handler3 = new Handler3(interfaceC10177a);
        if (obj == null) {
            handler.postDelayed(handler3, j10);
        } else {
            HandlerCompat.postDelayed(handler, handler3, obj, j10);
        }
        return handler3;
    }

    public static /* synthetic */ Runnable postDelayed$default(android.os.Handler handler, long j10, Object obj, InterfaceC10177a interfaceC10177a, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        Handler3 handler3 = new Handler3(interfaceC10177a);
        if (obj == null) {
            handler.postDelayed(handler3, j10);
        } else {
            HandlerCompat.postDelayed(handler, handler3, obj, j10);
        }
        return handler3;
    }
}
