package p419n4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p320e4.StorageKey;
import p320e4.SystemCallConfiguration;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseAdapterImpl;
import p353h4.DatabaseInfo;
import p397l4.InterfaceC9494c;
import p407m3.Threading;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p430o4.SharedPreferencesAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n4.d, reason: use source file name */
/* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\b\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Ln4/d;", "Ln4/g;", "Ll4/c;", "fsAdapter", "Lkotlin/Function1;", "Lh4/c;", "Lh4/a;", "createDatabase", "<init>", "(Ll4/c;Lkotlin/jvm/functions/Function1;)V", "Le4/f;", "systemCallConfiguration", "Lm3/N;", "threading", "(Ll4/c;Le4/f;Lm3/N;)V", "Lo4/c;", "info", "Lo4/b;", "e", "(Lo4/c;)Lo4/b;", "a", "(Lh4/c;)Lh4/a;", DateTokenConverter.CONVERTER_KEY, "()Ll4/c;", "Ll4/c;", "b", "Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidPlatformMigrationAdapterFactoryImpl implements InterfaceC9676g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<DatabaseInfo, DatabaseAdapter> createDatabase;

    /* JADX INFO: renamed from: n4.d$a */
    /* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/c;", "it", "Lh4/a;", "a", "(Lh4/c;)Lh4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DatabaseInfo, DatabaseAdapter> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9494c f37571e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SystemCallConfiguration f37572i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Threading f37573j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC9494c interfaceC9494c, SystemCallConfiguration systemCallConfiguration, Threading threading) {
            super(1);
            this.f37571e = interfaceC9494c;
            this.f37572i = systemCallConfiguration;
            this.f37573j = threading;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DatabaseAdapter invoke(DatabaseInfo it) {
            Intrinsics3.m34267g(it, "it");
            return new DatabaseAdapterImpl(it, this.f37571e, this.f37572i, this.f37573j);
        }
    }

    /* JADX INFO: renamed from: n4.d$b */
    /* JADX INFO: compiled from: AndroidPlatformMigrationAdapterFactoryImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le4/c;", "it", "Le7/E;", "a", "(Le4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f37574e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35390a(StorageKey it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m35390a(storageKey);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidPlatformMigrationAdapterFactoryImpl(InterfaceC9494c interfaceC9494c, Function1<? super DatabaseInfo, ? extends DatabaseAdapter> function1) {
        this.fsAdapter = interfaceC9494c;
        this.createDatabase = function1;
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: a */
    public DatabaseAdapter mo9076a(DatabaseInfo info) {
        Intrinsics3.m34267g(info, "info");
        return this.createDatabase.invoke(info);
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: d, reason: from getter */
    public InterfaceC9494c getFsAdapter() {
        return this.fsAdapter;
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: e */
    public PreferencesAdapter mo9080e(AbstractC9808c info) {
        Intrinsics3.m34267g(info, "info");
        if (info instanceof AbstractC9808c.a) {
            return new SharedPreferencesAdapter((AbstractC9808c.a) info, b.f37574e);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidPlatformMigrationAdapterFactoryImpl(InterfaceC9494c fsAdapter, SystemCallConfiguration systemCallConfiguration, Threading threading) {
        this(fsAdapter, new a(fsAdapter, systemCallConfiguration, threading));
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics3.m34267g(threading, "threading");
    }
}
