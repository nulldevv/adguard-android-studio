package p117N;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: AutomationSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\rB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010¨\u0006 "}, m19802d2 = {"LN/a;", "La3/b;", "", "automationEnabled", "", "automationPinCode", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/String;)LN/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "c", "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class AutomationSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean automationEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String automationPinCode;

    /* JADX INFO: renamed from: N.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AutomationSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LN/a$a;", "La3/a;", "LN/a;", "<init>", "()V", "c", "()LN/a;", "Lf3/a;", "view", "b", "(Lf3/a;)LN/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<AutomationSettingsImpExData> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AutomationSettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new AutomationSettingsImpExData(view.mo10213g(DataKey.AutomationEnabled.getIdentifier()), view.mo10221o(DataKey.AutomationPinCode.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final AutomationSettingsImpExData m4266c() {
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
    public final AutomationSettingsImpExData m4262a(Boolean automationEnabled, String automationPinCode) {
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
        return Intrinsics.m19854a(this.automationEnabled, automationSettingsImpExData.automationEnabled) && Intrinsics.m19854a(this.automationPinCode, automationSettingsImpExData.automationPinCode);
    }

    public int hashCode() {
        Boolean bool = this.automationEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.automationPinCode;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.AutomationEnabled.getIdentifier(), this.automationEnabled);
        view.mo10236b(DataKey.AutomationPinCode.getIdentifier(), this.automationPinCode);
    }

    public String toString() {
        return "AutomationSettingsImpExData(automationEnabled=" + this.automationEnabled + ", automationPinCode=" + this.automationPinCode + ")";
    }
}
