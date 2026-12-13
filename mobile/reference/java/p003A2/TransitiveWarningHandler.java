package p003A2;

import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p281b5.DefaultSnackbarWrapper;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A2.b, reason: use source file name */
/* JADX INFO: compiled from: TransitiveWarningHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LA2/b;", "", "Landroid/view/View;", "rootView", "", "LA2/a;", "warnings", "<init>", "(Landroid/view/View;Ljava/util/List;)V", "", "c", "()Z", "Le7/E;", "b", "()V", "a", "Landroid/view/View;", "Ljava/util/List;", "Lb5/a;", "Lb5/a;", "snackBar", DateTokenConverter.CONVERTER_KEY, "LA2/a;", "currentShownWarning", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "showWarningBundleHashCodes", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TransitiveWarningHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View rootView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<TransitiveWarningBundle> warnings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DefaultSnackbarWrapper snackBar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TransitiveWarningBundle currentShownWarning;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ArrayList<Integer> showWarningBundleHashCodes;

    /* JADX INFO: renamed from: A2.b$a */
    /* JADX INFO: compiled from: TransitiveWarningHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TransitiveWarningBundle f129i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransitiveWarningBundle transitiveWarningBundle) {
            super(1);
            this.f129i = transitiveWarningBundle;
        }

        /* JADX INFO: renamed from: a */
        public final void m106a(View it) {
            Intrinsics3.m34267g(it, "it");
            TransitiveWarningHandler.this.m104b();
            this.f129i.m96f().invoke(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m106a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: A2.b$b */
    /* JADX INFO: compiled from: TransitiveWarningHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TransitiveWarningBundle f131i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TransitiveWarningBundle transitiveWarningBundle) {
            super(1);
            this.f131i = transitiveWarningBundle;
        }

        /* JADX INFO: renamed from: a */
        public final void m107a(View it) {
            Intrinsics3.m34267g(it, "it");
            TransitiveWarningHandler.this.currentShownWarning = null;
            this.f131i.m97g().invoke(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m107a(view);
            return Unit.f31232a;
        }
    }

    public TransitiveWarningHandler(View rootView, List<TransitiveWarningBundle> warnings) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(warnings, "warnings");
        this.rootView = rootView;
        this.warnings = warnings;
        this.showWarningBundleHashCodes = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public final void m104b() {
        if (this.currentShownWarning == null) {
            return;
        }
        this.currentShownWarning = null;
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackBar;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15551c(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final boolean m105c() {
        Object next;
        Iterator<T> it = this.warnings.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitiveWarningBundle transitiveWarningBundle = (TransitiveWarningBundle) next;
            if (transitiveWarningBundle.m100j().invoke().booleanValue() && transitiveWarningBundle.getSnackMessage() != null) {
                break;
            }
        }
        TransitiveWarningBundle transitiveWarningBundle2 = (TransitiveWarningBundle) next;
        if (transitiveWarningBundle2 == null) {
            m104b();
            return false;
        }
        if ((transitiveWarningBundle2.getShowSnackOnlyOnce() && this.showWarningBundleHashCodes.contains(Integer.valueOf(transitiveWarningBundle2.hashCode()))) || Intrinsics3.m34262b(this.currentShownWarning, transitiveWarningBundle2)) {
            return true;
        }
        B bM14365u = new Snack(this.rootView).m14365u(transitiveWarningBundle2.getSnackMessage(), new a(transitiveWarningBundle2));
        Snack snack = (Snack) bM14365u;
        if (transitiveWarningBundle2.getSnackActionText() != null && transitiveWarningBundle2.m97g() != null) {
            snack.m14379E(transitiveWarningBundle2.getSnackActionText(), new b(transitiveWarningBundle2));
        }
        this.snackBar = ((Snack) ((Snack) SnackMessageBuilder.a.m14393b((SnackMessageBuilder) bM14365u, transitiveWarningBundle2.getStartIcon(), false, 2, null)).mo14386b(true, transitiveWarningBundle2.m92b()).m14356k(transitiveWarningBundle2.getDuration())).m14355j();
        this.currentShownWarning = transitiveWarningBundle2;
        this.showWarningBundleHashCodes.add(Integer.valueOf(transitiveWarningBundle2.hashCode()));
        InterfaceC10177a<Unit> interfaceC10177aM93c = transitiveWarningBundle2.m93c();
        if (interfaceC10177aM93c != null) {
            interfaceC10177aM93c.invoke();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackBar;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15551c(true);
        }
        return true;
    }
}
