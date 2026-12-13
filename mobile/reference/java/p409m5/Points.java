package p409m5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.Number;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.a, reason: use source file name */
/* JADX INFO: compiled from: Points.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00028\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lm5/a;", "", "X", "Y", "", "x", "y", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Number;", "()Ljava/lang/Number;", "c", "(Ljava/lang/Number;)V", "b", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class Points<X extends Number, Y extends Number> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public X x;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Y y;

    public Points(X x9, Y y9) {
        Intrinsics3.m34267g(x9, "x");
        Intrinsics3.m34267g(y9, "y");
        this.x = x9;
        this.y = y9;
    }

    /* JADX INFO: renamed from: a */
    public final X m35075a() {
        return this.x;
    }

    /* JADX INFO: renamed from: b */
    public final Y m35076b() {
        return this.y;
    }

    /* JADX INFO: renamed from: c */
    public final void m35077c(X x9) {
        Intrinsics3.m34267g(x9, "<set-?>");
        this.x = x9;
    }

    /* JADX INFO: renamed from: d */
    public final void m35078d(Y y9) {
        Intrinsics3.m34267g(y9, "<set-?>");
        this.y = y9;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.chart.AbstractPoint<*, *>");
        Points points = (Points) other;
        return Intrinsics3.m34262b(this.x, points.x) && Intrinsics3.m34262b(this.y, points.y);
    }

    public int hashCode() {
        return (this.x.hashCode() * 31) + this.y.hashCode();
    }
}
