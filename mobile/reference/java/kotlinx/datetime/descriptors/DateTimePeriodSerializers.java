package kotlinx.datetime.descriptors;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.DateTimePeriod2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.DatePeriodComponentSerializer, reason: use source file name */
/* JADX INFO: compiled from: DateTimePeriodSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lkotlinx/datetime/serializers/DatePeriodComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DatePeriod;", "<init>", "()V", "", "fieldName", "", "value", "Le7/E;", "unexpectedNonzero", "(Ljava/lang/String;J)V", "", "(Ljava/lang/String;I)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DatePeriod;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DatePeriod;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DateTimePeriodSerializers implements KSerializer<DateTimePeriod2> {
    public static final DateTimePeriodSerializers INSTANCE = new DateTimePeriodSerializers();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("kotlinx.datetime.DatePeriod", new SerialDescriptor[0], ClassSerialDescriptorBuilder.INSTANCE);

    private DateTimePeriodSerializers() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public final void unexpectedNonzero(String fieldName, long value) throws SerializationException {
        if (value == 0) {
            return;
        }
        throw new SerializationException("DatePeriod should have non-date components be zero, but got " + value + " in '" + fieldName + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public final void unexpectedNonzero(String fieldName, int value) throws SerializationException {
        unexpectedNonzero(fieldName, value);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public DateTimePeriod2 deserialize(Decoder decoder) throws SerializationException {
        Intrinsics3.m34267g(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int iDecodeIntElement = 0;
        int iDecodeIntElement2 = 0;
        int iDecodeIntElement3 = 0;
        while (true) {
            DateTimePeriodSerializers dateTimePeriodSerializers = INSTANCE;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(dateTimePeriodSerializers.getDescriptor());
            switch (iDecodeElementIndex) {
                case -1:
                    DateTimePeriod2 dateTimePeriod2 = new DateTimePeriod2(iDecodeIntElement, iDecodeIntElement2, iDecodeIntElement3);
                    compositeDecoderBeginStructure.endStructure(descriptor2);
                    return dateTimePeriod2;
                case 0:
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 0);
                    break;
                case 1:
                    iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 1);
                    break;
                case 2:
                    iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 2);
                    break;
                case 3:
                    dateTimePeriodSerializers.unexpectedNonzero("hours", compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 3));
                    break;
                case 4:
                    dateTimePeriodSerializers.unexpectedNonzero("minutes", compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 4));
                    break;
                case 5:
                    dateTimePeriodSerializers.unexpectedNonzero("seconds", compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodSerializers.getDescriptor(), 5));
                    break;
                case 6:
                    dateTimePeriodSerializers.unexpectedNonzero("nanoseconds", compositeDecoderBeginStructure.decodeLongElement(dateTimePeriodSerializers.getDescriptor(), 6));
                    break;
                default:
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
            }
        }
    }

    public void serialize(Encoder encoder, DateTimePeriod2 value) {
        Intrinsics3.m34267g(encoder, "encoder");
        Intrinsics3.m34267g(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        if (value.getYears() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(DateTimePeriodSerializers4.INSTANCE.getDescriptor(), 0, value.getYears());
        }
        if (value.getMonths() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(DateTimePeriodSerializers4.INSTANCE.getDescriptor(), 1, value.getMonths());
        }
        if (value.getDays() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(DateTimePeriodSerializers4.INSTANCE.getDescriptor(), 2, value.getDays());
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
