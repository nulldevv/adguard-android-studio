package kotlinx.datetime.descriptors;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.LongSerializer;
import p323e7.Unit;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class TimeBasedDateTimeUnitSerializer$descriptor$2 extends Lambda implements InterfaceC10177a<SerialDescriptor> {
    public static final TimeBasedDateTimeUnitSerializer$descriptor$2 INSTANCE = new TimeBasedDateTimeUnitSerializer$descriptor$2();

    /* JADX INFO: renamed from: kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2$1, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "Le7/E;", "invoke", "(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class ClassSerialDescriptorBuilder extends Lambda implements Function1<kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder, Unit> {
        public static final ClassSerialDescriptorBuilder INSTANCE = new ClassSerialDescriptorBuilder();

        public ClassSerialDescriptorBuilder() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            invoke2(classSerialDescriptorBuilder);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics3.m34267g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            buildClassSerialDescriptor.element("nanoseconds", LongSerializer.INSTANCE.getDescriptor(), Collections4.m28624m(), false);
        }
    }

    public TimeBasedDateTimeUnitSerializer$descriptor$2() {
        super(0);
    }

    @Override // p488t7.InterfaceC10177a
    public final SerialDescriptor invoke() {
        return SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.TimeBased", new SerialDescriptor[0], ClassSerialDescriptorBuilder.INSTANCE);
    }
}
