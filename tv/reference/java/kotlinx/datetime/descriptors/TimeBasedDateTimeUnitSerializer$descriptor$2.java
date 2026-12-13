package kotlinx.datetime.descriptors;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.LongSerializer;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class TimeBasedDateTimeUnitSerializer$descriptor$2 extends Lambda implements InterfaceC0107a<SerialDescriptor> {
    public static final TimeBasedDateTimeUnitSerializer$descriptor$2 INSTANCE = new TimeBasedDateTimeUnitSerializer$descriptor$2();

    /* JADX INFO: renamed from: kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2$1, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "Lm6/E;", "invoke", "(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class ClassSerialDescriptorBuilder extends Lambda implements Function1<kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder, Unit> {
        public static final ClassSerialDescriptorBuilder INSTANCE = new ClassSerialDescriptorBuilder();

        public ClassSerialDescriptorBuilder() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            invoke2(classSerialDescriptorBuilder);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics.m19859f(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            buildClassSerialDescriptor.element("nanoseconds", LongSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        }
    }

    public TimeBasedDateTimeUnitSerializer$descriptor$2() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final SerialDescriptor invoke() {
        return SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.TimeBased", new SerialDescriptor[0], ClassSerialDescriptorBuilder.INSTANCE);
    }
}
