package kotlinx.datetime.format;

import kotlinx.datetime.internal.format.FieldSpec3;
import kotlinx.datetime.internal.format.FieldSpec4;
import kotlinx.datetime.internal.format.FieldSpec6;
import kotlinx.datetime.internal.format.FieldSpec7;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u000b\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/OffsetFields;", "", "()V", "minutesOfHour", "Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "Lkotlinx/datetime/format/UtcOffsetFieldContainer;", "getMinutesOfHour", "()Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "secondsOfMinute", "getSecondsOfMinute", "sign", "kotlinx/datetime/format/OffsetFields$sign$1", "Lkotlinx/datetime/format/OffsetFields$sign$1;", "totalHoursAbs", "getTotalHoursAbs", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class OffsetFields {
    public static final OffsetFields INSTANCE = new OffsetFields();
    private static final FieldSpec7<UtcOffsetFieldContainer> minutesOfHour;
    private static final FieldSpec7<UtcOffsetFieldContainer> secondsOfMinute;
    private static final OffsetFields$sign$1 sign;
    private static final FieldSpec7<UtcOffsetFieldContainer> totalHoursAbs;

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.datetime.format.OffsetFields$sign$1, kotlinx.datetime.internal.format.FieldSign] */
    static {
        ?? r10 = new FieldSpec4<UtcOffsetFieldContainer>() { // from class: kotlinx.datetime.format.OffsetFields$sign$1
            private final FieldSpec6<UtcOffsetFieldContainer, Boolean> isNegative = new FieldSpec6<>(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$sign$1$isNegative$1
                @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
                public Object get(Object obj) {
                    return ((UtcOffsetFieldContainer) obj).isNegative();
                }

                @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
                public void set(Object obj, Object obj2) {
                    ((UtcOffsetFieldContainer) obj).setNegative((Boolean) obj2);
                }
            });

            @Override // kotlinx.datetime.internal.format.FieldSpec4
            public FieldSpec3<UtcOffsetFieldContainer, Boolean> isNegative() {
                return this.isNegative;
            }

            @Override // kotlinx.datetime.internal.format.FieldSpec4
            public boolean isZero(UtcOffsetFieldContainer obj) {
                Integer minutesOfHour2;
                Integer secondsOfMinute2;
                Intrinsics3.m34267g(obj, "obj");
                Integer totalHoursAbs2 = obj.getTotalHoursAbs();
                return (totalHoursAbs2 == null || totalHoursAbs2.intValue() == 0) && ((minutesOfHour2 = obj.getMinutesOfHour()) == null || minutesOfHour2.intValue() == 0) && ((secondsOfMinute2 = obj.getSecondsOfMinute()) == null || secondsOfMinute2.intValue() == 0);
            }
        };
        sign = r10;
        totalHoursAbs = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$totalHoursAbs$1
            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
            public Object get(Object obj) {
                return ((UtcOffsetFieldContainer) obj).getTotalHoursAbs();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
            public void set(Object obj, Object obj2) {
                ((UtcOffsetFieldContainer) obj).setTotalHoursAbs((Integer) obj2);
            }
        }), 0, 18, null, 0, r10, 8, null);
        minutesOfHour = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$minutesOfHour$1
            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
            public Object get(Object obj) {
                return ((UtcOffsetFieldContainer) obj).getMinutesOfHour();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
            public void set(Object obj, Object obj2) {
                ((UtcOffsetFieldContainer) obj).setMinutesOfHour((Integer) obj2);
            }
        }), 0, 59, null, 0, r10, 8, null);
        secondsOfMinute = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$secondsOfMinute$1
            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
            public Object get(Object obj) {
                return ((UtcOffsetFieldContainer) obj).getSecondsOfMinute();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
            public void set(Object obj, Object obj2) {
                ((UtcOffsetFieldContainer) obj).setSecondsOfMinute((Integer) obj2);
            }
        }), 0, 59, null, 0, r10, 8, null);
    }

    private OffsetFields() {
    }

    public final FieldSpec7<UtcOffsetFieldContainer> getMinutesOfHour() {
        return minutesOfHour;
    }

    public final FieldSpec7<UtcOffsetFieldContainer> getSecondsOfMinute() {
        return secondsOfMinute;
    }

    public final FieldSpec7<UtcOffsetFieldContainer> getTotalHoursAbs() {
        return totalHoursAbs;
    }
}
