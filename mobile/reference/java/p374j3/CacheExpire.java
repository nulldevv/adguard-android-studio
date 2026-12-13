package p374j3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: j3.b, reason: use source file name */
/* JADX INFO: compiled from: CacheExpire.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\r\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\u0082\u0001\u0004\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m34209d2 = {"Lj3/b;", "", "", "value", "<init>", "(J)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "()J", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lj3/b$a;", "Lj3/b$b;", "Lj3/b$c;", "Lj3/b$d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class CacheExpire {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long value;

    /* JADX INFO: renamed from: j3.b$a */
    /* JADX INFO: compiled from: CacheExpire.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lj3/b$a;", "Lj3/b;", "", "value", "<init>", "(J)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends CacheExpire {
        public a(long j10) {
            super(j10, null);
        }
    }

    /* JADX INFO: renamed from: j3.b$b */
    /* JADX INFO: compiled from: CacheExpire.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lj3/b$b;", "Lj3/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b extends CacheExpire {

        /* JADX INFO: renamed from: b */
        public static final b f36033b = new b();

        public b() {
            super(-1L, null);
        }

        @Override // p374j3.CacheExpire
        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        @Override // p374j3.CacheExpire
        public int hashCode() {
            return -255856907;
        }

        public String toString() {
            return "Infinity";
        }
    }

    /* JADX INFO: renamed from: j3.b$c */
    /* JADX INFO: compiled from: CacheExpire.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lj3/b$c;", "Lj3/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c extends CacheExpire {

        /* JADX INFO: renamed from: b */
        public static final c f36034b = new c();

        public c() {
            super(0L, null);
        }

        @Override // p374j3.CacheExpire
        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        @Override // p374j3.CacheExpire
        public int hashCode() {
            return 684543956;
        }

        public String toString() {
            return "NoCache";
        }
    }

    /* JADX INFO: renamed from: j3.b$d */
    /* JADX INFO: compiled from: CacheExpire.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lj3/b$d;", "Lj3/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d extends CacheExpire {

        /* JADX INFO: renamed from: b */
        public static final d f36035b = new d();

        public d() {
            super(120000L, null);
        }

        @Override // p374j3.CacheExpire
        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        @Override // p374j3.CacheExpire
        public int hashCode() {
            return 1267370624;
        }

        public String toString() {
            return "TwoMinutes";
        }
    }

    public /* synthetic */ CacheExpire(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CacheExpire) && this.value == ((CacheExpire) other).value;
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    public CacheExpire(long j10) {
        this.value = j10;
    }
}
