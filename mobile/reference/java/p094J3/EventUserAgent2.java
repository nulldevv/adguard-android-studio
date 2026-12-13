package p094J3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.o, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LJ3/o;", "LX3/b;", "LJ3/p;", "device", "LJ3/q;", "os", "<init>", "(LJ3/p;LJ3/q;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "LJ3/p;", "a", "()LJ3/p;", IntegerTokenConverter.CONVERTER_KEY, "LJ3/q;", "b", "()LJ3/q;", "j", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventUserAgent2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EventUserAgentDevice2 device;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventUserAgentOs2 os;

    /* JADX INFO: renamed from: J3.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgent.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LJ3/o$a;", "LX3/a;", "LJ3/o;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LJ3/o;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgent2> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgent2 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            EventUserAgentDevice2 eventUserAgentDevice2 = (EventUserAgentDevice2) view.mo13979q("device", EventUserAgentDevice2.INSTANCE);
            EventUserAgentOs2 eventUserAgentOs2 = (EventUserAgentOs2) view.mo13979q("os", EventUserAgentOs2.INSTANCE);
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
        Intrinsics3.m34267g(os, "os");
        this.device = eventUserAgentDevice2;
        this.os = os;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EventUserAgentDevice2 getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventUserAgentOs2 getOs() {
        return this.os;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        EventUserAgentDevice2 eventUserAgentDevice2 = this.device;
        if (eventUserAgentDevice2 != null) {
            view.mo13995c("device", eventUserAgentDevice2);
        }
        view.mo13995c("os", this.os);
    }
}
