package p060G;

import java.util.Iterator;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.e, reason: use source file name */
/* JADX INFO: compiled from: FilterEventType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"LG/e;", "", "<init>", "(Ljava/lang/String;I)V", "", "toJsonString", "()Ljava/lang/String;", "Companion", "a", "DNS", "WebRequest", "Connection", "Firewall", "HttpsTunnel", "CookieModified", "RemovedHtmlElement", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum FilterEventType {
    DNS,
    WebRequest,
    Connection,
    Firewall,
    HttpsTunnel,
    CookieModified,
    RemovedHtmlElement;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: G.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterEventType.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG/e$a;", "", "<init>", "()V", "", "json", "LG/e;", "a", "(Ljava/lang/String;)LG/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FilterEventType m3346a(String json) {
            FilterEventType next;
            Iterator<FilterEventType> it = FilterEventType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics3.m34262b(next.name(), json)) {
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
