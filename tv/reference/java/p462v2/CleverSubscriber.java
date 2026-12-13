package p462v2;

import p376m6.Unit;
import p402p2.Commons5;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v2.a, reason: use source file name */
/* JADX INFO: compiled from: CleverSubscriber.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0000\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u000fB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, m19802d2 = {"Lv2/a;", "T", "Lv2/b;", "Lkotlin/Function1;", "Lm6/E;", "lambda", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "t", "accept", "(Ljava/lang/Object;)V", "m", "Lkotlin/jvm/functions/Function1;", "n", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CleverSubscriber<T> extends Subscriber2<T> {

    /* JADX INFO: renamed from: o */
    public static final Logger2 f21070o = LoggerFactory.f1319a.m1582b(Reflection.m19809b(CleverSubscriber.class));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Function1<? super T, Unit> lambda;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleverSubscriber(Function1<? super T, Unit> lambda) {
        super(lambda);
        Intrinsics.m19859f(lambda, "lambda");
        this.lambda = lambda;
    }

    @Override // p462v2.Subscriber2, p241a6.Consumer2
    public void accept(Object t9) {
        Intrinsics.m19859f(t9, "t");
        Logger2 logger2 = f21070o;
        try {
            if (t9 instanceof Commons5) {
                dispose();
                logger2.debug("The clever subscriber disposed");
            } else {
                this.lambda.invoke(t9);
                logger2.debug("The clever subscriber processed a new data chunk");
            }
        } catch (Throwable th) {
            logger2.error("Error occurred while receiver's lambda disposing", th);
        }
    }
}
