package p094J3;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.c, reason: use source file name */
/* JADX INFO: compiled from: EventInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, m34209d2 = {"LJ3/c;", "LX3/b;", "", "syntheticId", "appType", "version", "LJ3/o;", "userAgent", "LJ3/h;", "pageView", "LJ3/b;", NotificationCompat.CATEGORY_EVENT, "LJ3/d;", "properties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LJ3/o;LJ3/h;LJ3/b;LJ3/d;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "a", "j", "g", "k", "LJ3/o;", "f", "()LJ3/o;", "l", "LJ3/h;", "c", "()LJ3/h;", "m", "LJ3/b;", "b", "()LJ3/b;", "n", "LJ3/d;", DateTokenConverter.CONVERTER_KEY, "()LJ3/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventInfo2 implements JsonSerializable2 {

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
    public final EventInfoProperties2 properties;

    public EventInfo2(String syntheticId, String appType, String version, EventUserAgent2 userAgent, EventPageView2 eventPageView2, EventEntity2 eventEntity2, EventInfoProperties2 eventInfoProperties2) {
        Intrinsics3.m34267g(syntheticId, "syntheticId");
        Intrinsics3.m34267g(appType, "appType");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(userAgent, "userAgent");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.pageView = eventPageView2;
        this.event = eventEntity2;
        this.properties = eventInfoProperties2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppType() {
        return this.appType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventEntity2 getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EventPageView2 getPageView() {
        return this.pageView;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final EventInfoProperties2 getProperties() {
        return this.properties;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSyntheticId() {
        return this.syntheticId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final EventUserAgent2 getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("synthetic_id", this.syntheticId);
        view.mo13997e("app_type", this.appType);
        view.mo13997e("version", this.version);
        view.mo13995c("user_agent", this.userAgent);
        EventPageView2 eventPageView2 = this.pageView;
        if (eventPageView2 != null) {
            view.mo13995c("pageview", eventPageView2);
        }
        EventEntity2 eventEntity2 = this.event;
        if (eventEntity2 != null) {
            view.mo13995c(NotificationCompat.CATEGORY_EVENT, eventEntity2);
        }
        EventInfoProperties2 eventInfoProperties2 = this.properties;
        if (eventInfoProperties2 != null) {
            view.mo13995c("props", eventInfoProperties2);
        }
    }
}
