package p170R;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: AutomationSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\rB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010¨\u0006 "}, m34209d2 = {"LR/a;", "LX3/b;", "", "automationEnabled", "", "automationPinCode", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/String;)LR/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "c", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class AutomationSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean automationEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String automationPinCode;

    /* JADX INFO: renamed from: R.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AutomationSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LR/a$a;", "LX3/a;", "LR/a;", "<init>", "()V", "c", "()LR/a;", "Lc4/a;", "view", "b", "(Lc4/a;)LR/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<AutomationSettingsImpExData> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AutomationSettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new AutomationSettingsImpExData(view.mo13969g(DataKey.AutomationEnabled.getIdentifier()), view.mo13978p(DataKey.AutomationPinCode.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final AutomationSettingsImpExData m10261c() {
            return new AutomationSettingsImpExData(null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AutomationSettingsImpExData(Boolean bool, String str) {
        this.automationEnabled = bool;
        this.automationPinCode = str;
    }

    /* JADX INFO: renamed from: a */
    public final AutomationSettingsImpExData m10257a(Boolean automationEnabled, String automationPinCode) {
        return new AutomationSettingsImpExData(automationEnabled, automationPinCode);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getAutomationEnabled() {
        return this.automationEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAutomationPinCode() {
        return this.automationPinCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomationSettingsImpExData)) {
            return false;
        }
        AutomationSettingsImpExData automationSettingsImpExData = (AutomationSettingsImpExData) other;
        return Intrinsics3.m34262b(this.automationEnabled, automationSettingsImpExData.automationEnabled) && Intrinsics3.m34262b(this.automationPinCode, automationSettingsImpExData.automationPinCode);
    }

    public int hashCode() {
        Boolean bool = this.automationEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.automationPinCode;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.AutomationEnabled.getIdentifier(), this.automationEnabled);
        view.mo13997e(DataKey.AutomationPinCode.getIdentifier(), this.automationPinCode);
    }

    public String toString() {
        return "AutomationSettingsImpExData(automationEnabled=" + this.automationEnabled + ", automationPinCode=" + this.automationPinCode + ")";
    }
}
