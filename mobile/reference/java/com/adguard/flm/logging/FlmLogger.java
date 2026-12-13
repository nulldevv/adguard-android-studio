package com.adguard.flm.logging;

import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FlmLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\b2 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ#\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R2\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/flm/logging/FlmLogger;", "", "<init>", "()V", "Lkotlin/Function3;", "Lcom/adguard/flm/logging/FlmLogLevel;", "", "", "Le7/E;", "block", "setCallback", "(Lt7/o;)V", "message", "info$flm_release", "(Ljava/lang/String;)V", "info", "warn$flm_release", "warn", "th", "error$flm_release", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "error", "callback", "Lt7/o;", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmLogger {
    public static final FlmLogger INSTANCE = new FlmLogger();
    private static volatile InterfaceC10191o<? super FlmLogLevel, ? super String, ? super Throwable, Unit> callback;

    private FlmLogger() {
    }

    public static /* synthetic */ void error$flm_release$default(FlmLogger flmLogger, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        flmLogger.error$flm_release(str, th);
    }

    public final void error$flm_release(String message, Throwable th) {
        Intrinsics3.m34267g(message, "message");
        InterfaceC10191o<? super FlmLogLevel, ? super String, ? super Throwable, Unit> interfaceC10191o = callback;
        if (interfaceC10191o != null) {
            interfaceC10191o.invoke(FlmLogLevel.Error, message, th);
        }
    }

    public final void info$flm_release(String message) {
        Intrinsics3.m34267g(message, "message");
        InterfaceC10191o<? super FlmLogLevel, ? super String, ? super Throwable, Unit> interfaceC10191o = callback;
        if (interfaceC10191o != null) {
            interfaceC10191o.invoke(FlmLogLevel.Info, message, null);
        }
    }

    public final void setCallback(InterfaceC10191o<? super FlmLogLevel, ? super String, ? super Throwable, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        callback = block;
    }

    public final void warn$flm_release(String message) {
        Intrinsics3.m34267g(message, "message");
        InterfaceC10191o<? super FlmLogLevel, ? super String, ? super Throwable, Unit> interfaceC10191o = callback;
        if (interfaceC10191o != null) {
            interfaceC10191o.invoke(FlmLogLevel.Warn, message, null);
        }
    }
}
