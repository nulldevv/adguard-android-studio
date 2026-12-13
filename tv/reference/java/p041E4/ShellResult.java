package p041E4;

import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.f, reason: use source file name */
/* JADX INFO: compiled from: ShellResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u001b\t\u0017B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\t\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m19802d2 = {"LE4/f;", "T", "Ljava/util/concurrent/Future;", "output", "LE4/f$c;", "listener", "<init>", "(Ljava/lang/Object;LE4/f$c;)V", "", "b", "cancel", "(Z)Z", "isCancelled", "()Z", "isDone", "get", "()Ljava/lang/Object;", "", "l", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "Lm6/E;", "c", "()V", "", "result", "a", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "LE4/f$c;", "j", "Z", "canceled", "k", "done", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class ShellResult<T> implements Future<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final T output;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final c listener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile boolean canceled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public volatile boolean done;

    /* JADX INFO: renamed from: E4.f$a */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LE4/f$a;", "LE4/f;", "Ljava/nio/CharBuffer;", "output", "<init>", "(Ljava/nio/CharBuffer;)V", "", "result", "Lm6/E;", "a", "(Ljava/lang/String;)V", "c", "()V", "", "l", "I", "read", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends ShellResult<CharBuffer> {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public int read;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CharBuffer output) {
            super(output, null);
            Intrinsics.m19859f(output, "output");
        }

        @Override // p041E4.ShellResult
        /* JADX INFO: renamed from: a */
        public void mo1170a(String result) {
            Intrinsics.m19859f(result, "result");
            if (isCancelled()) {
                return;
            }
            if (this.read + result.length() <= m1171b().length()) {
                m1171b().put(result);
                this.read += result.length();
            } else {
                int length = m1171b().length() - this.read;
                if (length > 0) {
                    CharBuffer charBufferM1171b = m1171b();
                    String strSubstring = result.substring(0, m1171b().length() - this.read);
                    Intrinsics.m19858e(strSubstring, "substring(...)");
                    charBufferM1171b.put(strSubstring);
                    this.read += length;
                }
                cancel(true);
            }
            super.mo1170a(result);
        }

        @Override // p041E4.ShellResult
        /* JADX INFO: renamed from: c */
        public void mo1172c() {
            m1171b().flip().limit(this.read);
            super.mo1172c();
        }
    }

    /* JADX INFO: renamed from: E4.f$b */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LE4/f$b;", "LE4/f;", "", "", "LE4/f$c;", "listener", "<init>", "(LE4/f$c;)V", "result", "Lm6/E;", "a", "(Ljava/lang/String;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends ShellResult<List<String>> {
        public b(c cVar) {
            super(new ArrayList(), cVar);
        }

        @Override // p041E4.ShellResult
        /* JADX INFO: renamed from: a */
        public void mo1170a(String result) {
            Intrinsics.m19859f(result, "result");
            m1171b().add(result);
            super.mo1170a(result);
        }
    }

    /* JADX INFO: renamed from: E4.f$c */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"LE4/f$c;", "", "", "output", "Lm6/E;", "a", "(Ljava/lang/String;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo1174a(String output);
    }

    public ShellResult(T t9, c cVar) {
        this.output = t9;
        this.listener = cVar;
    }

    @CallSuper
    /* JADX INFO: renamed from: a */
    public void mo1170a(String result) {
        Intrinsics.m19859f(result, "result");
        c cVar = this.listener;
        if (cVar != null) {
            cVar.mo1174a(result);
        }
    }

    /* JADX INFO: renamed from: b */
    public final T m1171b() {
        return this.output;
    }

    @CallSuper
    /* JADX INFO: renamed from: c */
    public void mo1172c() {
        synchronized (this) {
            this.done = true;
            notifyAll();
            Unit unit = Unit.f18551a;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean b9) {
        synchronized (this) {
            this.canceled = b9;
            notifyAll();
            Unit unit = Unit.f18551a;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m1173d() {
        while (!isDone() && !isCancelled()) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long l9, TimeUnit timeUnit) {
        Intrinsics.m19859f(timeUnit, "timeUnit");
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.canceled;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.done;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        synchronized (this) {
            m1173d();
            Unit unit = Unit.f18551a;
        }
        return this.output;
    }
}
