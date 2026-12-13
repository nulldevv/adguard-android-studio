package p000A;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A.b, reason: use source file name */
/* JADX INFO: compiled from: EventInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 -2\u00020\u0001:\u0001.BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, m34209d2 = {"LA/b;", "LX3/b;", "", "syntheticId", "appType", "version", "LA/e;", "userAgent", "LA/d;", "pageView", "LA/a;", NotificationCompat.CATEGORY_EVENT, "LA/c;", "props", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/d;LA/a;LA/c;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "getSyntheticId", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getAppType", "j", "getVersion", "k", "LA/e;", "getUserAgent", "()LA/e;", "l", "LA/d;", "getPageView", "()LA/d;", "m", "LA/a;", "getEvent", "()LA/a;", "n", "LA/c;", "getProps", "()LA/c;", "o", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventInfo implements JsonSerializable2 {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String syntheticId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventUserAgent userAgent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventPageView pageView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventEntity event;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final EventInfoProperties props;

    /* JADX INFO: renamed from: A.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventInfo.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA/b$a;", "LX3/a;", "LA/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LA/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventInfo> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventInfo mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("synthetic_id");
            String str = strMo13978p == null ? "" : strMo13978p;
            String strMo13978p2 = view.mo13978p("app_type");
            String str2 = strMo13978p2 == null ? "" : strMo13978p2;
            String strMo13978p3 = view.mo13978p("version");
            String str3 = strMo13978p3 == null ? "" : strMo13978p3;
            Object objMo13979q = view.mo13979q("user_agent", EventUserAgent.INSTANCE);
            Intrinsics3.m34264d(objMo13979q);
            return new EventInfo(str, str2, str3, (EventUserAgent) objMo13979q, (EventPageView) view.mo13979q("pageview", EventPageView.INSTANCE), (EventEntity) view.mo13979q(NotificationCompat.CATEGORY_EVENT, EventEntity.INSTANCE), (EventInfoProperties) view.mo13979q("props", EventInfoProperties.INSTANCE));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventInfo(String syntheticId, String appType, String version, EventUserAgent userAgent, EventPageView eventPageView, EventEntity eventEntity, EventInfoProperties eventInfoProperties) {
        Intrinsics3.m34267g(syntheticId, "syntheticId");
        Intrinsics3.m34267g(appType, "appType");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(userAgent, "userAgent");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.pageView = eventPageView;
        this.event = eventEntity;
        this.props = eventInfoProperties;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("synthetic_id", this.syntheticId);
        view.mo13997e("app_type", this.appType);
        view.mo13997e("version", this.version);
        view.mo13995c("user_agent", this.userAgent);
        EventPageView eventPageView = this.pageView;
        if (eventPageView != null) {
            view.mo13995c("pageview", eventPageView);
        }
        EventEntity eventEntity = this.event;
        if (eventEntity != null) {
            view.mo13995c(NotificationCompat.CATEGORY_EVENT, eventEntity);
        }
        EventInfoProperties eventInfoProperties = this.props;
        if (eventInfoProperties != null) {
            view.mo13995c("props", eventInfoProperties);
        }
    }
}
