package p082I1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I1.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0018B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005¨\u0006\u001c"}, m34209d2 = {"LI1/c;", "LX3/b;", "T", "value", "<init>", "(LX3/b;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LX3/b;", "a", "()LX3/b;", "setValue", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OptionalHolder_N90_53d8b62d<T extends JsonSerializable2> implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public T value;

    /* JADX INFO: renamed from: I1.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0006\"\b\b\u0001\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI1/c$a;", "", "<init>", "()V", "LX3/b;", "T", "LX3/a;", "valueDeserializer", "LI1/c;", "a", "(LX3/a;)LX3/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: I1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
        @Metadata(m34208d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"I1/c$a$a", "LX3/a;", "LI1/c;", "Lc4/a;", "view", "b", "(Lc4/a;)LI1/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10903a implements JsonDeserializable<OptionalHolder_N90_53d8b62d<T>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JsonDeserializable<T> f3496e;

            /* JADX INFO: renamed from: I1.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OptionalHolder_N90_53d8b62d.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/b;", "T", "Lc4/a;", "valueView", "a", "(Lc4/a;)LX3/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10904a extends Lambda implements Function1<DeserializedJsonView, T> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ JsonDeserializable<T> f3497e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10904a(JsonDeserializable<T> jsonDeserializable) {
                    super(1);
                    this.f3497e = jsonDeserializable;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final T invoke(DeserializedJsonView valueView) {
                    Intrinsics3.m34267g(valueView, "valueView");
                    return this.f3497e.mo0a(valueView);
                }
            }

            public C10903a(JsonDeserializable<T> jsonDeserializable) {
                this.f3496e = jsonDeserializable;
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public OptionalHolder_N90_53d8b62d<T> mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new OptionalHolder_N90_53d8b62d<>((JsonSerializable2) view.mo13973k("value", new C10904a(this.f3496e)));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final <T extends JsonSerializable2> JsonDeserializable<OptionalHolder_N90_53d8b62d<T>> m4647a(JsonDeserializable<T> valueDeserializer) {
            Intrinsics3.m34267g(valueDeserializer, "valueDeserializer");
            return new C10903a(valueDeserializer);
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
    public final T m4646a() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OptionalHolder_N90_53d8b62d) && Intrinsics3.m34262b(this.value, ((OptionalHolder_N90_53d8b62d) other).value);
    }

    public int hashCode() {
        T t10 = this.value;
        if (t10 == null) {
            return 0;
        }
        return t10.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        T t10 = this.value;
        if (t10 != null) {
            view.mo13995c("value", t10);
        }
    }

    public String toString() {
        return "OptionalHolder_N90_53d8b62d(value=" + this.value + ")";
    }

    public OptionalHolder_N90_53d8b62d(T t10) {
        this.value = t10;
    }

    public /* synthetic */ OptionalHolder_N90_53d8b62d(JsonSerializable2 jsonSerializable2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : jsonSerializable2);
    }
}
