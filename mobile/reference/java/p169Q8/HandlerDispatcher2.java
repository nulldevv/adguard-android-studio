package p169Q8;

import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p159P8.C1771r0;
import p159P8.Delay;
import p159P8.Dispatchers;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q8.c, reason: use source file name */
/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010+\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b)\u0010*¨\u0006,"}, m34209d2 = {"LQ8/c;", "LQ8/d;", "LP8/N;", "Landroid/os/Handler;", "handler", "", Action.NAME_ATTRIBUTE, "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "isDispatchNeeded", "(Lj7/g;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "I0", "e", "Landroid/os/Handler;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "Z", "_immediate", "LQ8/c;", "k", "P0", "()LQ8/c;", "immediate", "kotlinx-coroutines-android"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class HandlerDispatcher2 extends HandlerDispatcher3 implements Delay {
    private volatile HandlerDispatcher2 _immediate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean invokeImmediately;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final HandlerDispatcher2 immediate;

    public HandlerDispatcher2(Handler handler, String str, boolean z9) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z9;
        this._immediate = z9 ? this : null;
        HandlerDispatcher2 handlerDispatcher2 = this._immediate;
        if (handlerDispatcher2 == null) {
            handlerDispatcher2 = new HandlerDispatcher2(handler, str, true);
            this._immediate = handlerDispatcher2;
        }
        this.immediate = handlerDispatcher2;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m10254I0(CoroutineContext4 context, Runnable block) {
        C1771r0.m10017c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Dispatchers.m9887b().dispatch(context, block);
    }

    @Override // p159P8.MainCoroutineDispatcher
    /* JADX INFO: renamed from: P0, reason: from getter and merged with bridge method [inline-methods] */
    public HandlerDispatcher2 mo10104N() {
        return this.immediate;
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        m10254I0(context, block);
    }

    public boolean equals(Object other) {
        return (other instanceof HandlerDispatcher2) && ((HandlerDispatcher2) other).handler == this.handler;
    }

    public int hashCode() {
        return System.identityHashCode(this.handler);
    }

    @Override // p159P8.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext4 context) {
        return (this.invokeImmediately && Intrinsics3.m34262b(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // p159P8.MainCoroutineDispatcher, p159P8.CoroutineDispatcher
    public String toString() {
        String strM10103E0 = m10103E0();
        if (strM10103E0 != null) {
            return strM10103E0;
        }
        String string = this.name;
        if (string == null) {
            string = this.handler.toString();
        }
        if (!this.invokeImmediately) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ HandlerDispatcher2(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public HandlerDispatcher2(Handler handler, String str) {
        this(handler, str, false);
    }
}
