package p357h8;

import java.util.Arrays;
import p335f8.BinaryVersion;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.e, reason: use source file name */
/* JADX INFO: compiled from: JvmMetadataVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* JADX INFO: renamed from: h */
    public static final a f32841h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final JvmMetadataVersion f32842i;

    /* JADX INFO: renamed from: j */
    public static final JvmMetadataVersion f32843j;

    /* JADX INFO: renamed from: k */
    public static final JvmMetadataVersion f32844k;

    /* JADX INFO: renamed from: g */
    public final boolean f32845g;

    /* JADX INFO: renamed from: h8.e$a */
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
        f32842i = jvmMetadataVersion;
        f32843j = jvmMetadataVersion.m29619m();
        f32844k = new JvmMetadataVersion(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int[] versionArray, boolean z9) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics3.m34267g(versionArray, "versionArray");
        this.f32845g = z9;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m29614h(JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics3.m34267g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (m28662a() == 2 && m28663b() == 0) {
            JvmMetadataVersion jvmMetadataVersion = f32842i;
            if (jvmMetadataVersion.m28662a() == 1 && jvmMetadataVersion.m28663b() == 8) {
                return true;
            }
        }
        return m29615i(metadataVersionFromLanguageVersion.m29617k(this.f32845g));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m29615i(JvmMetadataVersion jvmMetadataVersion) {
        if ((m28662a() == 1 && m28663b() == 0) || m28662a() == 0) {
            return false;
        }
        return !m29618l(jvmMetadataVersion);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m29616j() {
        return this.f32845g;
    }

    /* JADX INFO: renamed from: k */
    public final JvmMetadataVersion m29617k(boolean z9) {
        JvmMetadataVersion jvmMetadataVersion = z9 ? f32842i : f32843j;
        return jvmMetadataVersion.m29618l(this) ? jvmMetadataVersion : this;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m29618l(JvmMetadataVersion jvmMetadataVersion) {
        if (m28662a() > jvmMetadataVersion.m28662a()) {
            return true;
        }
        return m28662a() >= jvmMetadataVersion.m28662a() && m28663b() > jvmMetadataVersion.m28663b();
    }

    /* JADX INFO: renamed from: m */
    public final JvmMetadataVersion m29619m() {
        return (m28662a() == 1 && m28663b() == 9) ? new JvmMetadataVersion(2, 0, 0) : new JvmMetadataVersion(m28662a(), m28663b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int... numbers) {
        this(numbers, false);
        Intrinsics3.m34267g(numbers, "numbers");
    }
}
