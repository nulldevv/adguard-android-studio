package p209U8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p159P8.CoroutineDispatcher;
import p159P8.Delay;
import p159P8.MainCoroutineDispatcher;
import p323e7.ExceptionsH;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.w, reason: use source file name */
/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"LU8/w;", "LP8/x0;", "LP8/N;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isDispatchNeeded", "(Lj7/g;)Z", "", "parallelism", "LP8/D;", "limitedParallelism", "(I)LP8/D;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "I0", "(Lj7/g;Ljava/lang/Runnable;)Ljava/lang/Void;", "", "toString", "()Ljava/lang/String;", "P0", "()Ljava/lang/Void;", "", "e", "Ljava/lang/Throwable;", "cause", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "errorHint", "N", "()LP8/x0;", "immediate", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class MainDispatchers3 extends MainCoroutineDispatcher implements Delay {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Throwable cause;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String errorHint;

    @Override // p159P8.CoroutineDispatcher
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public Void dispatch(CoroutineContext4 context, Runnable block) {
        m12018P0();
        throw new ExceptionsH();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    /* JADX INFO: renamed from: P0 */
    public final Void m12018P0() {
        String str;
        if (this.cause == null) {
            MainDispatchers2.m12015d();
            throw new ExceptionsH();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.errorHint;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.cause);
    }

    @Override // p159P8.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext4 context) {
        m12018P0();
        throw new ExceptionsH();
    }

    @Override // p159P8.MainCoroutineDispatcher, p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        m12018P0();
        throw new ExceptionsH();
    }

    @Override // p159P8.MainCoroutineDispatcher, p159P8.CoroutineDispatcher
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.cause != null) {
            str = ", cause=" + this.cause;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }

    @Override // p159P8.MainCoroutineDispatcher
    /* JADX INFO: renamed from: N */
    public MainCoroutineDispatcher mo10104N() {
        return this;
    }
}
