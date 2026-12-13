package p040E;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.FlmAdapter;
import com.adguard.flm.protobuf.FilterTag;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p030D.FilteringDefaults;
import p330f3.FlmAdapters;
import p330f3.FlmConfigurationFactory;
import p330f3.FlmPlatformEnvironment;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p455q7.Closeable;
import p455q7.FileReadWrite2;
import p455q7.IOStreams;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E.c, reason: use source file name */
/* JADX INFO: compiled from: FlmBootstrapImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LE/c;", "LE/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lf3/f;", "env", "<init>", "(Landroid/content/Context;Lf3/f;)V", "Le7/E;", "a", "()V", "Ljava/io/File;", "presetDir", DateTokenConverter.CONVERTER_KEY, "(Ljava/io/File;)V", "rulesFile", "b", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "assetPath", TypedValues.Attributes.S_TARGET, "c", "(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "Landroid/content/Context;", "Lf3/f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmBootstrapImpl implements FlmBootstrap {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f1375d = LoggerFactory.f756a.m1215b(Reflection.m34216b(FlmBootstrapImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FlmPlatformEnvironment env;

    public FlmBootstrapImpl(Context context, FlmPlatformEnvironment env) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(env, "env");
        this.context = context;
        this.env = env;
    }

    @Override // p040E.FlmBootstrap
    /* JADX INFO: renamed from: a */
    public synchronized void mo2138a() {
        try {
            SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_bootstrap", 0);
            if (sharedPreferences.getBoolean("initialized", false)) {
                return;
            }
            Logger2 logger2 = f1375d;
            logger2.debug("FlmBootstrap: first launch, initializing preset filters");
            File file = new File(this.context.getFilesDir(), "flm_preset");
            if (!file.mkdirs() && !file.isDirectory()) {
                logger2.error("FlmBootstrap: failed to create preset directory: " + file.getAbsolutePath());
            }
            File fileM2140c = m2140c("preset/filters.json", new File(file, "filters.json"));
            File fileM2140c2 = m2140c("preset/filters_i18n.json", new File(file, "filters_i18n.json"));
            FlmPlatformEnvironment flmPlatformEnvironment = this.env;
            String str = "file://" + fileM2140c.getAbsolutePath();
            String str2 = "file://" + fileM2140c2.getAbsolutePath();
            String language = Locale.getDefault().getLanguage();
            Intrinsics3.m34266f(language, "getLanguage(...)");
            FlmAdapters flmAdaptersM28157a = FlmAdapters.INSTANCE.m28157a(new FlmConfigurationFactory(flmPlatformEnvironment, str, str2, language));
            try {
                flmAdaptersM28157a.getStandard().pullMetadata();
                List<StoredFilterMetadata> storedFiltersMetadata = flmAdaptersM28157a.getStandard().getStoredFiltersMetadata();
                if (storedFiltersMetadata == null) {
                    storedFiltersMetadata = Collections4.m28624m();
                }
                Set<String> setM1503a = FilteringDefaults.f913a.m1503a(this.context);
                ArrayList arrayList = new ArrayList();
                for (Object obj : storedFiltersMetadata) {
                    StoredFilterMetadata storedFilterMetadata = (StoredFilterMetadata) obj;
                    List<FilterTag> tags = storedFilterMetadata.getTags();
                    if (!(tags instanceof Collection) || !tags.isEmpty()) {
                        Iterator<T> it = tags.iterator();
                        while (it.hasNext()) {
                            if (((FilterTag) it.next()).getId() == 10) {
                                List<String> languages = storedFilterMetadata.getLanguages();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : languages) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    if (!arrayList2.isEmpty()) {
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            if (setM1503a.contains((String) it2.next())) {
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Integer.valueOf(((StoredFilterMetadata) it3.next()).getId()));
                }
                if (!arrayList3.isEmpty()) {
                    f1375d.debug("FlmBootstrap: enabling " + arrayList3.size() + " recommended filters");
                    flmAdaptersM28157a.getStandard().enableFilterLists(arrayList3, true);
                }
                flmAdaptersM28157a.close();
                m2141d(file);
                sharedPreferences.edit().putBoolean("initialized", true).apply();
                f1375d.debug("FlmBootstrap: initialization complete");
            } catch (Throwable th) {
                flmAdaptersM28157a.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final File m2139b(File presetDir, File rulesFile) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject(FileReadWrite2.m37609f(m2140c("preset/dns_filters.json", new File(presetDir, "dns_filters.json")), null, 1, null));
        JSONArray jSONArray = jSONObject.getJSONArray("filters");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (jSONObject2.getInt("filterId") == 1) {
                jSONObject2.put("downloadUrl", "file://" + rulesFile.getAbsolutePath());
                break;
            }
        }
        File file = new File(presetDir, "dns_filters_preset.json");
        String string = jSONObject.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        FileReadWrite2.m37612i(file, string, null, 2, null);
        return file;
    }

    /* JADX INFO: renamed from: c */
    public final File m2140c(String assetPath, File target) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetPath);
        try {
            FileOutputStream fileOutputStreamM31789a = SentryFileOutputStream.b.m31789a(new FileOutputStream(target), target);
            try {
                Intrinsics3.m34264d(inputStreamOpen);
                IOStreams.m37579b(inputStreamOpen, fileOutputStreamM31789a, 0, 2, null);
                Closeable.m37581a(fileOutputStreamM31789a, null);
                Closeable.m37581a(inputStreamOpen, null);
                return target;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(fileOutputStreamM31789a, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Closeable.m37581a(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2141d(File presetDir) throws Exception {
        File fileM2140c = m2140c("preset/dns_filter_1.txt", new File(presetDir, "dns_filter_1.txt"));
        File fileM2140c2 = m2140c("preset/dns_filters_i18n.json", new File(presetDir, "dns_filters_i18n.json"));
        File fileM2139b = m2139b(presetDir, fileM2140c);
        FlmPlatformEnvironment flmPlatformEnvironment = this.env;
        String str = "file://" + fileM2139b.getAbsolutePath();
        String str2 = "file://" + fileM2140c2.getAbsolutePath();
        String language = Locale.getDefault().getLanguage();
        Intrinsics3.m34266f(language, "getLanguage(...)");
        FlmAdapters flmAdaptersM28157a = FlmAdapters.INSTANCE.m28157a(new FlmConfigurationFactory(flmPlatformEnvironment, str, str2, language));
        try {
            flmAdaptersM28157a.getDns().pullMetadata();
            FlmAdapter.DefaultImpls.forceUpdateFiltersByIds$default(flmAdaptersM28157a.getDns(), CollectionsJVM.m28616e(1), 0, 2, null);
            flmAdaptersM28157a.getDns().enableFilterLists(FilteringDefaults.f913a.m1504b(), true);
            f1375d.debug("FlmBootstrap: DNS preset filter initialized with rules");
        } finally {
            flmAdaptersM28157a.close();
        }
    }
}
