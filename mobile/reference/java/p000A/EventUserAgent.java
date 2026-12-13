package p000A;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A.e, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"LA/e;", "LX3/b;", "LA/f;", "device", "LA/g;", "os", "<init>", "(LA/f;LA/g;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "LA/f;", "getDevice", "()LA/f;", IntegerTokenConverter.CONVERTER_KEY, "LA/g;", "getOs", "()LA/g;", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventUserAgent implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EventUserAgentDevice device;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventUserAgentOs os;

    /* JADX INFO: renamed from: A.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgent.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA/e$a;", "LX3/a;", "LA/e;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LA/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgent> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgent mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            EventUserAgentDevice eventUserAgentDevice = (EventUserAgentDevice) view.mo13979q("device", EventUserAgentDevice.INSTANCE);
            EventUserAgentOs eventUserAgentOs = (EventUserAgentOs) view.mo13979q("os", EventUserAgentOs.INSTANCE);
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
        Intrinsics3.m34267g(os, "os");
        this.device = eventUserAgentDevice;
        this.os = os;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        EventUserAgentDevice eventUserAgentDevice = this.device;
        if (eventUserAgentDevice != null) {
            view.mo13995c("device", eventUserAgentDevice);
        }
        view.mo13995c("os", this.os);
    }
}
