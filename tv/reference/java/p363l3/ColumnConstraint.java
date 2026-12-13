package p363l3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l3.a, reason: use source file name */
/* JADX INFO: compiled from: ColumnConstraint.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m19802d2 = {"Ll3/a;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Ll3/a$a;", "Ll3/a$b;", "Ll3/a$c;", "Ll3/a$d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ColumnConstraint {

    /* JADX INFO: renamed from: l3.a$a */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll3/a$a;", "Ll3/a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final a f17523a = new a();
    }

    /* JADX INFO: renamed from: l3.a$b, reason: from toString */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0004¨\u0006\u0010"}, m19802d2 = {"Ll3/a$b;", "Ll3/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "value", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return (other instanceof Default) && Intrinsics.m19854a(this.value, ((Default) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Default(value=" + this.value + ")";
        }
    }

    /* JADX INFO: renamed from: l3.a$c */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll3/a$c;", "Ll3/a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final c f17525a = new c();
    }

    /* JADX INFO: renamed from: l3.a$d */
    /* JADX INFO: compiled from: ColumnConstraint.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll3/a$d;", "Ll3/a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements ColumnConstraint {

        /* JADX INFO: renamed from: a */
        public static final d f17526a = new d();
    }
}
