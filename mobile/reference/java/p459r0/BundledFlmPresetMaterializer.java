package p459r0;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p323e7.NoWhenBranchMatchedException;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p455q7.Closeable;
import p455q7.IOStreams;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r0.d, reason: use source file name */
/* JADX INFO: compiled from: BundledFlmPresetMaterializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lr0/d;", "Lr0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lr0/f;", "preset", "Ll4/c;", "fs", "Ll4/e;", "root", "Lr0/e;", "a", "(Lr0/f;Ll4/c;Ll4/e;)Lr0/e;", "presetDir", DateTokenConverter.CONVERTER_KEY, "(Ll4/c;Ll4/e;)Lr0/e;", "c", "source", "rules", TypedValues.Attributes.S_TARGET, "e", "(Ll4/c;Ll4/e;Ll4/e;Ll4/e;)Ll4/e;", "", "assetPath", "b", "(Ll4/c;Ljava/lang/String;Ll4/e;)Ll4/e;", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BundledFlmPresetMaterializer implements FlmPresetMaterializer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: r0.d$b */
    /* JADX INFO: compiled from: BundledFlmPresetMaterializer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39510a;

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
            f39510a = iArr;
        }
    }

    public BundledFlmPresetMaterializer(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p459r0.FlmPresetMaterializer
    /* JADX INFO: renamed from: a */
    public FlmCatalogue mo37701a(FlmMigrationPreset preset, InterfaceC9494c fs, InterfaceC9496e root) {
        Intrinsics3.m34267g(preset, "preset");
        Intrinsics3.m34267g(fs, "fs");
        Intrinsics3.m34267g(root, "root");
        InterfaceC9496e interfaceC9496eMo34367b = root.mo34367b("files").mo34367b("flm_preset");
        fs.mo9409f(interfaceC9496eMo34367b);
        int i10 = b.f39510a[preset.ordinal()];
        if (i10 == 1) {
            return m37704d(fs, interfaceC9496eMo34367b);
        }
        if (i10 == 2) {
            return m37703c(fs, interfaceC9496eMo34367b);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC9496e m37702b(InterfaceC9494c fs, String assetPath, InterfaceC9496e target) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetPath);
        try {
            Intrinsics3.m34264d(inputStreamOpen);
            byte[] bArrM37580c = IOStreams.m37580c(inputStreamOpen);
            Closeable.m37581a(inputStreamOpen, null);
            if (fs.mo9411h(target, bArrM37580c)) {
                return target;
            }
            throw new IllegalStateException(("The bundled " + assetPath + " could not be written to " + target.mo34366a()).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final FlmCatalogue m37703c(InterfaceC9494c fs, InterfaceC9496e presetDir) throws IOException {
        InterfaceC9496e interfaceC9496eM37702b = m37702b(fs, "preset/dns_filter_1.txt", presetDir.mo34367b("dns_filter_1.txt"));
        return new FlmCatalogue(m37705e(fs, m37702b(fs, "preset/dns_filters.json", presetDir.mo34367b("dns_filters.json")), interfaceC9496eM37702b, presetDir.mo34367b("dns_filters_preset.json")), m37702b(fs, "preset/dns_filters_i18n.json", presetDir.mo34367b("dns_filters_i18n.json")));
    }

    /* JADX INFO: renamed from: d */
    public final FlmCatalogue m37704d(InterfaceC9494c fs, InterfaceC9496e presetDir) {
        return new FlmCatalogue(m37702b(fs, "preset/filters.json", presetDir.mo34367b("filters.json")), m37702b(fs, "preset/filters_i18n.json", presetDir.mo34367b("filters_i18n.json")));
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9496e m37705e(InterfaceC9494c fs, InterfaceC9496e source, InterfaceC9496e rules, InterfaceC9496e target) throws JSONException {
        String strMo9419p = fs.mo9419p(source);
        if (strMo9419p == null) {
            throw new IllegalArgumentException(("The DNS catalogue could not be read back from " + source.mo34366a()).toString());
        }
        JSONObject jSONObject = new JSONObject(strMo9419p);
        JSONArray jSONArray = jSONObject.getJSONArray("filters");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (jSONObject2.getInt("filterId") == 1) {
                jSONObject2.put("downloadUrl", "file://" + rules.mo34366a());
                break;
            }
        }
        String string = jSONObject.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        if (fs.mo9413j(target, string)) {
            return target;
        }
        throw new IllegalStateException(("The DNS catalogue could not be written to " + target.mo34366a()).toString());
    }
}
