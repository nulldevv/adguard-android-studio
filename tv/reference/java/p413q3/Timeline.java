package p413q3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.m, reason: use source file name */
/* JADX INFO: compiled from: Timeline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bB9\b\u0016\u0012.\u0010\u0006\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\t\"\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lq3/m;", "", "", "Lm6/n;", "Lq3/n;", "Lq3/a;", "entries", "<init>", "(Ljava/util/List;)V", "", "([Lm6/n;)V", "", "id", "c", "(I)Lq3/n;", "fromPointId", "b", "(I)Ljava/util/List;", "a", "Ljava/util/List;", "Lq3/n;", "()Lq3/n;", "newestPoint", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Timeline {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Tuples<TimelinePoint, Adaptation>> entries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TimelinePoint newestPoint;

    /* JADX WARN: Multi-variable type inference failed */
    public Timeline(List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>> entries) {
        Intrinsics.m19859f(entries, "entries");
        this.entries = entries;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(entries, 10));
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((TimelinePoint) ((Tuples) it.next()).m21610c()).getId()));
        }
        if (!Intrinsics.m19854a(arrayList, _Collections.m21907c0(arrayList))) {
            throw new IllegalArgumentException(("Timeline point ids must be unique, got " + arrayList).toString());
        }
        if (Intrinsics.m19854a(arrayList, _Collections.m21892R0(arrayList))) {
            Tuples tuples = (Tuples) _Collections.m21925o0(this.entries);
            this.newestPoint = tuples != null ? (TimelinePoint) tuples.m21610c() : null;
        } else {
            throw new IllegalArgumentException(("Timeline points must be declared newest first, got " + arrayList).toString());
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TimelinePoint getNewestPoint() {
        return this.newestPoint;
    }

    /* JADX INFO: renamed from: b */
    public final List<Tuples<TimelinePoint, Adaptation>> m23395b(int fromPointId) {
        TimelinePoint timelinePoint;
        List<Tuples<TimelinePoint, Adaptation>> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (fromPointId > ((TimelinePoint) ((Tuples) obj).m21610c()).getId()) {
                break;
            }
            arrayList.add(obj);
        }
        Tuples tuples = (Tuples) _Collections.m21936z0(arrayList);
        if (tuples == null || (timelinePoint = (TimelinePoint) tuples.m21610c()) == null || timelinePoint.getId() != fromPointId) {
            return null;
        }
        return _Collections.m21885K0(_Collections.m21911e0(arrayList, 1));
    }

    /* JADX INFO: renamed from: c */
    public final TimelinePoint m23396c(int id) {
        Object next;
        Iterator<T> it = this.entries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TimelinePoint) ((Tuples) next).m21610c()).getId() != id);
        Tuples tuples = (Tuples) next;
        if (tuples != null) {
            return (TimelinePoint) tuples.m21610c();
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Timeline(Tuples<? extends TimelinePoint, ? extends Adaptation>... entries) {
        this((List<? extends Tuples<? extends TimelinePoint, ? extends Adaptation>>) _Arrays.m22214u0(entries));
        Intrinsics.m19859f(entries, "entries");
    }
}
