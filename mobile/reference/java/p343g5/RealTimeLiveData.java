package p343g5;

import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.MutableLiveData;
import androidx.p562lifecycle.Observer;
import p323e7.Unit;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g5.l, reason: use source file name */
/* JADX INFO: compiled from: RealTimeLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lg5/l;", "T", "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "observer", "Le7/E;", "observe", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "removeObserver", "(Landroidx/lifecycle/Observer;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RealTimeLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: g5.l$a */
    /* JADX INFO: compiled from: RealTimeLiveData.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Observer<? super T> f32353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Observer<? super T> observer) {
            super(1);
            this.f32353e = observer;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t10) {
            if (t10 == null) {
                return;
            }
            this.f32353e.onChanged(t10);
        }
    }

    /* JADX INFO: renamed from: g5.l$b */
    /* JADX INFO: compiled from: RealTimeLiveData.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f32354a;

        public b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f32354a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f32354a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f32354a.invoke(obj);
        }
    }

    @Override // androidx.p562lifecycle.LiveData
    public void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics3.m34267g(owner, "owner");
        Intrinsics3.m34267g(observer, "observer");
        setValue(null);
        super.observe(owner, new b(new a(observer)));
    }

    @Override // androidx.p562lifecycle.LiveData
    public void removeObserver(Observer<? super T> observer) {
        Intrinsics3.m34267g(observer, "observer");
        super.removeObserver(observer);
    }
}
