package p112L1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.M, reason: use source file name and from toString */
/* JADX INFO: compiled from: UserscriptInfo_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001/BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, m34209d2 = {"LL1/M;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "url", "", "enabled", "sourcePath", "metaPath", "", "lastUpdateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "getName", IntegerTokenConverter.CONVERTER_KEY, "getUrl", "j", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "k", "getSourcePath", "l", "getMetaPath", "m", "Ljava/lang/Long;", "getLastUpdateTime", "()Ljava/lang/Long;", "n", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class UserscriptInfo_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Boolean enabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String sourcePath;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String metaPath;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Long lastUpdateTime;

    /* JADX INFO: renamed from: L1.M$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserscriptInfo_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/M$a;", "LX3/a;", "LL1/M;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/M;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<UserscriptInfo_N93_3707ec4543> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserscriptInfo_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new UserscriptInfo_N93_3707ec4543(view.mo13978p(Action.NAME_ATTRIBUTE), view.mo13978p("url"), view.mo13969g("enabled"), view.mo13978p("sourcePath"), view.mo13978p("metaPath"), view.mo13963a("lastUpdateTime"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UserscriptInfo_N93_3707ec4543(String str, String str2, Boolean bool, String str3, String str4, Long l10) {
        this.name = str;
        this.url = str2;
        this.enabled = bool;
        this.sourcePath = str3;
        this.metaPath = str4;
        this.lastUpdateTime = l10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserscriptInfo_N93_3707ec4543)) {
            return false;
        }
        UserscriptInfo_N93_3707ec4543 userscriptInfo_N93_3707ec4543 = (UserscriptInfo_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.name, userscriptInfo_N93_3707ec4543.name) && Intrinsics3.m34262b(this.url, userscriptInfo_N93_3707ec4543.url) && Intrinsics3.m34262b(this.enabled, userscriptInfo_N93_3707ec4543.enabled) && Intrinsics3.m34262b(this.sourcePath, userscriptInfo_N93_3707ec4543.sourcePath) && Intrinsics3.m34262b(this.metaPath, userscriptInfo_N93_3707ec4543.metaPath) && Intrinsics3.m34262b(this.lastUpdateTime, userscriptInfo_N93_3707ec4543.lastUpdateTime);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.sourcePath;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metaPath;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l10 = this.lastUpdateTime;
        return iHashCode5 + (l10 != null ? l10.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("url", this.url);
        view.mo14007o("enabled", this.enabled);
        view.mo13997e("sourcePath", this.sourcePath);
        view.mo13997e("metaPath", this.metaPath);
        view.mo13998f("lastUpdateTime", this.lastUpdateTime);
    }

    public String toString() {
        return "UserscriptInfo_N93_3707ec4543(name=" + this.name + ", url=" + this.url + ", enabled=" + this.enabled + ", sourcePath=" + this.sourcePath + ", metaPath=" + this.metaPath + ", lastUpdateTime=" + this.lastUpdateTime + ")";
    }
}
