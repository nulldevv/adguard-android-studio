package p450q2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p056F5.LocaleConnector;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.SettingText;

/* JADX INFO: renamed from: q2.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultSettingsTextResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 /2\u00020\u0001:\u0002\f!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R<\u0010'\u001a*\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0#j\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)¨\u00060"}, m34209d2 = {"Lq2/b;", "Lq2/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LF5/d;", "localeConnector", "<init>", "(Landroid/content/Context;LF5/d;)V", "Lo2/F0;", "text", "", "", "a", "(Lo2/F0;)Ljava/util/List;", "k", "Lq2/b$b;", "source", "j", "(Lo2/F0;Lq2/b$b;)Ljava/lang/String;", "Landroid/content/res/Resources;", "f", "(Landroid/content/res/Resources;)Lq2/b$b;", "h", "(Landroid/content/Context;)Landroid/content/res/Resources;", "", "args", "Lkotlin/Function1;", "", "resolve", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "Landroid/content/Context;", "b", "LF5/d;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", "cache", DateTokenConverter.CONVERTER_KEY, "Lq2/b$b;", "localizedSource", "e", "Ljava/lang/String;", "localizedLanguage", "englishSource", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultSettingsTextResolver implements SettingsTextResolver {

    /* JADX INFO: renamed from: h */
    public static final AsyncLoggerDecorator f39294h = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(SettingsTextResolver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocaleConnector localeConnector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<SettingText, List<String>> cache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public b localizedSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String localizedLanguage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public b englishSource;

    /* JADX INFO: renamed from: q2.b$b */
    /* JADX INFO: compiled from: DefaultSettingsTextResolver.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bâ\u0080\u0001\u0018\u00002\u00020\u0001J3\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004\"\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lq2/b$b;", "", "", "resId", "", "formatArgs", "", "a", "(I[Ljava/lang/Object;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        String mo37448a(@StringRes int resId, Object... formatArgs);
    }

    /* JADX INFO: renamed from: q2.b$c */
    /* JADX INFO: compiled from: DefaultSettingsTextResolver.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/F0;", "it", "", "a", "(Lo2/F0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SettingText, CharSequence> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ b f39302i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(1);
            this.f39302i = bVar;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(SettingText it) {
            Intrinsics3.m34267g(it, "it");
            String strM37458j = DefaultSettingsTextResolver.this.m37458j(it, this.f39302i);
            return strM37458j == null ? "" : strM37458j;
        }
    }

    /* JADX INFO: renamed from: q2.b$d */
    /* JADX INFO: compiled from: DefaultSettingsTextResolver.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/F0;", "it", "", "a", "(Lo2/F0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<SettingText, CharSequence> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(SettingText it) {
            Intrinsics3.m34267g(it, "it");
            DefaultSettingsTextResolver defaultSettingsTextResolver = DefaultSettingsTextResolver.this;
            String strM37458j = defaultSettingsTextResolver.m37458j(it, defaultSettingsTextResolver.localizedSource);
            return strM37458j == null ? "" : strM37458j;
        }
    }

    /* JADX INFO: renamed from: q2.b$e */
    /* JADX INFO: compiled from: DefaultSettingsTextResolver.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/F0;", "it", "", "a", "(Lo2/F0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<SettingText, CharSequence> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(SettingText it) {
            Intrinsics3.m34267g(it, "it");
            DefaultSettingsTextResolver defaultSettingsTextResolver = DefaultSettingsTextResolver.this;
            String strM37458j = defaultSettingsTextResolver.m37458j(it, defaultSettingsTextResolver.englishSource);
            return strM37458j == null ? "" : strM37458j;
        }
    }

    public DefaultSettingsTextResolver(Context context, LocaleConnector localeConnector) {
        b bVarM37455f;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(localeConnector, "localeConnector");
        this.context = context;
        this.localeConnector = localeConnector;
        this.cache = new HashMap<>();
        Resources resources = context.getResources();
        Intrinsics3.m34266f(resources, "getResources(...)");
        this.localizedSource = m37455f(resources);
        this.localizedLanguage = localeConnector.mo3179a().m3185c();
        Resources resourcesM37456h = m37456h(context);
        this.englishSource = (resourcesM37456h == null || (bVarM37455f = m37455f(resourcesM37456h)) == null) ? this.localizedSource : bVarM37455f;
    }

    /* JADX INFO: renamed from: g */
    public static final String m37453g(Resources this_asStringSource, int i10, Object[] formatArgs) {
        Intrinsics3.m34267g(this_asStringSource, "$this_asStringSource");
        Intrinsics3.m34267g(formatArgs, "formatArgs");
        try {
            return this_asStringSource.getString(i10, Arrays.copyOf(formatArgs, formatArgs.length));
        } catch (Throwable th) {
            f39294h.warn("Failed to resolve the string resource " + i10, th);
            return null;
        }
    }

    @Override // p450q2.SettingsTextResolver
    /* JADX INFO: renamed from: a */
    public List<String> mo37454a(SettingText text) {
        Intrinsics3.m34267g(text, "text");
        String strM3185c = this.localeConnector.mo3179a().m3185c();
        if (!Intrinsics3.m34262b(strM3185c, this.localizedLanguage)) {
            this.localizedLanguage = strM3185c;
            Resources resources = this.context.getResources();
            Intrinsics3.m34266f(resources, "getResources(...)");
            this.localizedSource = m37455f(resources);
            this.cache.clear();
        }
        HashMap<SettingText, List<String>> map = this.cache;
        List<String> listM37459k = map.get(text);
        if (listM37459k == null) {
            listM37459k = m37459k(text);
            map.put(text, listM37459k);
        }
        return listM37459k;
    }

    /* JADX INFO: renamed from: f */
    public final b m37455f(final Resources resources) {
        return new b() { // from class: q2.a
            @Override // p450q2.DefaultSettingsTextResolver.b
            /* JADX INFO: renamed from: a */
            public final String mo37448a(int i10, Object[] objArr) {
                return DefaultSettingsTextResolver.m37453g(resources, i10, objArr);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public final Resources m37456h(Context context) {
        try {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.ENGLISH);
            return context.createConfigurationContext(configuration).getResources();
        } catch (Throwable th) {
            f39294h.warn("Failed to create English resources, the settings search will use the app language only", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object[] m37457i(List<? extends Object> args, Function1<? super SettingText, ? extends CharSequence> resolve) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(args, 10));
        for (Object string : args) {
            if (string instanceof SettingText) {
                string = resolve.invoke(string).toString();
            }
            arrayList.add(string);
        }
        return arrayList.toArray(new Object[0]);
    }

    /* JADX INFO: renamed from: j */
    public final String m37458j(SettingText settingText, b bVar) {
        String english;
        if (settingText instanceof SettingText.Resource) {
            SettingText.Resource resource = (SettingText.Resource) settingText;
            int resId = resource.getResId();
            Object[] objArrM37457i = m37457i(resource.m35523e(), new c(bVar));
            return bVar.mo37448a(resId, Arrays.copyOf(objArrM37457i, objArrM37457i.length));
        }
        if (settingText instanceof SettingText.Raw) {
            SettingText.Raw raw = (SettingText.Raw) settingText;
            return (!Intrinsics3.m34262b(bVar, this.englishSource) || (english = raw.getEnglish()) == null) ? raw.getLocalized() : english;
        }
        if (settingText instanceof SettingText.Colored) {
            return m37458j(((SettingText.Colored) settingText).getText(), bVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m37459k(SettingText text) {
        List<String> listM28624m;
        if (text instanceof SettingText.Resource) {
            b bVar = this.localizedSource;
            SettingText.Resource resource = (SettingText.Resource) text;
            int resId = resource.getResId();
            Object[] objArrM37457i = m37457i(resource.m35523e(), new d());
            String strMo37448a = bVar.mo37448a(resId, Arrays.copyOf(objArrM37457i, objArrM37457i.length));
            b bVar2 = this.englishSource;
            int resId2 = resource.getResId();
            Object[] objArrM37457i2 = m37457i(resource.m35523e(), new e());
            listM28624m = Collections4.m28629r(strMo37448a, bVar2.mo37448a(resId2, Arrays.copyOf(objArrM37457i2, objArrM37457i2.length)));
        } else if (text instanceof SettingText.Plural) {
            listM28624m = Collections4.m28624m();
        } else if (text instanceof SettingText.Raw) {
            SettingText.Raw raw = (SettingText.Raw) text;
            listM28624m = Collections4.m28629r(raw.getLocalized(), raw.getEnglish());
        } else if ((text instanceof SettingText.Joined) || (text instanceof SettingText.Dated)) {
            listM28624m = Collections4.m28624m();
        } else if (text instanceof SettingText.Colored) {
            listM28624m = mo37454a(((SettingText.Colored) text).getText());
        } else {
            if (!(text instanceof SettingText.e)) {
                throw new NoWhenBranchMatchedException();
            }
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28624m) {
            if (!StringsJVM.m8997y((String) obj)) {
                arrayList.add(obj);
            }
        }
        return _Collections.m28199c0(arrayList);
    }
}
