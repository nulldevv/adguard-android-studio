package p337i7;

import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: i7.e, reason: use source file name */
/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeQualifiers {

    /* JADX INFO: renamed from: e */
    public static final a f13958e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final typeQualifiers f13959f = new typeQualifiers(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a */
    public final typeQualifiers3 f13960a;

    /* JADX INFO: renamed from: b */
    public final typeQualifiers2 f13961b;

    /* JADX INFO: renamed from: c */
    public final boolean f13962c;

    /* JADX INFO: renamed from: d */
    public final boolean f13963d;

    /* JADX INFO: renamed from: i7.e$a */
    /* JADX INFO: compiled from: typeQualifiers.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final typeQualifiers m15698a() {
            return typeQualifiers.f13959f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public typeQualifiers(typeQualifiers3 typequalifiers3, typeQualifiers2 typequalifiers2, boolean z9, boolean z10) {
        this.f13960a = typequalifiers3;
        this.f13961b = typequalifiers2;
        this.f13962c = z9;
        this.f13963d = z10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15694b() {
        return this.f13962c;
    }

    /* JADX INFO: renamed from: c */
    public final typeQualifiers2 m15695c() {
        return this.f13961b;
    }

    /* JADX INFO: renamed from: d */
    public final typeQualifiers3 m15696d() {
        return this.f13960a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m15697e() {
        return this.f13963d;
    }

    public /* synthetic */ typeQualifiers(typeQualifiers3 typequalifiers3, typeQualifiers2 typequalifiers2, boolean z9, boolean z10, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typequalifiers3, typequalifiers2, z9, (i9 & 8) != 0 ? false : z10);
    }
}
