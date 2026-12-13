package p370m0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Locale;
import p352k2.FlmAdapters;
import p352k2.FlmConfigurationFactory;
import p352k2.FlmPlatformEnvironment;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseInfo;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m0.h, reason: use source file name */
/* JADX INFO: compiled from: LiveAppMigrationAdapterFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001\u001aB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\u001c*\u00020$H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.¨\u0006/"}, m19802d2 = {"Lm0/h;", "Lm0/a;", "Lq3/g;", "appAdapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lk2/f;", "environment", "Lm0/g;", "flmPresetMaterializer", "Lkotlin/Function1;", "Lk2/e;", "Lk2/d;", "createFlmAdapters", "<init>", "(Lq3/g;Landroid/content/Context;Lk2/f;Lm0/g;Lkotlin/jvm/functions/Function1;)V", "Lk3/c;", "info", "Lk3/a;", "c", "(Lk3/c;)Lk3/a;", "Lo3/a;", DateTokenConverter.CONVERTER_KEY, "()Lo3/a;", "Lr3/c;", "Lr3/b;", "a", "(Lr3/c;)Lr3/b;", "", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)Lr3/b;", "Lm0/f;", "preset", "e", "(Lm0/f;)Lk2/d;", "Lo3/c;", "dir", "g", "(Lk2/f;Lo3/c;)Lk2/f;", "f", "(Lo3/c;)Ljava/lang/String;", "Lq3/g;", "Landroid/content/Context;", "Lk2/f;", "Lm0/g;", "Lkotlin/jvm/functions/Function1;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LiveAppMigrationAdapterFactory implements AppMigrationAdapterFactory, InterfaceC6946g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6946g appAdapterFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FlmPlatformEnvironment environment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FlmPresetMaterializer flmPresetMaterializer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<FlmConfigurationFactory, FlmAdapters> createFlmAdapters;

    /* JADX INFO: renamed from: m0.h$b */
    /* JADX INFO: compiled from: LiveAppMigrationAdapterFactory.kt */
    @Metadata(m19801d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"m0/h$b", "Lk2/f;", "", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "workingDirectory", DateTokenConverter.CONVERTER_KEY, "appName", "appVersion", "", "e", "()Ljava/util/List;", "compilerConditionalConstants", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b implements FlmPlatformEnvironment {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FlmPlatformEnvironment f18073a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String workingDirectory;

        public b(FlmPlatformEnvironment flmPlatformEnvironment, InterfaceC6792c interfaceC6792c) {
            this.f18073a = flmPlatformEnvironment;
            this.workingDirectory = interfaceC6792c.mo22545a();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: b */
        public String getAppVersion() {
            return this.f18073a.getAppVersion();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: d */
        public String getAppName() {
            return this.f18073a.getAppName();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: e */
        public List<String> mo19220e() {
            return this.f18073a.mo19220e();
        }

        @Override // p352k2.FlmPlatformEnvironment
        /* JADX INFO: renamed from: f, reason: from getter */
        public String getWorkingDirectory() {
            return this.workingDirectory;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveAppMigrationAdapterFactory(InterfaceC6946g appAdapterFactory, Context context, FlmPlatformEnvironment environment, FlmPresetMaterializer flmPresetMaterializer, Function1<? super FlmConfigurationFactory, FlmAdapters> createFlmAdapters) {
        Intrinsics.m19859f(appAdapterFactory, "appAdapterFactory");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(environment, "environment");
        Intrinsics.m19859f(flmPresetMaterializer, "flmPresetMaterializer");
        Intrinsics.m19859f(createFlmAdapters, "createFlmAdapters");
        this.appAdapterFactory = appAdapterFactory;
        this.context = context;
        this.environment = environment;
        this.flmPresetMaterializer = flmPresetMaterializer;
        this.createFlmAdapters = createFlmAdapters;
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: a */
    public PreferencesAdapter mo21177a(AbstractC7007c info) {
        Intrinsics.m19859f(info, "info");
        return this.appAdapterFactory.mo21177a(info);
    }

    @Override // p370m0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: b */
    public PreferencesAdapter mo21163b(String name) {
        Intrinsics.m19859f(name, "name");
        return this.appAdapterFactory.mo21177a(new AbstractC7007c.a(name, this.context));
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: c */
    public DatabaseAdapter mo21178c(DatabaseInfo info) {
        Intrinsics.m19859f(info, "info");
        return this.appAdapterFactory.mo21178c(info);
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: d */
    public InterfaceC6790a mo21179d() {
        return this.appAdapterFactory.mo21179d();
    }

    @Override // p370m0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: e */
    public FlmAdapters mo21164e(FlmMigrationPreset preset) {
        Intrinsics.m19859f(preset, "preset");
        InterfaceC6790a interfaceC6790aMo21179d = this.appAdapterFactory.mo21179d();
        InterfaceC6792c interfaceC6792cMo18832q = interfaceC6790aMo21179d.mo18832q();
        InterfaceC6792c interfaceC6792cMo22546b = interfaceC6792cMo18832q.mo22546b("files").mo22546b("flm");
        interfaceC6790aMo21179d.mo18829n(interfaceC6792cMo22546b);
        FlmCatalogue flmCatalogueMo21170a = this.flmPresetMaterializer.mo21170a(preset, interfaceC6790aMo21179d, interfaceC6792cMo18832q);
        FlmPlatformEnvironment flmPlatformEnvironmentM21181g = m21181g(this.environment, interfaceC6792cMo22546b);
        String strM21180f = m21180f(flmCatalogueMo21170a.getMetadata());
        String strM21180f2 = m21180f(flmCatalogueMo21170a.getLocales());
        String language = Locale.getDefault().getLanguage();
        Intrinsics.m19858e(language, "getLanguage(...)");
        return this.createFlmAdapters.invoke(new FlmConfigurationFactory(flmPlatformEnvironmentM21181g, strM21180f, strM21180f2, language));
    }

    /* JADX INFO: renamed from: f */
    public final String m21180f(InterfaceC6792c interfaceC6792c) {
        return "file://" + interfaceC6792c.mo22545a();
    }

    /* JADX INFO: renamed from: g */
    public final FlmPlatformEnvironment m21181g(FlmPlatformEnvironment flmPlatformEnvironment, InterfaceC6792c interfaceC6792c) {
        return new b(flmPlatformEnvironment, interfaceC6792c);
    }
}
