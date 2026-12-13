package kotlinx.datetime.format;

import java.util.List;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffsetJvm;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import p016B6.InterfaceC0107a;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "Lm6/n;", "", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class DateTimeFormat4 extends Lambda implements InterfaceC0107a<List<? extends Tuples<? extends String, ? extends CachedFormatStructure<?>>>> {
    public static final DateTimeFormat4 INSTANCE = new DateTimeFormat4();

    public DateTimeFormat4() {
        super(0);
    }

    private static final CachedFormatStructure<?> invoke$unwrap(DateTimeFormat<?> dateTimeFormat) {
        Intrinsics.m19857d(dateTimeFormat, "null cannot be cast to non-null type kotlinx.datetime.format.AbstractDateTimeFormat<*, *>");
        return ((DateTimeFormat2) dateTimeFormat).getActualFormat();
    }

    @Override // p016B6.InterfaceC0107a
    public final List<? extends Tuples<? extends String, ? extends CachedFormatStructure<?>>> invoke() {
        DateTimeComponents.Formats formats = DateTimeComponents.Formats.INSTANCE;
        Tuples tuplesM21624a = Tuples3.m21624a("dateTimeComponents(DateTimeComponents.Formats.RFC_1123)", invoke$unwrap(formats.getRFC_1123()));
        Tuples tuplesM21624a2 = Tuples3.m21624a("dateTimeComponents(DateTimeComponents.Formats.ISO_DATE_TIME_OFFSET)", invoke$unwrap(formats.getISO_DATE_TIME_OFFSET()));
        Tuples tuplesM21624a3 = Tuples3.m21624a("date(LocalDateTime.Formats.ISO)", invoke$unwrap(LocalDateTime.Formats.INSTANCE.getISO()));
        LocalDate.Formats formats2 = LocalDate.Formats.INSTANCE;
        Tuples tuplesM21624a4 = Tuples3.m21624a("date(LocalDate.Formats.ISO)", invoke$unwrap(formats2.getISO()));
        Tuples tuplesM21624a5 = Tuples3.m21624a("date(LocalDate.Formats.ISO_BASIC)", invoke$unwrap(formats2.getISO_BASIC()));
        Tuples tuplesM21624a6 = Tuples3.m21624a("time(LocalTime.Formats.ISO)", invoke$unwrap(LocalTime.Formats.INSTANCE.getISO()));
        UtcOffsetJvm.Formats formats3 = UtcOffsetJvm.Formats.INSTANCE;
        return Collections5.m22328p(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, tuplesM21624a4, tuplesM21624a5, tuplesM21624a6, Tuples3.m21624a("offset(UtcOffset.Formats.ISO)", invoke$unwrap(formats3.getISO())), Tuples3.m21624a("offset(UtcOffset.Formats.ISO_BASIC)", invoke$unwrap(formats3.getISO_BASIC())), Tuples3.m21624a("offset(UtcOffset.Formats.FOUR_DIGITS)", invoke$unwrap(formats3.getFOUR_DIGITS())));
    }
}
