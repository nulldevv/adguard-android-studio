package p035D4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p363i3.C8500g;
import p539y4.Dialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D4.q, reason: use source file name */
/* JADX INFO: compiled from: Recycler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\b\u0007\u0018\u0000 \u001b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR*\u0010 \u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001e¨\u0006!"}, m34209d2 = {"LD4/q;", "T", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "Le7/E;", "lambda", "c", "(Lkotlin/jvm/functions/Function2;)V", "Ly4/b;", DateTokenConverter.CONVERTER_KEY, "LD4/p;", "b", "()LD4/p;", "", "a", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "values", "Ljava/lang/Object;", "getSelected", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "selected", "Lkotlin/jvm/functions/Function2;", "binder", "selector", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Recycler3<T> {

    /* JADX INFO: renamed from: f */
    public static final AsyncLoggerDecorator f1099f = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(Recycler3.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<? extends T> values;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T selected;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function2<? super ConstructRTI, ? super T, Unit> binder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function2<? super T, ? super Dialog, Unit> selector;

    /* JADX INFO: renamed from: D4.q$b */
    /* JADX INFO: compiled from: Recycler.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "item", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<ConstructRTI, T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Recycler3<T> f1104e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Recycler3<T> recycler3) {
            super(2);
            this.f1104e = recycler3;
        }

        /* JADX INFO: renamed from: a */
        public final void m1802a(ConstructRTI view, T t10) {
            Intrinsics3.m34267g(view, "view");
            Function2 function2 = this.f1104e.binder;
            Intrinsics3.m34264d(function2);
            function2.mo40893invoke(view, t10);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, Object obj) {
            m1802a(constructRTI, obj);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Recycler2<T> m1797b() {
        try {
            int i10 = C8500g.f33290p;
            List<? extends T> list = this.values;
            Intrinsics3.m34264d(list);
            b bVar = new b(this);
            Function2<? super T, ? super Dialog, Unit> function2 = this.selector;
            Intrinsics3.m34264d(function2);
            return new Recycler2<>(i10, list, bVar, function2, this.selected);
        } catch (Throwable th) {
            f1099f.warn("Failed to create RecyclerConfiguration", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1798c(Function2<? super ConstructRTI, ? super T, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.binder = lambda;
    }

    /* JADX INFO: renamed from: d */
    public final void m1799d(Function2<? super T, ? super Dialog, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.selector = lambda;
    }

    /* JADX INFO: renamed from: e */
    public final void m1800e(T t10) {
        this.selected = t10;
    }

    /* JADX INFO: renamed from: f */
    public final void m1801f(List<? extends T> list) {
        this.values = list;
    }
}
