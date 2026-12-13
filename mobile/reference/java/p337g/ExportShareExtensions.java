package p337g;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import p016B5.MimeType2;
import p266a5.Snack;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g.h, reason: use source file name */
/* JADX INFO: compiled from: ExportShareExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0010\u001a\u00020\n*\u00020\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001aK\u0010\u0015\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u00122\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Landroidx/fragment/app/Fragment;", "", "fileName", "Landroid/net/Uri;", "uri", "chooserTitle", "Landroid/view/View;", "rootView", "", "errorMessageRes", "Le7/E;", "b", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/view/View;I)V", "Landroid/app/Activity;", "Lkotlin/Function0;", "onError", "a", "(Landroid/app/Activity;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V", "Lkotlin/Function1;", "Landroid/content/Intent;", "startActivity", "c", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ExportShareExtensions {

    /* JADX INFO: renamed from: g.h$a */
    /* JADX INFO: compiled from: ExportShareExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Intent, Unit> {
        public a(Object obj) {
            super(1, obj, Fragment.class, "startActivity", "startActivity(Landroid/content/Intent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m28741b(Intent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Fragment) this.receiver).startActivity(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            m28741b(intent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g.h$b */
    /* JADX INFO: compiled from: ExportShareExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f32012e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f32013i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, int i10) {
            super(0);
            this.f32012e = view;
            this.f32013i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((Snack) new Snack(this.f32012e).m14362r(this.f32013i)).m14369y();
        }
    }

    /* JADX INFO: renamed from: g.h$c */
    /* JADX INFO: compiled from: ExportShareExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Intent, Unit> {
        public c(Object obj) {
            super(1, obj, Activity.class, "startActivity", "startActivity(Landroid/content/Intent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m28742b(Intent intent) {
            ((Activity) this.receiver).startActivity(intent);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            m28742b(intent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28738a(Activity activity, String str, Uri uri, String chooserTitle, InterfaceC10177a<Unit> onError) {
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(chooserTitle, "chooserTitle");
        Intrinsics3.m34267g(onError, "onError");
        m28740c(new c(activity), str, uri, chooserTitle, onError);
    }

    /* JADX INFO: renamed from: b */
    public static final void m28739b(Fragment fragment, String str, Uri uri, String chooserTitle, View rootView, @StringRes int i10) {
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(chooserTitle, "chooserTitle");
        Intrinsics3.m34267g(rootView, "rootView");
        m28740c(new a(fragment), str, uri, chooserTitle, new b(rootView, i10));
    }

    /* JADX INFO: renamed from: c */
    public static final void m28740c(Function1<? super Intent, Unit> function1, String str, Uri uri, String str2, InterfaceC10177a<Unit> interfaceC10177a) {
        Intent intentPutExtra = new Intent().setAction("android.intent.action.SEND").putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intentPutExtra.putExtra("android.intent.extra.TEXT", str);
        }
        Intent type = intentPutExtra.setType(MimeType2.Application_Zip.getMime());
        Intrinsics3.m34266f(type, "setType(...)");
        try {
            Intent intentCreateChooser = Intent.createChooser(type, str2);
            Intrinsics3.m34266f(intentCreateChooser, "createChooser(...)");
            function1.invoke(intentCreateChooser);
        } catch (Throwable unused) {
            interfaceC10177a.invoke();
        }
    }
}
