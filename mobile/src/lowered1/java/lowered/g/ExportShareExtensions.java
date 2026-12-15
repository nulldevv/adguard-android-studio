package lowered.g;

/** ExportShareExtensions.kt (g.h) */
public final class ExportShareExtensions {

    /** a(Landroid/app/Activity;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "chooserTitle";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "onError";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = api.g.ExportShareExtensions$c.$allocate();
        ((api.g.ExportShareExtensions$c) o0).$init(arg1);
        api.g.ExportShareExtensions.c(o0, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/view/View;I)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "chooserTitle";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = api.g.ExportShareExtensions$a.$allocate();
        ((api.g.ExportShareExtensions$a) o0).$init(arg1);
        arg1 = api.g.ExportShareExtensions$b.$allocate();
        ((api.g.ExportShareExtensions$b) arg1).$init(arg5, arg6);
        api.g.ExportShareExtensions.c(o0, arg2, arg3, arg4, arg1);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V */
    public static void c(Object startActivity, Object fileName, Object uri, Object chooserTitle, Object onError) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = "android.intent.action.SEND";
                    o0 = ((api.android.content.Intent) o0).setAction(o1);
                    o1 = "android.intent.extra.STREAM";
                    uri = ((api.android.content.Intent) o0).putExtra$6(o1, uri);
                    if (fileName == null) { block = 2; continue; }
                case 1:
                    o0 = "android.intent.extra.TEXT";
                    ((api.android.content.Intent) uri).putExtra$2(o0, fileName);
                case 2:
                    fileName = api.B5.MimeType.Application_Zip;
                    fileName = ((api.B5.MimeType) fileName).getMime();
                    fileName = ((api.android.content.Intent) uri).setType(fileName);
                    uri = "setType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(fileName, uri);
                case 3:
                    try {
                        fileName = api.android.content.Intent.createChooser(fileName, chooserTitle);
                        uri = "createChooser(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(fileName, uri);
                        ((api.kotlin.jvm.functions.Function1) startActivity).invoke(fileName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.t7.Functions$a) onError).invoke();
                case 6:
                    return;
            }
        }
    }
}
