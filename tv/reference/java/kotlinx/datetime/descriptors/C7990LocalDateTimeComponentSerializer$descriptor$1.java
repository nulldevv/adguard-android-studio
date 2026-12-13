package kotlinx.datetime.descriptors;

import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.ShortSerializer;
import p376m6.Unit;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.LocalDateTimeComponentSerializer$descriptor$1, reason: use source file name and from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: LocalDateTimeSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "Lm6/E;", "invoke", "(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class C7990LocalDateTimeComponentSerializer$descriptor$1 extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {
    public static final C7990LocalDateTimeComponentSerializer$descriptor$1 INSTANCE = new C7990LocalDateTimeComponentSerializer$descriptor$1();

    public C7990LocalDateTimeComponentSerializer$descriptor$1() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        invoke2(classSerialDescriptorBuilder);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.m19859f(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.element("year", IntSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        buildClassSerialDescriptor.element("month", ShortSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        buildClassSerialDescriptor.element("day", ShortSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        buildClassSerialDescriptor.element("hour", ShortSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        buildClassSerialDescriptor.element("minute", ShortSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), false);
        buildClassSerialDescriptor.element("second", ShortSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), true);
        buildClassSerialDescriptor.element("nanosecond", IntSerializer.INSTANCE.getDescriptor(), Collections5.m22325m(), true);
    }
}
