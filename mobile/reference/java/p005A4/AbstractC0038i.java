package p005A4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.i */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA4/i;", "LA4/F;", "LA4/F$a;", "type", "<init>", "(LA4/F$a;)V", "", "toString", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC0038i extends AbstractC0029F {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0038i(AbstractC0029F.a type) {
        super(type, 0, 2, null);
        Intrinsics3.m34267g(type, "type");
    }

    @Override // p005A4.AbstractC0029F
    public String toString() {
        return "ActViewInfo[type=" + getType() + ", topMargin=" + getTopMargin() + "]";
    }
}
