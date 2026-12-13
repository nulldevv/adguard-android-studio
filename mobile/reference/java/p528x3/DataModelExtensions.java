package p528x3;

import p245Y4.LiveData2;
import p332f5.DataModelUiAdapter;
import p495u3.DataModel;
import p495u3.EnsureDataModelDecorator;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.i, reason: use source file name */
/* JADX INFO: compiled from: DataModelExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"", "T", "Lu3/d;", "Lkotlin/Function1;", "initializer", "b", "(Lu3/d;Lkotlin/jvm/functions/Function1;)Lu3/d;", "LY4/a;", "liveData", "Lf5/a;", "a", "(Lu3/d;LY4/a;)Lf5/a;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DataModelExtensions {
    /* JADX INFO: renamed from: a */
    public static final <T> DataModelUiAdapter<T> m39818a(DataModel<T> dataModel, LiveData2<T> liveData) {
        Intrinsics3.m34267g(dataModel, "<this>");
        Intrinsics3.m34267g(liveData, "liveData");
        return new DataModelUiAdapter<>(dataModel, liveData);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> DataModel<T> m39819b(DataModel<T> dataModel, Function1<? super T, ? extends T> initializer) {
        Intrinsics3.m34267g(dataModel, "<this>");
        Intrinsics3.m34267g(initializer, "initializer");
        return new EnsureDataModelDecorator(dataModel, initializer);
    }
}
