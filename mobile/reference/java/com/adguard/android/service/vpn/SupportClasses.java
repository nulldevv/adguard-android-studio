package com.adguard.android.service.vpn;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.service.vpn.b, reason: use source file name */
/* JADX INFO: compiled from: SupportClasses.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u000b\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/service/vpn/b;", "", "Lcom/adguard/android/service/vpn/b$b;", "state", "Lcom/adguard/android/service/vpn/b$a;", "cause", "<init>", "(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V", "", "toString", "()Ljava/lang/String;", "a", "Lcom/adguard/android/service/vpn/b$b;", "b", "()Lcom/adguard/android/service/vpn/b$b;", "Lcom/adguard/android/service/vpn/b$a;", "()Lcom/adguard/android/service/vpn/b$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupportClasses {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a cause;

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.b$a */
    /* JADX INFO: compiled from: SupportClasses.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/service/vpn/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "VpnRevokedBySystem", "RestrictedUser", "CannotCreateConnectionFilter", "CannotCreateTunInterface", "NativeStackFinishedUnexpectedly", "ConfigurationNotReceived", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Unknown,
        VpnRevokedBySystem,
        RestrictedUser,
        CannotCreateConnectionFilter,
        CannotCreateTunInterface,
        NativeStackFinishedUnexpectedly,
        ConfigurationNotReceived;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.b$b */
    /* JADX INFO: compiled from: SupportClasses.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/service/vpn/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "Started", "Stopped", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        Started,
        Stopped;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public SupportClasses(b state, a cause) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(cause, "cause");
        this.state = state;
        this.cause = cause;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getState() {
        return this.state;
    }

    public String toString() {
        return "[state=" + this.state + " cause=" + this.cause + "]";
    }

    public /* synthetic */ SupportClasses(b bVar, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i10 & 2) != 0 ? a.Unknown : aVar);
    }
}
