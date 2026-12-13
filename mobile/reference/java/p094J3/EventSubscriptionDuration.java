package p094J3;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: J3.m, reason: use source file name */
/* JADX INFO: compiled from: EventSubscriptionDuration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"LJ3/m;", "", "<init>", "(Ljava/lang/String;I)V", "Annual", "Monthly", "Lifetime", "Other", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum EventSubscriptionDuration {
    Annual,
    Monthly,
    Lifetime,
    Other;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<EventSubscriptionDuration> getEntries() {
        return $ENTRIES;
    }
}
