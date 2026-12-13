package p036E;

import java.util.Iterator;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.e, reason: use source file name */
/* JADX INFO: compiled from: FilterEventType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"LE/e;", "", "<init>", "(Ljava/lang/String;I)V", "", "toJsonString", "()Ljava/lang/String;", "Companion", "a", "DNS", "WebRequest", "Connection", "Firewall", "HttpsTunnel", "CookieModified", "RemovedHtmlElement", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FilterEventType {
    DNS,
    WebRequest,
    Connection,
    Firewall,
    HttpsTunnel,
    CookieModified,
    RemovedHtmlElement;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterEventType.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LE/e$a;", "", "<init>", "()V", "", "json", "LE/e;", "a", "(Ljava/lang/String;)LE/e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FilterEventType m851a(String json) {
            FilterEventType next;
            Iterator<FilterEventType> it = FilterEventType.getEntries().iterator();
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

    public static EnumEntries<FilterEventType> getEntries() {
        return $ENTRIES;
    }

    public final String toJsonString() {
        return name();
    }
}
