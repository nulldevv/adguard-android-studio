package kotlinx.datetime.format;

import p323e7.Lazy5;
import p323e7.LazyJVM;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001b\u0010\u0005\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/format/LocalTimeFormat;", "ISO_TIME$delegate", "Le7/g;", "getISO_TIME", "()Lkotlinx/datetime/format/LocalTimeFormat;", "ISO_TIME", "Lkotlinx/datetime/format/IncompleteLocalTime;", "emptyIncompleteLocalTime", "Lkotlinx/datetime/format/IncompleteLocalTime;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LocalTimeFormatKt {
    private static final Lazy5 ISO_TIME$delegate = LazyJVM.m27662b(LocalTimeFormatKt$ISO_TIME$2.INSTANCE);
    private static final IncompleteLocalTime emptyIncompleteLocalTime = new IncompleteLocalTime(null, null, null, null, null, null, 63, null);

    public static final LocalTimeFormat getISO_TIME() {
        return (LocalTimeFormat) ISO_TIME$delegate.getValue();
    }
}
