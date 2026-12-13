package androidx.window.layout;

import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2, reason: use source file name */
/* JADX INFO: compiled from: SafeWindowLayoutComponentProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "invoke"}, m19803k = 3, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class SafeWindowLayoutComponentProvider2 extends Lambda implements InterfaceC0107a<WindowLayoutComponent> {
    public static final SafeWindowLayoutComponentProvider2 INSTANCE = new SafeWindowLayoutComponentProvider2();

    public SafeWindowLayoutComponentProvider2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p016B6.InterfaceC0107a
    public final WindowLayoutComponent invoke() {
        ClassLoader classLoader = SafeWindowLayoutComponentProvider.class.getClassLoader();
        if (classLoader == null || !SafeWindowLayoutComponentProvider.INSTANCE.canUseWindowLayoutComponent(classLoader)) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
