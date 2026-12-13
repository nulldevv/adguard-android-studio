package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractTimeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00060\u0007j\u0002`\b2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LP8/b;", "", "<init>", "()V", "", "a", "()J", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "h", "(Ljava/lang/Runnable;)Ljava/lang/Runnable;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "e", "c", "g", "blocker", "nanos", "b", "(Ljava/lang/Object;J)V", "Ljava/lang/Thread;", "thread", "f", "(Ljava/lang/Thread;)V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractTimeSource {
    /* JADX INFO: renamed from: a */
    public abstract long m9933a();

    /* JADX INFO: renamed from: b */
    public abstract void m9934b(Object blocker, long nanos);

    /* JADX INFO: renamed from: c */
    public abstract void m9935c();

    /* JADX INFO: renamed from: d */
    public abstract void m9936d();

    /* JADX INFO: renamed from: e */
    public abstract void m9937e();

    /* JADX INFO: renamed from: f */
    public abstract void m9938f(Thread thread);

    /* JADX INFO: renamed from: g */
    public abstract void m9939g();

    /* JADX INFO: renamed from: h */
    public abstract Runnable m9940h(Runnable block);
}
