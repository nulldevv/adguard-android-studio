package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import p026C5.OptionalHolder;
import p110L.StorageImpExManager;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.c0, reason: use source file name */
/* JADX INFO: compiled from: UpdateChannelViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0018\u0010.\u001a\u00020+*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"LI2/c0;", "Landroidx/lifecycle/ViewModel;", "La1/a;", "settingsManager", "LL/q;", "storageImpExManager", "Lm3/N;", "threading", "<init>", "(La1/a;LL/q;Lm3/N;)V", "Le7/E;", "j", "()V", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/storage/UpdateChannel;", "channel", "k", "(Lcom/adguard/android/storage/UpdateChannel;)V", "h", "", "e", "()Ljava/lang/String;", "a", "La1/a;", "b", "LL/q;", "Lg5/l;", "LC5/b;", "LI2/c0$a;", "c", "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", DateTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "", "Z", "showBackupDialog", "", "g", "(Lcom/adguard/android/storage/UpdateChannel;)I", "stability", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateChannelViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StorageImpExManager storageImpExManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showBackupDialog;

    /* JADX INFO: renamed from: I2.c0$a, reason: from toString */
    /* JADX INFO: compiled from: UpdateChannelViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LI2/c0$a;", "", "Lcom/adguard/android/storage/UpdateChannel;", "selectedChannel", "", "showBackupDialog", "<init>", "(Lcom/adguard/android/storage/UpdateChannel;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "b", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final UpdateChannel selectedChannel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showBackupDialog;

        public Configuration(UpdateChannel selectedChannel, boolean z9) {
            Intrinsics3.m34267g(selectedChannel, "selectedChannel");
            this.selectedChannel = selectedChannel;
            this.showBackupDialog = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final UpdateChannel getSelectedChannel() {
            return this.selectedChannel;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowBackupDialog() {
            return this.showBackupDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.selectedChannel == configuration.selectedChannel && this.showBackupDialog == configuration.showBackupDialog;
        }

        public int hashCode() {
            return (this.selectedChannel.hashCode() * 31) + Boolean.hashCode(this.showBackupDialog);
        }

        public String toString() {
            return "Configuration(selectedChannel=" + this.selectedChannel + ", showBackupDialog=" + this.showBackupDialog + ")";
        }
    }

    /* JADX INFO: renamed from: I2.c0$b */
    /* JADX INFO: compiled from: UpdateChannelViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4504a;

        static {
            int[] iArr = new int[UpdateChannel.values().length];
            try {
                iArr[UpdateChannel.Nightly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateChannel.Release.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4504a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.c0$c */
    /* JADX INFO: compiled from: UpdateChannelViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdateChannelViewModel.this.showBackupDialog = false;
            UpdateChannelViewModel.this.m5539j();
        }
    }

    /* JADX INFO: renamed from: I2.c0$d */
    /* JADX INFO: compiled from: UpdateChannelViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdateChannelViewModel.this.m5539j();
        }
    }

    /* JADX INFO: renamed from: I2.c0$e */
    /* JADX INFO: compiled from: UpdateChannelViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdateChannel f4508i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(UpdateChannel updateChannel) {
            super(0);
            this.f4508i = updateChannel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdateChannel updateChannelMo14280k2 = UpdateChannelViewModel.this.settingsManager.mo14280k2();
            if (this.f4508i == updateChannelMo14280k2) {
                return;
            }
            UpdateChannelViewModel.this.settingsManager.mo14292q3(this.f4508i);
            UpdateChannelViewModel updateChannelViewModel = UpdateChannelViewModel.this;
            updateChannelViewModel.showBackupDialog = updateChannelViewModel.m5542g(this.f4508i) < UpdateChannelViewModel.this.m5542g(updateChannelMo14280k2);
            UpdateChannelViewModel.this.m5539j();
        }
    }

    public UpdateChannelViewModel(SettingsManager settingsManager, StorageImpExManager storageImpExManager, Threading threading) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(storageImpExManager, "storageImpExManager");
        Intrinsics3.m34267g(threading, "threading");
        this.settingsManager = settingsManager;
        this.storageImpExManager = storageImpExManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("update-channel-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m5539j() {
        this.configurationHolder.m1367e(new Configuration(this.settingsManager.mo14280k2(), this.showBackupDialog));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: e */
    public final String m5540e() {
        return this.storageImpExManager.mo7331a();
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5541f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final int m5542g(UpdateChannel updateChannel) {
        int i10 = b.f4504a[updateChannel.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public final void m5543h() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m5544i() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: k */
    public final void m5545k(UpdateChannel channel) {
        Intrinsics3.m34267g(channel, "channel");
        this.singleThread.mo34931d(new e(channel));
    }
}
