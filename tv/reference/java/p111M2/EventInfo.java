package p111M2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.c, reason: use source file name */
/* JADX INFO: compiled from: EventInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m19802d2 = {"LM2/c;", "La3/b;", "", "syntheticId", "appType", "version", "LM2/n;", "userAgent", "LM2/g;", "pageView", "LM2/b;", NotificationCompat.CATEGORY_EVENT, "LM2/d;", "properties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM2/n;LM2/g;LM2/b;LM2/d;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "a", "j", "g", "k", "LM2/n;", "f", "()LM2/n;", "l", "LM2/b;", "b", "()LM2/b;", "m", "LM2/d;", DateTokenConverter.CONVERTER_KEY, "()LM2/d;", "LM2/g;", "c", "()LM2/g;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventInfo implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String syntheticId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventUserAgent userAgent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventEntity event;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventInfoProperties properties;

    public EventInfo(String syntheticId, String appType, String version, EventUserAgent userAgent, EventPageView eventPageView, EventEntity eventEntity, EventInfoProperties eventInfoProperties) {
        Intrinsics.m19859f(syntheticId, "syntheticId");
        Intrinsics.m19859f(appType, "appType");
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(userAgent, "userAgent");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.event = eventEntity;
        this.properties = eventInfoProperties;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppType() {
        return this.appType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventEntity getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: c */
    public final EventPageView m3999c() {
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final EventInfoProperties getProperties() {
        return this.properties;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSyntheticId() {
        return this.syntheticId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final EventUserAgent getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("synthetic_id", this.syntheticId);
        view.mo10236b("app_type", this.appType);
        view.mo10236b("version", this.version);
        view.mo10248n("user_agent", this.userAgent);
        EventEntity eventEntity = this.event;
        if (eventEntity != null) {
            view.mo10248n(NotificationCompat.CATEGORY_EVENT, eventEntity);
        }
        EventInfoProperties eventInfoProperties = this.properties;
        if (eventInfoProperties != null) {
            view.mo10248n("props", eventInfoProperties);
        }
    }
}
