package p370m0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p001A0.Adaptation_N99;
import p016B6.InterfaceC0107a;
import p238a3.JsonSerializer2;
import p323h3.StorageKey;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p380n0.Adaptation_N100;
import p390o0.Adaptation_N101;
import p400p0.Adaptation_N86;
import p410q0.Adaptation_N87;
import p413q3.Adaptation;
import p413q3.Hansel;
import p413q3.InterfaceC6946g;
import p413q3.PreferencesHansel;
import p413q3.Timeline;
import p413q3.TimelinePoint;
import p420r0.Adaptation_N88;
import p423r3.AbstractC7007c;
import p423r3.EncryptedPreferencesAdapter;
import p423r3.PreferencesAdapter;
import p430s0.Adaptation_N89;
import p440t0.Adaptation_N90;
import p450u0.Adaptation_N91;
import p451u1.C7237a;
import p451u1.C7238b;
import p451u1.C7239c;
import p451u1.C7240d;
import p451u1.C7241e;
import p451u1.C7242f;
import p451u1.C7243g;
import p451u1.C7244h;
import p451u1.C7245i;
import p451u1.C7246j;
import p451u1.C7247k;
import p451u1.C7248l;
import p451u1.C7249m;
import p451u1.C7250n;
import p451u1.C7251o;
import p451u1.C7252p;
import p451u1.C7253q;
import p460v0.Adaptation_N92;
import p470w0.Adaptation_N94;
import p480x0.Adaptation_N95;
import p490y0.Adaptation_N96;
import p500z0.Adaptation_N97;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m0.c, reason: use source file name */
/* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lm0/c;", "Lm0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "La3/c;", "jsonSerializer", "<init>", "(Landroid/content/Context;La3/c;)V", "Lm0/a;", "storageFactory", "Lq3/m;", "a", "(Lm0/a;)Lq3/m;", "Lq3/g;", "Lq3/f;", "b", "(Lq3/g;)Lq3/f;", "Landroid/content/Context;", "La3/c;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AppTimelineProviderImpl implements AppTimelineProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: m0.c$b */
    /* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lr3/b;", "a", "()Lr3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<PreferencesAdapter> {

        /* JADX INFO: renamed from: m0.c$b$a */
        /* JADX INFO: compiled from: AppTimelineProviderImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh3/c;", "it", "Lm6/E;", "a", "(Lh3/c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<StorageKey, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18061e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21169a(StorageKey it) {
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
                m21169a(storageKey);
                return Unit.f18551a;
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreferencesAdapter invoke() {
            return new EncryptedPreferencesAdapter(AppTimelineProviderImpl.this.context, "encrypted-certificates", a.f18061e);
        }
    }

    public AppTimelineProviderImpl(Context context, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p370m0.AppTimelineProvider
    /* JADX INFO: renamed from: a */
    public Timeline mo21165a(AppMigrationAdapterFactory storageFactory) {
        Intrinsics.m19859f(storageFactory, "storageFactory");
        return new Timeline((Tuples<? extends TimelinePoint, ? extends Adaptation>[]) new Tuples[]{Tuples3.m21624a(new C7238b(), new Adaptation_N101(storageFactory, this.context, new b())), Tuples3.m21624a(new C7237a(), new Adaptation_N100(storageFactory, this.context, this.jsonSerializer)), Tuples3.m21624a(new C7253q(), new Adaptation_N99(storageFactory, this.jsonSerializer)), Tuples3.m21624a(new C7252p(), null), Tuples3.m21624a(new C7251o(), new Adaptation_N97(storageFactory)), Tuples3.m21624a(new C7250n(), new Adaptation_N96(storageFactory)), Tuples3.m21624a(new C7249m(), new Adaptation_N95(storageFactory, this.context)), Tuples3.m21624a(new C7248l(), new Adaptation_N94(storageFactory)), Tuples3.m21624a(new C7247k(), null), Tuples3.m21624a(new C7246j(), new Adaptation_N92(storageFactory, this.jsonSerializer)), Tuples3.m21624a(new C7245i(), new Adaptation_N91(storageFactory, this.context, this.jsonSerializer)), Tuples3.m21624a(new C7244h(), new Adaptation_N90(storageFactory, this.context)), Tuples3.m21624a(new C7243g(), new Adaptation_N89(storageFactory, this.context)), Tuples3.m21624a(new C7242f(), new Adaptation_N88(storageFactory, this.context)), Tuples3.m21624a(new C7241e(), new Adaptation_N87(storageFactory, this.context)), Tuples3.m21624a(new C7240d(), new Adaptation_N86(storageFactory, this.context)), Tuples3.m21624a(new C7239c(), null)});
    }

    @Override // p370m0.AppTimelineProvider
    /* JADX INFO: renamed from: b */
    public Hansel mo21166b(InterfaceC6946g storageFactory) {
        Intrinsics.m19859f(storageFactory, "storageFactory");
        return new PreferencesHansel(storageFactory, new AbstractC7007c.a("base", this.context), null, 4, null);
    }
}
