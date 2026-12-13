package p025C4;

import android.app.Activity;
import androidx.annotation.LayoutRes;
import ch.qos.logback.core.joran.action.Action;
import p005A4.DefaultDialogInflater;
import p035D4.Buttons3;
import p035D4.ViewConfiguration2;
import p035D4.ViewConfiguration3;
import p323e7.Unit;
import p407m3.Bus;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p539y4.DialogThemeStrategy;
import p539y4.DialogType;
import p555I4.DialogViewModel;
import p555I4.DialogViewModel2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C4.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001B9\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001d\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u00102\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010\u001f\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u00102\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)¨\u0006-"}, m34209d2 = {"LC4/b;", "LC4/a;", "LC4/d;", "LA4/t;", "LI4/c;", "LI4/b;", "Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Ly4/f;", "themeStrategy", "Lm3/e;", "bus", "Ly4/e;", "dialogLaunchGuard", "", "sourceViewHash", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V", "Lkotlin/Function1;", "LD4/g;", "Le7/E;", "block", "A", "(Lkotlin/jvm/functions/Function1;)V", "layoutId", "LD4/s;", "Ly4/b;", "D", "(ILkotlin/jvm/functions/Function1;)V", "C", "B", "(I)V", "z", "()LC4/d;", "v", "LD4/g;", "buttons", "LD4/r;", "w", "LD4/r;", "preview", "x", "customView", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultDialogPackager extends AbstractDialogPackager<SettingsBundle, DefaultDialogInflater, DialogViewModel2, DialogViewModel> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Buttons3 buttons;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ViewConfiguration2<Dialog> preview;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ViewConfiguration2<Dialog> customView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDialogPackager(Activity activity, String name, DialogThemeStrategy themeStrategy, Bus bus, DialogLaunchGuard dialogLaunchGuard, Integer num) {
        super(activity, bus, dialogLaunchGuard, name, Reflection.m34216b(DialogViewModel2.class), new DialogViewModel(), DialogType.Default, themeStrategy, num);
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dialogLaunchGuard, "dialogLaunchGuard");
        this.buttons = new Buttons3(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m1295E(DefaultDialogPackager defaultDialogPackager, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        defaultDialogPackager.m1299D(i10, function1);
    }

    /* JADX INFO: renamed from: A */
    public final void m1296A(Function1<? super Buttons3, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Buttons3 buttons3 = new Buttons3(getActivity());
        block.invoke(buttons3);
        this.buttons = buttons3;
    }

    /* JADX INFO: renamed from: B */
    public final void m1297B(@LayoutRes int layoutId) {
        this.customView = new ViewConfiguration3(layoutId).m1807b();
    }

    /* JADX INFO: renamed from: C */
    public final void m1298C(@LayoutRes int layoutId, Function1<? super ViewConfiguration3<Dialog>, Unit> block) {
        ViewConfiguration3 viewConfiguration3 = new ViewConfiguration3(layoutId);
        if (block != null) {
            block.invoke(viewConfiguration3);
        }
        this.customView = viewConfiguration3.m1807b();
    }

    /* JADX INFO: renamed from: D */
    public final void m1299D(@LayoutRes int layoutId, Function1<? super ViewConfiguration3<Dialog>, Unit> block) {
        ViewConfiguration3 viewConfiguration3 = new ViewConfiguration3(layoutId);
        if (block != null) {
            block.invoke(viewConfiguration3);
        }
        this.preview = viewConfiguration3.m1807b();
    }

    @Override // p025C4.AbstractDialogPackager
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public SettingsBundle mo1275i() {
        DialogInterface.f<Dialog> fVarM1286t = m1286t();
        m1284r();
        return new SettingsBundle(fVarM1286t, null, m1283q(), m1282p(), m1285s(), getTitle(), m1281o().m1363a(), getRounded(), getHideNotificationPanel(), getCancelableOnTouchOutside(), this.preview, this.customView, this.buttons);
    }
}
