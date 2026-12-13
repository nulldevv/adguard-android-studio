package io.sentry.android.replay.gestures;

import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.RRWebInteractionMoveEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.gestures.b, reason: use source file name */
/* JADX INFO: compiled from: ReplayGestureConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eRP\u0010\u0017\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00130\u000fj\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001f"}, m34209d2 = {"Lio/sentry/android/replay/gestures/b;", "", "Lio/sentry/transport/p;", "dateProvider", "<init>", "(Lio/sentry/transport/p;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "Lio/sentry/android/replay/s;", "recorderConfig", "", "Lio/sentry/rrweb/d;", "a", "(Landroid/view/MotionEvent;Lio/sentry/android/replay/s;)Ljava/util/List;", "Lio/sentry/transport/p;", "Ljava/util/LinkedHashMap;", "", "Ljava/util/ArrayList;", "Lio/sentry/rrweb/f$b;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "b", "Ljava/util/LinkedHashMap;", "currentPositions", "", "c", "J", "touchMoveBaseline", DateTokenConverter.CONVERTER_KEY, "lastCapturedMoveEvent", "e", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ReplayGestureConverter {

    /* JADX INFO: renamed from: f */
    public static final int f34947f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LinkedHashMap<Integer, ArrayList<RRWebInteractionMoveEvent.b>> currentPositions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long touchMoveBaseline;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long lastCapturedMoveEvent;

    public ReplayGestureConverter(ICurrentDateProvider dateProvider) {
        Intrinsics3.m34267g(dateProvider, "dateProvider");
        this.dateProvider = dateProvider;
        this.currentPositions = new LinkedHashMap<>(10);
    }

    /* JADX INFO: renamed from: a */
    public final List<RRWebIncrementalSnapshotEvent> m31316a(MotionEvent event, ScreenshotRecorderConfig recorderConfig) {
        Intrinsics3.m34267g(event, "event");
        Intrinsics3.m34267g(recorderConfig, "recorderConfig");
        int actionMasked = event.getActionMasked();
        int i10 = 0;
        if (actionMasked != 0) {
            boolean z9 = true;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    long jMo30862a = this.dateProvider.mo30862a();
                    long j10 = this.lastCapturedMoveEvent;
                    if (j10 != 0 && j10 + ((long) 50) > jMo30862a) {
                        return null;
                    }
                    this.lastCapturedMoveEvent = jMo30862a;
                    Set<Integer> setKeySet = this.currentPositions.keySet();
                    Intrinsics3.m34266f(setKeySet, "currentPositions.keys");
                    for (Integer pId : setKeySet) {
                        Intrinsics3.m34266f(pId, "pId");
                        int iFindPointerIndex = event.findPointerIndex(pId.intValue());
                        if (iFindPointerIndex != -1) {
                            if (this.touchMoveBaseline == 0) {
                                this.touchMoveBaseline = jMo30862a;
                            }
                            ArrayList<RRWebInteractionMoveEvent.b> arrayList = this.currentPositions.get(pId);
                            Intrinsics3.m34264d(arrayList);
                            RRWebInteractionMoveEvent.b bVar = new RRWebInteractionMoveEvent.b();
                            bVar.m32439i(event.getX(iFindPointerIndex) * recorderConfig.getScaleFactorX());
                            bVar.m32440j(event.getY(iFindPointerIndex) * recorderConfig.getScaleFactorY());
                            bVar.m32436f(i10);
                            bVar.m32437g(jMo30862a - this.touchMoveBaseline);
                            arrayList.add(bVar);
                        }
                        i10 = 0;
                    }
                    long j11 = jMo30862a - this.touchMoveBaseline;
                    if (j11 <= 500) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry<Integer, ArrayList<RRWebInteractionMoveEvent.b>> entry : this.currentPositions.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        ArrayList<RRWebInteractionMoveEvent.b> value = entry.getValue();
                        if (value.isEmpty() ^ z9) {
                            RRWebInteractionMoveEvent rRWebInteractionMoveEvent = new RRWebInteractionMoveEvent();
                            rRWebInteractionMoveEvent.m32396f(jMo30862a);
                            ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(value, 10));
                            for (RRWebInteractionMoveEvent.b bVar2 : value) {
                                bVar2.m32437g(bVar2.m32435e() - j11);
                                arrayList3.add(bVar2);
                                jMo30862a = jMo30862a;
                            }
                            rRWebInteractionMoveEvent.m32427n(arrayList3);
                            rRWebInteractionMoveEvent.m32426m(iIntValue);
                            arrayList2.add(rRWebInteractionMoveEvent);
                            ArrayList<RRWebInteractionMoveEvent.b> arrayList4 = this.currentPositions.get(Integer.valueOf(iIntValue));
                            Intrinsics3.m34264d(arrayList4);
                            arrayList4.clear();
                            z9 = true;
                        }
                    }
                    this.touchMoveBaseline = 0L;
                    return arrayList2;
                }
                if (actionMasked == 3) {
                    this.currentPositions.clear();
                    RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
                    rRWebInteractionEvent.m32396f(this.dateProvider.mo30862a());
                    rRWebInteractionEvent.m32417u(event.getX() * recorderConfig.getScaleFactorX());
                    rRWebInteractionEvent.m32418v(event.getY() * recorderConfig.getScaleFactorY());
                    rRWebInteractionEvent.m32413q(0);
                    rRWebInteractionEvent.m32415s(0);
                    rRWebInteractionEvent.m32414r(RRWebInteractionEvent.b.TouchCancel);
                    return CollectionsJVM.m28616e(rRWebInteractionEvent);
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return null;
                    }
                }
            }
            int pointerId = event.getPointerId(event.getActionIndex());
            int iFindPointerIndex2 = event.findPointerIndex(pointerId);
            if (iFindPointerIndex2 == -1) {
                return null;
            }
            this.currentPositions.remove(Integer.valueOf(pointerId));
            RRWebInteractionEvent rRWebInteractionEvent2 = new RRWebInteractionEvent();
            rRWebInteractionEvent2.m32396f(this.dateProvider.mo30862a());
            rRWebInteractionEvent2.m32417u(event.getX(iFindPointerIndex2) * recorderConfig.getScaleFactorX());
            rRWebInteractionEvent2.m32418v(event.getY(iFindPointerIndex2) * recorderConfig.getScaleFactorY());
            rRWebInteractionEvent2.m32413q(0);
            rRWebInteractionEvent2.m32415s(pointerId);
            rRWebInteractionEvent2.m32414r(RRWebInteractionEvent.b.TouchEnd);
            return CollectionsJVM.m28616e(rRWebInteractionEvent2);
        }
        int pointerId2 = event.getPointerId(event.getActionIndex());
        int iFindPointerIndex3 = event.findPointerIndex(pointerId2);
        if (iFindPointerIndex3 == -1) {
            return null;
        }
        this.currentPositions.put(Integer.valueOf(pointerId2), new ArrayList<>());
        RRWebInteractionEvent rRWebInteractionEvent3 = new RRWebInteractionEvent();
        rRWebInteractionEvent3.m32396f(this.dateProvider.mo30862a());
        rRWebInteractionEvent3.m32417u(event.getX(iFindPointerIndex3) * recorderConfig.getScaleFactorX());
        rRWebInteractionEvent3.m32418v(event.getY(iFindPointerIndex3) * recorderConfig.getScaleFactorY());
        rRWebInteractionEvent3.m32413q(0);
        rRWebInteractionEvent3.m32415s(pointerId2);
        rRWebInteractionEvent3.m32414r(RRWebInteractionEvent.b.TouchStart);
        return CollectionsJVM.m28616e(rRWebInteractionEvent3);
    }
}
