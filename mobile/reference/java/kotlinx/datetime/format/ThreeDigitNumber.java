package kotlinx.datetime.format;

import androidx.room.RoomDatabase;
import ch.qos.logback.core.CoreConstants;
import p008A7.KProperty2;
import p008A7.KProperty4;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/format/ThreeDigitNumber;", "", "LA7/h;", "", "reference", "<init>", "(LA7/h;)V", "thisRef", "LA7/k;", "property", "getValue", "(Ljava/lang/Object;LA7/k;)Ljava/lang/Integer;", "value", "Le7/E;", "setValue", "(Ljava/lang/Object;LA7/k;Ljava/lang/Integer;)V", "LA7/h;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
final class ThreeDigitNumber {
    private final KProperty2<Integer> reference;

    public ThreeDigitNumber(KProperty2<Integer> reference) {
        Intrinsics3.m34267g(reference, "reference");
        this.reference = reference;
    }

    public final Integer getValue(Object thisRef, KProperty4<?> property) {
        Intrinsics3.m34267g(property, "property");
        return this.reference.get();
    }

    public final void setValue(Object thisRef, KProperty4<?> property, Integer value) {
        Intrinsics3.m34267g(property, "property");
        if (value == null || new PrimitiveRanges2(0, RoomDatabase.MAX_BIND_PARAMETER_CNT).m40787h(value.intValue())) {
            this.reference.set(value);
            return;
        }
        throw new IllegalArgumentException((property.getName() + " must be a three-digit number, got '" + value + CoreConstants.SINGLE_QUOTE_CHAR).toString());
    }
}
