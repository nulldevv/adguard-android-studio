package p481x1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: x1.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0018B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005¨\u0006\u001c"}, m19802d2 = {"Lx1/c;", "La3/b;", "T", "value", "<init>", "(La3/b;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "La3/b;", "a", "()La3/b;", "setValue", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class OptionalHolder_N90_53d8b62d<T extends JsonSerializable2> implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public T value;

    /* JADX INFO: renamed from: x1.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0006\"\b\b\u0001\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lx1/c$a;", "", "<init>", "()V", "La3/b;", "T", "La3/a;", "valueDeserializer", "Lx1/c;", "a", "(La3/a;)La3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: x1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
        @Metadata(m19801d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"x1/c$a$a", "La3/a;", "Lx1/c;", "Lf3/a;", "view", "b", "(Lf3/a;)Lx1/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7908a implements JsonDeserializable<OptionalHolder_N90_53d8b62d<T>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JsonDeserializable<T> f21351e;

            /* JADX INFO: renamed from: x1.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"La3/b;", "T", "Lf3/a;", "valueView", "a", "(Lf3/a;)La3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7909a extends Lambda implements Function1<DeserializedJsonView, T> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ JsonDeserializable<T> f21352e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7909a(JsonDeserializable<T> jsonDeserializable) {
                    super(1);
                    this.f21352e = jsonDeserializable;
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final T invoke(DeserializedJsonView valueView) {
                    Intrinsics.m19859f(valueView, "valueView");
                    return this.f21352e.mo7a(valueView);
                }
            }

            public C7908a(JsonDeserializable<T> jsonDeserializable) {
                this.f21351e = jsonDeserializable;
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public OptionalHolder_N90_53d8b62d<T> mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new OptionalHolder_N90_53d8b62d<>((JsonSerializable2) view.mo10217k("value", new C7909a(this.f21351e)));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final <T extends JsonSerializable2> JsonDeserializable<OptionalHolder_N90_53d8b62d<T>> m25722a(JsonDeserializable<T> valueDeserializer) {
            Intrinsics.m19859f(valueDeserializer, "valueDeserializer");
            return new C7908a(valueDeserializer);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OptionalHolder_N90_53d8b62d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final T m25721a() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OptionalHolder_N90_53d8b62d) && Intrinsics.m19854a(this.value, ((OptionalHolder_N90_53d8b62d) other).value);
    }

    public int hashCode() {
        T t9 = this.value;
        if (t9 == null) {
            return 0;
        }
        return t9.hashCode();
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        T t9 = this.value;
        if (t9 != null) {
            view.mo10248n("value", t9);
        }
    }

    public String toString() {
        return "OptionalHolder_N90_53d8b62d(value=" + this.value + ")";
    }

    public OptionalHolder_N90_53d8b62d(T t9) {
        this.value = t9;
    }

    public /* synthetic */ OptionalHolder_N90_53d8b62d(JsonSerializable2 jsonSerializable2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : jsonSerializable2);
    }
}
