package p320e4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e4.a, reason: use source file name */
/* JADX INFO: compiled from: DecodedValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001:\u0003\u0006\b\tB\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m34209d2 = {"Le4/a;", "", "V", "R", "<init>", "()V", "a", "()Ljava/lang/Object;", "b", "c", "Le4/a$a;", "Le4/a$b;", "Le4/a$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class DecodedValue<V, R> {

    /* JADX INFO: renamed from: e4.a$a */
    /* JADX INFO: compiled from: DecodedValue.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Le4/a$a;", "Le4/a;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a extends DecodedValue {

        /* JADX INFO: renamed from: a */
        public static final a f31203a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 908417259;
        }

        public String toString() {
            return "Missing";
        }
    }

    /* JADX INFO: renamed from: e4.a$b, reason: from toString */
    /* JADX INFO: compiled from: DecodedValue.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Le4/a$b;", "", "V", "Le4/a;", "", "value", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Recognized<V> extends DecodedValue {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final V value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Recognized(V value) {
            super(null);
            Intrinsics3.m34267g(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b */
        public final V m27609b() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Recognized) && Intrinsics3.m34262b(this.value, ((Recognized) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Recognized(value=" + this.value + ")";
        }
    }

    /* JADX INFO: renamed from: e4.a$c, reason: from toString */
    /* JADX INFO: compiled from: DecodedValue.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Le4/a$c;", "", "R", "Le4/a;", "", "rawValue", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getRawValue", "()Ljava/lang/Object;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Unrecognized<R> extends DecodedValue {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final R rawValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unrecognized(R rawValue) {
            super(null);
            Intrinsics3.m34267g(rawValue, "rawValue");
            this.rawValue = rawValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unrecognized) && Intrinsics3.m34262b(this.rawValue, ((Unrecognized) other).rawValue);
        }

        public int hashCode() {
            return this.rawValue.hashCode();
        }

        public String toString() {
            return "Unrecognized(rawValue=" + this.rawValue + ")";
        }
    }

    public DecodedValue() {
    }

    /* JADX INFO: renamed from: a */
    public final V m27608a() {
        Recognized recognized = this instanceof Recognized ? (Recognized) this : null;
        if (recognized != null) {
            return (V) recognized.m27609b();
        }
        return null;
    }

    public /* synthetic */ DecodedValue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
