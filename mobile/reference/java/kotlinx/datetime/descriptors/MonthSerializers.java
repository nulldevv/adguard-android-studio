package kotlinx.datetime.descriptors;

import java.time.Month;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.serializers.MonthSerializer, reason: use source file name */
/* JADX INFO: compiled from: MonthSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003H\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Lkotlinx/datetime/serializers/MonthSerializer;", "Lkotlinx/serialization/KSerializer;", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/time/Month;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Le7/E;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/time/Month;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MonthSerializers implements KSerializer<Month> {
    public static final MonthSerializers INSTANCE = new MonthSerializers();
    private final /* synthetic */ KSerializer<Month> $$delegate_0 = MonthSerializers2.createEnumSerializer("kotlinx.datetime.Month", Month.values());

    private MonthSerializers() {
    }

    public Month deserialize(Decoder decoder) {
        Intrinsics3.m34267g(decoder, "decoder");
        return (Month) this.$$delegate_0.deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        return this.$$delegate_0.getDescriptor();
    }

    public void serialize(Encoder encoder, Month value) {
        Intrinsics3.m34267g(encoder, "encoder");
        Intrinsics3.m34267g(value, "value");
        this.$$delegate_0.serialize(encoder, value);
    }
}
