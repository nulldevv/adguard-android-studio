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
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.gestures.b, reason: use source file name */
/* JADX INFO: compiled from: ReplayGestureConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eRP\u0010\u0017\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00130\u000fj\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001f"}, m19802d2 = {"Lio/sentry/android/replay/gestures/b;", "", "Lio/sentry/transport/p;", "dateProvider", "<init>", "(Lio/sentry/transport/p;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "Lio/sentry/android/replay/s;", "recorderConfig", "", "Lio/sentry/rrweb/d;", "a", "(Landroid/view/MotionEvent;Lio/sentry/android/replay/s;)Ljava/util/List;", "Lio/sentry/transport/p;", "Ljava/util/LinkedHashMap;", "", "Ljava/util/ArrayList;", "Lio/sentry/rrweb/f$b;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "b", "Ljava/util/LinkedHashMap;", "currentPositions", "", "c", "J", "touchMoveBaseline", DateTokenConverter.CONVERTER_KEY, "lastCapturedMoveEvent", "e", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ReplayGestureConverter {

    /* JADX INFO: renamed from: f */
    public static final int f15095f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ICurrentDateProvider dateProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LinkedHashMap<Integer, ArrayList<RRWebInteractionMoveEvent.b>> currentPositions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long touchMoveBaseline;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long lastCapturedMoveEvent;

    public ReplayGestureConverter(ICurrentDateProvider dateProvider) {
        Intrinsics.m19859f(dateProvider, "dateProvider");
        this.dateProvider = dateProvider;
        this.currentPositions = new LinkedHashMap<>(10);
    }

    /* JADX INFO: renamed from: a */
    public final List<RRWebIncrementalSnapshotEvent> m17136a(MotionEvent event, ScreenshotRecorderConfig recorderConfig) {
        Intrinsics.m19859f(event, "event");
        Intrinsics.m19859f(recorderConfig, "recorderConfig");
        int actionMasked = event.getActionMasked();
        int i9 = 0;
        if (actionMasked != 0) {
            boolean z9 = true;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    long jMo16682a = this.dateProvider.mo16682a();
                    long j9 = this.lastCapturedMoveEvent;
                    if (j9 != 0 && j9 + ((long) 50) > jMo16682a) {
                        return null;
                    }
                    this.lastCapturedMoveEvent = jMo16682a;
                    Set<Integer> setKeySet = this.currentPositions.keySet();
                    Intrinsics.m19858e(setKeySet, "currentPositions.keys");
                    for (Integer pId : setKeySet) {
                        Intrinsics.m19858e(pId, "pId");
                        int iFindPointerIndex = event.findPointerIndex(pId.intValue());
                        if (iFindPointerIndex != -1) {
                            if (this.touchMoveBaseline == 0) {
                                this.touchMoveBaseline = jMo16682a;
                            }
                            ArrayList<RRWebInteractionMoveEvent.b> arrayList = this.currentPositions.get(pId);
                            Intrinsics.m19856c(arrayList);
                            RRWebInteractionMoveEvent.b bVar = new RRWebInteractionMoveEvent.b();
                            bVar.m18259i(event.getX(iFindPointerIndex) * recorderConfig.getScaleFactorX());
                            bVar.m18260j(event.getY(iFindPointerIndex) * recorderConfig.getScaleFactorY());
                            bVar.m18256f(i9);
                            bVar.m18257g(jMo16682a - this.touchMoveBaseline);
                            arrayList.add(bVar);
                        }
                        i9 = 0;
                    }
                    long j10 = jMo16682a - this.touchMoveBaseline;
                    if (j10 <= 500) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry<Integer, ArrayList<RRWebInteractionMoveEvent.b>> entry : this.currentPositions.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        ArrayList<RRWebInteractionMoveEvent.b> value = entry.getValue();
                        if (value.isEmpty() ^ z9) {
                            RRWebInteractionMoveEvent rRWebInteractionMoveEvent = new RRWebInteractionMoveEvent();
                            rRWebInteractionMoveEvent.m18216f(jMo16682a);
                            ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(value, 10));
                            for (RRWebInteractionMoveEvent.b bVar2 : value) {
                                bVar2.m18257g(bVar2.m18255e() - j10);
                                arrayList3.add(bVar2);
                                jMo16682a = jMo16682a;
                            }
                            rRWebInteractionMoveEvent.m18247n(arrayList3);
                            rRWebInteractionMoveEvent.m18246m(iIntValue);
                            arrayList2.add(rRWebInteractionMoveEvent);
                            ArrayList<RRWebInteractionMoveEvent.b> arrayList4 = this.currentPositions.get(Integer.valueOf(iIntValue));
                            Intrinsics.m19856c(arrayList4);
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
                    rRWebInteractionEvent.m18216f(this.dateProvider.mo16682a());
                    rRWebInteractionEvent.m18237u(event.getX() * recorderConfig.getScaleFactorX());
                    rRWebInteractionEvent.m18238v(event.getY() * recorderConfig.getScaleFactorY());
                    rRWebInteractionEvent.m18233q(0);
                    rRWebInteractionEvent.m18235s(0);
                    rRWebInteractionEvent.m18234r(RRWebInteractionEvent.b.TouchCancel);
                    return CollectionsJVM.m22317e(rRWebInteractionEvent);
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
            rRWebInteractionEvent2.m18216f(this.dateProvider.mo16682a());
            rRWebInteractionEvent2.m18237u(event.getX(iFindPointerIndex2) * recorderConfig.getScaleFactorX());
            rRWebInteractionEvent2.m18238v(event.getY(iFindPointerIndex2) * recorderConfig.getScaleFactorY());
            rRWebInteractionEvent2.m18233q(0);
            rRWebInteractionEvent2.m18235s(pointerId);
            rRWebInteractionEvent2.m18234r(RRWebInteractionEvent.b.TouchEnd);
            return CollectionsJVM.m22317e(rRWebInteractionEvent2);
        }
        int pointerId2 = event.getPointerId(event.getActionIndex());
        int iFindPointerIndex3 = event.findPointerIndex(pointerId2);
        if (iFindPointerIndex3 == -1) {
            return null;
        }
        this.currentPositions.put(Integer.valueOf(pointerId2), new ArrayList<>());
        RRWebInteractionEvent rRWebInteractionEvent3 = new RRWebInteractionEvent();
        rRWebInteractionEvent3.m18216f(this.dateProvider.mo16682a());
        rRWebInteractionEvent3.m18237u(event.getX(iFindPointerIndex3) * recorderConfig.getScaleFactorX());
        rRWebInteractionEvent3.m18238v(event.getY(iFindPointerIndex3) * recorderConfig.getScaleFactorY());
        rRWebInteractionEvent3.m18233q(0);
        rRWebInteractionEvent3.m18235s(pointerId2);
        rRWebInteractionEvent3.m18234r(RRWebInteractionEvent.b.TouchStart);
        return CollectionsJVM.m22317e(rRWebInteractionEvent3);
    }
}
