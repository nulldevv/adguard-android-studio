package p025C4;

import android.app.Activity;
import ch.qos.logback.core.joran.action.Action;
import p005A4.SingleChoiceDialogInflater;
import p035D4.Recycler2;
import p035D4.Recycler3;
import p323e7.Unit;
import p407m3.Bus;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p539y4.DialogThemeStrategy;
import p539y4.DialogType;
import p555I4.DialogViewModel7;
import p555I4.DialogViewModel8;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C4.k, reason: use source file name */
/* JADX INFO: compiled from: SingleChoiceDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002B9\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"LC4/k;", "T", "LC4/a;", "LC4/m;", "LA4/C;", "LI4/n;", "LI4/m;", "Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Ly4/f;", "themeStrategy", "Lm3/e;", "bus", "Ly4/e;", "dialogLaunchGuard", "", "sourceViewHash", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V", "Lkotlin/Function1;", "LD4/q;", "Le7/E;", "block", "A", "(Lkotlin/jvm/functions/Function1;)V", "z", "()LC4/m;", "LD4/p;", "v", "LD4/p;", "recyclerConfig", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SingleChoiceDialogPackager<T> extends AbstractDialogPackager<SettingsBundle3<?>, SingleChoiceDialogInflater, DialogViewModel8, DialogViewModel7> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Recycler2<T> recyclerConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChoiceDialogPackager(Activity activity, String name, DialogThemeStrategy themeStrategy, Bus bus, DialogLaunchGuard dialogLaunchGuard, Integer num) {
        super(activity, bus, dialogLaunchGuard, name, Reflection.m34216b(DialogViewModel8.class), new DialogViewModel7(), DialogType.SingleChoice, themeStrategy, num);
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dialogLaunchGuard, "dialogLaunchGuard");
    }

    /* JADX INFO: renamed from: A */
    public final void m1356A(Function1<? super Recycler3<T>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Recycler3 recycler3 = new Recycler3();
        block.invoke(recycler3);
        this.recyclerConfig = recycler3.m1797b();
    }

    @Override // p025C4.AbstractDialogPackager
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public SettingsBundle3<T> mo1275i() {
        Recycler2<T> recycler2 = this.recyclerConfig;
        if (recycler2 == null) {
            throw new IllegalArgumentException("Adapter is not configured");
        }
        DialogInterface.f<Dialog> fVarM1286t = m1286t();
        m1284r();
        return new SettingsBundle3<>(fVarM1286t, null, m1283q(), m1282p(), m1285s(), getTitle(), m1281o().m1363a(), getRounded(), getHideNotificationPanel(), getCancelableOnTouchOutside(), recycler2);
    }
}
