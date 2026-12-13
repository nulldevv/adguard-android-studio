package p409m5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.f, reason: use source file name */
/* JADX INFO: compiled from: GridLine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n\"\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lm5/f;", "", "Lm5/e;", "startPoint", "endPoint", "<init>", "(Lm5/e;Lm5/e;)V", "a", "Lm5/e;", "b", "()Lm5/e;", "setStartPoint", "(Lm5/e;)V", "setEndPoint", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GridLine {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Points2 startPoint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Points2 endPoint;

    public GridLine(Points2 startPoint, Points2 endPoint) {
        Intrinsics3.m34267g(startPoint, "startPoint");
        Intrinsics3.m34267g(endPoint, "endPoint");
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Points2 getEndPoint() {
        return this.endPoint;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Points2 getStartPoint() {
        return this.startPoint;
    }
}
