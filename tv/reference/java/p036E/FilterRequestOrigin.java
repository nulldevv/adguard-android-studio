package p036E;

import java.util.Iterator;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.f, reason: use source file name */
/* JADX INFO: compiled from: FilterRequestOrigin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LE/f;", "", "<init>", "(Ljava/lang/String;I)V", "", "toJsonString", "()Ljava/lang/String;", "Companion", "a", "FirstParty", "ThirdParty", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FilterRequestOrigin {
    FirstParty,
    ThirdParty;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterRequestOrigin.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LE/f$a;", "", "<init>", "()V", "", "json", "LE/f;", "a", "(Ljava/lang/String;)LE/f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FilterRequestOrigin m852a(String json) {
            FilterRequestOrigin next;
            Iterator<FilterRequestOrigin> it = FilterRequestOrigin.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m19854a(next.name(), json)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<FilterRequestOrigin> getEntries() {
        return $ENTRIES;
    }

    public final String toJsonString() {
        return name();
    }
}
