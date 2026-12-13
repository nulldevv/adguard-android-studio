package p310g0;

import p413q3.TimelinePoint;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g0.a, reason: use source file name */
/* JADX INFO: compiled from: BaseTimelineTerminal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 \u00102\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"Lg0/a;", "Lg0/b;", "", "id", "Lq3/n;", "point", "<init>", "(ILq3/n;)V", "a", "I", "getId", "()I", "b", "Lq3/n;", "getPoint", "()Lq3/n;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class BaseTimelineTerminal implements TimelineTerminal {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f13289d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TimelineTerminal.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TimelinePoint point;

    public BaseTimelineTerminal(int i9, TimelinePoint point) {
        Intrinsics.m19859f(point, "point");
        this.id = i9;
        this.point = point;
    }

    @Override // p310g0.TimelineTerminal
    public int getId() {
        return this.id;
    }
}
