package p459r0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p001A0.Adaptation_N92;
import p011B0.Adaptation_N94;
import p021C0.Adaptation_N95;
import p031D0.Adaptation_N96;
import p041E0.Adaptation_N97;
import p051F0.Adaptation_N99;
import p052F1.C0526a;
import p052F1.C0527b;
import p052F1.C0528c;
import p052F1.C0529d;
import p052F1.C0530e;
import p052F1.C0531f;
import p052F1.C0532g;
import p052F1.C0533h;
import p052F1.C0534i;
import p052F1.C0535j;
import p052F1.C0536k;
import p052F1.C0537l;
import p052F1.C0538m;
import p052F1.C0539n;
import p052F1.C0540o;
import p052F1.C0541p;
import p052F1.C0542q;
import p234X3.JsonSerializer2;
import p320e4.StorageKey;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p419n4.Adaptation;
import p419n4.Hansel;
import p419n4.InterfaceC9676g;
import p419n4.PreferencesHansel;
import p419n4.Timeline;
import p419n4.TimelinePoint;
import p430o4.AbstractC9808c;
import p430o4.EncryptedPreferencesAdapter;
import p430o4.PreferencesAdapter;
import p470s0.Adaptation_N100;
import p481t0.Adaptation_N101;
import p488t7.InterfaceC10177a;
import p492u0.Adaptation_N86;
import p503v0.Adaptation_N87;
import p514w0.Adaptation_N88;
import p525x0.Adaptation_N89;
import p535y0.Adaptation_N90;
import p545z0.Adaptation_N91;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r0.c, reason: use source file name */
/* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Lr0/c;", "Lr0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LX3/c;", "jsonSerializer", "<init>", "(Landroid/content/Context;LX3/c;)V", "Lr0/a;", "storageFactory", "Ln4/m;", "a", "(Lr0/a;)Ln4/m;", "Ln4/g;", "Ln4/f;", "b", "(Ln4/g;)Ln4/f;", "Landroid/content/Context;", "LX3/c;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppTimelineProviderImpl implements AppTimelineProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: r0.c$b */
    /* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo4/b;", "a", "()Lo4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<PreferencesAdapter> {

        /* JADX INFO: renamed from: r0.c$b$a */
        /* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le4/c;", "it", "Le7/E;", "a", "(Le4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<StorageKey, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f39507e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m37700a(StorageKey it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
                m37700a(storageKey);
                return Unit.f31232a;
            }
        }

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreferencesAdapter invoke() {
            return new EncryptedPreferencesAdapter(AppTimelineProviderImpl.this.context, "encrypted-certificates", a.f39507e);
        }
    }

    public AppTimelineProviderImpl(Context context, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p459r0.AppTimelineProvider
    /* JADX INFO: renamed from: a */
    public Timeline mo37696a(AppMigrationAdapterFactory storageFactory) {
        Intrinsics3.m34267g(storageFactory, "storageFactory");
        return new Timeline((Tuples<? extends TimelinePoint, ? extends Adaptation>[]) new Tuples[]{Tuples3.m27680a(new C0527b(), new Adaptation_N101(storageFactory, this.context, new b())), Tuples3.m27680a(new C0526a(), new Adaptation_N100(storageFactory, this.context, this.jsonSerializer)), Tuples3.m27680a(new C0542q(), new Adaptation_N99(storageFactory, this.jsonSerializer)), Tuples3.m27680a(new C0541p(), null), Tuples3.m27680a(new C0540o(), new Adaptation_N97(storageFactory)), Tuples3.m27680a(new C0539n(), new Adaptation_N96(storageFactory)), Tuples3.m27680a(new C0538m(), new Adaptation_N95(storageFactory, this.context)), Tuples3.m27680a(new C0537l(), new Adaptation_N94(storageFactory)), Tuples3.m27680a(new C0536k(), null), Tuples3.m27680a(new C0535j(), new Adaptation_N92(storageFactory, this.jsonSerializer)), Tuples3.m27680a(new C0534i(), new Adaptation_N91(storageFactory, this.context, this.jsonSerializer)), Tuples3.m27680a(new C0533h(), new Adaptation_N90(storageFactory, this.context)), Tuples3.m27680a(new C0532g(), new Adaptation_N89(storageFactory, this.context)), Tuples3.m27680a(new C0531f(), new Adaptation_N88(storageFactory, this.context)), Tuples3.m27680a(new C0530e(), new Adaptation_N87(storageFactory, this.context)), Tuples3.m27680a(new C0529d(), new Adaptation_N86(storageFactory, this.context)), Tuples3.m27680a(new C0528c(), null)});
    }

    @Override // p459r0.AppTimelineProvider
    /* JADX INFO: renamed from: b */
    public Hansel mo37697b(InterfaceC9676g storageFactory) {
        Intrinsics3.m34267g(storageFactory, "storageFactory");
        return new PreferencesHansel(storageFactory, new AbstractC9808c.a("base", this.context), null, 4, null);
    }
}
