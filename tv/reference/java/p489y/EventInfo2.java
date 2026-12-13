package p489y;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y.b, reason: use source file name */
/* JADX INFO: compiled from: EventInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 -2\u00020\u0001:\u0001.BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, m19802d2 = {"Ly/b;", "La3/b;", "", "syntheticId", "appType", "version", "Ly/e;", "userAgent", "Ly/d;", "pageView", "Ly/a;", NotificationCompat.CATEGORY_EVENT, "Ly/c;", "props", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/d;Ly/a;Ly/c;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "getSyntheticId", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getAppType", "j", "getVersion", "k", "Ly/e;", "getUserAgent", "()Ly/e;", "l", "Ly/d;", "getPageView", "()Ly/d;", "m", "Ly/a;", "getEvent", "()Ly/a;", "n", "Ly/c;", "getProps", "()Ly/c;", "o", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventInfo2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String syntheticId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventUserAgent2 userAgent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventPageView2 pageView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventEntity2 event;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final EventInfoProperties2 props;

    /* JADX INFO: renamed from: y.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventInfo.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ly/b$a;", "La3/a;", "Ly/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ly/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventInfo2> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventInfo2 mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("synthetic_id");
            String str = strMo10221o == null ? "" : strMo10221o;
            String strMo10221o2 = view.mo10221o("app_type");
            String str2 = strMo10221o2 == null ? "" : strMo10221o2;
            String strMo10221o3 = view.mo10221o("version");
            String str3 = strMo10221o3 == null ? "" : strMo10221o3;
            Object objMo10222p = view.mo10222p("user_agent", EventUserAgent2.INSTANCE);
            Intrinsics.m19856c(objMo10222p);
            return new EventInfo2(str, str2, str3, (EventUserAgent2) objMo10222p, (EventPageView2) view.mo10222p("pageview", EventPageView2.INSTANCE), (EventEntity2) view.mo10222p(NotificationCompat.CATEGORY_EVENT, EventEntity2.INSTANCE), (EventInfoProperties2) view.mo10222p("props", EventInfoProperties2.INSTANCE));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventInfo2(String syntheticId, String appType, String version, EventUserAgent2 userAgent, EventPageView2 eventPageView2, EventEntity2 eventEntity2, EventInfoProperties2 eventInfoProperties2) {
        Intrinsics.m19859f(syntheticId, "syntheticId");
        Intrinsics.m19859f(appType, "appType");
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(userAgent, "userAgent");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.pageView = eventPageView2;
        this.event = eventEntity2;
        this.props = eventInfoProperties2;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("synthetic_id", this.syntheticId);
        view.mo10236b("app_type", this.appType);
        view.mo10236b("version", this.version);
        view.mo10248n("user_agent", this.userAgent);
        EventPageView2 eventPageView2 = this.pageView;
        if (eventPageView2 != null) {
            view.mo10248n("pageview", eventPageView2);
        }
        EventEntity2 eventEntity2 = this.event;
        if (eventEntity2 != null) {
            view.mo10248n(NotificationCompat.CATEGORY_EVENT, eventEntity2);
        }
        EventInfoProperties2 eventInfoProperties2 = this.props;
        if (eventInfoProperties2 != null) {
            view.mo10248n("props", eventInfoProperties2);
        }
    }
}
