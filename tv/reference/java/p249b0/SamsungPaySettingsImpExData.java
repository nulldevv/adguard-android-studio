package p249b0;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: SamsungPaySettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m19802d2 = {"Lb0/a;", "La3/b;", "", "enableSamsungPayDetection", "<init>", "(Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;)Lb0/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class SamsungPaySettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean enableSamsungPayDetection;

    /* JADX INFO: renamed from: b0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SamsungPaySettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lb0/a$a;", "La3/a;", "Lb0/a;", "<init>", "()V", "c", "()Lb0/a;", "Lf3/a;", "view", "b", "(Lf3/a;)Lb0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SamsungPaySettingsImpExData> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SamsungPaySettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new SamsungPaySettingsImpExData(view.mo10213g(DataKey.DetectSamsungPayEnabled.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final SamsungPaySettingsImpExData m9582c() {
            return new SamsungPaySettingsImpExData(null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SamsungPaySettingsImpExData(Boolean bool) {
        this.enableSamsungPayDetection = bool;
    }

    /* JADX INFO: renamed from: a */
    public final SamsungPaySettingsImpExData m9579a(Boolean enableSamsungPayDetection) {
        return new SamsungPaySettingsImpExData(enableSamsungPayDetection);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getEnableSamsungPayDetection() {
        return this.enableSamsungPayDetection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SamsungPaySettingsImpExData) && Intrinsics.m19854a(this.enableSamsungPayDetection, ((SamsungPaySettingsImpExData) other).enableSamsungPayDetection);
    }

    public int hashCode() {
        Boolean bool = this.enableSamsungPayDetection;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.DetectSamsungPayEnabled.getIdentifier(), this.enableSamsungPayDetection);
    }

    public String toString() {
        return "SamsungPaySettingsImpExData(enableSamsungPayDetection=" + this.enableSamsungPayDetection + ")";
    }
}
