package kotlinx.datetime.descriptors;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumSerializer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.MonthSerializersKt, reason: use source file name */
/* JADX INFO: compiled from: MonthSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0000¢\u0006\u0002\u0010\b¨\u0006\t"}, m34209d2 = {"createEnumSerializer", "Lkotlinx/serialization/KSerializer;", "E", "", "serialName", "", "values", "", "(Ljava/lang/String;[Ljava/lang/Enum;)Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class MonthSerializers2 {
    public static final <E extends Enum<E>> KSerializer<E> createEnumSerializer(String serialName, E[] values) {
        Intrinsics3.m34267g(serialName, "serialName");
        Intrinsics3.m34267g(values, "values");
        return new EnumSerializer<>(serialName, values);
    }
}
