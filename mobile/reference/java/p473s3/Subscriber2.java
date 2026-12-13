package p473s3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p167Q6.Disposable;
import p187S6.Consumer2;
import p323e7.Unit;
import p407m3.Commons3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s3.b, reason: use source file name */
/* JADX INFO: compiled from: Subscriber.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0016\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001\u001aB\u001d\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m34209d2 = {"Ls3/b;", "T", "LS6/c;", "", "LQ6/b;", "Lkotlin/Function1;", "Le7/E;", "lambda", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "t", "accept", "(Ljava/lang/Object;)V", "dispose", "()V", "e", "Lkotlin/jvm/functions/Function1;", "", IntegerTokenConverter.CONVERTER_KEY, "Z", "disposed", "value", "j", "LQ6/b;", "getDisposableSubscriberPart", "()LQ6/b;", "a", "(LQ6/b;)V", "disposableSubscriberPart", "k", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class Subscriber2<T> implements Consumer2<Object>, Disposable {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f39757l = LoggerFactory.f756a.m1215b(Reflection.m34216b(Subscriber2.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super T, Unit> lambda;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile Disposable disposableSubscriberPart;

    public Subscriber2(Function1<? super T, Unit> function1) {
        this.lambda = function1;
    }

    /* JADX INFO: renamed from: a */
    public final void m37945a(Disposable disposable) {
        synchronized (this) {
            try {
                if (!this.disposed) {
                    this.disposableSubscriberPart = disposable;
                    Unit unit = Unit.f31232a;
                } else if (disposable != null) {
                    disposable.dispose();
                    Unit unit2 = Unit.f31232a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p187S6.Consumer2
    public void accept(Object t10) {
        Function1<? super T, Unit> function1;
        Intrinsics3.m34267g(t10, "t");
        try {
            if ((t10 instanceof Commons3) || (function1 = this.lambda) == null) {
                return;
            }
            function1.invoke(t10);
        } catch (Exception e10) {
            f39757l.error("Error occurred while receiver's lambda disposing", e10);
        }
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        synchronized (this) {
            try {
                this.lambda = null;
                Disposable disposable = this.disposableSubscriberPart;
                if (disposable != null) {
                    disposable.dispose();
                }
                m37945a(null);
                this.disposed = true;
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
