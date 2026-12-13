package p003A2;

import p482x2.DataModel;
import p482x2.EnsureDataModelDecorator;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.i, reason: use source file name */
/* JADX INFO: compiled from: DataModelExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "T", "Lx2/d;", "Lkotlin/Function1;", "initializer", "a", "(Lx2/d;Lkotlin/jvm/functions/Function1;)Lx2/d;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DataModelExtensions {
    /* JADX INFO: renamed from: a */
    public static final <T> DataModel<T> m89a(DataModel<T> dataModel, Function1<? super T, ? extends T> initializer) {
        Intrinsics.m19859f(dataModel, "<this>");
        Intrinsics.m19859f(initializer, "initializer");
        return new EnsureDataModelDecorator(dataModel, initializer);
    }
}
