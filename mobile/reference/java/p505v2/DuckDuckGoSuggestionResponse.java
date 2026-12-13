package p505v2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v2.j, reason: use source file name and from toString */
/* JADX INFO: compiled from: DuckDuckGoSuggestionResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lv2/j;", "Lv2/B;", "", "", "suggestions", "<init>", "(Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "a", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DuckDuckGoSuggestionResponse implements SuggestionResponse {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> suggestions;

    /* JADX INFO: renamed from: v2.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DuckDuckGoSuggestionResponse.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lv2/j$a;", "LX3/a;", "Lv2/j;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lv2/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DuckDuckGoSuggestionResponse> {

        /* JADX INFO: renamed from: v2.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DuckDuckGoSuggestionResponse.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11712a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C11712a f41052e = new C11712a();

            /* JADX INFO: renamed from: v2.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DuckDuckGoSuggestionResponse.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "obj", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11713a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C11713a f41053e = new C11713a();

                public C11713a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView obj) {
                    Intrinsics3.m34267g(obj, "obj");
                    return obj.mo13978p("phrase");
                }
            }

            public C11712a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return (String) it.mo13972j(C11713a.f41053e);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DuckDuckGoSuggestionResponse mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            List listMo13970h = view.mo13970h(C11712a.f41052e);
            if (listMo13970h == null || (listM28624m = _Collections.m28211i0(listMo13970h)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new DuckDuckGoSuggestionResponse(listM28624m);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DuckDuckGoSuggestionResponse(List<String> suggestions) {
        Intrinsics3.m34267g(suggestions, "suggestions");
        this.suggestions = suggestions;
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m39201a() {
        return this.suggestions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DuckDuckGoSuggestionResponse) && Intrinsics3.m34262b(this.suggestions, ((DuckDuckGoSuggestionResponse) other).suggestions);
    }

    public int hashCode() {
        return this.suggestions.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
    }

    public String toString() {
        return "DuckDuckGoSuggestionResponse(suggestions=" + this.suggestions + ")";
    }
}
