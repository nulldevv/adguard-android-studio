package com.adguard.android.service.protectionstate;

import com.adguard.android.management.protection.PauseDuration;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.service.protectionstate.a, reason: use source file name */
/* JADX INFO: compiled from: PausedTimerEventTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/a;", "", "<init>", "()V", "Lcom/adguard/android/service/protectionstate/c;", "state", "", "a", "(Lcom/adguard/android/service/protectionstate/c;)Z", "Le7/E;", "b", "Lcom/adguard/android/management/protection/PauseDuration;", "Lcom/adguard/android/management/protection/PauseDuration;", "lastReportedDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PausedTimerEventTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PauseDuration lastReportedDuration;

    /* JADX INFO: renamed from: a */
    public final boolean m17000a(State2 state) {
        Intrinsics3.m34267g(state, "state");
        if (!(state instanceof State2.PausedTimer)) {
            this.lastReportedDuration = null;
            return false;
        }
        State2.PausedTimer pausedTimer = (State2.PausedTimer) state;
        if (this.lastReportedDuration == pausedTimer.getDuration()) {
            return false;
        }
        this.lastReportedDuration = pausedTimer.getDuration();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m17001b() {
        this.lastReportedDuration = null;
    }
}
