package io.sentry.android.replay.util;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.ReplayRecording;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayCache3;
import io.sentry.rrweb.RRWebEvent;
import java.io.BufferedWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.concurrent.ScheduledExecutorService;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.l, reason: use source file name */
/* JADX INFO: compiled from: Persistable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006\""}, m34209d2 = {"Lio/sentry/android/replay/util/l;", "Ljava/util/LinkedList;", "Lio/sentry/rrweb/b;", "", "propertyName", "Lio/sentry/q2;", "options", "Ljava/util/concurrent/ScheduledExecutorService;", "persistingExecutor", "Lkotlin/Function0;", "Lio/sentry/android/replay/h;", "cacheProvider", "<init>", "(Ljava/lang/String;Lio/sentry/q2;Ljava/util/concurrent/ScheduledExecutorService;Lt7/a;)V", "", "elements", "", "addAll", "(Ljava/util/Collection;)Z", "element", "b", "(Lio/sentry/rrweb/b;)Z", "k", "()Lio/sentry/rrweb/b;", "Le7/E;", "h", "()V", "e", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/q2;", "j", "Ljava/util/concurrent/ScheduledExecutorService;", "Lt7/a;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Persistable extends LinkedList<RRWebEvent> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String propertyName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ScheduledExecutorService persistingExecutor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final InterfaceC10177a<ReplayCache3> cacheProvider;

    public Persistable(String propertyName, SentryOptions options, ScheduledExecutorService persistingExecutor, InterfaceC10177a<ReplayCache3> cacheProvider) {
        Intrinsics3.m34267g(propertyName, "propertyName");
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(persistingExecutor, "persistingExecutor");
        Intrinsics3.m34267g(cacheProvider, "cacheProvider");
        this.propertyName = propertyName;
        this.options = options;
        this.persistingExecutor = persistingExecutor;
        this.cacheProvider = cacheProvider;
    }

    /* JADX INFO: renamed from: j */
    public static final void m31434j(Persistable this$0, ReplayRecording recording, ReplayCache3 cache) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(recording, "$recording");
        Intrinsics3.m34267g(cache, "$cache");
        StringWriter stringWriter = new StringWriter();
        this$0.options.getSerializer().mo30179a(recording, new BufferedWriter(stringWriter));
        cache.m31330s0(this$0.propertyName, stringWriter.toString());
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public boolean addAll(Collection<? extends RRWebEvent> elements) {
        Intrinsics3.m34267g(elements, "elements");
        boolean zAddAll = super.addAll(elements);
        m31440h();
        return zAddAll;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(RRWebEvent element) {
        Intrinsics3.m34267g(element, "element");
        boolean zAdd = super.add(element);
        m31440h();
        return zAdd;
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ boolean m31436c(RRWebEvent rRWebEvent) {
        return super.contains(rRWebEvent);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof RRWebEvent) {
            return m31436c((RRWebEvent) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m31437d() {
        return super.size();
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ int m31438e(RRWebEvent rRWebEvent) {
        return super.indexOf(rRWebEvent);
    }

    /* JADX INFO: renamed from: g */
    public /* bridge */ int m31439g(RRWebEvent rRWebEvent) {
        return super.lastIndexOf(rRWebEvent);
    }

    /* JADX INFO: renamed from: h */
    public final void m31440h() {
        final ReplayCache3 replayCache3Invoke = this.cacheProvider.invoke();
        if (replayCache3Invoke == null) {
            return;
        }
        final ReplayRecording replayRecording = new ReplayRecording();
        replayRecording.m30575b(new ArrayList(this));
        if (this.options.getMainThreadChecker().mo30992a()) {
            this.persistingExecutor.submit(new Runnable() { // from class: io.sentry.android.replay.util.k
                @Override // java.lang.Runnable
                public final void run() {
                    Persistable.m31434j(this.f35043e, replayRecording, replayCache3Invoke);
                }
            });
            return;
        }
        StringWriter stringWriter = new StringWriter();
        this.options.getSerializer().mo30179a(replayRecording, new BufferedWriter(stringWriter));
        replayCache3Invoke.m31330s0(this.propertyName, stringWriter.toString());
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof RRWebEvent) {
            return m31438e((RRWebEvent) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public RRWebEvent remove() {
        RRWebEvent result = (RRWebEvent) super.remove();
        m31440h();
        Intrinsics3.m34266f(result, "result");
        return result;
    }

    /* JADX INFO: renamed from: l */
    public /* bridge */ boolean m31442l(RRWebEvent rRWebEvent) {
        return super.remove(rRWebEvent);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof RRWebEvent) {
            return m31439g((RRWebEvent) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return m31437d();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof RRWebEvent) {
            return m31442l((RRWebEvent) obj);
        }
        return false;
    }
}
