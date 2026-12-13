package p332f5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p245Y4.LiveData2;
import p407m3.Future;
import p495u3.DataModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f5.a, reason: use source file name */
/* JADX INFO: compiled from: DataModelUiAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\r\u001a\u00020\f2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u000f\u001a\u00020\f2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0010\u001a\u00020\f2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0013\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0013\u0010\u000eJ!\u0010\u0014\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lf5/a;", "", "T", "Lu3/d;", "dataModel", "LY4/a;", "liveData", "<init>", "(Lu3/d;LY4/a;)V", "Lkotlin/Function1;", "calculate", "convert", "Le7/E;", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "b", "a", "(Lkotlin/jvm/functions/Function1;)V", "update", "e", DateTokenConverter.CONVERTER_KEY, "Lu3/d;", "LY4/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataModelUiAdapter<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DataModel<T> dataModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LiveData2<T> liveData;

    /* JADX INFO: renamed from: f5.a$a */
    /* JADX INFO: compiled from: DataModelUiAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final a f31881e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: f5.a$b */
    /* JADX INFO: compiled from: DataModelUiAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final b f31882e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    public DataModelUiAdapter(DataModel<T> dataModel, LiveData2<T> liveData) {
        Intrinsics3.m34267g(dataModel, "dataModel");
        Intrinsics3.m34267g(liveData, "liveData");
        this.dataModel = dataModel;
        this.liveData = liveData;
    }

    /* JADX INFO: renamed from: a */
    public final void m28161a(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        m28162b(calculate, a.f31881e);
    }

    /* JADX INFO: renamed from: b */
    public final void m28162b(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends T> convert) {
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        this.liveData.m13808e((T) this.dataModel.mo38317f(calculate, convert).m38326a());
    }

    /* JADX INFO: renamed from: c */
    public final void m28163c(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends T> convert) {
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        this.liveData.m13808e((T) this.dataModel.mo38313b(calculate, convert).m38326a());
    }

    /* JADX INFO: renamed from: d */
    public final void m28164d(Function1<? super T, ? extends T> update) {
        Intrinsics3.m34267g(update, "update");
        m28165e(update, b.f31882e);
    }

    /* JADX INFO: renamed from: e */
    public final void m28165e(Function1<? super T, ? extends T> update, Function1<? super T, ? extends T> convert) {
        Intrinsics3.m34267g(update, "update");
        Intrinsics3.m34267g(convert, "convert");
        Future<R> futureMo38316e = this.dataModel.mo38316e(update, convert);
        if (futureMo38316e == 0) {
            return;
        }
        this.liveData.m13808e((T) futureMo38316e.m35048c());
    }
}
