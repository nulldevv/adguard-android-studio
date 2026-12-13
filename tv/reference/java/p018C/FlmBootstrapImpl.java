package p018C;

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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p009B.FilteringDefaults;
import p352k2.FlmAdapters;
import p352k2.FlmConfigurationFactory;
import p352k2.FlmPlatformEnvironment;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p496y6.Closeable;
import p496y6.FileReadWrite2;
import p496y6.IOStreams;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C.c, reason: use source file name */
/* JADX INFO: compiled from: FlmBootstrapImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"LC/c;", "LC/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lk2/f;", "env", "<init>", "(Landroid/content/Context;Lk2/f;)V", "Lm6/E;", "a", "()V", "Ljava/io/File;", "presetDir", DateTokenConverter.CONVERTER_KEY, "(Ljava/io/File;)V", "rulesFile", "b", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "assetPath", TypedValues.Attributes.S_TARGET, "c", "(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "Landroid/content/Context;", "Lk2/f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmBootstrapImpl implements FlmBootstrap {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f360d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FlmBootstrapImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FlmPlatformEnvironment env;

    public FlmBootstrapImpl(Context context, FlmPlatformEnvironment env) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(env, "env");
        this.context = context;
        this.env = env;
    }

    @Override // p018C.FlmBootstrap
    /* JADX INFO: renamed from: a */
    public synchronized void mo453a() {
        try {
            SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_bootstrap", 0);
            if (sharedPreferences.getBoolean("initialized", false)) {
                return;
            }
            Logger2 logger2 = f360d;
            logger2.debug("FlmBootstrap: first launch, initializing preset filters");
            File file = new File(this.context.getFilesDir(), "flm_preset");
            if (!file.mkdirs() && !file.isDirectory()) {
                logger2.error("FlmBootstrap: failed to create preset directory: " + file.getAbsolutePath());
            }
            File fileM455c = m455c("preset/filters.json", new File(file, "filters.json"));
            File fileM455c2 = m455c("preset/filters_i18n.json", new File(file, "filters_i18n.json"));
            FlmPlatformEnvironment flmPlatformEnvironment = this.env;
            String str = "file://" + fileM455c.getAbsolutePath();
            String str2 = "file://" + fileM455c2.getAbsolutePath();
            String language = Locale.getDefault().getLanguage();
            Intrinsics.m19858e(language, "getLanguage(...)");
            FlmAdapters flmAdaptersM19224a = FlmAdapters.INSTANCE.m19224a(new FlmConfigurationFactory(flmPlatformEnvironment, str, str2, language));
            try {
                flmAdaptersM19224a.getStandard().pullMetadata();
                List<StoredFilterMetadata> storedFiltersMetadata = flmAdaptersM19224a.getStandard().getStoredFiltersMetadata();
                if (storedFiltersMetadata == null) {
                    storedFiltersMetadata = Collections5.m22325m();
                }
                Set<String> setM223a = FilteringDefaults.f139a.m223a(this.context);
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
                                            if (setM223a.contains((String) it2.next())) {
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
                ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Integer.valueOf(((StoredFilterMetadata) it3.next()).getId()));
                }
                if (!arrayList3.isEmpty()) {
                    f360d.debug("FlmBootstrap: enabling " + arrayList3.size() + " recommended filters");
                    flmAdaptersM19224a.getStandard().enableFilterLists(arrayList3, true);
                }
                flmAdaptersM19224a.close();
                m456d(file);
                sharedPreferences.edit().putBoolean("initialized", true).apply();
                f360d.debug("FlmBootstrap: initialization complete");
            } catch (Throwable th) {
                flmAdaptersM19224a.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final File m454b(File presetDir, File rulesFile) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject(FileReadWrite2.m26234f(m455c("preset/dns_filters.json", new File(presetDir, "dns_filters.json")), null, 1, null));
        JSONArray jSONArray = jSONObject.getJSONArray("filters");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            if (jSONObject2.getInt("filterId") == 1) {
                jSONObject2.put("downloadUrl", "file://" + rulesFile.getAbsolutePath());
                break;
            }
        }
        File file = new File(presetDir, "dns_filters_preset.json");
        String string = jSONObject.toString();
        Intrinsics.m19858e(string, "toString(...)");
        FileReadWrite2.m26237i(file, string, null, 2, null);
        return file;
    }

    /* JADX INFO: renamed from: c */
    public final File m455c(String assetPath, File target) throws IOException {
        InputStream inputStreamOpen = this.context.getAssets().open(assetPath);
        try {
            FileOutputStream fileOutputStreamM17609a = SentryFileOutputStream.b.m17609a(new FileOutputStream(target), target);
            try {
                Intrinsics.m19856c(inputStreamOpen);
                IOStreams.m26205b(inputStreamOpen, fileOutputStreamM17609a, 0, 2, null);
                Closeable.m26207a(fileOutputStreamM17609a, null);
                Closeable.m26207a(inputStreamOpen, null);
                return target;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(fileOutputStreamM17609a, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Closeable.m26207a(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m456d(File presetDir) throws Exception {
        File fileM455c = m455c("preset/dns_filter_1.txt", new File(presetDir, "dns_filter_1.txt"));
        File fileM455c2 = m455c("preset/dns_filters_i18n.json", new File(presetDir, "dns_filters_i18n.json"));
        File fileM454b = m454b(presetDir, fileM455c);
        FlmPlatformEnvironment flmPlatformEnvironment = this.env;
        String str = "file://" + fileM454b.getAbsolutePath();
        String str2 = "file://" + fileM455c2.getAbsolutePath();
        String language = Locale.getDefault().getLanguage();
        Intrinsics.m19858e(language, "getLanguage(...)");
        FlmAdapters flmAdaptersM19224a = FlmAdapters.INSTANCE.m19224a(new FlmConfigurationFactory(flmPlatformEnvironment, str, str2, language));
        try {
            flmAdaptersM19224a.getDns().pullMetadata();
            FlmAdapter.DefaultImpls.forceUpdateFiltersByIds$default(flmAdaptersM19224a.getDns(), CollectionsJVM.m22317e(1), 0, 2, null);
            flmAdaptersM19224a.getDns().enableFilterLists(FilteringDefaults.f139a.m224b(), true);
            f360d.debug("FlmBootstrap: DNS preset filter initialized with rules");
        } finally {
            flmAdaptersM19224a.close();
        }
    }
}
