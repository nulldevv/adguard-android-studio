package kotlinx.datetime.format;

import kotlin.jvm.internal.v;
import kotlinx.datetime.internal.DecimalFraction;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$fractionOfSecond$1 extends v {
    public static final TimeFields$fractionOfSecond$1 INSTANCE = new TimeFields$fractionOfSecond$1();

    public TimeFields$fractionOfSecond$1() {
        super(TimeFieldContainer.class, "fractionOfSecond", "getFractionOfSecond()Lkotlinx/datetime/internal/DecimalFraction;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getFractionOfSecond();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setFractionOfSecond((DecimalFraction)value2);
    }
}
