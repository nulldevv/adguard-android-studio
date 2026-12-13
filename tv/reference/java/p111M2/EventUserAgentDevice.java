package p111M2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.o, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgentDevice.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m19802d2 = {"LM2/o;", "La3/b;", "", "brand", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "b", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventUserAgentDevice implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String brand;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String model;

    /* JADX INFO: renamed from: M2.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgentDevice.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LM2/o$a;", "La3/a;", "LM2/o;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LM2/o;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgentDevice> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgentDevice mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("brand");
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            String strMo10221o2 = view.mo10221o("model");
            return new EventUserAgentDevice(strMo10221o, strMo10221o2 != null ? strMo10221o2 : "");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventUserAgentDevice(String brand, String model) {
        Intrinsics.m19859f(brand, "brand");
        Intrinsics.m19859f(model, "model");
        this.brand = brand;
        this.model = model;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("brand", this.brand);
        view.mo10236b("model", this.model);
    }
}
