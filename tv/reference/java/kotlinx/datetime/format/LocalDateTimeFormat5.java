package kotlinx.datetime.format;

import p376m6.Lazy5;
import p376m6.LazyJVM;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001b\u0010\u0005\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lkotlinx/datetime/format/LocalDateTimeFormat;", "ISO_DATETIME$delegate", "Lm6/g;", "getISO_DATETIME", "()Lkotlinx/datetime/format/LocalDateTimeFormat;", "ISO_DATETIME", "Lkotlinx/datetime/format/IncompleteLocalDateTime;", "emptyIncompleteLocalDateTime", "Lkotlinx/datetime/format/IncompleteLocalDateTime;", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class LocalDateTimeFormat5 {
    private static final Lazy5 ISO_DATETIME$delegate = LazyJVM.m21605a(LocalDateTimeFormat6.INSTANCE);
    private static final LocalDateTimeFormat4 emptyIncompleteLocalDateTime = new LocalDateTimeFormat4(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    public static final LocalDateTimeFormat getISO_DATETIME() {
        return (LocalDateTimeFormat) ISO_DATETIME$delegate.getValue();
    }
}
