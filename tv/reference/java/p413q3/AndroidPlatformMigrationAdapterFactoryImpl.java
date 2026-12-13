package p413q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323h3.StorageKey;
import p323h3.SystemCallConfiguration;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseAdapterImpl;
import p353k3.DatabaseInfo;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p393o3.InterfaceC6790a;
import p402p2.Threading;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p423r3.SharedPreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q3.d, reason: use source file name */
/* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\b\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"Lq3/d;", "Lq3/g;", "Lo3/a;", "fsAdapter", "Lkotlin/Function1;", "Lk3/c;", "Lk3/a;", "createDatabase", "<init>", "(Lo3/a;Lkotlin/jvm/functions/Function1;)V", "Lh3/f;", "systemCallConfiguration", "Lp2/M;", "threading", "(Lo3/a;Lh3/f;Lp2/M;)V", "Lr3/c;", "info", "Lr3/b;", "a", "(Lr3/c;)Lr3/b;", "c", "(Lk3/c;)Lk3/a;", DateTokenConverter.CONVERTER_KEY, "()Lo3/a;", "Lo3/a;", "b", "Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidPlatformMigrationAdapterFactoryImpl implements InterfaceC6946g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<DatabaseInfo, DatabaseAdapter> createDatabase;

    /* JADX INFO: renamed from: q3.d$a */
    /* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lk3/c;", "it", "Lk3/a;", "a", "(Lk3/c;)Lk3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DatabaseInfo, DatabaseAdapter> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC6790a f19669e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SystemCallConfiguration f19670i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Threading f19671j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6790a interfaceC6790a, SystemCallConfiguration systemCallConfiguration, Threading threading) {
            super(1);
            this.f19669e = interfaceC6790a;
            this.f19670i = systemCallConfiguration;
            this.f19671j = threading;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DatabaseAdapter invoke(DatabaseInfo it) {
            Intrinsics.m19859f(it, "it");
            return new DatabaseAdapterImpl(it, this.f19669e, this.f19670i, this.f19671j);
        }
    }

    /* JADX INFO: renamed from: q3.d$b */
    /* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh3/c;", "it", "Lm6/E;", "a", "(Lh3/c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f19672e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23358a(StorageKey it) {
            Intrinsics.m19859f(it, "it");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m23358a(storageKey);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPlatformMigrationAdapterFactoryImpl(InterfaceC6790a interfaceC6790a, Function1<? super DatabaseInfo, ? extends DatabaseAdapter> function1) {
        this.fsAdapter = interfaceC6790a;
        this.createDatabase = function1;
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: a */
    public PreferencesAdapter mo21177a(AbstractC7007c info) {
        Intrinsics.m19859f(info, "info");
        if (info instanceof AbstractC7007c.a) {
            return new SharedPreferencesAdapter((AbstractC7007c.a) info, b.f19672e);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: c */
    public DatabaseAdapter mo21178c(DatabaseInfo info) {
        Intrinsics.m19859f(info, "info");
        return this.createDatabase.invoke(info);
    }

    @Override // p413q3.InterfaceC6946g
    /* JADX INFO: renamed from: d, reason: from getter */
    public InterfaceC6790a getFsAdapter() {
        return this.fsAdapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidPlatformMigrationAdapterFactoryImpl(InterfaceC6790a fsAdapter, SystemCallConfiguration systemCallConfiguration, Threading threading) {
        this(fsAdapter, new a(fsAdapter, systemCallConfiguration, threading));
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics.m19859f(threading, "threading");
    }
}
