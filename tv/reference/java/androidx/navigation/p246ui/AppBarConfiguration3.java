package androidx.navigation.p246ui;

import ch.qos.logback.core.net.SyslogConstants;
import p016B6.InterfaceC0107a;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0, reason: use source file name */
/* JADX INFO: compiled from: AppBarConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
public final class AppBarConfiguration3 implements AppBarConfiguration.OnNavigateUpListener, FunctionAdapter {
    private final /* synthetic */ InterfaceC0107a function;

    public AppBarConfiguration3(InterfaceC0107a function) {
        Intrinsics.m19859f(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AppBarConfiguration.OnNavigateUpListener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p522kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.navigation.ui.AppBarConfiguration.OnNavigateUpListener
    public final /* synthetic */ boolean onNavigateUp() {
        return ((Boolean) this.function.invoke()).booleanValue();
    }
}
