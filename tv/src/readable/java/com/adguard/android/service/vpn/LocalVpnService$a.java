package com.adguard.android.service.vpn;

import V2.b$a;
import android.content.Context;
import g3.a;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** LocalVpnService.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0081T\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\r\u00a8\u0006\u0014"},
    d2 = {"Lcom/adguard/android/service/vpn/LocalVpnService$a;", "LV2/b;", "Lg3/a;", "Lcom/adguard/android/service/vpn/LocalVpnService;", "<init>", "()V", "Landroid/content/Context;", "context", "Lm6/E;", "k", "(Landroid/content/Context;)V", "", "BETWEEN_PROTECT_SOCKET_TRIES_WAIT_TIME", "J", "", "PROTECT_SOCKET_TRIES_COUNT", "I", "getPROTECT_SOCKET_TRIES_COUNT$base_tvRelease$annotations", "STACK_STOP_WAIT_TIMEOUT", "UNKNOWN_CONNECTION_ID", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class LocalVpnService$a extends a implements V2.b {
    public LocalVpnService$a() {
        super(G.b(LocalVpnService.class));
    }

    public LocalVpnService$a(h value) {
        this();
    }

    public static final String l(LocalVpnService$a value) {
        return value.a();
    }

    public static final String m(LocalVpnService$a value) {
        return value.b();
    }

    public static final F2.a n(LocalVpnService$a value) {
        return value.d();
    }

    public void k(Context context) {
        p.f(context, "context");
        this.g(context, this.b());
    }

    public boolean o(Context context) {
        return b$a.a(this, context);
    }
}
