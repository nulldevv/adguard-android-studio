package p111M2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.n, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"LM2/n;", "La3/b;", "LM2/o;", "device", "LM2/p;", "os", "<init>", "(LM2/o;LM2/p;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "LM2/o;", "a", "()LM2/o;", IntegerTokenConverter.CONVERTER_KEY, "LM2/p;", "b", "()LM2/p;", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventUserAgent implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EventUserAgentDevice device;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventUserAgentOs os;

    /* JADX INFO: renamed from: M2.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgent.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LM2/n$a;", "La3/a;", "LM2/n;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LM2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgent> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgent mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            EventUserAgentDevice eventUserAgentDevice = (EventUserAgentDevice) view.mo10222p("device", EventUserAgentDevice.INSTANCE);
            EventUserAgentOs eventUserAgentOs = (EventUserAgentOs) view.mo10222p("os", EventUserAgentOs.INSTANCE);
            if (eventUserAgentOs == null) {
                eventUserAgentOs = new EventUserAgentOs("", null, "");
            }
            return new EventUserAgent(eventUserAgentDevice, eventUserAgentOs);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventUserAgent(EventUserAgentDevice eventUserAgentDevice, EventUserAgentOs os) {
        Intrinsics.m19859f(os, "os");
        this.device = eventUserAgentDevice;
        this.os = os;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EventUserAgentDevice getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventUserAgentOs getOs() {
        return this.os;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        EventUserAgentDevice eventUserAgentDevice = this.device;
        if (eventUserAgentDevice != null) {
            view.mo10248n("device", eventUserAgentDevice);
        }
        view.mo10248n("os", this.os);
    }
}
