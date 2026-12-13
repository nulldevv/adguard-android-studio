package p340g2;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.net.URI;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p043E2.FileNameExtractor;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p505v2.PrivateBrowserDialog;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: g2.b, reason: use source file name */
/* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\u0013\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016\u001aI\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aI\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001aS\u0010#\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$\u001aI\u0010%\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b%\u0010 \u001a/\u0010(\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010*\u001a\u00020\n*\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+¨\u0006,"}, m34209d2 = {"Lg2/a;", "Landroid/app/Activity;", "activity", "Landroid/graphics/drawable/Drawable;", "icon", "Lv2/p;", "dialogType", "", "c", "(Lg2/a;Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Lv2/p;)Z", "", "url", "browserUrl", "jsMessage", "Landroid/webkit/JsResult;", "result", "Lkotlin/Function0;", "Le7/E;", "customAction", "f", "(Lg2/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V", "k", "(Lg2/a;Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/webkit/WebView;", "view", "Lkotlin/Function1;", "Lv2/p$g;", "handler", "host", "j", "(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "e", "(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V", "defaultValue", "Landroid/webkit/JsPromptResult;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V", "h", "contentDisposition", "mimetype", DateTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToPrivateBrowserDialogsExtensions {

    /* JADX INFO: renamed from: g2.b$a */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32060e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32061i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Activity f32062j;

        /* JADX INFO: renamed from: g2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11584a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32063e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11584a(String str) {
                super(1);
                this.f32063e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                return this.f32063e;
            }
        }

        /* JADX INFO: renamed from: g2.b$a$b */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "a", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f32064e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m28831a(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28831a(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$a$c */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32065e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f32066i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Activity f32067j;

            /* JADX INFO: renamed from: g2.b$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11585a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f32068e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f32069i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Activity f32070j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11585a(String str, String str2, Activity activity) {
                    super(1);
                    this.f32068e = str;
                    this.f32069i = str2;
                    this.f32070j = activity;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28834c(String url, String downloadFileName, Activity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(url, "$url");
                    Intrinsics3.m34267g(downloadFileName, "$downloadFileName");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    DownloadManager.Request destinationInExternalPublicDir = new DownloadManager.Request(Uri.parse(url)).setNotificationVisibility(1).setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, downloadFileName);
                    DownloadManager downloadManager = (DownloadManager) ContextCompat.getSystemService(activity, DownloadManager.class);
                    if (downloadManager != null) {
                        downloadManager.enqueue(destinationInExternalPublicDir);
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28835b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29458Vs);
                    final String str = this.f32068e;
                    final String str2 = this.f32069i;
                    final Activity activity = this.f32070j;
                    positive.m1757e(new DialogInterface.b() { // from class: g2.c
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.a.c.C11585a.m28834c(str, str2, activity, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28835b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: g2.b$a$c$b */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f32071e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28837c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28838b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30643xf);
                    neutral.m1757e(new DialogInterface.b() { // from class: g2.d
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.a.c.b.m28837c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28838b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, Activity activity) {
                super(1);
                this.f32065e = str;
                this.f32066i = str2;
                this.f32067j = activity;
            }

            /* JADX INFO: renamed from: a */
            public final void m28832a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11585a(this.f32065e, this.f32066i, this.f32067j));
                buttons.m1770o(b.f32071e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28832a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Activity activity) {
            super(1);
            this.f32060e = str;
            this.f32061i = str2;
            this.f32062j = activity;
        }

        /* JADX INFO: renamed from: a */
        public final void m28829a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29500Ws);
            defaultDialog.m1281o().m1317i(new C11584a(this.f32060e));
            defaultDialog.m1298C(C7991g.f28406q, b.f32064e);
            defaultDialog.m1296A(new c(this.f32061i, this.f32060e, this.f32062j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28829a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g2.b$b */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Drawable f32072e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32073i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ WebView f32074j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f32075k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ JsResult f32076l;

        /* JADX INFO: renamed from: g2.b$b$a */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f32077e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable) {
                super(1);
                this.f32077e = drawable;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28843c(Drawable drawable, View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m28844b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                final Drawable drawable = this.f32077e;
                preview.m1806a(new ViewConfiguration() { // from class: g2.f
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.b.a.m28843c(drawable, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28844b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11586b extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32078e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ WebView f32079i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11586b(String str, WebView webView) {
                super(1);
                this.f32078e = str;
                this.f32079i = webView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29332Ss;
                String url = this.f32078e;
                if (url == null) {
                    WebView webView = this.f32079i;
                    url = webView != null ? webView.getUrl() : null;
                }
                String string = context.getString(i10, RelatedToPrivateBrowserDialogsExtensions.m28819b(url, ""));
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: g2.b$b$c */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32080e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f32080e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String str = this.f32080e;
                return str != null ? str : "";
            }
        }

        /* JADX INFO: renamed from: g2.b$b$d */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f32081e = new d();

            /* JADX INFO: renamed from: g2.b$b$d$a */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f32082e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28849c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28850b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30686yf);
                    positive.m1757e(new DialogInterface.b() { // from class: g2.g
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.b.d.a.m28849c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28850b(buttons2);
                    return Unit.f31232a;
                }
            }

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m28847a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f32082e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28847a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Drawable drawable, String str, WebView webView, String str2, JsResult jsResult) {
            super(1);
            this.f32072e = drawable;
            this.f32073i = str;
            this.f32074j = webView;
            this.f32075k = str2;
            this.f32076l = jsResult;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28840c(JsResult jsResult, Dialog it) {
            Intrinsics3.m34267g(it, "it");
            if (jsResult != null) {
                jsResult.confirm();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m28841b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1299D(C7991g.f28437u2, new a(this.f32072e));
            defaultDialog.getTitle().m29806j(new C11586b(this.f32073i, this.f32074j));
            defaultDialog.m1281o().m1317i(new c(this.f32075k));
            defaultDialog.m1296A(d.f32081e);
            final JsResult jsResult = this.f32076l;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: g2.e
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToPrivateBrowserDialogsExtensions.b.m28840c(jsResult, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28841b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g2.b$c */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f32083e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: g2.b$d */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32084e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32085i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32086j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ JsResult f32087k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC10177a<Unit> f32088l;

        /* JADX INFO: renamed from: g2.b$d$a */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32089e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f32089e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String str = this.f32089e;
                if (str != null) {
                    return str;
                }
                String string = context.getString(C7996l.f28996Ks);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: g2.b$d$b */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f32090e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ JsResult f32091i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f32092j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f32093k;

            /* JADX INFO: renamed from: g2.b$d$b$a */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f32094e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ JsResult f32095i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f32096j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC10177a<Unit> f32097k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(boolean z9, JsResult jsResult, Ref ref, InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f32094e = z9;
                    this.f32095i = jsResult;
                    this.f32096j = ref;
                    this.f32097k = interfaceC10177a;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28857c(JsResult jsResult, Ref resultUsed, InterfaceC10177a customAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(resultUsed, "$resultUsed");
                    Intrinsics3.m34267g(customAction, "$customAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (jsResult != null) {
                        jsResult.confirm();
                    }
                    resultUsed.f36704e = true;
                    customAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28858b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(this.f32094e ? C7996l.f29206Ps : C7996l.f29164Os);
                    final JsResult jsResult = this.f32095i;
                    final Ref ref = this.f32096j;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f32097k;
                    negative.m1757e(new DialogInterface.b() { // from class: g2.i
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.d.b.a.m28857c(jsResult, ref, interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28858b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: g2.b$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11587b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f32098e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11587b(boolean z9) {
                    super(1);
                    this.f32098e = z9;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28860c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28861b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(this.f32098e ? C7996l.f30643xf : C7996l.f29290Rs);
                    neutral.m1757e(new DialogInterface.b() { // from class: g2.j
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.d.b.C11587b.m28860c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28861b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z9, JsResult jsResult, Ref ref, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f32090e = z9;
                this.f32091i = jsResult;
                this.f32092j = ref;
                this.f32093k = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m28855a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new a(this.f32090e, this.f32091i, this.f32092j, this.f32093k));
                buttons.m1770o(new C11587b(this.f32090e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28855a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, String str3, JsResult jsResult, InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f32084e = str;
            this.f32085i = str2;
            this.f32086j = str3;
            this.f32087k = jsResult;
            this.f32088l = interfaceC10177a;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28852c(Ref resultUsed, JsResult jsResult, Dialog it) {
            Intrinsics3.m34267g(resultUsed, "$resultUsed");
            Intrinsics3.m34267g(it, "it");
            if (resultUsed.f36704e || jsResult == null) {
                return;
            }
            jsResult.cancel();
        }

        /* JADX INFO: renamed from: b */
        public final void m28853b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            String str = this.f32084e;
            boolean z9 = str != null && Intrinsics3.m34262b(str, this.f32085i);
            final Ref ref = new Ref();
            defaultDialog.getTitle().m29804h(z9 ? C7996l.f29080Ms : C7996l.f29038Ls);
            defaultDialog.m1281o().m1317i(new a(this.f32086j));
            defaultDialog.m1296A(new b(z9, this.f32087k, ref, this.f32088l));
            final JsResult jsResult = this.f32087k;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: g2.h
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToPrivateBrowserDialogsExtensions.d.m28852c(ref, jsResult, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28853b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g2.b$e */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Drawable f32099e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32100i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ WebView f32101j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f32102k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ JsResult f32103l;

        /* JADX INFO: renamed from: g2.b$e$a */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f32104e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable) {
                super(1);
                this.f32104e = drawable;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m28866c(Drawable drawable, View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m28867b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                final Drawable drawable = this.f32104e;
                preview.m1806a(new ViewConfiguration() { // from class: g2.l
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.e.a.m28866c(drawable, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28867b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$e$b */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32105e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ WebView f32106i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, WebView webView) {
                super(1);
                this.f32105e = str;
                this.f32106i = webView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29332Ss;
                String url = this.f32105e;
                if (url == null) {
                    WebView webView = this.f32106i;
                    url = webView != null ? webView.getUrl() : null;
                }
                String string = context.getString(i10, RelatedToPrivateBrowserDialogsExtensions.m28819b(url, ""));
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: g2.b$e$c */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32107e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f32107e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String str = this.f32107e;
                return str != null ? str : "";
            }
        }

        /* JADX INFO: renamed from: g2.b$e$d */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JsResult f32108e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref f32109i;

            /* JADX INFO: renamed from: g2.b$e$d$a */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ JsResult f32110e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref f32111i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(JsResult jsResult, Ref ref) {
                    super(1);
                    this.f32110e = jsResult;
                    this.f32111i = ref;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28872c(JsResult jsResult, Ref resultUsed, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(resultUsed, "$resultUsed");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (jsResult != null) {
                        jsResult.confirm();
                    }
                    resultUsed.f36704e = true;
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28873b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30686yf);
                    final JsResult jsResult = this.f32110e;
                    final Ref ref = this.f32111i;
                    positive.m1757e(new DialogInterface.b() { // from class: g2.m
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.e.d.a.m28872c(jsResult, ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28873b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: g2.b$e$d$b */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f32112e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28875c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28876b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30643xf);
                    neutral.m1757e(new DialogInterface.b() { // from class: g2.n
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.e.d.b.m28875c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28876b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(JsResult jsResult, Ref ref) {
                super(1);
                this.f32108e = jsResult;
                this.f32109i = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m28870a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f32108e, this.f32109i));
                buttons.m1770o(b.f32112e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28870a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Drawable drawable, String str, WebView webView, String str2, JsResult jsResult) {
            super(1);
            this.f32099e = drawable;
            this.f32100i = str;
            this.f32101j = webView;
            this.f32102k = str2;
            this.f32103l = jsResult;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m28863c(Ref resultUsed, JsResult jsResult, Dialog it) {
            Intrinsics3.m34267g(resultUsed, "$resultUsed");
            Intrinsics3.m34267g(it, "it");
            if (resultUsed.f36704e || jsResult == null) {
                return;
            }
            jsResult.cancel();
        }

        /* JADX INFO: renamed from: b */
        public final void m28864b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final Ref ref = new Ref();
            defaultDialog.m1299D(C7991g.f28437u2, new a(this.f32099e));
            defaultDialog.getTitle().m29806j(new b(this.f32100i, this.f32101j));
            defaultDialog.m1281o().m1317i(new c(this.f32102k));
            defaultDialog.m1296A(new d(this.f32103l, ref));
            final JsResult jsResult = this.f32103l;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: g2.k
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToPrivateBrowserDialogsExtensions.e.m28863c(ref, jsResult, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28864b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g2.b$g */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Drawable f32133e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ WebView f32134i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32135j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<PrivateBrowserDialog.LogInCredentials, Unit> f32136k;

        /* JADX INFO: renamed from: g2.b$g$a */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f32137e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable) {
                super(1);
                this.f32137e = drawable;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m28899c(Drawable drawable, View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m28900b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                final Drawable drawable = this.f32137e;
                preview.m1806a(new ViewConfiguration() { // from class: g2.u
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.g.a.m28899c(drawable, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28900b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$g$b */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WebView f32138e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f32139i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(WebView webView, String str) {
                super(1);
                this.f32138e = webView;
                this.f32139i = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                String url;
                Intrinsics3.m34267g(context, "$this$null");
                WebView webView = this.f32138e;
                if (webView == null || (url = webView.getUrl()) == null) {
                    url = this.f32139i;
                }
                return url == null ? "" : url;
            }
        }

        /* JADX INFO: renamed from: g2.b$g$c */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f32140e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ConstructLEIT> f32141i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref4<ConstructLEIT> ref4, Ref4<ConstructLEIT> ref5) {
                super(1);
                this.f32140e = ref4;
                this.f32141i = ref5;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r4v2, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m28903c(Ref4 username, Ref4 password, View view, Dialog dialog) {
                Intrinsics3.m34267g(username, "$username");
                Intrinsics3.m34267g(password, "$password");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                username.f36707e = view.findViewById(C7990f.f27768S9);
                password.f36707e = view.findViewById(C7990f.f27999n7);
            }

            /* JADX INFO: renamed from: b */
            public final void m28904b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f32140e;
                final Ref4<ConstructLEIT> ref5 = this.f32141i;
                customView.m1806a(new ViewConfiguration() { // from class: g2.v
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.g.c.m28903c(ref4, ref5, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28904b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$g$d */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<PrivateBrowserDialog.LogInCredentials, Unit> f32142e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ConstructLEIT> f32143i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<ConstructLEIT> f32144j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f32145k;

            /* JADX INFO: renamed from: g2.b$g$d$a */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<PrivateBrowserDialog.LogInCredentials, Unit> f32146e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructLEIT> f32147i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<ConstructLEIT> f32148j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f32149k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super PrivateBrowserDialog.LogInCredentials, Unit> function1, Ref4<ConstructLEIT> ref4, Ref4<ConstructLEIT> ref5, Ref ref) {
                    super(1);
                    this.f32146e = function1;
                    this.f32147i = ref4;
                    this.f32148j = ref5;
                    this.f32149k = ref;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m28907c(Function1 handler, Ref4 username, Ref4 password, Ref resultUsed, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(handler, "$handler");
                    Intrinsics3.m34267g(username, "$username");
                    Intrinsics3.m34267g(password, "$password");
                    Intrinsics3.m34267g(resultUsed, "$resultUsed");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) username.f36707e;
                    String trimmedText = constructLEIT != null ? constructLEIT.getTrimmedText() : null;
                    ConstructLEIT constructLEIT2 = (ConstructLEIT) password.f36707e;
                    handler.invoke(new PrivateBrowserDialog.LogInCredentials(trimmedText, constructLEIT2 != null ? constructLEIT2.getTrimmedText() : null));
                    resultUsed.f36704e = true;
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28908b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29374Ts);
                    final Function1<PrivateBrowserDialog.LogInCredentials, Unit> function1 = this.f32146e;
                    final Ref4<ConstructLEIT> ref4 = this.f32147i;
                    final Ref4<ConstructLEIT> ref5 = this.f32148j;
                    final Ref ref = this.f32149k;
                    positive.m1757e(new DialogInterface.b() { // from class: g2.w
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.g.d.a.m28907c(function1, ref4, ref5, ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28908b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: g2.b$g$d$b */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f32150e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28910c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28911b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30643xf);
                    neutral.m1757e(new DialogInterface.b() { // from class: g2.x
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.g.d.b.m28910c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28911b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(Function1<? super PrivateBrowserDialog.LogInCredentials, Unit> function1, Ref4<ConstructLEIT> ref4, Ref4<ConstructLEIT> ref5, Ref ref) {
                super(1);
                this.f32142e = function1;
                this.f32143i = ref4;
                this.f32144j = ref5;
                this.f32145k = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m28905a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f32142e, this.f32143i, this.f32144j, this.f32145k));
                buttons.m1770o(b.f32150e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28905a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Drawable drawable, WebView webView, String str, Function1<? super PrivateBrowserDialog.LogInCredentials, Unit> function1) {
            super(1);
            this.f32133e = drawable;
            this.f32134i = webView;
            this.f32135j = str;
            this.f32136k = function1;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28896c(Ref resultUsed, Function1 handler, Dialog it) {
            Intrinsics3.m34267g(resultUsed, "$resultUsed");
            Intrinsics3.m34267g(handler, "$handler");
            Intrinsics3.m34267g(it, "it");
            if (resultUsed.f36704e) {
                return;
            }
            handler.invoke(PrivateBrowserDialog.LogInCredentials.INSTANCE.m39243a());
        }

        /* JADX INFO: renamed from: b */
        public final void m28897b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final Ref ref = new Ref();
            Ref4 ref4 = new Ref4();
            Ref4 ref5 = new Ref4();
            defaultDialog.m1299D(C7991g.f28437u2, new a(this.f32133e));
            defaultDialog.getTitle().m29804h(C7996l.f29416Us);
            defaultDialog.m1281o().m1317i(new b(this.f32134i, this.f32135j));
            defaultDialog.m1298C(C7991g.f28174G, new c(ref4, ref5));
            defaultDialog.m1296A(new d(this.f32136k, ref4, ref5, ref));
            final Function1<PrivateBrowserDialog.LogInCredentials, Unit> function1 = this.f32136k;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: g2.t
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToPrivateBrowserDialogsExtensions.g.m28896c(ref, function1, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28897b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m28819b(String str, String str2) {
        if (str == null) {
            str = str2;
        }
        try {
            String host = new URI(str).getHost();
            Intrinsics3.m34264d(host);
            return host;
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m28820c(RelatedToPrivateBrowserDialogs relatedToPrivateBrowserDialogs, Activity activity, Drawable drawable, PrivateBrowserDialog dialogType) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        WebHistoryItem currentItem;
        Intrinsics3.m34267g(relatedToPrivateBrowserDialogs, "<this>");
        Intrinsics3.m34267g(dialogType, "dialogType");
        if (activity == null) {
            return false;
        }
        if (dialogType instanceof PrivateBrowserDialog.LogIn) {
            PrivateBrowserDialog.LogIn logIn = (PrivateBrowserDialog.LogIn) dialogType;
            m28827j(activity, drawable, logIn.getView(), logIn.m39237a(), logIn.getHost());
            return true;
        }
        if (dialogType instanceof PrivateBrowserDialog.JsAlert) {
            PrivateBrowserDialog.JsAlert jsAlert = (PrivateBrowserDialog.JsAlert) dialogType;
            m28822e(activity, drawable, jsAlert.getView(), jsAlert.getUrl(), jsAlert.getJsMessage(), jsAlert.getResult());
            return true;
        }
        if (dialogType instanceof PrivateBrowserDialog.FileDownload) {
            PrivateBrowserDialog.FileDownload fileDownload = (PrivateBrowserDialog.FileDownload) dialogType;
            return m28821d(activity, fileDownload.getUrl(), fileDownload.getContentDisposition(), fileDownload.getMimeType());
        }
        if (dialogType instanceof PrivateBrowserDialog.JsBeforeUnload) {
            PrivateBrowserDialog.JsBeforeUnload jsBeforeUnload = (PrivateBrowserDialog.JsBeforeUnload) dialogType;
            String url = jsBeforeUnload.getUrl();
            WebView view = jsBeforeUnload.getView();
            m28824g(relatedToPrivateBrowserDialogs, activity, url, (view == null || (webBackForwardListCopyBackForwardList = view.copyBackForwardList()) == null || (currentItem = webBackForwardListCopyBackForwardList.getCurrentItem()) == null) ? null : currentItem.getUrl(), jsBeforeUnload.getJsMessage(), jsBeforeUnload.getResult(), null, 32, null);
            return true;
        }
        if (dialogType instanceof PrivateBrowserDialog.JsConfirm) {
            PrivateBrowserDialog.JsConfirm jsConfirm = (PrivateBrowserDialog.JsConfirm) dialogType;
            m28825h(activity, drawable, jsConfirm.getView(), jsConfirm.getUrl(), jsConfirm.getJsMessage(), jsConfirm.getResult());
            return true;
        }
        if (dialogType instanceof PrivateBrowserDialog.JsPrompt) {
            PrivateBrowserDialog.JsPrompt jsPrompt = (PrivateBrowserDialog.JsPrompt) dialogType;
            m28826i(activity, drawable, jsPrompt.getView(), jsPrompt.getUrl(), jsPrompt.getJsMessage(), jsPrompt.getDefaultValue(), jsPrompt.getResult());
            return true;
        }
        if (!(dialogType instanceof PrivateBrowserDialog.ShareYouTube)) {
            throw new NoWhenBranchMatchedException();
        }
        m28828k(relatedToPrivateBrowserDialogs, activity, ((PrivateBrowserDialog.ShareYouTube) dialogType).getUrl());
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m28821d(Activity activity, String str, String str2, String str3) {
        String strM2860a = FileNameExtractor.f1805a.m2860a(str, str2, str3);
        if (strM2860a == null) {
            return false;
        }
        DefaultDialogPackager2.m1301a(activity, "Download file dialog", DialogThemeStrategy.FollowParent, null, new a(strM2860a, str, activity));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final void m28822e(Activity activity, Drawable drawable, WebView webView, String str, String str2, JsResult jsResult) {
        DefaultDialogPackager2.m1301a(activity, "Alert Dialog", DialogThemeStrategy.FollowParent, null, new b(drawable, str, webView, str2, jsResult));
    }

    /* JADX INFO: renamed from: f */
    public static final void m28823f(RelatedToPrivateBrowserDialogs relatedToPrivateBrowserDialogs, Activity activity, String str, String str2, String str3, JsResult jsResult, InterfaceC10177a<Unit> customAction) {
        Intrinsics3.m34267g(relatedToPrivateBrowserDialogs, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(customAction, "customAction");
        DefaultDialogPackager2.m1301a(activity, "Before unload dialog", DialogThemeStrategy.FollowParent, null, new d(str, str2, str3, jsResult, customAction));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m28824g(RelatedToPrivateBrowserDialogs relatedToPrivateBrowserDialogs, Activity activity, String str, String str2, String str3, JsResult jsResult, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            interfaceC10177a = c.f32083e;
        }
        m28823f(relatedToPrivateBrowserDialogs, activity, str, str2, str3, jsResult, interfaceC10177a);
    }

    /* JADX INFO: renamed from: h */
    public static final void m28825h(Activity activity, Drawable drawable, WebView webView, String str, String str2, JsResult jsResult) {
        DefaultDialogPackager2.m1301a(activity, "Confirm dialog", DialogThemeStrategy.FollowParent, null, new e(drawable, str, webView, str2, jsResult));
    }

    /* JADX INFO: renamed from: i */
    public static final void m28826i(Activity activity, Drawable drawable, WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        DefaultDialogPackager2.m1301a(activity, "Prompt Dialog", DialogThemeStrategy.FollowParent, null, new f(drawable, str, webView, str2, str3, jsPromptResult));
    }

    /* JADX INFO: renamed from: j */
    public static final void m28827j(Activity activity, Drawable drawable, WebView webView, Function1<? super PrivateBrowserDialog.LogInCredentials, Unit> function1, String str) {
        DefaultDialogPackager2.m1301a(activity, "Log in dialog", DialogThemeStrategy.FollowParent, null, new g(drawable, webView, str, function1));
    }

    /* JADX INFO: renamed from: k */
    public static final void m28828k(RelatedToPrivateBrowserDialogs relatedToPrivateBrowserDialogs, Activity activity, String str) {
        Intrinsics3.m34267g(relatedToPrivateBrowserDialogs, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        if (str == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        Intent intentCreateChooser = Intent.createChooser(intent, str);
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intentCreateChooser);
        }
    }

    /* JADX INFO: renamed from: g2.b$f */
    /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Drawable f32113e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32114i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ WebView f32115j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f32116k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f32117l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ JsPromptResult f32118m;

        /* JADX INFO: renamed from: g2.b$f$a */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f32119e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable) {
                super(1);
                this.f32119e = drawable;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m28881c(Drawable drawable, View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m28882b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                final Drawable drawable = this.f32119e;
                preview.m1806a(new ViewConfiguration() { // from class: g2.p
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.f.a.m28881c(drawable, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28882b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g2.b$f$b */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32120e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ WebView f32121i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, WebView webView) {
                super(1);
                this.f32120e = str;
                this.f32121i = webView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29332Ss;
                String url = this.f32120e;
                if (url == null) {
                    WebView webView = this.f32121i;
                    url = webView != null ? webView.getUrl() : null;
                }
                String string = context.getString(i10, RelatedToPrivateBrowserDialogsExtensions.m28819b(url, ""));
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: g2.b$f$c */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32122e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f32122e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String str = this.f32122e;
                return str != null ? str : "";
            }
        }

        /* JADX INFO: renamed from: g2.b$f$e */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JsPromptResult f32126e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<String> f32127i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f32128j;

            /* JADX INFO: renamed from: g2.b$f$e$a */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ JsPromptResult f32129e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<String> f32130i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f32131j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(JsPromptResult jsPromptResult, Ref4<String> ref4, Ref ref) {
                    super(1);
                    this.f32129e = jsPromptResult;
                    this.f32130i = ref4;
                    this.f32131j = ref;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m28890c(JsPromptResult jsPromptResult, Ref4 field, Ref resultUsed, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(field, "$field");
                    Intrinsics3.m34267g(resultUsed, "$resultUsed");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (jsPromptResult != null) {
                        jsPromptResult.confirm((String) field.f36707e);
                    }
                    resultUsed.f36704e = true;
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28891b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29248Qs);
                    final JsPromptResult jsPromptResult = this.f32129e;
                    final Ref4<String> ref4 = this.f32130i;
                    final Ref ref = this.f32131j;
                    positive.m1757e(new DialogInterface.b() { // from class: g2.r
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.f.e.a.m28890c(jsPromptResult, ref4, ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28891b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: g2.b$f$e$b */
            /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f32132e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28893c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28894b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30643xf);
                    neutral.m1757e(new DialogInterface.b() { // from class: g2.s
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToPrivateBrowserDialogsExtensions.f.e.b.m28893c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28894b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(JsPromptResult jsPromptResult, Ref4<String> ref4, Ref ref) {
                super(1);
                this.f32126e = jsPromptResult;
                this.f32127i = ref4;
                this.f32128j = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m28888a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f32126e, this.f32127i, this.f32128j));
                buttons.m1770o(b.f32132e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28888a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Drawable drawable, String str, WebView webView, String str2, String str3, JsPromptResult jsPromptResult) {
            super(1);
            this.f32113e = drawable;
            this.f32114i = str;
            this.f32115j = webView;
            this.f32116k = str2;
            this.f32117l = str3;
            this.f32118m = jsPromptResult;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28878c(Ref resultUsed, JsPromptResult jsPromptResult, Dialog it) {
            Intrinsics3.m34267g(resultUsed, "$resultUsed");
            Intrinsics3.m34267g(it, "it");
            if (resultUsed.f36704e || jsPromptResult == null) {
                return;
            }
            jsPromptResult.cancel();
        }

        /* JADX INFO: renamed from: b */
        public final void m28879b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            ref4.f36707e = "";
            final Ref ref = new Ref();
            defaultDialog.m1299D(C7991g.f28437u2, new a(this.f32113e));
            defaultDialog.getTitle().m29806j(new b(this.f32114i, this.f32115j));
            defaultDialog.m1281o().m1317i(new c(this.f32116k));
            defaultDialog.m1298C(C7991g.f28155D, new d(this.f32117l, ref4));
            defaultDialog.m1296A(new e(this.f32118m, ref4, ref));
            final JsPromptResult jsPromptResult = this.f32118m;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: g2.o
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToPrivateBrowserDialogsExtensions.f.m28878c(ref, jsPromptResult, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28879b(defaultDialogPackager);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: g2.b$f$d */
        /* JADX INFO: compiled from: RelatedToPrivateBrowserDialogsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f32123e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<String> f32124i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, Ref4<String> ref4) {
                super(1);
                this.f32123e = str;
                this.f32124i = ref4;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28886c(String str, Ref4 field, View view, Dialog dialog) {
                Intrinsics3.m34267g(field, "$field");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                if (constructLEIT == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                constructLEIT.setText(str);
                constructLEIT.setHint(C7996l.f29122Ns);
                constructLEIT.mo23417k(new a(field));
            }

            /* JADX INFO: renamed from: b */
            public final void m28887b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final String str = this.f32123e;
                final Ref4<String> ref4 = this.f32124i;
                customView.m1806a(new ViewConfiguration() { // from class: g2.q
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToPrivateBrowserDialogsExtensions.f.d.m28886c(str, ref4, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m28887b(viewConfiguration3);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: g2.b$f$d$a */
            /* JADX INFO: compiled from: InputExtensions.kt */
            @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/extension/InputExtensionsKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4 f32125e;

                public a(Ref4 ref4) {
                    this.f32125e = ref4;
                }

                /* JADX WARN: Code duplicated, block: B:6:0x000a  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    T t10;
                    Ref4 ref4 = this.f32125e;
                    if (s10 != null) {
                        String string = s10.toString();
                        t10 = string;
                        if (string == null) {
                            t10 = "";
                        }
                    } else {
                        t10 = "";
                    }
                    ref4.f36707e = t10;
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            }
        }
    }
}
