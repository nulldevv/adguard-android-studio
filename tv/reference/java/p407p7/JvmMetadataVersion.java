package p407p7;

import java.util.Arrays;
import p387n7.BinaryVersion;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.e, reason: use source file name */
/* JADX INFO: compiled from: JvmMetadataVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* JADX INFO: renamed from: h */
    public static final a f19512h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final JvmMetadataVersion f19513i;

    /* JADX INFO: renamed from: j */
    public static final JvmMetadataVersion f19514j;

    /* JADX INFO: renamed from: k */
    public static final JvmMetadataVersion f19515k;

    /* JADX INFO: renamed from: g */
    public final boolean f19516g;

    /* JADX INFO: renamed from: p7.e$a */
    /* JADX INFO: compiled from: JvmMetadataVersion.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(1, 9, 0);
        f19513i = jvmMetadataVersion;
        f19514j = jvmMetadataVersion.m23219m();
        f19515k = new JvmMetadataVersion(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int[] versionArray, boolean z9) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.m19859f(versionArray, "versionArray");
        this.f19516g = z9;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m23214h(JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics.m19859f(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (m22363a() == 2 && m22364b() == 0) {
            JvmMetadataVersion jvmMetadataVersion = f19513i;
            if (jvmMetadataVersion.m22363a() == 1 && jvmMetadataVersion.m22364b() == 8) {
                return true;
            }
        }
        return m23215i(metadataVersionFromLanguageVersion.m23217k(this.f19516g));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m23215i(JvmMetadataVersion jvmMetadataVersion) {
        if ((m22363a() == 1 && m22364b() == 0) || m22363a() == 0) {
            return false;
        }
        return !m23218l(jvmMetadataVersion);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m23216j() {
        return this.f19516g;
    }

    /* JADX INFO: renamed from: k */
    public final JvmMetadataVersion m23217k(boolean z9) {
        JvmMetadataVersion jvmMetadataVersion = z9 ? f19513i : f19514j;
        return jvmMetadataVersion.m23218l(this) ? jvmMetadataVersion : this;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m23218l(JvmMetadataVersion jvmMetadataVersion) {
        if (m22363a() > jvmMetadataVersion.m22363a()) {
            return true;
        }
        return m22363a() >= jvmMetadataVersion.m22363a() && m22364b() > jvmMetadataVersion.m22364b();
    }

    /* JADX INFO: renamed from: m */
    public final JvmMetadataVersion m23219m() {
        return (m22363a() == 1 && m22364b() == 9) ? new JvmMetadataVersion(2, 0, 0) : new JvmMetadataVersion(m22363a(), m22364b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int... numbers) {
        this(numbers, false);
        Intrinsics.m19859f(numbers, "numbers");
    }
}
