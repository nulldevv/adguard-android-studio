package p086I5;

import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I5.d, reason: use source file name */
/* JADX INFO: compiled from: ShellResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u001b\t\u0017B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\t\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m34209d2 = {"LI5/d;", "T", "Ljava/util/concurrent/Future;", "output", "LI5/d$c;", "listener", "<init>", "(Ljava/lang/Object;LI5/d$c;)V", "", "b", "cancel", "(Z)Z", "isCancelled", "()Z", "isDone", "get", "()Ljava/lang/Object;", "", "l", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "Le7/E;", "c", "()V", "", "result", "a", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "LI5/d$c;", "j", "Z", "canceled", "k", "done", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ShellResult<T> implements Future<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final T output;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final c listener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile boolean canceled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public volatile boolean done;

    /* JADX INFO: renamed from: I5.d$a */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LI5/d$a;", "LI5/d;", "Ljava/nio/CharBuffer;", "output", "<init>", "(Ljava/nio/CharBuffer;)V", "", "result", "Le7/E;", "a", "(Ljava/lang/String;)V", "c", "()V", "", "l", "I", "read", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ShellResult<CharBuffer> {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public int read;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CharBuffer output) {
            super(output, null);
            Intrinsics3.m34267g(output, "output");
        }

        @Override // p086I5.ShellResult
        /* JADX INFO: renamed from: a */
        public void mo6361a(String result) {
            Intrinsics3.m34267g(result, "result");
            if (isCancelled()) {
                return;
            }
            if (this.read + result.length() <= m6362b().length()) {
                m6362b().put(result);
                this.read += result.length();
            } else {
                int length = m6362b().length() - this.read;
                if (length > 0) {
                    CharBuffer charBufferM6362b = m6362b();
                    String strSubstring = result.substring(0, m6362b().length() - this.read);
                    Intrinsics3.m34266f(strSubstring, "substring(...)");
                    charBufferM6362b.put(strSubstring);
                    this.read += length;
                }
                cancel(true);
            }
            super.mo6361a(result);
        }

        @Override // p086I5.ShellResult
        /* JADX INFO: renamed from: c */
        public void mo6363c() {
            m6362b().flip().limit(this.read);
            super.mo6363c();
        }
    }

    /* JADX INFO: renamed from: I5.d$b */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI5/d$b;", "LI5/d;", "", "", "LI5/d$c;", "listener", "<init>", "(LI5/d$c;)V", "result", "Le7/E;", "a", "(Ljava/lang/String;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends ShellResult<List<String>> {
        public b(c cVar) {
            super(new ArrayList(), cVar);
        }

        @Override // p086I5.ShellResult
        /* JADX INFO: renamed from: a */
        public void mo6361a(String result) {
            Intrinsics3.m34267g(result, "result");
            m6362b().add(result);
            super.mo6361a(result);
        }
    }

    /* JADX INFO: renamed from: I5.d$c */
    /* JADX INFO: compiled from: ShellResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI5/d$c;", "", "", "output", "Le7/E;", "a", "(Ljava/lang/String;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo6365a(String output);
    }

    public ShellResult(T t10, c cVar) {
        this.output = t10;
        this.listener = cVar;
    }

    @CallSuper
    /* JADX INFO: renamed from: a */
    public void mo6361a(String result) {
        Intrinsics3.m34267g(result, "result");
        c cVar = this.listener;
        if (cVar != null) {
            cVar.mo6365a(result);
        }
    }

    /* JADX INFO: renamed from: b */
    public final T m6362b() {
        return this.output;
    }

    @CallSuper
    /* JADX INFO: renamed from: c */
    public void mo6363c() {
        synchronized (this) {
            this.done = true;
            notifyAll();
            Unit unit = Unit.f31232a;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean b10) {
        synchronized (this) {
            this.canceled = b10;
            notifyAll();
            Unit unit = Unit.f31232a;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m6364d() {
        while (!isDone() && !isCancelled()) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long l10, TimeUnit timeUnit) {
        Intrinsics3.m34267g(timeUnit, "timeUnit");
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
            m6364d();
            Unit unit = Unit.f31232a;
        }
        return this.output;
    }
}
