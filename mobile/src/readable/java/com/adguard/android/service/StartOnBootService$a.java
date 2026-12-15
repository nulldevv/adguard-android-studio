package com.adguard.android.service;

import android.content.Context;
import d4.a;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** StartOnBootService.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"},
    d2 = {"Lcom/adguard/android/service/StartOnBootService$a;", "Ld4/a;", "Lcom/adguard/android/service/StartOnBootService;", "<init>", "()V", "Landroid/content/Context;", "context", "Le7/E;", "k", "(Landroid/content/Context;)V", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class StartOnBootService$a extends a {
    public StartOnBootService$a() {
        super(H.b(StartOnBootService.class));
    }

    public StartOnBootService$a(h value) {
        this();
    }

    public static final String l(StartOnBootService$a value) {
        return value.a();
    }

    public static final String m(StartOnBootService$a value) {
        return value.b();
    }

    public static final C3.a n(StartOnBootService$a value) {
        return value.d();
    }

    public void k(Context context) {
        p.g(context, "context");
        this.g(context, this.b());
    }
}
