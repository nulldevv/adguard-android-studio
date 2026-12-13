package p459r0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Locale;
import p330f3.FlmAdapters;
import p330f3.FlmConfigurationFactory;
import p330f3.FlmPlatformEnvironment;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r0.h, reason: use source file name */
/* JADX INFO: compiled from: LiveAppMigrationAdapterFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001\u0013B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\u001c*\u00020$H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.¨\u0006/"}, m34209d2 = {"Lr0/h;", "Lr0/a;", "Ln4/g;", "appAdapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lf3/f;", "environment", "Lr0/g;", "flmPresetMaterializer", "Lkotlin/Function1;", "Lf3/e;", "Lf3/d;", "createFlmAdapters", "<init>", "(Ln4/g;Landroid/content/Context;Lf3/f;Lr0/g;Lkotlin/jvm/functions/Function1;)V", "Lh4/c;", "info", "Lh4/a;", "a", "(Lh4/c;)Lh4/a;", "Ll4/c;", DateTokenConverter.CONVERTER_KEY, "()Ll4/c;", "Lo4/c;", "Lo4/b;", "e", "(Lo4/c;)Lo4/b;", "", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)Lo4/b;", "Lr0/f;", "preset", "c", "(Lr0/f;)Lf3/d;", "Ll4/e;", "dir", "g", "(Lf3/f;Ll4/e;)Lf3/f;", "f", "(Ll4/e;)Ljava/lang/String;", "Ln4/g;", "Landroid/content/Context;", "Lf3/f;", "Lr0/g;", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LiveAppMigrationAdapterFactory implements AppMigrationAdapterFactory, InterfaceC9676g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9676g appAdapterFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FlmPlatformEnvironment environment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FlmPresetMaterializer flmPresetMaterializer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<FlmConfigurationFactory, FlmAdapters> createFlmAdapters;

    /* JADX INFO: renamed from: r0.h$b */
    /* JADX INFO: compiled from: LiveAppMigrationAdapterFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"r0/h$b", "Lf3/f;", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "workingDirectory", DateTokenConverter.CONVERTER_KEY, "appName", "appVersion", "", "a", "()Ljava/util/List;", "compilerConditionalConstants", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements FlmPlatformEnvironment {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FlmPlatformEnvironment f39519a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String workingDirectory;

        public b(FlmPlatformEnvironment flmPlatformEnvironment, InterfaceC9496e interfaceC9496e) {
            this.f39519a = flmPlatformEnvironment;
            this.workingDirectory = interfaceC9496e.mo34366a();
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: a */
        public List<String> mo28151a() {
            return this.f39519a.mo28151a();
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: b */
        public String getAppVersion() {
            return this.f39519a.getAppVersion();
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getWorkingDirectory() {
            return this.workingDirectory;
        }

        @Override // p330f3.FlmPlatformEnvironment
        /* JADX INFO: renamed from: d */
        public String getAppName() {
            return this.f39519a.getAppName();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveAppMigrationAdapterFactory(InterfaceC9676g appAdapterFactory, Context context, FlmPlatformEnvironment environment, FlmPresetMaterializer flmPresetMaterializer, Function1<? super FlmConfigurationFactory, FlmAdapters> createFlmAdapters) {
        Intrinsics3.m34267g(appAdapterFactory, "appAdapterFactory");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(environment, "environment");
        Intrinsics3.m34267g(flmPresetMaterializer, "flmPresetMaterializer");
        Intrinsics3.m34267g(createFlmAdapters, "createFlmAdapters");
        this.appAdapterFactory = appAdapterFactory;
        this.context = context;
        this.environment = environment;
        this.flmPresetMaterializer = flmPresetMaterializer;
        this.createFlmAdapters = createFlmAdapters;
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: a */
    public DatabaseAdapter mo9076a(DatabaseInfo info) {
        Intrinsics3.m34267g(info, "info");
        return this.appAdapterFactory.mo9076a(info);
    }

    @Override // p459r0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: b */
    public PreferencesAdapter mo9077b(String name) {
        Intrinsics3.m34267g(name, "name");
        return this.appAdapterFactory.mo9080e(new AbstractC9808c.a(name, this.context));
    }

    @Override // p459r0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: c */
    public FlmAdapters mo9078c(FlmMigrationPreset preset) {
        Intrinsics3.m34267g(preset, "preset");
        InterfaceC9494c interfaceC9494cMo9079d = this.appAdapterFactory.mo9079d();
        InterfaceC9496e virtualRootDir = interfaceC9494cMo9079d.getVirtualRootDir();
        InterfaceC9496e interfaceC9496eMo34367b = virtualRootDir.mo34367b("files").mo34367b("flm");
        interfaceC9494cMo9079d.mo9409f(interfaceC9496eMo34367b);
        FlmCatalogue flmCatalogueMo37701a = this.flmPresetMaterializer.mo37701a(preset, interfaceC9494cMo9079d, virtualRootDir);
        FlmPlatformEnvironment flmPlatformEnvironmentM37709g = m37709g(this.environment, interfaceC9496eMo34367b);
        String strM37708f = m37708f(flmCatalogueMo37701a.getMetadata());
        String strM37708f2 = m37708f(flmCatalogueMo37701a.getLocales());
        String language = Locale.getDefault().getLanguage();
        Intrinsics3.m34266f(language, "getLanguage(...)");
        return this.createFlmAdapters.invoke(new FlmConfigurationFactory(flmPlatformEnvironmentM37709g, strM37708f, strM37708f2, language));
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: d */
    public InterfaceC9494c mo9079d() {
        return this.appAdapterFactory.mo9079d();
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: e */
    public PreferencesAdapter mo9080e(AbstractC9808c info) {
        Intrinsics3.m34267g(info, "info");
        return this.appAdapterFactory.mo9080e(info);
    }

    /* JADX INFO: renamed from: f */
    public final String m37708f(InterfaceC9496e interfaceC9496e) {
        return "file://" + interfaceC9496e.mo34366a();
    }

    /* JADX INFO: renamed from: g */
    public final FlmPlatformEnvironment m37709g(FlmPlatformEnvironment flmPlatformEnvironment, InterfaceC9496e interfaceC9496e) {
        return new b(flmPlatformEnvironment, interfaceC9496e);
    }
}
