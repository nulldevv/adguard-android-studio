package p430o4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o4.f, reason: use source file name */
/* JADX INFO: compiled from: SharedPreferencesInfoFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lo4/f;", "Lo4/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", Action.NAME_ATTRIBUTE, "Lo4/c;", "a", "(Ljava/lang/String;)Lo4/c;", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SharedPreferencesInfoFactoryImpl implements PreferencesInfoFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public SharedPreferencesInfoFactoryImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p430o4.PreferencesInfoFactory
    /* JADX INFO: renamed from: a */
    public AbstractC9808c mo36310a(String name) {
        return new AbstractC9808c.a(name, this.context);
    }
}
