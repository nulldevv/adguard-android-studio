package p250Z;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: IntegrationSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"LZ/a;", "LX3/b;", "", "integrationEnabled", "<init>", "(Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;)LZ/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class IntegrationSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean integrationEnabled;

    /* JADX INFO: renamed from: Z.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntegrationSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LZ/a$a;", "LX3/a;", "LZ/a;", "<init>", "()V", "c", "()LZ/a;", "Lc4/a;", "view", "b", "(Lc4/a;)LZ/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<IntegrationSettingsImpExData> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntegrationSettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new IntegrationSettingsImpExData(view.mo13969g(DataKey.IntegrationEnabled.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final IntegrationSettingsImpExData m13947c() {
            return new IntegrationSettingsImpExData(null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IntegrationSettingsImpExData(Boolean bool) {
        this.integrationEnabled = bool;
    }

    /* JADX INFO: renamed from: a */
    public final IntegrationSettingsImpExData m13944a(Boolean integrationEnabled) {
        return new IntegrationSettingsImpExData(integrationEnabled);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getIntegrationEnabled() {
        return this.integrationEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IntegrationSettingsImpExData) && Intrinsics3.m34262b(this.integrationEnabled, ((IntegrationSettingsImpExData) other).integrationEnabled);
    }

    public int hashCode() {
        Boolean bool = this.integrationEnabled;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.IntegrationEnabled.getIdentifier(), this.integrationEnabled);
    }

    public String toString() {
        return "IntegrationSettingsImpExData(integrationEnabled=" + this.integrationEnabled + ")";
    }
}
