package p172T0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p201W2.PackageManagerWrapper;
import p249b0.SamsungPaySettingsImpExData;
import p441t1.SamsungPaySettingsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T0.b, reason: use source file name */
/* JADX INFO: compiled from: SamsungPayManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m19802d2 = {"LT0/b;", "LT0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/S;", "storage", "<init>", "(Landroid/content/Context;Lt1/S;)V", "", "n1", "()Z", "Lb0/a;", "z0", "()Lb0/a;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lt1/S;", "LT0/b$a;", "e", "LT0/b$a;", "assistant", "value", "w", "setEnableSamsungPayDetection", "(Z)V", "enableSamsungPayDetection", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SamsungPayManagerImpl implements SamsungPayManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SamsungPaySettingsStorage storage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: T0.b$a */
    /* JADX INFO: compiled from: SamsungPayManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m19802d2 = {"LT0/b$a;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultSamsungPayDetection", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultSamsungPayDetection;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultSamsungPayDetection() {
            return this.defaultSamsungPayDetection;
        }
    }

    public SamsungPayManagerImpl(Context context, SamsungPaySettingsStorage storage) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(storage, "storage");
        this.context = context;
        this.storage = storage;
        this.assistant = new a();
    }

    @Override // p172T0.SamsungPayManager
    /* JADX INFO: renamed from: n1 */
    public boolean mo6214n1() {
        Set<String> setM6216a = SamsungPayManager.INSTANCE.m6216a();
        if ((setM6216a instanceof Collection) && setM6216a.isEmpty()) {
            return false;
        }
        Iterator<T> it = setM6216a.iterator();
        while (it.hasNext()) {
            if (PackageManagerWrapper.f6089a.m7317j(this.context, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // p172T0.SamsungPayManager
    /* JADX INFO: renamed from: w */
    public boolean mo6215w() {
        Boolean boolMo24400w = this.storage.mo24400w();
        return boolMo24400w != null ? boolMo24400w.booleanValue() : this.assistant.getDefaultSamsungPayDetection();
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public SamsungPaySettingsImpExData mo44P1() {
        return new SamsungPaySettingsImpExData(Boolean.valueOf(mo6215w()));
    }
}
