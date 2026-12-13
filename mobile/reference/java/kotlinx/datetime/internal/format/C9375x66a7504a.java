package kotlinx.datetime.internal.format;

import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Add missing generic type declarations: [T, E] */
/* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 */
/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public /* synthetic */ class C9375x66a7504a<E, T> extends FunctionReferenceImpl implements Function1<T, E> {
    public C9375x66a7504a(Object obj) {
        super(1, obj, FieldSpec3.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final E invoke(T t10) {
        return (E) ((FieldSpec3) this.receiver).getter(t10);
    }
}
