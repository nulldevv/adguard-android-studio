package p489y;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y.e, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m19802d2 = {"Ly/e;", "La3/b;", "Ly/f;", "device", "Ly/g;", "os", "<init>", "(Ly/f;Ly/g;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ly/f;", "getDevice", "()Ly/f;", IntegerTokenConverter.CONVERTER_KEY, "Ly/g;", "getOs", "()Ly/g;", "j", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventUserAgent2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EventUserAgentDevice2 device;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventUserAgentOs2 os;

    /* JADX INFO: renamed from: y.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgent.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ly/e$a;", "La3/a;", "Ly/e;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ly/e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgent2> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgent2 mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            EventUserAgentDevice2 eventUserAgentDevice2 = (EventUserAgentDevice2) view.mo10222p("device", EventUserAgentDevice2.INSTANCE);
            EventUserAgentOs2 eventUserAgentOs2 = (EventUserAgentOs2) view.mo10222p("os", EventUserAgentOs2.INSTANCE);
            if (eventUserAgentOs2 == null) {
                eventUserAgentOs2 = new EventUserAgentOs2("", null, "");
            }
            return new EventUserAgent2(eventUserAgentDevice2, eventUserAgentOs2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventUserAgent2(EventUserAgentDevice2 eventUserAgentDevice2, EventUserAgentOs2 os) {
        Intrinsics.m19859f(os, "os");
        this.device = eventUserAgentDevice2;
        this.os = os;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        EventUserAgentDevice2 eventUserAgentDevice2 = this.device;
        if (eventUserAgentDevice2 != null) {
            view.mo10248n("device", eventUserAgentDevice2);
        }
        view.mo10248n("os", this.os);
    }
}
