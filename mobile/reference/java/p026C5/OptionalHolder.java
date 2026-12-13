package p026C5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C5.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: OptionalHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\r\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\u0005¨\u0006\u0019"}, m34209d2 = {"LC5/b;", "T", "LX3/b;", "value", "<init>", "(Ljava/lang/Object;)V", "Le7/E;", "e", DateTokenConverter.CONVERTER_KEY, "()V", "a", "()Ljava/lang/Object;", "", "c", "()Z", "", "toString", "()Ljava/lang/String;", "Lc4/b;", "view", "serialize", "(Lc4/b;)V", "Ljava/lang/Object;", "b", "f", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class OptionalHolder<T> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public T value;

    /* JADX WARN: Illegal instructions before constructor call */
    public OptionalHolder() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: a */
    public final T m1363a() {
        return this.value;
    }

    /* JADX INFO: renamed from: b */
    public final T m1364b() {
        return this.value;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1365c() {
        return this.value != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m1366d() {
        this.value = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m1367e(T value) {
        this.value = value;
    }

    /* JADX INFO: renamed from: f */
    public final void m1368f(T t10) {
        this.value = t10;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        T t10 = this.value;
        if (t10 == null || !(t10 instanceof JsonSerializable2)) {
            return;
        }
        view.mo13995c("value", (JsonSerializable2) t10);
    }

    public String toString() {
        return "OptionalHolder(value=" + this.value + ")";
    }

    public OptionalHolder(T t10) {
        this.value = t10;
    }

    public /* synthetic */ OptionalHolder(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
