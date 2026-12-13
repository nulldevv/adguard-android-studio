package kotlinx.datetime.internal.format.formatter;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.FormatterStructure, reason: use source file name */
/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u00002\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "T", "", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Formatter3<T> {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.FormatterStructure$DefaultImpls */
    /* JADX INFO: compiled from: Formatter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void format$default(Formatter3 formatter3, Object obj, Appendable appendable, boolean z9, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: format");
            }
            if ((i10 & 4) != 0) {
                z9 = false;
            }
            formatter3.format(obj, appendable, z9);
        }
    }

    void format(T obj, Appendable builder, boolean minusNotRequired);
}
