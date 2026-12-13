package p364i4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i4.a, reason: use source file name */
/* JADX INFO: compiled from: ColumnConstraint.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"Li4/a;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Li4/a$a;", "Li4/a$b;", "Li4/a$c;", "Li4/a$d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ColumnConstraint {

    /* JADX INFO: renamed from: i4.a$a */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Li4/a$a;", "Li4/a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final a f33700a = new a();
    }

    /* JADX INFO: renamed from: i4.a$b, reason: from toString */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0004¨\u0006\u0010"}, m34209d2 = {"Li4/a$b;", "Li4/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "value", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Default implements ColumnConstraint {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String value;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Default) && Intrinsics3.m34262b(this.value, ((Default) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Default(value=" + this.value + ")";
        }
    }

    /* JADX INFO: renamed from: i4.a$c */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Li4/a$c;", "Li4/a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final c f33702a = new c();
    }

    /* JADX INFO: renamed from: i4.a$d */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Li4/a$d;", "Li4/a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final d f33703a = new d();
    }
}
