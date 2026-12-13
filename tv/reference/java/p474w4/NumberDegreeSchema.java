package p474w4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p454u4.ConvertSchema;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: w4.d, reason: use source file name */
/* JADX INFO: compiled from: NumberDegreeSchema.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\f\u0006\n\u000b\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\f\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, m19802d2 = {"Lw4/d;", "Lu4/a;", "Lw4/e;", "dataUnit", "<init>", "(Lw4/e;)V", "a", "Lw4/e;", DateTokenConverter.CONVERTER_KEY, "()Lw4/e;", "b", "c", "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "Lw4/d$a;", "Lw4/d$b;", "Lw4/d$c;", "Lw4/d$d;", "Lw4/d$e;", "Lw4/d$f;", "Lw4/d$g;", "Lw4/d$h;", "Lw4/d$i;", "Lw4/d$j;", "Lw4/d$k;", "Lw4/d$l;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class NumberDegreeSchema implements ConvertSchema<NumberDegreeUnit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NumberDegreeUnit dataUnit;

    /* JADX INFO: renamed from: w4.d$a */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$a;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class a extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final a f21276b = new a();

        public a() {
            super(NumberDegreeUnit.Billions, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return true;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1.0E9d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -66332606;
        }

        public String toString() {
            return "AlwaysInBillions";
        }
    }

    /* JADX INFO: renamed from: w4.d$b */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$b;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class b extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final b f21277b = new b();

        public b() {
            super(NumberDegreeUnit.HundredMillions, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return true;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1.0E8d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 1953591173;
        }

        public String toString() {
            return "AlwaysInHundredMillions";
        }
    }

    /* JADX INFO: renamed from: w4.d$c */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$c;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class c extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final c f21278b = new c();

        public c() {
            super(NumberDegreeUnit.Millions, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 999999999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1000000.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -898211749;
        }

        public String toString() {
            return "UpToBillionInMillions";
        }
    }

    /* JADX INFO: renamed from: w4.d$d */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$d;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class d extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final d f21279b = new d();

        public d() {
            super(NumberDegreeUnit.TenThousands, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 99999999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 10000.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1940716352;
        }

        public String toString() {
            return "UpToHundredMillionsInTenThousands";
        }
    }

    /* JADX INFO: renamed from: w4.d$e */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$e;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class e extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final e f21280b = new e();

        public e() {
            super(NumberDegreeUnit.Thousands, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 99999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1000.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -1740862985;
        }

        public String toString() {
            return "UpToHundredThousandsInThousands";
        }
    }

    /* JADX INFO: renamed from: w4.d$f */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$f;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class f extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final f f21281b = new f();

        public f() {
            super(NumberDegreeUnit.Thousands, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 999999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1000.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1261247062;
        }

        public String toString() {
            return "UpToMillionInThousands";
        }
    }

    /* JADX INFO: renamed from: w4.d$g */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$g;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class g extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final g f21282b = new g();

        public g() {
            super(NumberDegreeUnit.Units, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 999999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof g);
        }

        public int hashCode() {
            return -436039440;
        }

        public String toString() {
            return "UpToMillionInUnits";
        }
    }

    /* JADX INFO: renamed from: w4.d$h */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$h;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class h extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final h f21283b = new h();

        public h() {
            super(NumberDegreeUnit.TenMillions, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 9999999999L;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 1.0E7d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof h);
        }

        public int hashCode() {
            return -1311286110;
        }

        public String toString() {
            return "UpToTenBillionsInTenMillions";
        }
    }

    /* JADX INFO: renamed from: w4.d$i */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$i;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class i extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final i f21284b = new i();

        public i() {
            super(NumberDegreeUnit.HundredThousands, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 9999999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value / 100000.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof i);
        }

        public int hashCode() {
            return 1250879998;
        }

        public String toString() {
            return "UpToTenMillionsInHundredThousands";
        }
    }

    /* JADX INFO: renamed from: w4.d$j */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$j;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class j extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final j f21285b = new j();

        public j() {
            super(NumberDegreeUnit.Units, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 9999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof j);
        }

        public int hashCode() {
            return -1763328;
        }

        public String toString() {
            return "UpToTenThousandsInUnits";
        }
    }

    /* JADX INFO: renamed from: w4.d$k */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$k;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class k extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final k f21286b = new k();

        public k() {
            super(NumberDegreeUnit.Units, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 999;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return value;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof k);
        }

        public int hashCode() {
            return 1810399002;
        }

        public String toString() {
            return "UpToThousandInUnits";
        }
    }

    /* JADX INFO: renamed from: w4.d$l */
    /* JADX INFO: compiled from: NumberDegreeSchema.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lw4/d$l;", "Lw4/d;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class l extends NumberDegreeSchema {

        /* JADX INFO: renamed from: b */
        public static final l f21287b = new l();

        public l() {
            super(NumberDegreeUnit.Units, null);
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo25122a(long value) {
            return value <= 0;
        }

        @Override // p454u4.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo25124c(long value) {
            return 0.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof l);
        }

        public int hashCode() {
            return 1607511680;
        }

        public String toString() {
            return "ZeroOrLess";
        }
    }

    public /* synthetic */ NumberDegreeSchema(NumberDegreeUnit numberDegreeUnit, DefaultConstructorMarker defaultConstructorMarker) {
        this(numberDegreeUnit);
    }

    @Override // p454u4.ConvertSchema
    /* JADX INFO: renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
    public NumberDegreeUnit mo25123b() {
        return this.dataUnit;
    }

    public NumberDegreeSchema(NumberDegreeUnit numberDegreeUnit) {
        this.dataUnit = numberDegreeUnit;
    }
}
