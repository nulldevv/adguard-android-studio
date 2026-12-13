package kotlinx.datetime.descriptors;

import kotlinx.serialization.SerializationException;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: DateTimeUnitSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m34209d2 = {"throwUnknownIndexException", "", "index", "", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class DateTimeUnitSerializersKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    public static final Void throwUnknownIndexException(int i10) throws SerializationException {
        throw new SerializationException("An unknown field for index " + i10);
    }
}
