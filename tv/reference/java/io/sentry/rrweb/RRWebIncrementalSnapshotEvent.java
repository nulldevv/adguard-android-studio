package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.rrweb.d, reason: use source file name */
/* JADX INFO: compiled from: RRWebIncrementalSnapshotEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RRWebIncrementalSnapshotEvent extends RRWebEvent {

    /* JADX INFO: renamed from: j */
    public b f15859j;

    /* JADX INFO: renamed from: io.sentry.rrweb.d$a */
    /* JADX INFO: compiled from: RRWebIncrementalSnapshotEvent.java */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m18222a(RRWebIncrementalSnapshotEvent rRWebIncrementalSnapshotEvent, String str, ObjectReader2 objectReader2, ILogger iLogger) {
            if (!str.equals("source")) {
                return false;
            }
            rRWebIncrementalSnapshotEvent.f15859j = (b) Objects.m18574c((b) objectReader2.mo16112p0(iLogger, new b.a()), "");
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.d$b */
    /* JADX INFO: compiled from: RRWebIncrementalSnapshotEvent.java */
    public enum b implements JsonSerializable3 {
        Mutation,
        MouseMove,
        MouseInteraction,
        Scroll,
        ViewportResize,
        Input,
        TouchMove,
        MediaInteraction,
        StyleSheetRule,
        CanvasMutation,
        Font,
        Log,
        Drag,
        StyleDeclaration,
        Selection,
        AdoptedStyleSheet,
        CustomElement;

        /* JADX INFO: renamed from: io.sentry.rrweb.d$b$a */
        /* JADX INFO: compiled from: RRWebIncrementalSnapshotEvent.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.values()[objectReader2.mo16106e0()];
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16120a(ordinal());
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.d$c */
    /* JADX INFO: compiled from: RRWebIncrementalSnapshotEvent.java */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public void m18224a(RRWebIncrementalSnapshotEvent rRWebIncrementalSnapshotEvent, ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16133n("source").mo16126g(iLogger, rRWebIncrementalSnapshotEvent.f15859j);
        }
    }

    public RRWebIncrementalSnapshotEvent(b bVar) {
        super(RRWebEventType.IncrementalSnapshot);
        this.f15859j = bVar;
    }
}
