package p494y4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: OptionalHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\r\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0013\u0010\u0005¨\u0006\u0016"}, m19802d2 = {"Ly4/b;", "T", "La3/b;", "value", "<init>", "(Ljava/lang/Object;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "c", "()V", "a", "()Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lf3/b;", "view", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/Object;", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class OptionalHolder<T> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public T value;

    /* JADX WARN: Illegal instructions before constructor call */
    public OptionalHolder() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: a */
    public final T m26196a() {
        return this.value;
    }

    /* JADX INFO: renamed from: b */
    public final T m26197b() {
        return this.value;
    }

    /* JADX INFO: renamed from: c */
    public final void m26198c() {
        this.value = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m26199d(T value) {
        this.value = value;
    }

    /* JADX INFO: renamed from: e */
    public final void m26200e(T t9) {
        this.value = t9;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        T t9 = this.value;
        if (t9 == null || !(t9 instanceof JsonSerializable2)) {
            return;
        }
        view.mo10248n("value", (JsonSerializable2) t9);
    }

    public String toString() {
        return "OptionalHolder(value=" + this.value + ")";
    }

    public OptionalHolder(T t9) {
        this.value = t9;
    }

    public /* synthetic */ OptionalHolder(Object obj, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : obj);
    }
}
