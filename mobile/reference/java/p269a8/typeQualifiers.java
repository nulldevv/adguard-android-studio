package p269a8;

import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: a8.e, reason: use source file name */
/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeQualifiers {

    /* JADX INFO: renamed from: e */
    public static final a f12951e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final typeQualifiers f12952f = new typeQualifiers(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a */
    public final typeQualifiers3 f12953a;

    /* JADX INFO: renamed from: b */
    public final typeQualifiers2 f12954b;

    /* JADX INFO: renamed from: c */
    public final boolean f12955c;

    /* JADX INFO: renamed from: d */
    public final boolean f12956d;

    /* JADX INFO: renamed from: a8.e$a */
    /* JADX INFO: compiled from: typeQualifiers.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final typeQualifiers m14463a() {
            return typeQualifiers.f12952f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public typeQualifiers(typeQualifiers3 typequalifiers3, typeQualifiers2 typequalifiers2, boolean z9, boolean z10) {
        this.f12953a = typequalifiers3;
        this.f12954b = typequalifiers2;
        this.f12955c = z9;
        this.f12956d = z10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14459b() {
        return this.f12955c;
    }

    /* JADX INFO: renamed from: c */
    public final typeQualifiers2 m14460c() {
        return this.f12954b;
    }

    /* JADX INFO: renamed from: d */
    public final typeQualifiers3 m14461d() {
        return this.f12953a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m14462e() {
        return this.f12956d;
    }

    public /* synthetic */ typeQualifiers(typeQualifiers3 typequalifiers3, typeQualifiers2 typequalifiers2, boolean z9, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typequalifiers3, typequalifiers2, z9, (i10 & 8) != 0 ? false : z10);
    }
}
