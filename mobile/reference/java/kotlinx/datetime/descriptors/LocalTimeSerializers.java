package kotlinx.datetime.descriptors;

import kotlinx.datetime.LocalTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.LocalTimeComponentSerializer, reason: use source file name */
/* JADX INFO: compiled from: LocalTimeSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lkotlinx/datetime/serializers/LocalTimeComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalTime;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalTime;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Le7/E;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalTime;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalTimeSerializers implements KSerializer<LocalTime> {
    public static final LocalTimeSerializers INSTANCE = new LocalTimeSerializers();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.LocalTime", new SerialDescriptor[0], C11961LocalTimeComponentSerializer$descriptor$1.INSTANCE);

    private LocalTimeSerializers() {
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.MissingFieldException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public LocalTime deserialize(Decoder decoder) throws SerializationException, MissingFieldException {
        Intrinsics3.m34267g(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Short shValueOf = null;
        Short shValueOf2 = null;
        short sDecodeShortElement = 0;
        int iDecodeIntElement = 0;
        while (true) {
            LocalTimeSerializers localTimeSerializers = INSTANCE;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(localTimeSerializers.getDescriptor());
            if (iDecodeElementIndex == -1) {
                if (shValueOf == null) {
                    throw new MissingFieldException("hour", localTimeSerializers.getDescriptor().getSerialName());
                }
                if (shValueOf2 == null) {
                    throw new MissingFieldException("minute", localTimeSerializers.getDescriptor().getSerialName());
                }
                LocalTime localTime = new LocalTime(shValueOf.shortValue(), shValueOf2.shortValue(), sDecodeShortElement, iDecodeIntElement);
                compositeDecoderBeginStructure.endStructure(descriptor2);
                return localTime;
            }
            if (iDecodeElementIndex == 0) {
                shValueOf = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localTimeSerializers.getDescriptor(), 0));
            } else if (iDecodeElementIndex == 1) {
                shValueOf2 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localTimeSerializers.getDescriptor(), 1));
            } else if (iDecodeElementIndex == 2) {
                sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(localTimeSerializers.getDescriptor(), 2);
            } else {
                if (iDecodeElementIndex != 3) {
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
                }
                iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(localTimeSerializers.getDescriptor(), 3);
            }
        }
    }

    public void serialize(Encoder encoder, LocalTime value) {
        Intrinsics3.m34267g(encoder, "encoder");
        Intrinsics3.m34267g(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        LocalTimeSerializers localTimeSerializers = INSTANCE;
        compositeEncoderBeginStructure.encodeShortElement(localTimeSerializers.getDescriptor(), 0, (short) value.getHour());
        compositeEncoderBeginStructure.encodeShortElement(localTimeSerializers.getDescriptor(), 1, (short) value.getMinute());
        if (value.getSecond() != 0 || value.getNanosecond() != 0) {
            compositeEncoderBeginStructure.encodeShortElement(localTimeSerializers.getDescriptor(), 2, (short) value.getSecond());
            if (value.getNanosecond() != 0) {
                compositeEncoderBeginStructure.encodeIntElement(localTimeSerializers.getDescriptor(), 3, value.getNanosecond());
            }
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
