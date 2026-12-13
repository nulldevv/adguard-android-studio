package p109M0;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M0.b, reason: use source file name */
/* JADX INFO: compiled from: PromotionResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m19802d2 = {"LM0/b;", "", "a", "b", "c", "LM0/b$b;", "LM0/b$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PromotionResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f3266e;

    /* JADX INFO: renamed from: M0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PromotionResponse.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LM0/b$a;", "La3/a;", "LM0/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LM0/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PromotionResponse> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f3266e = new Companion();

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PromotionResponse mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new Success(view.mo10221o(Action.NAME_ATTRIBUTE), view.mo10221o("coupon"), view.mo10221o("locale"), view.mo10221o("title"), view.mo10221o("description"), (PromotionCtaResponse) view.mo10222p("cta", PromotionCtaResponse.INSTANCE), view.mo10207a("start_time_millis"), view.mo10207a("end_time_millis"));
        }
    }

    /* JADX INFO: renamed from: M0.b$b */
    /* JADX INFO: compiled from: PromotionResponse.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LM0/b$b;", "LM0/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class b implements PromotionResponse {

        /* JADX INFO: renamed from: b */
        public static final b f3267b = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -350250538;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: renamed from: M0.b$c, reason: from toString */
    /* JADX INFO: compiled from: PromotionResponse.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+¨\u0006."}, m19802d2 = {"LM0/b$c;", "LM0/b;", "", Action.NAME_ATTRIBUTE, "coupon", "locale", "title", "description", "LM0/a;", "cta", "", "startTimeMillis", "endTimeMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM0/a;Ljava/lang/Long;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "a", "c", "getCoupon", DateTokenConverter.CONVERTER_KEY, "getLocale", "e", "getTitle", "f", "getDescription", "g", "LM0/a;", "getCta", "()LM0/a;", "h", "Ljava/lang/Long;", "getStartTimeMillis", "()Ljava/lang/Long;", IntegerTokenConverter.CONVERTER_KEY, "getEndTimeMillis", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Success implements PromotionResponse {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String coupon;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String locale;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final PromotionCtaResponse cta;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final Long startTimeMillis;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final Long endTimeMillis;

        public Success(String str, String str2, String str3, String str4, String str5, PromotionCtaResponse promotionCtaResponse, Long l9, Long l10) {
            this.name = str;
            this.coupon = str2;
            this.locale = str3;
            this.title = str4;
            this.description = str5;
            this.cta = promotionCtaResponse;
            this.startTimeMillis = l9;
            this.endTimeMillis = l10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m19854a(this.name, success.name) && Intrinsics.m19854a(this.coupon, success.coupon) && Intrinsics.m19854a(this.locale, success.locale) && Intrinsics.m19854a(this.title, success.title) && Intrinsics.m19854a(this.description, success.description) && Intrinsics.m19854a(this.cta, success.cta) && Intrinsics.m19854a(this.startTimeMillis, success.startTimeMillis) && Intrinsics.m19854a(this.endTimeMillis, success.endTimeMillis);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.coupon;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.locale;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.description;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            PromotionCtaResponse promotionCtaResponse = this.cta;
            int iHashCode6 = (iHashCode5 + (promotionCtaResponse == null ? 0 : promotionCtaResponse.hashCode())) * 31;
            Long l9 = this.startTimeMillis;
            int iHashCode7 = (iHashCode6 + (l9 == null ? 0 : l9.hashCode())) * 31;
            Long l10 = this.endTimeMillis;
            return iHashCode7 + (l10 != null ? l10.hashCode() : 0);
        }

        public String toString() {
            return "Success(name=" + this.name + ", coupon=" + this.coupon + ", locale=" + this.locale + ", title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ", startTimeMillis=" + this.startTimeMillis + ", endTimeMillis=" + this.endTimeMillis + ")";
        }
    }
}
