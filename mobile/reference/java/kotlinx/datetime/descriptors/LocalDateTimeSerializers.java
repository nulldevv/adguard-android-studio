package kotlinx.datetime.descriptors;

import kotlinx.datetime.LocalDateTime;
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

/* JADX INFO: renamed from: kotlinx.datetime.serializers.LocalDateTimeComponentSerializer, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lkotlinx/datetime/serializers/LocalDateTimeComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalDateTime;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalDateTime;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Le7/E;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalDateTime;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalDateTimeSerializers implements KSerializer<LocalDateTime> {
    public static final LocalDateTimeSerializers INSTANCE = new LocalDateTimeSerializers();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.LocalDateTime", new SerialDescriptor[0], C11960LocalDateTimeComponentSerializer$descriptor$1.INSTANCE);

    private LocalDateTimeSerializers() {
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.MissingFieldException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public LocalDateTime deserialize(Decoder decoder) throws SerializationException, MissingFieldException {
        Intrinsics3.m34267g(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Integer numValueOf = null;
        Short shValueOf = null;
        Short shValueOf2 = null;
        Short shValueOf3 = null;
        Short shValueOf4 = null;
        short sDecodeShortElement = 0;
        int iDecodeIntElement = 0;
        while (true) {
            LocalDateTimeSerializers localDateTimeSerializers = INSTANCE;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(localDateTimeSerializers.getDescriptor());
            switch (iDecodeElementIndex) {
                case -1:
                    if (numValueOf == null) {
                        throw new MissingFieldException("year", localDateTimeSerializers.getDescriptor().getSerialName());
                    }
                    if (shValueOf == null) {
                        throw new MissingFieldException("month", localDateTimeSerializers.getDescriptor().getSerialName());
                    }
                    if (shValueOf2 == null) {
                        throw new MissingFieldException("day", localDateTimeSerializers.getDescriptor().getSerialName());
                    }
                    if (shValueOf3 == null) {
                        throw new MissingFieldException("hour", localDateTimeSerializers.getDescriptor().getSerialName());
                    }
                    if (shValueOf4 == null) {
                        throw new MissingFieldException("minute", localDateTimeSerializers.getDescriptor().getSerialName());
                    }
                    LocalDateTime localDateTime = new LocalDateTime(numValueOf.intValue(), shValueOf.shortValue(), shValueOf2.shortValue(), shValueOf3.shortValue(), shValueOf4.shortValue(), sDecodeShortElement, iDecodeIntElement);
                    compositeDecoderBeginStructure.endStructure(descriptor2);
                    return localDateTime;
                case 0:
                    numValueOf = Integer.valueOf(compositeDecoderBeginStructure.decodeIntElement(localDateTimeSerializers.getDescriptor(), 0));
                    break;
                case 1:
                    shValueOf = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeSerializers.getDescriptor(), 1));
                    break;
                case 2:
                    shValueOf2 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeSerializers.getDescriptor(), 2));
                    break;
                case 3:
                    shValueOf3 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeSerializers.getDescriptor(), 3));
                    break;
                case 4:
                    shValueOf4 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeSerializers.getDescriptor(), 4));
                    break;
                case 5:
                    sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(localDateTimeSerializers.getDescriptor(), 5);
                    break;
                case 6:
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(localDateTimeSerializers.getDescriptor(), 6);
                    break;
                default:
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
            }
        }
    }

    public void serialize(Encoder encoder, LocalDateTime value) {
        Intrinsics3.m34267g(encoder, "encoder");
        Intrinsics3.m34267g(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        LocalDateTimeSerializers localDateTimeSerializers = INSTANCE;
        compositeEncoderBeginStructure.encodeIntElement(localDateTimeSerializers.getDescriptor(), 0, value.getYear());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeSerializers.getDescriptor(), 1, (short) value.getMonthNumber());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeSerializers.getDescriptor(), 2, (short) value.getDayOfMonth());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeSerializers.getDescriptor(), 3, (short) value.getHour());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeSerializers.getDescriptor(), 4, (short) value.getMinute());
        if (value.getSecond() != 0 || value.getNanosecond() != 0) {
            compositeEncoderBeginStructure.encodeShortElement(localDateTimeSerializers.getDescriptor(), 5, (short) value.getSecond());
            if (value.getNanosecond() != 0) {
                compositeEncoderBeginStructure.encodeIntElement(localDateTimeSerializers.getDescriptor(), 6, value.getNanosecond());
            }
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
