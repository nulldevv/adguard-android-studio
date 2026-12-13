package p251Z0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p042E1.SamsungPaySettingsStorage;
import p194T3.PackageManagerWrapper;
import p327f0.SamsungPaySettingsImpExData;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z0.b, reason: use source file name */
/* JADX INFO: compiled from: SamsungPayManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, m34209d2 = {"LZ0/b;", "LZ0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/S;", "storage", "<init>", "(Landroid/content/Context;LE1/S;)V", "", "Y7", "()Z", "Le7/E;", "S5", "()V", "Lf0/a;", "D", "()Lf0/a;", "params", "z", "(Lf0/a;)V", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LE1/S;", "LZ0/b$a;", "e", "LZ0/b$a;", "assistant", "value", "B0", "A9", "(Z)V", "enableSamsungPayDetection", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SamsungPayManagerImpl implements SamsungPayManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SamsungPaySettingsStorage storage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: Z0.b$a */
    /* JADX INFO: compiled from: SamsungPayManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m34209d2 = {"LZ0/b$a;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultSamsungPayDetection", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultSamsungPayDetection;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultSamsungPayDetection() {
            return this.defaultSamsungPayDetection;
        }
    }

    public SamsungPayManagerImpl(Context context, SamsungPaySettingsStorage storage) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        this.context = context;
        this.storage = storage;
        this.assistant = new a();
    }

    @Override // p251Z0.SamsungPayManager
    /* JADX INFO: renamed from: A9 */
    public void mo13948A9(boolean z9) {
        this.storage.mo2400C0(Boolean.valueOf(z9));
    }

    @Override // p251Z0.SamsungPayManager
    /* JADX INFO: renamed from: B0 */
    public boolean mo13949B0() {
        Boolean boolMo2399B0 = this.storage.mo2399B0();
        return boolMo2399B0 != null ? boolMo2399B0.booleanValue() : this.assistant.getDefaultSamsungPayDetection();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public SamsungPaySettingsImpExData mo1066sb() {
        return new SamsungPaySettingsImpExData(Boolean.valueOf(mo13949B0()));
    }

    @Override // p251Z0.SamsungPayManager
    /* JADX INFO: renamed from: S5 */
    public void mo13950S5() {
        this.storage.mo2400C0(null);
    }

    @Override // p251Z0.SamsungPayManager
    /* JADX INFO: renamed from: Y7 */
    public boolean mo13951Y7() {
        Set<String> setM13952a = SamsungPayManager.INSTANCE.m13952a();
        if ((setM13952a instanceof Collection) && setM13952a.isEmpty()) {
            return false;
        }
        Iterator<T> it = setM13952a.iterator();
        while (it.hasNext()) {
            if (PackageManagerWrapper.f9981a.m11488j(this.context, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(SamsungPaySettingsImpExData params) {
        boolean zBooleanValue;
        Intrinsics3.m34267g(params, "params");
        Boolean enableSamsungPayDetection = params.getEnableSamsungPayDetection();
        if (enableSamsungPayDetection == null || mo13949B0() == (zBooleanValue = enableSamsungPayDetection.booleanValue())) {
            return;
        }
        mo13948A9(zBooleanValue);
    }
}
