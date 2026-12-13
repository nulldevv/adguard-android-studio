package p362i2;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: i2.j, reason: use source file name */
/* JADX INFO: compiled from: FirewallIconsState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m34209d2 = {"Li2/j;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "On", "Off", "OffNeutral", "OnNeutral", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum FirewallIconsState {
    On,
    Off,
    OffNeutral,
    OnNeutral;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i2.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallIconsState.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Li2/j$a;", "", "<init>", "()V", "", "rulesInEffect", "functionEnabled", "Li2/j;", "a", "(ZZ)Li2/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FirewallIconsState m29790a(boolean rulesInEffect, boolean functionEnabled) {
            if (rulesInEffect) {
                return functionEnabled ? FirewallIconsState.On : FirewallIconsState.Off;
            }
            return functionEnabled ? FirewallIconsState.OnNeutral : FirewallIconsState.OffNeutral;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<FirewallIconsState> getEntries() {
        return $ENTRIES;
    }
}
