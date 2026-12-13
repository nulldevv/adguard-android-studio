package kotlinx.datetime.descriptors;

import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Lkotlinx/serialization/SealedClassSerializer;", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class DateBasedDateTimeUnitSerializer$impl$2 extends Lambda implements InterfaceC0107a<SealedClassSerializer<DateTimeUnit.DateBased>> {
    public static final DateBasedDateTimeUnitSerializer$impl$2 INSTANCE = new DateBasedDateTimeUnitSerializer$impl$2();

    public DateBasedDateTimeUnitSerializer$impl$2() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final SealedClassSerializer<DateTimeUnit.DateBased> invoke() {
        return new SealedClassSerializer<>("kotlinx.datetime.DateTimeUnit.DateBased", Reflection.m19809b(DateTimeUnit.DateBased.class), new KClass[]{Reflection.m19809b(DateTimeUnit.DayBased.class), Reflection.m19809b(DateTimeUnit.MonthBased.class)}, new KSerializer[]{DayBasedDateTimeUnitSerializer.INSTANCE, MonthBasedDateTimeUnitSerializer.INSTANCE});
    }
}
