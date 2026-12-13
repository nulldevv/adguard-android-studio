package p570o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p235X4.ColorStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.s0, reason: use source file name and from toString */
/* JADX INFO: compiled from: RowSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b#\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b\u001e\u0010)R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, m34209d2 = {"Lo2/s0;", "", "", "state", "Lo2/F0;", "summary", "note", "LX4/a;", "colorStrategy", "Lo2/r0;", "snack", "Lo2/n0;", "customContent", "", "version", "<init>", "(Ljava/lang/Boolean;Lo2/F0;Lo2/F0;LX4/a;Lo2/r0;Lo2/n0;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "b", "Lo2/F0;", "f", "()Lo2/F0;", "c", DateTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "Lo2/r0;", "()Lo2/r0;", "Lo2/n0;", "()Lo2/n0;", "g", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class RowSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final SettingText summary;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final SettingText note;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final ColorStrategy colorStrategy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final RowSnack snack;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final RowCustomContent customContent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long version;

    public RowSnapshot() {
        this(null, null, null, null, null, null, 0L, 127, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ColorStrategy getColorStrategy() {
        return this.colorStrategy;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RowCustomContent getCustomContent() {
        return this.customContent;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SettingText getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final RowSnack getSnack() {
        return this.snack;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowSnapshot)) {
            return false;
        }
        RowSnapshot rowSnapshot = (RowSnapshot) other;
        return Intrinsics3.m34262b(this.state, rowSnapshot.state) && Intrinsics3.m34262b(this.summary, rowSnapshot.summary) && Intrinsics3.m34262b(this.note, rowSnapshot.note) && this.colorStrategy == rowSnapshot.colorStrategy && Intrinsics3.m34262b(this.snack, rowSnapshot.snack) && Intrinsics3.m34262b(this.customContent, rowSnapshot.customContent) && this.version == rowSnapshot.version;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SettingText getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        Boolean bool = this.state;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        SettingText settingText = this.summary;
        int iHashCode2 = (iHashCode + (settingText == null ? 0 : settingText.hashCode())) * 31;
        SettingText settingText2 = this.note;
        int iHashCode3 = (iHashCode2 + (settingText2 == null ? 0 : settingText2.hashCode())) * 31;
        ColorStrategy colorStrategy = this.colorStrategy;
        int iHashCode4 = (iHashCode3 + (colorStrategy == null ? 0 : colorStrategy.hashCode())) * 31;
        RowSnack rowSnack = this.snack;
        int iHashCode5 = (iHashCode4 + (rowSnack == null ? 0 : rowSnack.hashCode())) * 31;
        RowCustomContent rowCustomContent = this.customContent;
        return ((iHashCode5 + (rowCustomContent != null ? rowCustomContent.hashCode() : 0)) * 31) + Long.hashCode(this.version);
    }

    public String toString() {
        return "RowSnapshot(state=" + this.state + ", summary=" + this.summary + ", note=" + this.note + ", colorStrategy=" + this.colorStrategy + ", snack=" + this.snack + ", customContent=" + this.customContent + ", version=" + this.version + ")";
    }

    public RowSnapshot(Boolean bool, SettingText settingText, SettingText settingText2, ColorStrategy colorStrategy, RowSnack rowSnack, RowCustomContent rowCustomContent, long j10) {
        this.state = bool;
        this.summary = settingText;
        this.note = settingText2;
        this.colorStrategy = colorStrategy;
        this.snack = rowSnack;
        this.customContent = rowCustomContent;
        this.version = j10;
    }

    public /* synthetic */ RowSnapshot(Boolean bool, SettingText settingText, SettingText settingText2, ColorStrategy colorStrategy, RowSnack rowSnack, RowCustomContent rowCustomContent, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : settingText, (i10 & 4) != 0 ? null : settingText2, (i10 & 8) != 0 ? null : colorStrategy, (i10 & 16) != 0 ? null : rowSnack, (i10 & 32) == 0 ? rowCustomContent : null, (i10 & 64) != 0 ? 0L : j10);
    }
}
