package p310g0;

import p413q3.TimelinePoint;
import p453u3.Zipper;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g0.g, reason: use source file name */
/* JADX INFO: compiled from: TimelineZipTerminal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m19802d2 = {"Lg0/g;", "Lg0/a;", "", "id", "Lq3/n;", "point", "Lu3/j;", "zipper", "<init>", "(ILq3/n;Lu3/j;)V", "e", "Lu3/j;", "f", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class TimelineZipTerminal extends BaseTimelineTerminal {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f13342g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TimelineZipTerminal.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Zipper zipper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineZipTerminal(int i9, TimelinePoint point, Zipper zipper) {
        super(i9, point);
        Intrinsics.m19859f(point, "point");
        Intrinsics.m19859f(zipper, "zipper");
        this.zipper = zipper;
    }
}
