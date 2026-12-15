package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** FieldSpec.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003BA\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00018\u0001X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"},
    d2 = {"Lkotlinx/datetime/internal/format/GenericFieldSpec;", "Target", "Type", "Lkotlinx/datetime/internal/format/AbstractFieldSpec;", "accessor", "Lkotlinx/datetime/internal/format/Accessor;", "name", "", "defaultValue", "sign", "Lkotlinx/datetime/internal/format/FieldSign;", "(Lkotlinx/datetime/internal/format/Accessor;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/datetime/internal/format/FieldSign;)V", "getAccessor", "()Lkotlinx/datetime/internal/format/Accessor;", "getDefaultValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getName", "()Ljava/lang/String;", "getSign", "()Lkotlinx/datetime/internal/format/FieldSign;", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0},
    xi = 48
)
public final class GenericFieldSpec extends AbstractFieldSpec {
    private final Accessor accessor;
    private final Object defaultValue;
    private final String name;
    private final FieldSign sign;

    public GenericFieldSpec(Accessor accessor2, String name2, Object defaultValue, FieldSign sign) {
        p.g(accessor2, "accessor");
        p.g(name2, "name");
        this.accessor = accessor2;
        this.name = name2;
        this.defaultValue = defaultValue;
        this.sign = sign;
    }

    public GenericFieldSpec(Accessor accessor, String text, Object value, FieldSign fieldSign, int number, h value2) {
        this(accessor, ((number & 2) != 0 ? accessor.getName() : text), ((number & 4) != 0 ? null : value), ((number & 8) != 0 ? null : fieldSign));
    }

    public Accessor getAccessor() {
        return this.accessor;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public String getName() {
        return this.name;
    }

    public FieldSign getSign() {
        return this.sign;
    }
}
