package p013B3;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B3.i */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LB3/i;", "LB3/x;", "LB3/x$a;", "type", "<init>", "(LB3/x$a;)V", "", "toString", "()Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractC0081i extends AbstractC0096x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0081i(AbstractC0096x.a type) {
        super(type, 0, 2, null);
        Intrinsics.m19859f(type, "type");
    }

    @Override // p013B3.AbstractC0096x
    public String toString() {
        return "ActViewInfo[type=" + getType() + ", topMargin=" + getTopMargin() + "]";
    }
}
