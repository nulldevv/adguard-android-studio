package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils2;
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
import p008A7.KProperty4;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.MutableCollections;
import p488t7.InterfaceC10177a;
import p521w7.Interfaces2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.a, reason: use source file name */
/* JADX INFO: compiled from: BaseCaptureStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001f\b \u0018\u0000 ?2\u00020\u0001:\u0003\u001c8\u001aBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u008d\u0001\u0010/\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010%\u001a\u00020\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0004¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00172\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R(\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010=R\u001b\u0010A\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010CR\u001a\u0010I\u001a\u00020E8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010F\u001a\u0004\bG\u0010HR$\u0010$\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR+\u0010\u0011\u001a\u00020\f2\u0006\u0010P\u001a\u00020\f8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00102R/\u0010Z\u001a\u0004\u0018\u00010 2\b\u0010P\u001a\u0004\u0018\u00010 8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010R\u001a\u0004\bW\u0010X\"\u0004\bV\u0010YR\u001a\u0010`\u001a\u00020[8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R/\u0010'\u001a\u0004\u0018\u00010&2\b\u0010P\u001a\u0004\u0018\u00010&8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010R\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR+\u0010j\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010R\u001a\u0004\bJ\u0010g\"\u0004\bh\u0010iR+\u0010n\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010R\u001a\u0004\ba\u0010l\"\u0004\b\\\u0010mR+\u0010\u0016\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010R\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR \u0010w\u001a\b\u0012\u0004\u0012\u00020,0+8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bL\u0010t\u001a\u0004\bu\u0010vR\u001b\u0010y\u001a\u00020\b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bu\u0010>\u001a\u0004\bx\u0010@¨\u0006z"}, m34209d2 = {"Lio/sentry/android/replay/capture/a;", "Lio/sentry/android/replay/capture/h;", "Lio/sentry/q2;", "options", "Lio/sentry/O;", "hub", "Lio/sentry/transport/p;", "dateProvider", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lkotlin/Function2;", "Lio/sentry/protocol/r;", "Lio/sentry/android/replay/s;", "Lio/sentry/android/replay/h;", "replayCacheProvider", "<init>", "(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V", "recorderConfig", "", "segmentId", "replayId", "Lio/sentry/r2$b;", "replayType", "Le7/E;", "h", "(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V", "c", "()V", "a", "stop", "", "duration", "Ljava/util/Date;", "currentSegmentTimestamp", "height", "width", "cache", "frameRate", "", "screenAtStart", "", "Lio/sentry/e;", "breadcrumbs", "Ljava/util/LinkedList;", "Lio/sentry/rrweb/b;", "events", "Lio/sentry/android/replay/capture/h$c;", "e", "(JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c;", "g", "(Lio/sentry/android/replay/s;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)V", "close", "b", "Lio/sentry/q2;", "Lio/sentry/O;", DateTokenConverter.CONVERTER_KEY, "Lio/sentry/transport/p;", "Lkotlin/jvm/functions/Function2;", "Le7/g;", "s", "()Ljava/util/concurrent/ScheduledExecutorService;", "persistingExecutor", "Lio/sentry/android/replay/gestures/b;", "Lio/sentry/android/replay/gestures/b;", "gestureConverter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "z", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isTerminating", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/replay/h;", "q", "()Lio/sentry/android/replay/h;", "setCache", "(Lio/sentry/android/replay/h;)V", "<set-?>", "j", "Lw7/d;", "t", "()Lio/sentry/android/replay/s;", "B", "k", "y", "()Ljava/util/Date;", "(Ljava/util/Date;)V", "segmentTimestamp", "Ljava/util/concurrent/atomic/AtomicLong;", "l", "Ljava/util/concurrent/atomic/AtomicLong;", "v", "()Ljava/util/concurrent/atomic/AtomicLong;", "replayStartTimestamp", "m", "x", "()Ljava/lang/String;", "D", "(Ljava/lang/String;)V", "n", "()Lio/sentry/protocol/r;", "A", "(Lio/sentry/protocol/r;)V", "currentReplayId", "o", "()I", "(I)V", "currentSegment", "p", "w", "()Lio/sentry/r2$b;", "C", "(Lio/sentry/r2$b;)V", "Ljava/util/LinkedList;", "r", "()Ljava/util/LinkedList;", "currentEvents", "u", "replayExecutor", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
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
    public static final /* synthetic */ KProperty4<Object>[] f34796t = {Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "recorderConfig", "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentSegment", "getCurrentSegment()I", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0))};

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$b */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lio/sentry/android/replay/capture/a$b;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics3.m34267g(r10, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayIntegration-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(r10, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$c */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lio/sentry/android/replay/capture/a$c;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics3.m34267g(r10, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayPersister-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(r10, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$d */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lio/sentry/android/replay/h;", "a", "()Lio/sentry/android/replay/h;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements InterfaceC10177a<ReplayCache3> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ReplayCache3 invoke() {
            return BaseCaptureStrategy.this.getCache();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$e */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class e extends Lambda implements InterfaceC10177a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public static final e f34817e = new e();

        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor(new c());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$f */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class f extends Lambda implements InterfaceC10177a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScheduledExecutorService f34818e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ScheduledExecutorService scheduledExecutorService) {
            super(0);
            this.f34818e = scheduledExecutorService;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            ScheduledExecutorService scheduledExecutorService = this.f34818e;
            return scheduledExecutorService == null ? Executors.newSingleThreadScheduledExecutor(new b()) : scheduledExecutorService;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J(\u0010\u0006\u001a\u0004\u0018\u00018\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$g", "Lw7/d;", "", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "Le7/E;", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Lkotlin/Function0;", "task", "c", "(Lt7/a;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class g implements Interfaces2<Object, ScreenshotRecorderConfig> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<ScreenshotRecorderConfig> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34820b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34821c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34822d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34823e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34823e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34823e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$g$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34824e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34825i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34826j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34827k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                super(0);
                this.f34824e = str;
                this.f34825i = obj;
                this.f34826j = obj2;
                this.f34827k = baseCaptureStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34825i;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f34826j;
                if (screenshotRecorderConfig == null) {
                    return;
                }
                ReplayCache3 cache = this.f34827k.getCache();
                if (cache != null) {
                    cache.m31330s0("config.height", String.valueOf(screenshotRecorderConfig.getRecordingHeight()));
                }
                ReplayCache3 cache2 = this.f34827k.getCache();
                if (cache2 != null) {
                    cache2.m31330s0("config.width", String.valueOf(screenshotRecorderConfig.getRecordingWidth()));
                }
                ReplayCache3 cache3 = this.f34827k.getCache();
                if (cache3 != null) {
                    cache3.m31330s0("config.frame-rate", String.valueOf(screenshotRecorderConfig.getFrameRate()));
                }
                ReplayCache3 cache4 = this.f34827k.getCache();
                if (cache4 != null) {
                    cache4.m31330s0("config.bit-rate", String.valueOf(screenshotRecorderConfig.getBitRate()));
                }
            }
        }

        public g(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2) {
            this.f34820b = baseCaptureStrategy;
            this.f34821c = str;
            this.f34822d = baseCaptureStrategy2;
            this.value = new AtomicReference<>(obj);
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public ScreenshotRecorderConfig mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, ScreenshotRecorderConfig value) {
            Intrinsics3.m34267g(property, "property");
            ScreenshotRecorderConfig andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31253c(new b(this.f34821c, andSet, value, this.f34822d));
        }

        /* JADX INFO: renamed from: c */
        public final void m31253c(InterfaceC10177a<Unit> task) {
            if (this.f34820b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34820b.m31241s(), this.f34820b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$h", "Lw7/d;", "", "Lkotlin/Function0;", "Le7/E;", "task", "c", "(Lt7/a;)V", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class h implements Interfaces2<Object, SentryId> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<SentryId> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34829b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34830c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34831d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f34832e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34833e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34833e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34833e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$h$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34834e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34835i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34836j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34837k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f34838l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f34834e = str;
                this.f34835i = obj;
                this.f34836j = obj2;
                this.f34837k = baseCaptureStrategy;
                this.f34838l = str2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34836j;
                ReplayCache3 cache = this.f34837k.getCache();
                if (cache != null) {
                    cache.m31330s0(this.f34838l, String.valueOf(obj));
                }
            }
        }

        public h(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f34829b = baseCaptureStrategy;
            this.f34830c = str;
            this.f34831d = baseCaptureStrategy2;
            this.f34832e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31254c(InterfaceC10177a<Unit> task) {
            if (this.f34829b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34829b.m31241s(), this.f34829b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public SentryId mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, SentryId value) {
            Intrinsics3.m34267g(property, "property");
            SentryId andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31254c(new b(this.f34830c, andSet, value, this.f34831d, this.f34832e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$i", "Lw7/d;", "", "Lkotlin/Function0;", "Le7/E;", "task", "c", "(Lt7/a;)V", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class i implements Interfaces2<Object, Integer> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<Integer> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34840b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34841c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34842d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f34843e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34844e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34844e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34844e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$i$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34845e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34846i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34847j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34848k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f34849l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f34845e = str;
                this.f34846i = obj;
                this.f34847j = obj2;
                this.f34848k = baseCaptureStrategy;
                this.f34849l = str2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34847j;
                ReplayCache3 cache = this.f34848k.getCache();
                if (cache != null) {
                    cache.m31330s0(this.f34849l, String.valueOf(obj));
                }
            }
        }

        public i(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f34840b = baseCaptureStrategy;
            this.f34841c = str;
            this.f34842d = baseCaptureStrategy2;
            this.f34843e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31255c(InterfaceC10177a<Unit> task) {
            if (this.f34840b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34840b.m31241s(), this.f34840b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public Integer mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, Integer value) {
            Intrinsics3.m34267g(property, "property");
            Integer andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31255c(new b(this.f34841c, andSet, value, this.f34842d, this.f34843e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$j", "Lw7/d;", "", "Lkotlin/Function0;", "Le7/E;", "task", "c", "(Lt7/a;)V", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class j implements Interfaces2<Object, SentryReplayEvent.b> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<SentryReplayEvent.b> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34851b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34852c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34853d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f34854e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34855e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34855e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34855e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$j$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34856e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34857i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34858j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34859k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f34860l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f34856e = str;
                this.f34857i = obj;
                this.f34858j = obj2;
                this.f34859k = baseCaptureStrategy;
                this.f34860l = str2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34858j;
                ReplayCache3 cache = this.f34859k.getCache();
                if (cache != null) {
                    cache.m31330s0(this.f34860l, String.valueOf(obj));
                }
            }
        }

        public j(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f34851b = baseCaptureStrategy;
            this.f34852c = str;
            this.f34853d = baseCaptureStrategy2;
            this.f34854e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31256c(InterfaceC10177a<Unit> task) {
            if (this.f34851b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34851b.m31241s(), this.f34851b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public SentryReplayEvent.b mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, SentryReplayEvent.b value) {
            Intrinsics3.m34267g(property, "property");
            SentryReplayEvent.b andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31256c(new b(this.f34852c, andSet, value, this.f34853d, this.f34854e));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$k", "Lw7/d;", "", "Lkotlin/Function0;", "Le7/E;", "task", "c", "(Lt7/a;)V", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class k implements Interfaces2<Object, Date> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<Date> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34862b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34863c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34864d;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34865e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34865e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34865e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$k$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34866e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34867i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34868j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34869k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy) {
                super(0);
                this.f34866e = str;
                this.f34867i = obj;
                this.f34868j = obj2;
                this.f34869k = baseCaptureStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34867i;
                Date date = (Date) this.f34868j;
                ReplayCache3 cache = this.f34869k.getCache();
                if (cache != null) {
                    cache.m31330s0("segment.timestamp", date == null ? null : DateUtils2.m31815g(date));
                }
            }
        }

        public k(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2) {
            this.f34862b = baseCaptureStrategy;
            this.f34863c = str;
            this.f34864d = baseCaptureStrategy2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31257c(InterfaceC10177a<Unit> task) {
            if (this.f34862b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34862b.m31241s(), this.f34862b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public Date mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, Date value) {
            Intrinsics3.m34267g(property, "property");
            Date andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31257c(new b(this.f34863c, andSet, value, this.f34864d));
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l */
    /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u001d\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00022\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"io/sentry/android/replay/capture/a$l", "Lw7/d;", "", "Lkotlin/Function0;", "Le7/E;", "task", "c", "(Lt7/a;)V", "thisRef", "LA7/k;", "property", "a", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;LA7/k;Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class l implements Interfaces2<Object, String> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicReference<String> value;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCaptureStrategy f34871b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f34872c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCaptureStrategy f34873d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f34874e;

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l$a */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a f34875e;

            public a(InterfaceC10177a interfaceC10177a) {
                this.f34875e = interfaceC10177a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f34875e.invoke();
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.a$l$b */
        /* JADX INFO: compiled from: BaseCaptureStrategy.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f34876e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f34877i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f34878j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ BaseCaptureStrategy f34879k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f34880l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, Object obj2, BaseCaptureStrategy baseCaptureStrategy, String str2) {
                super(0);
                this.f34876e = str;
                this.f34877i = obj;
                this.f34878j = obj2;
                this.f34879k = baseCaptureStrategy;
                this.f34880l = str2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Object obj = this.f34878j;
                ReplayCache3 cache = this.f34879k.getCache();
                if (cache != null) {
                    cache.m31330s0(this.f34880l, String.valueOf(obj));
                }
            }
        }

        public l(Object obj, BaseCaptureStrategy baseCaptureStrategy, String str, BaseCaptureStrategy baseCaptureStrategy2, String str2) {
            this.f34871b = baseCaptureStrategy;
            this.f34872c = str;
            this.f34873d = baseCaptureStrategy2;
            this.f34874e = str2;
            this.value = new AtomicReference<>(obj);
        }

        /* JADX INFO: renamed from: c */
        private final void m31258c(InterfaceC10177a<Unit> task) {
            if (this.f34871b.options.getMainThreadChecker().mo30992a()) {
                Executors5.m31424h(this.f34871b.m31241s(), this.f34871b.options, "CaptureStrategy.runInBackground", new a(task));
            } else {
                task.invoke();
            }
        }

        @Override // p521w7.Interfaces2, p521w7.Interfaces
        /* JADX INFO: renamed from: a */
        public String mo4486a(Object thisRef, KProperty4<?> property) {
            Intrinsics3.m34267g(property, "property");
            return this.value.get();
        }

        @Override // p521w7.Interfaces2
        /* JADX INFO: renamed from: b */
        public void mo31252b(Object thisRef, KProperty4<?> property, String value) {
            Intrinsics3.m34267g(property, "property");
            String andSet = this.value.getAndSet(value);
            if (Intrinsics3.m34262b(andSet, value)) {
                return;
            }
            m31258c(new b(this.f34872c, andSet, value, this.f34873d, this.f34874e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCaptureStrategy(SentryOptions options, IHub iHub, ICurrentDateProvider dateProvider, ScheduledExecutorService scheduledExecutorService, Function2<? super SentryId, ? super ScreenshotRecorderConfig, ReplayCache3> function2) {
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        this.options = options;
        this.hub = iHub;
        this.dateProvider = dateProvider;
        this.replayCacheProvider = function2;
        this.persistingExecutor = LazyJVM.m27662b(e.f34817e);
        this.gestureConverter = new ReplayGestureConverter(dateProvider);
        this.isTerminating = new AtomicBoolean(false);
        this.recorderConfig = new g(null, this, "", this);
        this.segmentTimestamp = new k(null, this, "segment.timestamp", this);
        this.replayStartTimestamp = new AtomicLong();
        this.screenAtStart = new l(null, this, "replay.screen-at-start", this, "replay.screen-at-start");
        this.currentReplayId = new h(SentryId.f35597i, this, "replay.id", this, "replay.id");
        this.currentSegment = new i(-1, this, "segment.id", this, "segment.id");
        this.replayType = new j(null, this, "replay.type", this, "replay.type");
        this.currentEvents = new Persistable("replay.recording", options, m31241s(), new d());
        this.replayExecutor = LazyJVM.m27662b(new f(scheduledExecutorService));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ CaptureStrategy.c m31224p(BaseCaptureStrategy baseCaptureStrategy, long j10, Date date, SentryId sentryId, int i10, int i11, int i12, SentryReplayEvent.b bVar, ReplayCache3 replayCache3, int i13, String str, List list, LinkedList linkedList, int i14, Object obj) {
        if (obj == null) {
            return baseCaptureStrategy.m31231e(j10, date, sentryId, i10, i11, i12, (i14 & 64) != 0 ? baseCaptureStrategy.m31245w() : bVar, (i14 & 128) != 0 ? baseCaptureStrategy.cache : replayCache3, (i14 & 256) != 0 ? baseCaptureStrategy.m31242t().getFrameRate() : i13, (i14 & 512) != 0 ? baseCaptureStrategy.m31246x() : str, (i14 & 1024) != 0 ? null : list, (i14 & 2048) != 0 ? baseCaptureStrategy.currentEvents : linkedList);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSegmentInternal");
    }

    /* JADX INFO: renamed from: A */
    public void m31225A(SentryId sentryId) {
        Intrinsics3.m34267g(sentryId, "<set-?>");
        this.currentReplayId.mo31252b(this, f34796t[3], sentryId);
    }

    /* JADX INFO: renamed from: B */
    public final void m31226B(ScreenshotRecorderConfig screenshotRecorderConfig) {
        Intrinsics3.m34267g(screenshotRecorderConfig, "<set-?>");
        this.recorderConfig.mo31252b(this, f34796t[0], screenshotRecorderConfig);
    }

    /* JADX INFO: renamed from: C */
    public void m31227C(SentryReplayEvent.b bVar) {
        Intrinsics3.m34267g(bVar, "<set-?>");
        this.replayType.mo31252b(this, f34796t[5], bVar);
    }

    /* JADX INFO: renamed from: D */
    public final void m31228D(String str) {
        this.screenAtStart.mo31252b(this, f34796t[2], str);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: c */
    public void mo31230c() {
        mo31236k(DateUtils2.m31811c());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void close() {
        Executors5.m31420d(m31243u(), this.options);
    }

    /* JADX INFO: renamed from: e */
    public final CaptureStrategy.c m31231e(long duration, Date currentSegmentTimestamp, SentryId replayId, int segmentId, int height, int width, SentryReplayEvent.b replayType, ReplayCache3 cache, int frameRate, String screenAtStart, List<Breadcrumb> breadcrumbs, LinkedList<RRWebEvent> events) {
        Intrinsics3.m34267g(currentSegmentTimestamp, "currentSegmentTimestamp");
        Intrinsics3.m34267g(replayId, "replayId");
        Intrinsics3.m34267g(replayType, "replayType");
        Intrinsics3.m34267g(events, "events");
        return CaptureStrategy.INSTANCE.m31286c(this.hub, this.options, duration, currentSegmentTimestamp, replayId, segmentId, height, width, replayType, cache, frameRate, screenAtStart, breadcrumbs, events);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: f */
    public void mo31232f(MotionEvent event) {
        Intrinsics3.m34267g(event, "event");
        List<RRWebIncrementalSnapshotEvent> listM31316a = this.gestureConverter.m31316a(event, m31242t());
        if (listM31316a != null) {
            synchronized (CaptureStrategy.INSTANCE.m31287e()) {
                MutableCollections.m28640C(this.currentEvents, listM31316a);
                Unit unit = Unit.f31232a;
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: g */
    public void mo31233g(ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        m31226B(recorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: h */
    public void mo31234h(ScreenshotRecorderConfig recorderConfig, int segmentId, SentryId replayId, SentryReplayEvent.b replayType) {
        ReplayCache3 replayCache3;
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        Intrinsics3.m34267g(replayId, "replayId");
        Function2<SentryId, ScreenshotRecorderConfig, ReplayCache3> function2 = this.replayCacheProvider;
        if (function2 == null || (replayCache3 = function2.mo40893invoke(replayId, recorderConfig)) == null) {
            replayCache3 = new ReplayCache3(this.options, replayId, recorderConfig);
        }
        this.cache = replayCache3;
        m31225A(replayId);
        mo31237l(segmentId);
        if (replayType == null) {
            replayType = this instanceof SessionCaptureStrategy ? SentryReplayEvent.b.SESSION : SentryReplayEvent.b.BUFFER;
        }
        m31227C(replayType);
        m31226B(recorderConfig);
        mo31236k(DateUtils2.m31811c());
        this.replayStartTimestamp.set(this.dateProvider.mo30862a());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: i */
    public SentryId mo31235i() {
        return (SentryId) this.currentReplayId.mo4486a(this, f34796t[3]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: k */
    public void mo31236k(Date date) {
        this.segmentTimestamp.mo31252b(this, f34796t[1], date);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: l */
    public void mo31237l(int i10) {
        this.currentSegment.mo31252b(this, f34796t[4], Integer.valueOf(i10));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: m */
    public int mo31238m() {
        return ((Number) this.currentSegment.mo4486a(this, f34796t[4])).intValue();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ReplayCache3 getCache() {
        return this.cache;
    }

    /* JADX INFO: renamed from: r */
    public final LinkedList<RRWebEvent> m31240r() {
        return this.currentEvents;
    }

    /* JADX INFO: renamed from: s */
    public final ScheduledExecutorService m31241s() {
        Object value = this.persistingExecutor.getValue();
        Intrinsics3.m34266f(value, "<get-persistingExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache3 replayCache3 = this.cache;
        if (replayCache3 != null) {
            replayCache3.close();
        }
        mo31237l(-1);
        this.replayStartTimestamp.set(0L);
        mo31236k(null);
        SentryId EMPTY_ID = SentryId.f35597i;
        Intrinsics3.m34266f(EMPTY_ID, "EMPTY_ID");
        m31225A(EMPTY_ID);
    }

    /* JADX INFO: renamed from: t */
    public final ScreenshotRecorderConfig m31242t() {
        return (ScreenshotRecorderConfig) this.recorderConfig.mo4486a(this, f34796t[0]);
    }

    /* JADX INFO: renamed from: u */
    public final ScheduledExecutorService m31243u() {
        Object value = this.replayExecutor.getValue();
        Intrinsics3.m34266f(value, "<get-replayExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final AtomicLong getReplayStartTimestamp() {
        return this.replayStartTimestamp;
    }

    /* JADX INFO: renamed from: w */
    public SentryReplayEvent.b m31245w() {
        return (SentryReplayEvent.b) this.replayType.mo4486a(this, f34796t[5]);
    }

    /* JADX INFO: renamed from: x */
    public final String m31246x() {
        return (String) this.screenAtStart.mo4486a(this, f34796t[2]);
    }

    /* JADX INFO: renamed from: y */
    public Date m31247y() {
        return (Date) this.segmentTimestamp.mo4486a(this, f34796t[1]);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final AtomicBoolean getIsTerminating() {
        return this.isTerminating;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /* JADX INFO: renamed from: a */
    public void mo31229a() {
    }
}
