package p100K;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.ByteArrayOutputStream;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p046E5.Icon;
import p139N8._Strings;
import p164Q3.HttpClient;
import p164Q3.HttpResponse;
import p164Q3.OutputStreamHttpResponseSink;
import p315e.C7986b;
import p323e7.Unit;
import p387k5.CircleLetterDrawable;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K.a, reason: use source file name */
/* JADX INFO: compiled from: IconsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00182\u00020\u0001:\u0001\u001cB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"LK/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lx5/n;", "", "LE5/b;", "iconCache", "LQ3/a;", "httpClient", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lx5/n;LQ3/a;Lm3/N;)V", "companyName", "url", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "Le7/E;", "block", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", Action.NAME_ATTRIBUTE, "Lk5/e;", "e", "(Ljava/lang/String;)Lk5/e;", "g", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "a", "Landroid/content/Context;", "b", "Lx5/n;", "c", "LQ3/a;", DateTokenConverter.CONVERTER_KEY, "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IconsProvider {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f5908f = LoggerFactory.f756a.m1215b(Reflection.m34216b(IconsProvider.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MemCache<String, Icon> iconCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: K.a$b */
    /* JADX INFO: compiled from: IconsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE5/b;", "a", "()LE5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Icon> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5914i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f5914i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Icon invoke() {
            Drawable drawableM7006g = IconsProvider.this.m7006g(this.f5914i);
            if (drawableM7006g != null) {
                return new Icon(drawableM7006g);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: K.a$c */
    /* JADX INFO: compiled from: IconsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LE5/b;", "icon", "Le7/E;", "a", "(LE5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Icon, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Drawable, Unit> f5915e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Drawable, Unit> function1) {
            super(1);
            this.f5915e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m7008a(Icon icon) {
            this.f5915e.invoke(icon != null ? icon.getDrawable() : null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Icon icon) {
            m7008a(icon);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K.a$d */
    /* JADX INFO: compiled from: IconsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Drawable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5917i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Drawable, Unit> f5918j;

        /* JADX INFO: renamed from: K.a$d$a */
        /* JADX INFO: compiled from: IconsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Drawable, Unit> f5919e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Drawable f5920i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Drawable, Unit> function1, Drawable drawable) {
                super(0);
                this.f5919e = function1;
                this.f5920i = drawable;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f5919e.invoke(this.f5920i);
            }
        }

        /* JADX INFO: renamed from: K.a$d$b */
        /* JADX INFO: compiled from: IconsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LE5/b;", "a", "()LE5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Icon> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ IconsProvider f5921e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f5922i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(IconsProvider iconsProvider, String str) {
                super(0);
                this.f5921e = iconsProvider;
                this.f5922i = str;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Icon invoke() {
                return new Icon(this.f5921e.m7004e(this.f5922i));
            }
        }

        /* JADX INFO: renamed from: K.a$d$c */
        /* JADX INFO: compiled from: IconsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LE5/b;", "icon", "Le7/E;", "a", "(LE5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Icon, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Drawable, Unit> f5923e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Function1<? super Drawable, Unit> function1) {
                super(1);
                this.f5923e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m7011a(Icon icon) {
                this.f5923e.invoke(icon != null ? icon.getDrawable() : null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Icon icon) {
                m7011a(icon);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Function1<? super Drawable, Unit> function1) {
            super(1);
            this.f5917i = str;
            this.f5918j = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m7009a(Drawable drawable) {
            if (drawable != null) {
                SerialWorkExecutor2.m34952a(IconsProvider.this.threading.mo34953a(), new a(this.f5918j, drawable));
                return;
            }
            IconsProvider.this.iconCache.m39910l("statistics-company-default-" + this.f5917i, new b(IconsProvider.this, this.f5917i), new c(this.f5918j), true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m7009a(drawable);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K.a$e */
    /* JADX INFO: compiled from: IconsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5924e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpResponse f5925i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, HttpResponse httpResponse) {
            super(0);
            this.f5924e = str;
            this.f5925i = httpResponse;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request fail result: url='" + this.f5924e + "' responseCode=" + this.f5925i.getStatusCode();
        }
    }

    public IconsProvider(Context context, MemCache<String, Icon> iconCache, HttpClient httpClient, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(iconCache, "iconCache");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.iconCache = iconCache;
        this.httpClient = httpClient;
        this.threading = threading;
    }

    /* JADX INFO: renamed from: e */
    public final CircleLetterDrawable m7004e(String name) {
        char upperCase = Character.toUpperCase(_Strings.m8827j1(name));
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        int iM40365a = ColorExtensions.m40365a(applicationContext, C7986b.f27305z);
        Context applicationContext2 = this.context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext2, "getApplicationContext(...)");
        int iM40365a2 = ColorExtensions.m40365a(applicationContext2, C7986b.f27268B);
        Context applicationContext3 = this.context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext3, "getApplicationContext(...)");
        return new CircleLetterDrawable(upperCase, iM40365a, iM40365a2, DimensionExtensions.m40373b(applicationContext3, C7986b.f27300u));
    }

    /* JADX INFO: renamed from: f */
    public final void m7005f(String companyName, String url, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyName, "companyName");
        Intrinsics3.m34267g(block, "block");
        d dVar = new d(companyName, block);
        MemCache.m39904m(this.iconCache, "statistics-company-" + companyName, new b(url), new c(dVar), false, 8, null);
    }

    /* JADX INFO: renamed from: g */
    public final Drawable m7006g(String url) {
        if (url == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        HttpResponse httpResponseM10164d = HttpClient.a.m10164d(this.httpClient, url, new OutputStreamHttpResponseSink(byteArrayOutputStream), null, 4, null);
        if (httpResponseM10164d.m10215e() && httpResponseM10164d.getException() == null && httpResponseM10164d.getStatusCode() != 204) {
            return new BitmapDrawable(this.context.getResources(), BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size()));
        }
        f5908f.mo1124e(new e(url, httpResponseM10164d));
        return null;
    }
}
