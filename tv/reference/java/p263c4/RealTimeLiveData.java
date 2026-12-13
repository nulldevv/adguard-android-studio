package p263c4;

import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.MutableLiveData;
import androidx.p516lifecycle.Observer;
import p376m6.Unit;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c4.h, reason: use source file name */
/* JADX INFO: compiled from: RealTimeLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lc4/h;", "T", "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "observer", "Lm6/E;", "observe", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "removeObserver", "(Landroidx/lifecycle/Observer;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RealTimeLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: c4.h$a */
    /* JADX INFO: compiled from: RealTimeLiveData.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Observer<? super T> f8525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Observer<? super T> observer) {
            super(1);
            this.f8525e = observer;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t9) {
            if (t9 == null) {
                return;
            }
            this.f8525e.onChanged(t9);
        }
    }

    /* JADX INFO: renamed from: c4.h$b */
    /* JADX INFO: compiled from: RealTimeLiveData.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f8526a;

        public b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f8526a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f8526a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f8526a.invoke(obj);
        }
    }

    @Override // androidx.p516lifecycle.LiveData
    public void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.m19859f(owner, "owner");
        Intrinsics.m19859f(observer, "observer");
        setValue(null);
        super.observe(owner, new b(new a(observer)));
    }

    @Override // androidx.p516lifecycle.LiveData
    public void removeObserver(Observer<? super T> observer) {
        Intrinsics.m19859f(observer, "observer");
        super.removeObserver(observer);
    }
}
