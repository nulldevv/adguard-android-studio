package p462v2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p222Y5.Disposable;
import p241a6.Consumer2;
import p376m6.Unit;
import p402p2.Commons5;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v2.b, reason: use source file name */
/* JADX INFO: compiled from: Subscriber.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0016\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001\u001aB\u001d\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m19802d2 = {"Lv2/b;", "T", "La6/c;", "", "LY5/b;", "Lkotlin/Function1;", "Lm6/E;", "lambda", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "t", "accept", "(Ljava/lang/Object;)V", "dispose", "()V", "e", "Lkotlin/jvm/functions/Function1;", "", IntegerTokenConverter.CONVERTER_KEY, "Z", "disposed", "value", "j", "LY5/b;", "getDisposableSubscriberPart", "()LY5/b;", "a", "(LY5/b;)V", "disposableSubscriberPart", "k", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Subscriber2<T> implements Consumer2<Object>, Disposable {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f21073l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Subscriber2.class));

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
    public final void m25423a(Disposable disposable) {
        synchronized (this) {
            try {
                if (!this.disposed) {
                    this.disposableSubscriberPart = disposable;
                    Unit unit = Unit.f18551a;
                } else if (disposable != null) {
                    disposable.dispose();
                    Unit unit2 = Unit.f18551a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p241a6.Consumer2
    public void accept(Object t9) {
        Function1<? super T, Unit> function1;
        Intrinsics.m19859f(t9, "t");
        try {
            if ((t9 instanceof Commons5) || (function1 = this.lambda) == null) {
                return;
            }
            function1.invoke(t9);
        } catch (Exception e9) {
            f21073l.error("Error occurred while receiver's lambda disposing", e9);
        }
    }

    @Override // p222Y5.Disposable
    public void dispose() {
        synchronized (this) {
            try {
                this.lambda = null;
                Disposable disposable = this.disposableSubscriberPart;
                if (disposable != null) {
                    disposable.dispose();
                }
                m25423a(null);
                this.disposed = true;
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
