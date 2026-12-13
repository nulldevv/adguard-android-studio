package p376m6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.s, reason: use source file name */
/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\u00060\u0004j\u0002`\u0005B\u001f\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u0012\u0006\u0010\b\u001a\u00028\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00028\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m19802d2 = {"Lm6/s;", "A", "B", "C", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "first", "second", "third", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "()Ljava/lang/Object;", "b", "c", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "j", "f", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class Tuples2<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final A first;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final B second;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final C third;

    public Tuples2(A a9, B b9, C c9) {
        this.first = a9;
        this.second = b9;
        this.third = c9;
    }

    /* JADX INFO: renamed from: a */
    public final A m21618a() {
        return this.first;
    }

    /* JADX INFO: renamed from: b */
    public final B m21619b() {
        return this.second;
    }

    /* JADX INFO: renamed from: c */
    public final C m21620c() {
        return this.third;
    }

    /* JADX INFO: renamed from: d */
    public final A m21621d() {
        return this.first;
    }

    /* JADX INFO: renamed from: e */
    public final B m21622e() {
        return this.second;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tuples2)) {
            return false;
        }
        Tuples2 tuples2 = (Tuples2) other;
        return Intrinsics.m19854a(this.first, tuples2.first) && Intrinsics.m19854a(this.second, tuples2.second) && Intrinsics.m19854a(this.third, tuples2.third);
    }

    /* JADX INFO: renamed from: f */
    public final C m21623f() {
        return this.third;
    }

    public int hashCode() {
        A a9 = this.first;
        int iHashCode = (a9 == null ? 0 : a9.hashCode()) * 31;
        B b9 = this.second;
        int iHashCode2 = (iHashCode + (b9 == null ? 0 : b9.hashCode())) * 31;
        C c9 = this.third;
        return iHashCode2 + (c9 != null ? c9.hashCode() : 0);
    }

    public String toString() {
        return CoreConstants.LEFT_PARENTHESIS_CHAR + this.first + ", " + this.second + ", " + this.third + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
