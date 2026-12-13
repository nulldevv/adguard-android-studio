package p546z1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z1.s, reason: use source file name and from toString */
/* JADX INFO: compiled from: Webmaster.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0018B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Lz1/s;", "LX3/b;", "", "aid", "", "cid", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Webmaster implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String aid;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer cid;

    /* JADX INFO: renamed from: z1.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Webmaster.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz1/s$a;", "LX3/a;", "Lz1/s;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/s;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Webmaster> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Webmaster mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new Webmaster(view.mo13978p("aid"), view.mo13964b("cid"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Webmaster(String str, Integer num) {
        this.aid = str;
        this.cid = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAid() {
        return this.aid;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getCid() {
        return this.cid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Webmaster)) {
            return false;
        }
        Webmaster webmaster = (Webmaster) other;
        return Intrinsics3.m34262b(this.aid, webmaster.aid) && Intrinsics3.m34262b(this.cid, webmaster.cid);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cid;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        String str = this.aid;
        if (str != null) {
            view.mo13997e("aid", str);
        }
        Integer num = this.cid;
        if (num != null) {
            view.mo14002j("cid", Integer.valueOf(num.intValue()));
        }
    }

    public String toString() {
        return "Webmaster(aid=" + this.aid + ", cid=" + this.cid + ")";
    }
}
