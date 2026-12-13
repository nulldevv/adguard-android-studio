package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ReplayRecording;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.GeneratedVideo;
import io.sentry.android.replay.ReplayCache3;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebMetaEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p416q6.Comparisons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.h, reason: use source file name */
/* JADX INFO: compiled from: CaptureStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b`\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010J7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u000eJ+\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u001aH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0000H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH&¢\u0006\u0004\b(\u0010\u000eR\u001c\u0010-\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u00102\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00107\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, m19802d2 = {"Lio/sentry/android/replay/capture/h;", "", "Lio/sentry/android/replay/s;", "recorderConfig", "", "segmentId", "Lio/sentry/protocol/r;", "replayId", "Lio/sentry/r2$b;", "replayType", "Lm6/E;", "h", "(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V", "stop", "()V", "a", "c", "", "isTerminating", "Lkotlin/Function1;", "Ljava/util/Date;", "onSegmentSent", "n", "(ZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/Function2;", "Lio/sentry/android/replay/h;", "", "store", "o", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V", "g", "(Lio/sentry/android/replay/s;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "j", "()Lio/sentry/android/replay/capture/h;", "close", "m", "()I", "l", "(I)V", "currentSegment", IntegerTokenConverter.CONVERTER_KEY, "()Lio/sentry/protocol/r;", "setCurrentReplayId", "(Lio/sentry/protocol/r;)V", "currentReplayId", "getSegmentTimestamp", "()Ljava/util/Date;", "k", "(Ljava/util/Date;)V", "segmentTimestamp", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface CaptureStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f15057a;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0091\u0001\u0010 \u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b \u0010!J=\u0010&\u001a\u00020$2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\"\u001a\u00020\b2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020$\u0018\u00010#H\u0000¢\u0006\u0004\b&\u0010'J\u008d\u0001\u0010.\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b.\u0010/R\u001a\u00103\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102¨\u00064"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$a;", "", "<init>", "()V", "Lio/sentry/O;", "hub", "Lio/sentry/q2;", "options", "", "duration", "Ljava/util/Date;", "currentSegmentTimestamp", "Lio/sentry/protocol/r;", "replayId", "", "segmentId", "height", "width", "Lio/sentry/r2$b;", "replayType", "Lio/sentry/android/replay/h;", "cache", "frameRate", "", "screenAtStart", "", "Lio/sentry/e;", "breadcrumbs", "Ljava/util/LinkedList;", "Lio/sentry/rrweb/b;", "events", "Lio/sentry/android/replay/capture/h$c;", "c", "(Lio/sentry/O;Lio/sentry/q2;JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c;", "until", "Lkotlin/Function1;", "Lm6/E;", "callback", "f", "(Ljava/util/LinkedList;JLkotlin/jvm/functions/Function1;)V", "Ljava/io/File;", "video", "currentReplayId", "segmentTimestamp", "frameCount", "videoDuration", "b", "(Lio/sentry/q2;Ljava/io/File;Lio/sentry/protocol/r;Ljava/util/Date;IIIIIJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c;", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "currentEventsLock", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f15057a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Object currentEventsLock = new Object();

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lio/sentry/rrweb/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "a", "(Lio/sentry/rrweb/b;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class C7807a extends Lambda implements Function1<RRWebEvent, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Date f15059e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<RRWebEvent> f15060i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7807a(Date date, List<RRWebEvent> list) {
                super(1);
                this.f15059e = date;
                this.f15060i = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m17109a(RRWebEvent event) {
                Intrinsics.m19859f(event, "event");
                if (event.m18215e() >= this.f15059e.getTime()) {
                    this.f15060i.add(event);
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RRWebEvent rRWebEvent) {
                m17109a(rRWebEvent);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a$b */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return Comparisons3.m23542d(Long.valueOf(((RRWebEvent) t9).m18215e()), Long.valueOf(((RRWebEvent) t10).m18215e()));
            }
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
        /* JADX INFO: renamed from: d */
        public static final void m17103d(Ref3 crumbs, IScope scope) {
            Intrinsics.m19859f(crumbs, "$crumbs");
            Intrinsics.m19859f(scope, "scope");
            crumbs.f16745e = new ArrayList(scope.mo16212g());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m17104g(Companion companion, LinkedList linkedList, long j9, Function1 function1, int i9, Object obj) {
            if ((i9 & 4) != 0) {
                function1 = null;
            }
            companion.m17108f(linkedList, j9, function1);
        }

        /* JADX INFO: renamed from: b */
        public final c m17105b(SentryOptions options, File video, SentryId currentReplayId, Date segmentTimestamp, int segmentId, int height, int width, int frameCount, int frameRate, long videoDuration, SentryReplayEvent.b replayType, String screenAtStart, List<Breadcrumb> breadcrumbs, LinkedList<RRWebEvent> events) {
            RRWebEvent rRWebEventMo15863a;
            Date dateM17632d = DateUtils.m17632d(segmentTimestamp.getTime() + videoDuration);
            Intrinsics.m19858e(dateM17632d, "getDateTime(segmentTimestamp.time + videoDuration)");
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            sentryReplayEvent.m18509V(currentReplayId);
            sentryReplayEvent.m18176j0(currentReplayId);
            sentryReplayEvent.m18179m0(segmentId);
            sentryReplayEvent.m18180n0(dateM17632d);
            sentryReplayEvent.m18177k0(segmentTimestamp);
            sentryReplayEvent.m18178l0(replayType);
            sentryReplayEvent.m18185s0(video);
            ArrayList arrayList = new ArrayList();
            RRWebMetaEvent rRWebMetaEvent = new RRWebMetaEvent();
            rRWebMetaEvent.m18216f(segmentTimestamp.getTime());
            rRWebMetaEvent.m18267l(height);
            rRWebMetaEvent.m18269n(width);
            arrayList.add(rRWebMetaEvent);
            RRWebVideoEvent rRWebVideoEvent = new RRWebVideoEvent();
            rRWebVideoEvent.m18216f(segmentTimestamp.getTime());
            rRWebVideoEvent.m18308C(segmentId);
            rRWebVideoEvent.m18314w(videoDuration);
            rRWebVideoEvent.m18315x(frameCount);
            rRWebVideoEvent.m18309D(video.length());
            rRWebVideoEvent.m18316y(frameRate);
            rRWebVideoEvent.m18317z(height);
            rRWebVideoEvent.m18312G(width);
            rRWebVideoEvent.m18306A(0);
            rRWebVideoEvent.m18310E(0);
            arrayList.add(rRWebVideoEvent);
            LinkedList linkedList = new LinkedList();
            for (Breadcrumb breadcrumb : breadcrumbs) {
                if (breadcrumb.m17519k().getTime() + 100 >= segmentTimestamp.getTime() && breadcrumb.m17519k().getTime() < dateM17632d.getTime() && (rRWebEventMo15863a = options.getReplayController().mo15884J().mo15863a(breadcrumb)) != null) {
                    arrayList.add(rRWebEventMo15863a);
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = rRWebEventMo15863a instanceof RRWebBreadcrumbEvent ? (RRWebBreadcrumbEvent) rRWebEventMo15863a : null;
                    if (Intrinsics.m19854a(rRWebBreadcrumbEvent != null ? rRWebBreadcrumbEvent.m18195n() : null, NotificationCompat.CATEGORY_NAVIGATION)) {
                        Map<String, Object> mapM18196o = ((RRWebBreadcrumbEvent) rRWebEventMo15863a).m18196o();
                        Intrinsics.m19856c(mapM18196o);
                        Object obj = mapM18196o.get("to");
                        Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.String");
                        linkedList.add((String) obj);
                    }
                }
            }
            if (screenAtStart != null && !Intrinsics.m19854a(_Collections.m21925o0(linkedList), screenAtStart)) {
                linkedList.addFirst(screenAtStart);
            }
            m17108f(events, dateM17632d.getTime(), new C7807a(segmentTimestamp, arrayList));
            ReplayRecording replayRecording = new ReplayRecording();
            replayRecording.m16396c(Integer.valueOf(segmentId));
            replayRecording.m16395b(_Collections.m21893S0(arrayList, new b()));
            sentryReplayEvent.m18184r0(linkedList);
            return new c.Created(sentryReplayEvent, replayRecording);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.List] */
        /* JADX INFO: renamed from: c */
        public final c m17106c(IHub hub, SentryOptions options, long duration, Date currentSegmentTimestamp, SentryId replayId, int segmentId, int height, int width, SentryReplayEvent.b replayType, ReplayCache3 cache, int frameRate, String screenAtStart, List<Breadcrumb> breadcrumbs, LinkedList<RRWebEvent> events) {
            GeneratedVideo generatedVideoM17137N;
            List<Breadcrumb> list;
            Intrinsics.m19859f(options, "options");
            Intrinsics.m19859f(currentSegmentTimestamp, "currentSegmentTimestamp");
            Intrinsics.m19859f(replayId, "replayId");
            Intrinsics.m19859f(replayType, "replayType");
            Intrinsics.m19859f(events, "events");
            if (cache == null || (generatedVideoM17137N = ReplayCache3.m17137N(cache, duration, currentSegmentTimestamp.getTime(), segmentId, height, width, null, 32, null)) == null) {
                return c.b.f15063a;
            }
            File video = generatedVideoM17137N.getVideo();
            int frameCount = generatedVideoM17137N.getFrameCount();
            long duration2 = generatedVideoM17137N.getDuration();
            if (breadcrumbs == null) {
                final Ref3 ref3 = new Ref3();
                ref3.f16745e = Collections5.m22325m();
                if (hub != null) {
                    hub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.replay.capture.g
                        @Override // io.sentry.ScopeCallback
                        /* JADX INFO: renamed from: a */
                        public final void mo15867a(IScope iScope) {
                            CaptureStrategy.Companion.m17103d(ref3, iScope);
                        }
                    });
                }
                list = (List) ref3.f16745e;
            } else {
                list = breadcrumbs;
            }
            return m17105b(options, video, replayId, currentSegmentTimestamp, segmentId, height, width, frameCount, frameRate, duration2, replayType, screenAtStart, list, events);
        }

        /* JADX INFO: renamed from: e */
        public final Object m17107e() {
            return currentEventsLock;
        }

        /* JADX INFO: renamed from: f */
        public final void m17108f(LinkedList<RRWebEvent> events, long until, Function1<? super RRWebEvent, Unit> callback) {
            Intrinsics.m19859f(events, "events");
            synchronized (currentEventsLock) {
                try {
                    RRWebEvent rRWebEventPeek = events.peek();
                    while (rRWebEventPeek != null && rRWebEventPeek.m18215e() < until) {
                        if (callback != null) {
                            callback.invoke(rRWebEventPeek);
                        }
                        events.remove();
                        rRWebEventPeek = events.peek();
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$b */
    /* JADX INFO: compiled from: CaptureStrategy.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m17110a(CaptureStrategy captureStrategy, ScreenshotRecorderConfig screenshotRecorderConfig, int i9, SentryId sentryId, SentryReplayEvent.b bVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i10 & 2) != 0) {
                i9 = 0;
            }
            if ((i10 & 4) != 0) {
                sentryId = new SentryId();
            }
            if ((i10 & 8) != 0) {
                bVar = null;
            }
            captureStrategy.mo17055h(screenshotRecorderConfig, i9, sentryId, bVar);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c */
    /* JADX INFO: compiled from: CaptureStrategy.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c;", "", "<init>", "()V", "a", "b", "Lio/sentry/android/replay/capture/h$c$a;", "Lio/sentry/android/replay/capture/h$c$b;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c$a, reason: from toString */
        /* JADX INFO: compiled from: CaptureStrategy.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c$a;", "Lio/sentry/android/replay/capture/h$c;", "Lio/sentry/r2;", "replay", "Lio/sentry/a1;", "recording", "<init>", "(Lio/sentry/r2;Lio/sentry/a1;)V", "Lio/sentry/O;", "hub", "Lio/sentry/C;", "hint", "Lm6/E;", "a", "(Lio/sentry/O;Lio/sentry/C;)V", "", "segmentId", DateTokenConverter.CONVERTER_KEY, "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lio/sentry/r2;", "c", "()Lio/sentry/r2;", "b", "Lio/sentry/a1;", "getRecording", "()Lio/sentry/a1;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
        public static final /* data */ class Created extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final SentryReplayEvent replay;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final ReplayRecording recording;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Created(SentryReplayEvent replay, ReplayRecording recording) {
                super(null);
                Intrinsics.m19859f(replay, "replay");
                Intrinsics.m19859f(recording, "recording");
                this.replay = replay;
                this.recording = recording;
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ void m17111b(Created created, IHub iHub, Hint hint, int i9, Object obj) {
                if ((i9 & 2) != 0) {
                    hint = new Hint();
                }
                created.m17112a(iHub, hint);
            }

            /* JADX INFO: renamed from: a */
            public final void m17112a(IHub hub, Hint hint) {
                Intrinsics.m19859f(hint, "hint");
                if (hub != null) {
                    SentryReplayEvent sentryReplayEvent = this.replay;
                    hint.m15879l(this.recording);
                    Unit unit = Unit.f18551a;
                    hub.mo16034t(sentryReplayEvent, hint);
                }
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final SentryReplayEvent getReplay() {
                return this.replay;
            }

            /* JADX INFO: renamed from: d */
            public final void m17114d(int segmentId) {
                this.replay.m18179m0(segmentId);
                List<? extends RRWebEvent> listM16394a = this.recording.m16394a();
                if (listM16394a != null) {
                    for (RRWebEvent rRWebEvent : listM16394a) {
                        if (rRWebEvent instanceof RRWebVideoEvent) {
                            ((RRWebVideoEvent) rRWebEvent).m18308C(segmentId);
                        }
                    }
                }
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Created)) {
                    return false;
                }
                Created created = (Created) other;
                return Intrinsics.m19854a(this.replay, created.replay) && Intrinsics.m19854a(this.recording, created.recording);
            }

            public int hashCode() {
                return (this.replay.hashCode() * 31) + this.recording.hashCode();
            }

            public String toString() {
                return "Created(replay=" + this.replay + ", recording=" + this.recording + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c$b */
        /* JADX INFO: compiled from: CaptureStrategy.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lio/sentry/android/replay/capture/h$c$b;", "Lio/sentry/android/replay/capture/h$c;", "<init>", "()V", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f15063a = new b();

            public b() {
                super(null);
            }
        }

        public c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo17050a();

    /* JADX INFO: renamed from: c */
    void mo17051c();

    void close();

    /* JADX INFO: renamed from: f */
    void mo17053f(MotionEvent event);

    /* JADX INFO: renamed from: g */
    void mo17054g(ScreenshotRecorderConfig recorderConfig);

    /* JADX INFO: renamed from: h */
    void mo17055h(ScreenshotRecorderConfig recorderConfig, int segmentId, SentryId replayId, SentryReplayEvent.b replayType);

    /* JADX INFO: renamed from: i */
    SentryId mo17056i();

    /* JADX INFO: renamed from: j */
    CaptureStrategy mo17095j();

    /* JADX INFO: renamed from: k */
    void mo17057k(Date date);

    /* JADX INFO: renamed from: l */
    void mo17058l(int i9);

    /* JADX INFO: renamed from: m */
    int mo17059m();

    /* JADX INFO: renamed from: n */
    void mo17096n(boolean isTerminating, Function1<? super Date, Unit> onSegmentSent);

    /* JADX INFO: renamed from: o */
    void mo17097o(Bitmap bitmap, Function2<? super ReplayCache3, ? super Long, Unit> store);

    void stop();
}
