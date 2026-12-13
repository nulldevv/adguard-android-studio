package p026C5;

import java.lang.ref.WeakReference;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: C5.c */
/* JADX INFO: compiled from: WeakHolder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\u0005R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, m34209d2 = {"LC5/c;", "", "T", "value", "<init>", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "Le7/E;", "b", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "weakRef", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C0280c<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public WeakReference<T> weakRef;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0280c() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: a */
    public final T m1369a() {
        return this.weakRef.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m1370b(T value) {
        this.weakRef = new WeakReference<>(value);
    }

    public C0280c(T t10) {
        this.weakRef = new WeakReference<>(t10);
    }

    public /* synthetic */ C0280c(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
