package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** FieldSpec.kt */
@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002BQ\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\u00a2\u0006\u0002\u0010\rR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001c"},
    d2 = {"Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "Target", "Lkotlinx/datetime/internal/format/AbstractFieldSpec;", "", "accessor", "Lkotlinx/datetime/internal/format/Accessor;", "minValue", "maxValue", "name", "", "defaultValue", "sign", "Lkotlinx/datetime/internal/format/FieldSign;", "(Lkotlinx/datetime/internal/format/Accessor;IILjava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/FieldSign;)V", "getAccessor", "()Lkotlinx/datetime/internal/format/Accessor;", "getDefaultValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "maxDigits", "getMaxDigits", "()I", "getMaxValue", "getMinValue", "getName", "()Ljava/lang/String;", "getSign", "()Lkotlinx/datetime/internal/format/FieldSign;", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0},
    xi = 48
)
public final class UnsignedFieldSpec extends AbstractFieldSpec {
    private final Accessor accessor;
    private final Integer defaultValue;
    private final int maxDigits;
    private final int maxValue;
    private final int minValue;
    private final String name;
    private final FieldSign sign;

    public UnsignedFieldSpec(Accessor accessor2, int minValue, int maxValue, String name2, Integer defaultValue, FieldSign sign) {
        p.g(accessor2, "accessor");
        p.g(name2, "name");
        this.accessor = accessor2;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.name = name2;
        this.defaultValue = defaultValue;
        this.sign = sign;
        byte octet;
        if (maxValue < 10) {
            octet = 1;
        } else if (maxValue < 100) {
            octet = 2;
        } else {
            if (maxValue >= 1000) {
                StringBuilder builder = new StringBuilder();
                builder.append("Max value ");
                builder.append(maxValue);
                builder.append(" is too large");
                throw new IllegalArgumentException(builder.toString());
            }

            octet = 3;
        }

        this.maxDigits = octet;
    }

    public UnsignedFieldSpec(Accessor accessor, int number, int number2, String text, Integer integer, FieldSign fieldSign, int number3, h value) {
        this(accessor, number, number2, ((number3 & 8) != 0 ? accessor.getName() : text), ((number3 & 16) != 0 ? null : integer), ((number3 & 32) != 0 ? null : fieldSign));
    }

    public Accessor getAccessor() {
        return this.accessor;
    }

    public Integer getDefaultValue() {
        return this.defaultValue;
    }

    public final int getMaxDigits() {
        return this.maxDigits;
    }

    public final int getMaxValue() {
        return this.maxValue;
    }

    public final int getMinValue() {
        return this.minValue;
    }

    public String getName() {
        return this.name;
    }

    public FieldSign getSign() {
        return this.sign;
    }
}
