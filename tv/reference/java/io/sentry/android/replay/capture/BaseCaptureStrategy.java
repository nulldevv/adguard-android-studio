package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.IHub;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache3;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.gestures.ReplayGestureConverter;
import io.sentry.android.replay.util.Executors5;
import io.sentry.android.replay.util.Persistable;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p016B6.InterfaceC0107a;
import p043E6.Interfaces2;
import p079I6.KProperty4;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.MutableCollections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.MutablePropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.a, reason: use source file name */
/* JADX INFO: compiled from: BaseCaptureStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001f\b \u0018\u0000 ?2\u00020\u0001:\u0003\u001c8\u001aBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u008d\u0001\u0010/\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010%\u001a\u00020\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0004¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00172\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R(\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010=R\u001b\u0010A\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010CR\u001a\u0010I\u001a\u00020E8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010F\u001a\u0004\bG\u0010HR$\u0010$\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR+\u0010\u0011\u001a\u00020\f2\u0006\u0010P\u001a\u00020\f8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00102R/\u0010Z\u001a\u0004\u0018\u00010 2\b\u0010P\u001a\u0004\u0018\u00010 8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010R\u001a\u0004\bW\u0010X\"\u0004\bV\u0010YR\u001a\u0010`\u001a\u00020[8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R/\u0010'\u001a\u0004\u0018\u00010&2\b\u0010P\u001a\u0004\u0018\u00010&8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010R\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR+\u0010j\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010R\u001a\u0004\bJ\u0010g\"\u0004\bh\u0010iR+\u0010n\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010R\u001a\u0004\ba\u0010l\"\u0004\b\\\u0010mR+\u0010\u0016\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010R\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR \u0010w\u001a\b\u0012\u0004\u0012\u00020,0+8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bL\u0010t\u001a\u0004\bu\u0010vR\u001b\u0010y\u001a\u00020\b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bu\u0010>\u001a\u0004\bx\u0010@¨\u0006z"}, m19802d2 = {"Lio/sentry/android/replay/capture/a;", "Lio/sentry/android/replay/capture/h;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "recorderConfig", "", "segmentId", "replayId", "Lio/sentry/r2$b;", "replayType", "Lm6/E;", "h", "(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V", "c", "()V", "a", "stop", "", "duration", "Ljava/util/Date;", "currentSegmentTimestamp", "height", "width", "cache", "frameRate", "", "screenAtStart", "", "Lio/sentry/e;", "breadcrumbs", "Ljava/util/LinkedList;", "Lio/sentry/rrweb/b;", "events", "Lio/sentry/android/replay/capture/h$c;", "e", "(JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c;", "g", "(Lio/sentry/android/replay/s;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "close", "b", "Lio/sentry/q2;", "Lio/sentry/O;", DateTokenConverter.CONVERTER_KEY, "Lio/sentry/transport/p;", "Lkotlin/jvm/functions/Function2;", "Lm6/g;", "s", "()Ljava/util/concurrent/ScheduledExecutorService;", "persistingExecutor", "Lio/sentry/android/replay/gestures/b;", "Lio/sentry/android/replay/gestures/b;", "gestureConverter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "z", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isTerminating", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/replay/h;", "q", "()Lio/sentry/android/replay/h;", "setCache", "(Lio/sentry/android/replay/h;)V", "<set-?>", "j", "LE6/d;", "t", "()Lio/sentry/android/replay/s;", "B", "k", "y", "()Ljava/util/Date;", "(Ljava/util/Date;)V", "segmentTimestamp", "Ljava/util/concurrent/atomic/AtomicLong;", "l", "Ljava/util/concurrent/atomic/AtomicLong;", "v", "()Ljava/util/concurrent/atomic/AtomicLong;", "replayStartTimestamp", "m", "x", "()Ljava/lang/String;", "D", "(Ljava/lang/String;)V", "n", "()Lio/sentry/protocol/r;", "A", "(Lio/sentry/protocol/r;)V", "currentReplayId", "o", "()I", "(I)V", "currentSegment", "p", "w", "()Lio/sentry/r2$b;", "C", "(Lio/sentry/r2$b;)V", "Ljava/util/LinkedList;", "r", "()Ljava/util/LinkedList;", "currentEvents", "u", "replayExecutor", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class BaseCaptureStrategy implements CaptureStrategy {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function2<SentryId, ScreenshotRecorderConfig, ReplayCache3> replayCacheProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy5 persistingExecutor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ReplayGestureConverter gestureConverter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final AtomicBoolean isTerminating;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ReplayCache3 cache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Interfaces2 recorderConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Interfaces2 segmentTimestamp;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final AtomicLong replayStartTimestamp;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Interfaces2 screenAtStart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Interfaces2 currentReplayId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Interfaces2 currentSegment;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Interfaces2 replayType;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final LinkedList<RRWebEvent> currentEvents;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 replayExecutor;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ KProperty4<Object>[] f14944t = {Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "recorderConfig", "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0)), Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0)), Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0)), Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0)), Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentSegment", "getCurrentSegment()I", 0)), Reflection.m19813f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0))};

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$b */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lio/sentry/android/replay/capture/a$b;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r9) {
            Intrinsics.m19859f(r9, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayIntegration-");
            int i9 = this.cnt;
            this.cnt = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(r9, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$c */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lio/sentry/android/replay/capture/a$c;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r9) {
            Intrinsics.m19859f(r9, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayPersister-");
            int i9 = this.cnt;
            this.cnt = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(r9, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$d */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lio/sentry/android/replay/h;", "a", "()Lio/sentry/android/replay/h;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class d extends Lambda implements InterfaceC0107a<ReplayCache3> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ReplayCache3 invoke() {
            return BaseCaptureStrategy.this.getCache();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$e */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class e extends Lambda implements InterfaceC0107a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public static final e f14965e = new e();

        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor(new c());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$f */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class f extends Lambda implements InterfaceC0107a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScheduledExecutorService f14966e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ScheduledExecutorService scheduledExecutorService) {
            super(0);
            this.f14966e = scheduledExecutorService;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            ScheduledExecutorService scheduledExecutorService = this.f14966e;
            return scheduledExecutorService == null ? Executors.newSingleThreadScheduledExecutor(new b()) : scheduledExecutorService;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J(\u0010\u0006\u001a\u0004\u0018\u00018\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$g", "LE6/d;", "", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "Lm6/E;", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Lkotlin/Function0;", "task", "c", "(LB6/a;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class g implements Interfaces2<Object, ScreenshotRecorderConfig> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<ScreenshotRecorderConfig> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f14968b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f14969c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f14970d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f14971e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f14971e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f14971e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f14972e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f14973i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f14974j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f14975k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                super(0);
                this.f14972e = str;
                this.f14973i = obj;
                this.f14974j = obj2;
                this.f14975k = baseCaptureStrategy;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f14973i;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f14974j;
                if (screenshotRecorderConfig == null) {
                    return;
                }
                ReplayCache3 cache = this.f14975k.getCache();
                if (cache != null) {
                    cache.m17150s0("config.height", String.valueOf(screenshotRecorderConfig.getRecordingHeight()));
                }
                ReplayCache3 cache2 = this.f14975k.getCache();
                if (cache2 != null) {
                    cache2.m17150s0("config.width", String.valueOf(screenshotRecorderConfig.getRecordingWidth()));
                }
                ReplayCache3 cache3 = this.f14975k.getCache();
                if (cache3 != null) {
                    cache3.m17150s0("config.frame-rate", String.valueOf(screenshotRecorderConfig.getFrameRate()));
                }
                ReplayCache3 cache4 = this.f14975k.getCache();
                if (cache4 != null) {
                    cache4.m17150s0("config.bit-rate", String.valueOf(screenshotRecorderConfig.getBitRate()));
                }
            }
        }

        public g(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2) {
            this.f14968b = baseCaptureStrategy;
            this.f14969c = str;
            this.f14970d = baseCaptureStrategy2;
            this.value = new AtomicReference<>(obj);
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public ScreenshotRecorderConfig mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, ScreenshotRecorderConfig value) {
            Intrinsics.m19859f(property, "property");
            ScreenshotRecorderConfig andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17073c(new b(this.f14969c, andSet, value, this.f14970d));
        }

        /* JADX INFO: renamed from: c */
        public final void m17073c(InterfaceC0107a<Unit> task) {
            if (this.f14968b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f14968b.m17062s(), this.f14968b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$h", "LE6/d;", "", "Lkotlin/Function0;", "Lm6/E;", "task", "c", "(LB6/a;)V", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class h implements Interfaces2<Object, SentryId> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<SentryId> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f14977b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f14978c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f14979d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f14980e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f14981e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f14981e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f14981e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f14982e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f14983i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f14984j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f14985k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f14986l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f14982e = str;
                this.f14983i = obj;
                this.f14984j = obj2;
                this.f14985k = baseCaptureStrategy;
                this.f14986l = str2;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f14984j;
                ReplayCache3 cache = this.f14985k.getCache();
                if (cache != null) {
                    cache.m17150s0(this.f14986l, String.valueOf(obj));
                }
            }
        }

        public h(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f14977b = baseCaptureStrategy;
            this.f14978c = str;
            this.f14979d = baseCaptureStrategy2;
            this.f14980e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m17074c(InterfaceC0107a<Unit> task) {
            if (this.f14977b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f14977b.m17062s(), this.f14977b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public SentryId mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, SentryId value) {
            Intrinsics.m19859f(property, "property");
            SentryId andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17074c(new b(this.f14978c, andSet, value, this.f14979d, this.f14980e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$i", "LE6/d;", "", "Lkotlin/Function0;", "Lm6/E;", "task", "c", "(LB6/a;)V", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class i implements Interfaces2<Object, Integer> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<Integer> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f14988b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f14989c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f14990d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f14991e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f14992e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f14992e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f14992e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f14993e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f14994i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f14995j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f14996k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f14997l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f14993e = str;
                this.f14994i = obj;
                this.f14995j = obj2;
                this.f14996k = baseCaptureStrategy;
                this.f14997l = str2;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f14995j;
                ReplayCache3 cache = this.f14996k.getCache();
                if (cache != null) {
                    cache.m17150s0(this.f14997l, String.valueOf(obj));
                }
            }
        }

        public i(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f14988b = baseCaptureStrategy;
            this.f14989c = str;
            this.f14990d = baseCaptureStrategy2;
            this.f14991e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m17075c(InterfaceC0107a<Unit> task) {
            if (this.f14988b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f14988b.m17062s(), this.f14988b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public Integer mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, Integer value) {
            Intrinsics.m19859f(property, "property");
            Integer andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17075c(new b(this.f14989c, andSet, value, this.f14990d, this.f14991e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$j", "LE6/d;", "", "Lkotlin/Function0;", "Lm6/E;", "task", "c", "(LB6/a;)V", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class j implements Interfaces2<Object, SentryReplayEvent.b> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<SentryReplayEvent.b> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f14999b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f15000c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f15001d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15002e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f15003e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f15003e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15003e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f15004e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f15005i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f15006j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f15007k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f15008l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f15004e = str;
                this.f15005i = obj;
                this.f15006j = obj2;
                this.f15007k = baseCaptureStrategy;
                this.f15008l = str2;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f15006j;
                ReplayCache3 cache = this.f15007k.getCache();
                if (cache != null) {
                    cache.m17150s0(this.f15008l, String.valueOf(obj));
                }
            }
        }

        public j(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f14999b = baseCaptureStrategy;
            this.f15000c = str;
            this.f15001d = baseCaptureStrategy2;
            this.f15002e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m17076c(InterfaceC0107a<Unit> task) {
            if (this.f14999b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f14999b.m17062s(), this.f14999b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public SentryReplayEvent.b mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, SentryReplayEvent.b value) {
            Intrinsics.m19859f(property, "property");
            SentryReplayEvent.b andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17076c(new b(this.f15000c, andSet, value, this.f15001d, this.f15002e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$k", "LE6/d;", "", "Lkotlin/Function0;", "Lm6/E;", "task", "c", "(LB6/a;)V", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class k implements Interfaces2<Object, Date> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<Date> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f15010b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f15011c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f15012d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f15013e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f15013e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15013e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f15014e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f15015i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f15016j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f15017k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                super(0);
                this.f15014e = str;
                this.f15015i = obj;
                this.f15016j = obj2;
                this.f15017k = baseCaptureStrategy;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f15015i;
                Date date = (Date) this.f15016j;
                ReplayCache3 cache = this.f15017k.getCache();
                if (cache != null) {
                    cache.m17150s0("segment.timestamp", date == null ? null : DateUtils.m17635g(date));
                }
            }
        }

        public k(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2) {
            this.f15010b = baseCaptureStrategy;
            this.f15011c = str;
            this.f15012d = baseCaptureStrategy2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m17077c(InterfaceC0107a<Unit> task) {
            if (this.f15010b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f15010b.m17062s(), this.f15010b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public Date mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, Date value) {
            Intrinsics.m19859f(property, "property");
            Date andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17077c(new b(this.f15011c, andSet, value, this.f15012d));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"io/sentry/android/replay/capture/a$l", "LE6/d;", "", "Lkotlin/Function0;", "Lm6/E;", "task", "c", "(LB6/a;)V", "thisRef", "LI6/k;", "property", "a", "(Ljava/lang/Object;LI6/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LI6/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class l implements Interfaces2<Object, String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<String> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f15019b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f15020c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f15021d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15022e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a f15023e;

            public a(InterfaceC0107a interfaceC0107a) {
                this.f15023e = interfaceC0107a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15023e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f15024e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f15025i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f15026j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f15027k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f15028l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f15024e = str;
                this.f15025i = obj;
                this.f15026j = obj2;
                this.f15027k = baseCaptureStrategy;
                this.f15028l = str2;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f15026j;
                ReplayCache3 cache = this.f15027k.getCache();
                if (cache != null) {
                    cache.m17150s0(this.f15028l, String.valueOf(obj));
                }
            }
        }

        public l(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f15019b = baseCaptureStrategy;
            this.f15020c = str;
            this.f15021d = baseCaptureStrategy2;
            this.f15022e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m17078c(InterfaceC0107a<Unit> task) {
            if (this.f15019b.options.getMainThreadChecker().mo16812a()) {
                Executors5.m17244h(this.f15019b.m17062s(), this.f15019b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p043E6.Interfaces2, p043E6.Interfaces
        /* JADX INFO: renamed from: a */
        public String mo1189a(Object thisRef, KProperty4<?> property) {
            Intrinsics.m19859f(property, "property");
            return this.value.get();
        }

        @Override // p043E6.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo1190b(Object thisRef, KProperty4<?> property, String value) {
            Intrinsics.m19859f(property, "property");
            String andSet = this.value.getAndSet(value);
            if (Intrinsics.m19854a(andSet, value)) {
                return;
            }
            m17078c(new b(this.f15020c, andSet, value, this.f15021d, this.f15022e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(dateProvider, "dateProvider");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
        this.replayCacheProvider = function2;
        this.persistingExecutor = LazyJVM.m21605a(e.f14965e);
        this.gestureConverter = new ReplayGestureConverter(dateProvider);
        this.isTerminating = new AtomicBoolean(false);
        this.recorderConfig = new g(null, this, "", this);
        this.segmentTimestamp = new k(null, this, "segment.timestamp", this);
        this.replayStartTimestamp = new AtomicLong();
        this.screenAtStart = new l(null, this, "replay.screen-at-start", this, "replay.screen-at-start");
        this.currentReplayId = new h(SentryId.f15745i, this, "replay.id", this, "replay.id");
        this.currentSegment = new i(-1, this, "segment.id", this, "segment.id");
        this.replayType = new j(null, this, "replay.type", this, "replay.type");
        this.currentEvents = new Persistable("replay.recording", options, m17062s(), new d());
        this.replayExecutor = LazyJVM.m21605a(new f(scheduledExecutorService));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ CaptureStrategy.c m17045p(BaseCaptureStrategy baseCaptureStrategy, long j9, Date date, SentryId sentryId, int i9, int i10, int i11, SentryReplayEvent.b bVar, ReplayCache3 replayCache3, int i12, String str, List list, LinkedList linkedList, int i13, Object obj) {
        if (obj == null) {
            return baseCaptureStrategy.m17052e(j9, date, sentryId, i9, i10, i11, (i13 & 64) != 0 ? baseCaptureStrategy.m17066w() : bVar, (i13 & 128) != 0 ? baseCaptureStrategy.cache : replayCache3, (i13 & 256) != 0 ? baseCaptureStrategy.m17063t().getFrameRate() : i12, (i13 & 512) != 0 ? baseCaptureStrategy.m17067x() : str, (i13 & 1024) != 0 ? null : list, (i13 & 2048) != 0 ? baseCaptureStrategy.currentEvents : linkedList);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSegmentInternal");
    }

    /* JADX INFO: renamed from: A */
    public void m17046A(SentryId sentryId) {
        Intrinsics.m19859f(sentryId, "<set-?>");
        this.currentReplayId.mo1190b(this, f14944t[3], sentryId);
    }

    /* JADX INFO: renamed from: B */
    public final void m17047B(ScreenshotRecorderConfig screenshotRecorderConfig) {
        Intrinsics.m19859f(screenshotRecorderConfig, "<set-?>");
        this.recorderConfig.mo1190b(this, f14944t[0], screenshotRecorderConfig);
    }

    /* JADX INFO: renamed from: C */
    public void m17048C(SentryReplayEvent.b bVar) {
        Intrinsics.m19859f(bVar, "<set-?>");
        this.replayType.mo1190b(this, f14944t[5], bVar);
    }

    /* JADX INFO: renamed from: D */
    public final void m17049D(String str) {
        this.screenAtStart.mo1190b(this, f14944t[2], str);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: c */
    public void mo17051c() {
        mo17057k(DateUtils.m17631c());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void close() {
        Executors5.m17240d(m17064u(), this.options);
    }

    /* JADX INFO: renamed from: e */
    public final CaptureStrategy.c m17052e(long duration, Date currentSegmentTimestamp, SentryId replayId, int segmentId, int height, int width, SentryReplayEvent.b replayType, ReplayCache3 cache, int frameRate, String screenAtStart, List<Breadcrumb> breadcrumbs, LinkedList<RRWebEvent> events) {
        Intrinsics.m19859f(currentSegmentTimestamp, "currentSegmentTimestamp");
        Intrinsics.m19859f(replayId, "replayId");
        Intrinsics.m19859f(replayType, "replayType");
        Intrinsics.m19859f(events, "events");
        return CaptureStrategy.INSTANCE.m17106c(this.hub, this.options, duration, currentSegmentTimestamp, replayId, segmentId, height, width, replayType, cache, frameRate, screenAtStart, breadcrumbs, events);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: f */
    public void mo17053f(MotionEvent event) {
        Intrinsics.m19859f(event, "event");
        List<RRWebIncrementalSnapshotEvent> listM17136a = this.gestureConverter.m17136a(event, m17063t());
        if (listM17136a != null) {
            synchronized (CaptureStrategy.INSTANCE.m17107e()) {
                MutableCollections.m22341C(this.currentEvents, listM17136a);
                Unit unit = Unit.f18551a;
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo17054g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        m17047B(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: h */
    public void mo17055h(ScreenshotRecorderConfig recorderConfig, int segmentId, SentryId replayId, SentryReplayEvent.b replayType) {
        ReplayCache3 replayCache3;
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        Intrinsics.m19859f(replayId, "replayId");
        Function2<SentryId, ScreenshotRecorderConfig, ReplayCache3> function2 = this.replayCacheProvider;
        if (function2 == null || (replayCache3 = function2.mo26418invoke(replayId, recorderConfig)) == null) {
            replayCache3 = new ReplayCache3(this.options, replayId, recorderConfig);
        }
        this.cache = replayCache3;
        m17046A(replayId);
        mo17058l(segmentId);
        if (replayType == null) {
            replayType = this instanceof SessionCaptureStrategy ? SentryReplayEvent.b.SESSION : SentryReplayEvent.b.BUFFER;
        }
        m17048C(replayType);
        m17047B(recorderConfig);
        mo17057k(DateUtils.m17631c());
        this.replayStartTimestamp.set(this.dateProvider.mo16682a());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: i */
    public SentryId mo17056i() {
        return (SentryId) this.currentReplayId.mo1189a(this, f14944t[3]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: k */
    public void mo17057k(Date date) {
        this.segmentTimestamp.mo1190b(this, f14944t[1], date);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: l */
    public void mo17058l(int i9) {
        this.currentSegment.mo1190b(this, f14944t[4], Integer.valueOf(i9));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: m */
    public int mo17059m() {
        return ((Number) this.currentSegment.mo1189a(this, f14944t[4])).intValue();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ReplayCache3 getCache() {
        return this.cache;
    }

    /* JADX INFO: renamed from: r */
    public final LinkedList<RRWebEvent> m17061r() {
        return this.currentEvents;
    }

    /* JADX INFO: renamed from: s */
    public final ScheduledExecutorService m17062s() {
        Object value = this.persistingExecutor.getValue();
        Intrinsics.m19858e(value, "<get-persistingExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 replayCache3 = this.cache;
        if (replayCache3 != null) {
            replayCache3.close();
        }
        mo17058l(-1);
        this.replayStartTimestamp.set(0L);
        mo17057k(null);
        SentryId EMPTY_ID = SentryId.f15745i;
        Intrinsics.m19858e(EMPTY_ID, "EMPTY_ID");
        m17046A(EMPTY_ID);
    }

    /* JADX INFO: renamed from: t */
    public final ScreenshotRecorderConfig m17063t() {
        return (ScreenshotRecorderConfig) this.recorderConfig.mo1189a(this, f14944t[0]);
    }

    /* JADX INFO: renamed from: u */
    public final ScheduledExecutorService m17064u() {
        Object value = this.replayExecutor.getValue();
        Intrinsics.m19858e(value, "<get-replayExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final AtomicLong getReplayStartTimestamp() {
        return this.replayStartTimestamp;
    }

    /* JADX INFO: renamed from: w */
    public SentryReplayEvent.b m17066w() {
        return (SentryReplayEvent.b) this.replayType.mo1189a(this, f14944t[5]);
    }

    /* JADX INFO: renamed from: x */
    public final String m17067x() {
        return (String) this.screenAtStart.mo1189a(this, f14944t[2]);
    }

    /* JADX INFO: renamed from: y */
    public Date m17068y() {
        return (Date) this.segmentTimestamp.mo1189a(this, f14944t[1]);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final AtomicBoolean getIsTerminating() {
        return this.isTerminating;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo17050a() {
    }
}
