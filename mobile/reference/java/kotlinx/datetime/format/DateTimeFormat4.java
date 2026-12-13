package kotlinx.datetime.format;

import java.util.List;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffsetJvm;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "Le7/n;", "", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class DateTimeFormat4 extends Lambda implements InterfaceC10177a<List<? extends Tuples<? extends String, ? extends CachedFormatStructure<?>>>> {
    public static final DateTimeFormat4 INSTANCE = new DateTimeFormat4();

    public DateTimeFormat4() {
        super(0);
    }

    private static final CachedFormatStructure<?> invoke$unwrap(DateTimeFormat<?> dateTimeFormat) {
        Intrinsics3.m34265e(dateTimeFormat, "null cannot be cast to non-null type kotlinx.datetime.format.AbstractDateTimeFormat<*, *>");
        return ((DateTimeFormat2) dateTimeFormat).getActualFormat();
    }

    @Override // p488t7.InterfaceC10177a
    public final List<? extends Tuples<? extends String, ? extends CachedFormatStructure<?>>> invoke() {
        DateTimeComponents.Formats formats = DateTimeComponents.Formats.INSTANCE;
        Tuples tuplesM27680a = Tuples3.m27680a("dateTimeComponents(DateTimeComponents.Formats.RFC_1123)", invoke$unwrap(formats.getRFC_1123()));
        Tuples tuplesM27680a2 = Tuples3.m27680a("dateTimeComponents(DateTimeComponents.Formats.ISO_DATE_TIME_OFFSET)", invoke$unwrap(formats.getISO_DATE_TIME_OFFSET()));
        Tuples tuplesM27680a3 = Tuples3.m27680a("date(LocalDateTime.Formats.ISO)", invoke$unwrap(LocalDateTime.Formats.INSTANCE.getISO()));
        LocalDate.Formats formats2 = LocalDate.Formats.INSTANCE;
        Tuples tuplesM27680a4 = Tuples3.m27680a("date(LocalDate.Formats.ISO)", invoke$unwrap(formats2.getISO()));
        Tuples tuplesM27680a5 = Tuples3.m27680a("date(LocalDate.Formats.ISO_BASIC)", invoke$unwrap(formats2.getISO_BASIC()));
        Tuples tuplesM27680a6 = Tuples3.m27680a("time(LocalTime.Formats.ISO)", invoke$unwrap(LocalTime.Formats.INSTANCE.getISO()));
        UtcOffsetJvm.Formats formats3 = UtcOffsetJvm.Formats.INSTANCE;
        return Collections4.m28627p(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, tuplesM27680a4, tuplesM27680a5, tuplesM27680a6, Tuples3.m27680a("offset(UtcOffset.Formats.ISO)", invoke$unwrap(formats3.getISO())), Tuples3.m27680a("offset(UtcOffset.Formats.ISO_BASIC)", invoke$unwrap(formats3.getISO_BASIC())), Tuples3.m27680a("offset(UtcOffset.Formats.FOUR_DIGITS)", invoke$unwrap(formats3.getFOUR_DIGITS())));
    }
}
