package p075I2;

import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: I2.j, reason: use source file name */
/* JADX INFO: compiled from: InternetState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LI2/j;", "", "<init>", "(Ljava/lang/String;I)V", "Available", "Connecting", "Unavailable", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum InternetState {
    Available,
    Connecting,
    Unavailable;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    public static EnumEntries<InternetState> getEntries() {
        return $ENTRIES;
    }
}
