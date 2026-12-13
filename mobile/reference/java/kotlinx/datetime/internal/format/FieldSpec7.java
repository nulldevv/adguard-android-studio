package kotlinx.datetime.internal.format;

import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.UnsignedFieldSpec, reason: use source file name */
/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002BQ\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\u0010\rR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "Target", "Lkotlinx/datetime/internal/format/AbstractFieldSpec;", "", "accessor", "Lkotlinx/datetime/internal/format/Accessor;", "minValue", "maxValue", Action.NAME_ATTRIBUTE, "", "defaultValue", "sign", "Lkotlinx/datetime/internal/format/FieldSign;", "(Lkotlinx/datetime/internal/format/Accessor;IILjava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/FieldSign;)V", "getAccessor", "()Lkotlinx/datetime/internal/format/Accessor;", "getDefaultValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "maxDigits", "getMaxDigits", "()I", "getMaxValue", "getMinValue", "getName", "()Ljava/lang/String;", "getSign", "()Lkotlinx/datetime/internal/format/FieldSign;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class FieldSpec7<Target> extends FieldSpec2<Target, Integer> {
    private final FieldSpec3<Target, Integer> accessor;
    private final Integer defaultValue;
    private final int maxDigits;
    private final int maxValue;
    private final int minValue;
    private final String name;
    private final FieldSpec4<Target> sign;

    public /* synthetic */ FieldSpec7(FieldSpec3 fieldSpec3, int i10, int i11, String str, Integer num, FieldSpec4 fieldSpec4, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(fieldSpec3, i10, i11, (i12 & 8) != 0 ? fieldSpec3.getName() : str, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : fieldSpec4);
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public FieldSpec3<Target, Integer> getAccessor() {
        return this.accessor;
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

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public String getName() {
        return this.name;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public FieldSpec4<Target> getSign() {
        return this.sign;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public Integer getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FieldSpec7(FieldSpec3<? super Target, Integer> accessor, int i10, int i11, String name, Integer num, FieldSpec4<? super Target> fieldSpec4) {
        int i12;
        Intrinsics3.m34267g(accessor, "accessor");
        Intrinsics3.m34267g(name, "name");
        this.accessor = accessor;
        this.minValue = i10;
        this.maxValue = i11;
        this.name = name;
        this.defaultValue = num;
        this.sign = fieldSpec4;
        if (i11 < 10) {
            i12 = 1;
        } else if (i11 < 100) {
            i12 = 2;
        } else {
            if (i11 >= 1000) {
                throw new IllegalArgumentException("Max value " + i11 + " is too large");
            }
            i12 = 3;
        }
        this.maxDigits = i12;
    }
}
