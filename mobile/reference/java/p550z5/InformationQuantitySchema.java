package p550z5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.util.FileSize;
import p540y5.ConvertSchema;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: z5.b, reason: use source file name */
/* JADX INFO: compiled from: InformationQuantitySchema.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u0006\n\u000b\b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b;", "Ly5/a;", "Lz5/c;", "dataUnit", "<init>", "(Lz5/c;)V", "a", "Lz5/c;", DateTokenConverter.CONVERTER_KEY, "()Lz5/c;", "b", "c", "e", "f", "g", "Lz5/b$a;", "Lz5/b$b;", "Lz5/b$c;", "Lz5/b$d;", "Lz5/b$e;", "Lz5/b$f;", "Lz5/b$g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class InformationQuantitySchema implements ConvertSchema<InformationQuantityUnit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InformationQuantityUnit dataUnit;

    /* JADX INFO: renamed from: z5.b$a */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$a;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final a f42365b = new a();

        public a() {
            super(InformationQuantityUnit.Petabytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return true;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value / 1125899906842624L;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1758408462;
        }

        public String toString() {
            return "AlwaysInPetabytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$b */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$b;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final b f42366b = new b();

        public b() {
            super(InformationQuantityUnit.Megabytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value < FileSize.GB_COEFFICIENT;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value / FileSize.MB_COEFFICIENT;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1917057246;
        }

        public String toString() {
            return "UpToGigabytesInMegabytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$c */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$c;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final c f42367b = new c();

        public c() {
            super(InformationQuantityUnit.Bytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value < FileSize.KB_COEFFICIENT;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -805747847;
        }

        public String toString() {
            return "UpToKilobytesInBytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$d */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$d;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final d f42368b = new d();

        public d() {
            super(InformationQuantityUnit.Kilobytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value < FileSize.MB_COEFFICIENT;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value / FileSize.KB_COEFFICIENT;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 1547459785;
        }

        public String toString() {
            return "UpToMegabytesInKilobytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$e */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$e;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class e extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final e f42369b = new e();

        public e() {
            super(InformationQuantityUnit.Terabytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value < 1125899906842624L;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value / 1099511627776L;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -890299942;
        }

        public String toString() {
            return "UpToPetabytesInTerabytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$f */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$f;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class f extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final f f42370b = new f();

        public f() {
            super(InformationQuantityUnit.Gigabytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value < 1099511627776L;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return value / FileSize.GB_COEFFICIENT;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return -1300679748;
        }

        public String toString() {
            return "UpToTerabytesInGigabytes";
        }
    }

    /* JADX INFO: renamed from: z5.b$g */
    /* JADX INFO: compiled from: InformationQuantitySchema.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lz5/b$g;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class g extends InformationQuantitySchema {

        /* JADX INFO: renamed from: b */
        public static final g f42371b = new g();

        public g() {
            super(InformationQuantityUnit.Bytes, null);
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: a */
        public boolean mo214a(long value) {
            return value <= 0;
        }

        @Override // p540y5.ConvertSchema
        /* JADX INFO: renamed from: c */
        public double mo215c(long value) {
            return 0.0d;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof g);
        }

        public int hashCode() {
            return -610999173;
        }

        public String toString() {
            return "ZeroOrLessInBytes";
        }
    }

    public /* synthetic */ InformationQuantitySchema(InformationQuantityUnit informationQuantityUnit, DefaultConstructorMarker defaultConstructorMarker) {
        this(informationQuantityUnit);
    }

    @Override // p540y5.ConvertSchema
    /* JADX INFO: renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
    public InformationQuantityUnit mo212b() {
        return this.dataUnit;
    }

    public InformationQuantitySchema(InformationQuantityUnit informationQuantityUnit) {
        this.dataUnit = informationQuantityUnit;
    }
}
