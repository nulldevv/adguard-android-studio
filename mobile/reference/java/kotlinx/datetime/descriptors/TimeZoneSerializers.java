package kotlinx.datetime.descriptors;

import kotlinx.datetime.TimeZoneJvm;
import kotlinx.datetime.TimeZoneJvm2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.FixedOffsetTimeZoneSerializer, reason: use source file name */
/* JADX INFO: compiled from: TimeZoneSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lkotlinx/datetime/serializers/FixedOffsetTimeZoneSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/FixedOffsetTimeZone;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/FixedOffsetTimeZone;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Le7/E;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/FixedOffsetTimeZone;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimeZoneSerializers implements KSerializer<TimeZoneJvm> {
    public static final TimeZoneSerializers INSTANCE = new TimeZoneSerializers();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.datetime.FixedOffsetTimeZone", PrimitiveKind.STRING.INSTANCE);

    private TimeZoneSerializers() {
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public TimeZoneJvm deserialize(Decoder decoder) throws Exception {
        Intrinsics3.m34267g(decoder, "decoder");
        TimeZoneJvm2 timeZoneJvm2M34285of = TimeZoneJvm2.INSTANCE.m34285of(decoder.decodeString());
        if (timeZoneJvm2M34285of instanceof TimeZoneJvm) {
            return (TimeZoneJvm) timeZoneJvm2M34285of;
        }
        throw new SerializationException("Timezone identifier '" + timeZoneJvm2M34285of + "' does not correspond to a fixed-offset timezone");
    }

    public void serialize(Encoder encoder, TimeZoneJvm value) {
        Intrinsics3.m34267g(encoder, "encoder");
        Intrinsics3.m34267g(value, "value");
        encoder.encodeString(value.getId());
    }
}
