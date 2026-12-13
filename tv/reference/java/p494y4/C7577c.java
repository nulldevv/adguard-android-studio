package p494y4;

import java.lang.ref.WeakReference;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: y4.c */
/* JADX INFO: compiled from: WeakHolder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\u0005R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, m19802d2 = {"Ly4/c;", "", "T", "value", "<init>", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "Lm6/E;", "b", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "weakRef", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class C7577c<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public WeakReference<T> weakRef;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7577c() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: a */
    public final T m26201a() {
        return this.weakRef.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m26202b(T value) {
        this.weakRef = new WeakReference<>(value);
    }

    public C7577c(T t9) {
        this.weakRef = new WeakReference<>(t9);
    }

    public /* synthetic */ C7577c(Object obj, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : obj);
    }
}
