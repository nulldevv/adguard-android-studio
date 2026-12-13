package p547z2;

import android.view.View;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import java.util.Iterator;
import java.util.List;
import p266a5.Snack;
import p281b5.DefaultSnackbarWrapper;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z2.b, reason: use source file name */
/* JADX INFO: compiled from: SerialSnackHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lz2/b;", "", "Landroid/view/View;", "rootView", "", "Lz2/a;", "snacks", "<init>", "(Landroid/view/View;Ljava/util/List;)V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "Le7/E;", "b", "()V", "Lb5/a;", "c", "(Lb5/a;)V", "a", "Landroid/view/View;", "Ljava/util/List;", "Lb5/a;", "snackBar", "Lz2/a;", "currentSnackBundle", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SerialSnackHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View rootView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<SerialSnackBundle> snacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DefaultSnackbarWrapper snackBar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public SerialSnackBundle currentSnackBundle;

    /* JADX INFO: renamed from: z2.b$a */
    /* JADX INFO: compiled from: SerialSnackHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"z2/b$a", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "onDismissed", "(Lcom/google/android/material/snackbar/Snackbar;I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends BaseTransientBottomBar.BaseCallback<Snackbar> {
        public a() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar transientBottomBar, int event) {
            SerialSnackBundle serialSnackBundle;
            InterfaceC10177a<Unit> interfaceC10177aM40702b;
            super.onDismissed(transientBottomBar, event);
            if (event != 0 || (serialSnackBundle = SerialSnackHandler.this.currentSnackBundle) == null || (interfaceC10177aM40702b = serialSnackBundle.m40702b()) == null) {
                return;
            }
            interfaceC10177aM40702b.invoke();
        }
    }

    /* JADX INFO: renamed from: z2.b$b */
    /* JADX INFO: compiled from: SerialSnackHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SerialSnackBundle f42346e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SerialSnackHandler f42347i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SerialSnackBundle serialSnackBundle, SerialSnackHandler serialSnackHandler) {
            super(1);
            this.f42346e = serialSnackBundle;
            this.f42347i = serialSnackHandler;
        }

        /* JADX INFO: renamed from: a */
        public final void m40713a(View it) {
            Unit unit;
            Intrinsics3.m34267g(it, "it");
            InterfaceC10177a<Unit> interfaceC10177aM40708h = this.f42346e.m40708h();
            if (interfaceC10177aM40708h != null) {
                interfaceC10177aM40708h.invoke();
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.f42347i.m40710b();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m40713a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: z2.b$c */
    /* JADX INFO: compiled from: SerialSnackHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SerialSnackBundle f42348e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SerialSnackBundle serialSnackBundle) {
            super(1);
            this.f42348e = serialSnackBundle;
        }

        /* JADX INFO: renamed from: a */
        public final void m40714a(View it) {
            Intrinsics3.m34267g(it, "it");
            this.f42348e.m40705e().invoke();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m40714a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: z2.b$d */
    /* JADX INFO: compiled from: SerialSnackHandler.kt */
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
            SerialSnackHandler.this.m40710b();
        }
    }

    public SerialSnackHandler(View rootView, List<SerialSnackBundle> snacks) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(snacks, "snacks");
        this.rootView = rootView;
        this.snacks = snacks;
    }

    /* JADX INFO: renamed from: b */
    public final void m40710b() {
        InterfaceC10177a<Unit> interfaceC10177aM40701a;
        SerialSnackBundle serialSnackBundle = this.currentSnackBundle;
        if (serialSnackBundle != null && (interfaceC10177aM40701a = serialSnackBundle.m40701a()) != null) {
            interfaceC10177aM40701a.invoke();
        }
        this.currentSnackBundle = null;
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackBar;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15551c(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m40711c(DefaultSnackbarWrapper defaultSnackbarWrapper) {
        defaultSnackbarWrapper.getSnackbar().addCallback(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final boolean m40712d() {
        Object next;
        Iterator<T> it = this.snacks.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SerialSnackBundle) next).m40704d().invoke().booleanValue());
        SerialSnackBundle serialSnackBundle = (SerialSnackBundle) next;
        if (serialSnackBundle == null) {
            return false;
        }
        if (Intrinsics3.m34262b(this.currentSnackBundle, serialSnackBundle)) {
            return true;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) ((Snack) new Snack(this.rootView).m14365u(serialSnackBundle.getSnackMessage(), new b(serialSnackBundle, this))).m14379E(serialSnackBundle.getSnackActionText(), new c(serialSnackBundle)).m14367w(new d())).m14356k(-2)).m14355j();
        this.snackBar = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            m40711c(defaultSnackbarWrapperM14355j);
        }
        this.currentSnackBundle = serialSnackBundle;
        InterfaceC10177a<Unit> interfaceC10177aM40703c = serialSnackBundle.m40703c();
        if (interfaceC10177aM40703c != null) {
            interfaceC10177aM40703c.invoke();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackBar;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15551c(true);
        }
        return true;
    }
}
