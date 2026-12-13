package p026C5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C5.a, reason: use source file name */
/* JADX INFO: compiled from: Holder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\u0005R\"\u0010\u0003\u001a\u00028\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\u0005¨\u0006\r"}, m34209d2 = {"LC5/a;", "", "T", "value", "<init>", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "Le7/E;", "b", "Ljava/lang/Object;", "getValue", "setValue", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class Holder<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public T value;

    public Holder(T value) {
        Intrinsics3.m34267g(value, "value");
        this.value = value;
    }

    /* JADX INFO: renamed from: a */
    public final T m1361a() {
        return this.value;
    }

    /* JADX INFO: renamed from: b */
    public final void m1362b(T value) {
        Intrinsics3.m34267g(value, "value");
        this.value = value;
    }
}
