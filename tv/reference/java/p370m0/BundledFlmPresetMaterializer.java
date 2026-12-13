package p370m0;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p376m6.NoWhenBranchMatchedException;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p496y6.Closeable;
import p496y6.IOStreams;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m0.d, reason: use source file name */
/* JADX INFO: compiled from: BundledFlmPresetMaterializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"Lm0/d;", "Lm0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lm0/f;", "preset", "Lo3/a;", "fs", "Lo3/c;", "root", "Lm0/e;", "a", "(Lm0/f;Lo3/a;Lo3/c;)Lm0/e;", "presetDir", DateTokenConverter.CONVERTER_KEY, "(Lo3/a;Lo3/c;)Lm0/e;", "c", "source", "rules", TypedValues.Attributes.S_TARGET, "e", "(Lo3/a;Lo3/c;Lo3/c;Lo3/c;)Lo3/c;", "", "assetPath", "b", "(Lo3/a;Ljava/lang/String;Lo3/c;)Lo3/c;", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BundledFlmPresetMaterializer implements FlmPresetMaterializer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: m0.d$b */
    /* JADX INFO: compiled from: BundledFlmPresetMaterializer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18064a;

        static {
            int[] iArr = new int[FlmMigrationPreset.values().length];
            try {
                iArr[FlmMigrationPreset.Filters.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlmMigrationPreset.DnsFilters.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18064a = iArr;
        }
    }

    public BundledFlmPresetMaterializer(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p370m0.FlmPresetMaterializer
    /* JADX INFO: renamed from: a */
    public FlmCatalogue mo21170a(FlmMigrationPreset preset, InterfaceC6790a fs, InterfaceC6792c root) {
        Intrinsics.m19859f(preset, "preset");
        Intrinsics.m19859f(fs, "fs");
        Intrinsics.m19859f(root, "root");
        InterfaceC6792c interfaceC6792cMo22546b = root.mo22546b("files").mo22546b("flm_preset");
        fs.mo18829n(interfaceC6792cMo22546b);
        int i9 = b.f18064a[preset.ordinal()];
        if (i9 == 1) {
            return m21173d(fs, interfaceC6792cMo22546b);
        }
        if (i9 == 2) {
            return m21172c(fs, interfaceC6792cMo22546b);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC6792c m21171b(InterfaceC6790a fs, String assetPath, InterfaceC6792c target) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetPath);
        try {
            Intrinsics.m19856c(inputStreamOpen);
            byte[] bArrM26206c = IOStreams.m26206c(inputStreamOpen);
            Closeable.m26207a(inputStreamOpen, null);
            if (fs.mo18830o(target, bArrM26206c)) {
                return target;
            }
            throw new IllegalStateException(("The bundled " + assetPath + " could not be written to " + target.mo22545a()).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final FlmCatalogue m21172c(InterfaceC6790a fs, InterfaceC6792c presetDir) throws IOException {
        InterfaceC6792c interfaceC6792cM21171b = m21171b(fs, "preset/dns_filter_1.txt", presetDir.mo22546b("dns_filter_1.txt"));
        return new FlmCatalogue(m21174e(fs, m21171b(fs, "preset/dns_filters.json", presetDir.mo22546b("dns_filters.json")), interfaceC6792cM21171b, presetDir.mo22546b("dns_filters_preset.json")), m21171b(fs, "preset/dns_filters_i18n.json", presetDir.mo22546b("dns_filters_i18n.json")));
    }

    /* JADX INFO: renamed from: d */
    public final FlmCatalogue m21173d(InterfaceC6790a fs, InterfaceC6792c presetDir) {
        return new FlmCatalogue(m21171b(fs, "preset/filters.json", presetDir.mo22546b("filters.json")), m21171b(fs, "preset/filters_i18n.json", presetDir.mo22546b("filters_i18n.json")));
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC6792c m21174e(InterfaceC6790a fs, InterfaceC6792c source, InterfaceC6792c rules, InterfaceC6792c target) throws JSONException {
        String strMo18824g = fs.mo18824g(source);
        if (strMo18824g == null) {
            throw new IllegalArgumentException(("The DNS catalogue could not be read back from " + source.mo22545a()).toString());
        }
        JSONObject jSONObject = new JSONObject(strMo18824g);
        JSONArray jSONArray = jSONObject.getJSONArray("filters");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            if (jSONObject2.getInt("filterId") == 1) {
                jSONObject2.put("downloadUrl", "file://" + rules.mo22545a());
                break;
            }
        }
        String string = jSONObject.toString();
        Intrinsics.m19858e(string, "toString(...)");
        if (fs.mo18827l(target, string)) {
            return target;
        }
        throw new IllegalStateException(("The DNS catalogue could not be written to " + target.mo22545a()).toString());
    }
}
