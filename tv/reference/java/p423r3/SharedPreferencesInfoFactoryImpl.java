package p423r3;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r3.f, reason: use source file name */
/* JADX INFO: compiled from: SharedPreferencesInfoFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Lr3/f;", "Lr3/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SharedPreferencesInfoFactoryImpl implements PreferencesInfoFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public SharedPreferencesInfoFactoryImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }
}
