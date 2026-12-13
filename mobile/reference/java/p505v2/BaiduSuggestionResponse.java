package p505v2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: BaiduSuggestionResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u0019\u001cB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m34209d2 = {"Lv2/a;", "Lv2/B;", "", "Lv2/a$b;", "suggestions", "<init>", "(Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class BaiduSuggestionResponse implements SuggestionResponse {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Suggestion> suggestions;

    /* JADX INFO: renamed from: v2.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BaiduSuggestionResponse.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lv2/a$a;", "LX3/a;", "Lv2/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lv2/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<BaiduSuggestionResponse> {

        /* JADX INFO: renamed from: v2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaiduSuggestionResponse.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lv2/a$b;", "a", "(Lc4/a;)Lv2/a$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11710a extends Lambda implements Function1<DeserializedJsonView, Suggestion> {

            /* JADX INFO: renamed from: e */
            public static final C11710a f41000e = new C11710a();

            public C11710a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Suggestion invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return (Suggestion) it.mo13977o(Suggestion.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaiduSuggestionResponse mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("g", C11710a.f41000e);
            return new BaiduSuggestionResponse(listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: v2.a$b, reason: from toString */
    /* JADX INFO: compiled from: BaiduSuggestionResponse.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0017B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f¨\u0006\u0019"}, m34209d2 = {"Lv2/a$b;", "LX3/b;", "", "suggestion", "<init>", "(Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Suggestion implements JsonSerializable2 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String suggestion;

        /* JADX INFO: renamed from: v2.a$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: BaiduSuggestionResponse.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lv2/a$b$a;", "LX3/a;", "Lv2/a$b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lv2/a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<Suggestion> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Suggestion mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new Suggestion(view.mo13978p("q"));
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Suggestion(String str) {
            this.suggestion = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSuggestion() {
            return this.suggestion;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Suggestion) && Intrinsics3.m34262b(this.suggestion, ((Suggestion) other).suggestion);
        }

        public int hashCode() {
            String str = this.suggestion;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("q", this.suggestion);
        }

        public String toString() {
            return "Suggestion(suggestion=" + this.suggestion + ")";
        }
    }

    public BaiduSuggestionResponse(List<Suggestion> list) {
        this.suggestions = list;
    }

    /* JADX INFO: renamed from: a */
    public final List<Suggestion> m39147a() {
        return this.suggestions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BaiduSuggestionResponse) && Intrinsics3.m34262b(this.suggestions, ((BaiduSuggestionResponse) other).suggestions);
    }

    public int hashCode() {
        List<Suggestion> list = this.suggestions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        List<Suggestion> list = this.suggestions;
        if (list != null) {
            view.mo14008p("g", list);
        }
    }

    public String toString() {
        return "BaiduSuggestionResponse(suggestions=" + this.suggestions + ")";
    }
}
