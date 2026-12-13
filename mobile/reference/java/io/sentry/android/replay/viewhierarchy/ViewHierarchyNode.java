package io.sentry.android.replay.viewhierarchy;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.SentryOptions;
import io.sentry.android.replay.C8821e;
import io.sentry.android.replay.util.TextLayout;
import io.sentry.android.replay.util.Views;
import io.sentry.android.replay.util.Views2;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p139N8.Strings2;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b, reason: use source file name */
/* JADX INFO: compiled from: ViewHierarchyNode.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 :2\u00020\u0001:\u0004\u001b\u001f!%Bo\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b\u001f\u0010$R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b!\u0010,R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010+\u001a\u0004\b\r\u0010,\"\u0004\b.\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b\u000e\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b%\u00102R*\u00109\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b&\u00108\u0082\u0001\u0003;<=¨\u0006>"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b;", "", "", "x", "y", "", "width", "height", "elevation", "distance", "parent", "", "shouldMask", "isImportantForContentCapture", "isVisible", "Landroid/graphics/Rect;", "visibleRect", "<init>", "(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V", "isImportant", "Le7/E;", "g", "(Z)V", "Lkotlin/Function1;", "callback", "h", "(Lkotlin/jvm/functions/Function1;)V", "a", "F", "getX", "()F", "b", "getY", "c", "I", "e", "()I", DateTokenConverter.CONVERTER_KEY, "f", "getDistance", "Lio/sentry/android/replay/viewhierarchy/b;", "getParent", "()Lio/sentry/android/replay/viewhierarchy/b;", "Z", "()Z", IntegerTokenConverter.CONVERTER_KEY, "setImportantForContentCapture", "j", "k", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "", "l", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "(Ljava/util/List;)V", "children", "m", "Lio/sentry/android/replay/viewhierarchy/b$b;", "Lio/sentry/android/replay/viewhierarchy/b$c;", "Lio/sentry/android/replay/viewhierarchy/b$d;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
@TargetApi(26)
public abstract class ViewHierarchyNode {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n */
    public static final int f35079n = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float x;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float y;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int width;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int height;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float elevation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int distance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ViewHierarchyNode parent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean shouldMask;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isImportantForContentCapture;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean isVisible;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Rect visibleRect;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<? extends ViewHierarchyNode> children;

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ViewHierarchyNode.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u0012*\u0006\u0012\u0002\b\u00030\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u0012*\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lio/sentry/android/replay/viewhierarchy/b;", "parent", "", "distance", "Lio/sentry/q2;", "options", "a", "(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;ILio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b;", "Ljava/lang/Class;", "", "", "set", "", "b", "(Ljava/lang/Class;Ljava/util/Set;)Z", "e", "(Landroid/view/View;Lio/sentry/q2;)Z", "Landroid/view/ViewParent;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewParent;Lio/sentry/q2;)Z", "c", "SENTRY_MASK_TAG", "Ljava/lang/String;", "SENTRY_UNMASK_TAG", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ViewHierarchyNode m31487a(View view, ViewHierarchyNode parent, int distance, SentryOptions options) {
            Drawable drawable;
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(options, "options");
            Tuples<Boolean, Rect> tuplesM31449d = Views2.m31449d(view);
            boolean zBooleanValue = tuplesM31449d.m27664a().booleanValue();
            Rect rectM27665b = tuplesM31449d.m27665b();
            boolean z9 = zBooleanValue && m31491e(view, options);
            if (view instanceof TextView) {
                if (parent != null) {
                    parent.m31485g(true);
                }
                TextView textView = (TextView) view;
                Layout layout = textView.getLayout();
                return new d(layout != null ? new Views(layout) : null, Integer.valueOf(Views2.m31450e(textView.getCurrentTextColor())), textView.getTotalPaddingLeft(), Views2.m31446a(textView), textView.getX(), textView.getY(), textView.getWidth(), textView.getHeight(), (parent != null ? parent.getElevation() : 0.0f) + textView.getElevation(), distance, parent, z9, true, zBooleanValue, rectM27665b);
            }
            if (!(view instanceof ImageView)) {
                return new b(view.getX(), view.getY(), view.getWidth(), view.getHeight(), (parent != null ? parent.getElevation() : 0.0f) + view.getElevation(), distance, parent, z9, false, zBooleanValue, rectM27665b);
            }
            if (parent != null) {
                parent.m31485g(true);
            }
            ImageView imageView = (ImageView) view;
            return new c(imageView.getX(), imageView.getY(), imageView.getWidth(), imageView.getHeight(), imageView.getElevation() + (parent != null ? parent.getElevation() : 0.0f), distance, parent, z9 && (drawable = imageView.getDrawable()) != null && Views2.m31448c(drawable), true, zBooleanValue, rectM27665b);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m31488b(Class<?> cls, Set<String> set) {
            while (cls != null) {
                if (set.contains(cls.getName())) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m31489c(View view, SentryOptions sentryOptions) {
            String strM32519f = sentryOptions.getExperimental().m32916a().m32519f();
            if (strM32519f == null) {
                return false;
            }
            return Intrinsics3.m34262b(view.getClass().getName(), strM32519f);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m31490d(ViewParent viewParent, SentryOptions sentryOptions) {
            String strM32526m = sentryOptions.getExperimental().m32916a().m32526m();
            if (strM32526m == null) {
                return false;
            }
            return Intrinsics3.m34262b(viewParent.getClass().getName(), strM32526m);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        /* JADX WARN: Code duplicated, block: B:16:0x0037  */
        /* JADX WARN: Code duplicated, block: B:18:0x003f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:21:0x0045  */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0068  */
        /* JADX WARN: Code duplicated, block: B:31:0x006e  */
        /* JADX WARN: Code duplicated, block: B:35:0x0083 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x009f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
        /* JADX INFO: renamed from: e */
        public final boolean m31491e(View view, SentryOptions sentryOptions) {
            Object tag;
            String str;
            Class<?> cls;
            Set<String> setM32525l;
            ViewParent parent;
            String lowerCase;
            Object tag2 = view.getTag();
            String str2 = tag2 instanceof String ? (String) tag2 : null;
            if (str2 != null) {
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (lowerCase2 == null || !Strings2.m9018P(lowerCase2, "sentry-unmask", false, 2, null)) {
                    if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "unmask")) {
                        tag = view.getTag();
                        if (tag instanceof String) {
                            str = (String) tag;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            Intrinsics3.m34266f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            if (lowerCase != null || !Strings2.m9018P(lowerCase, "sentry-mask", false, 2, null)) {
                                if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "mask")) {
                                    if (!m31489c(view, sentryOptions) && view.getParent() != null) {
                                        parent = view.getParent();
                                        Intrinsics3.m34266f(parent, "this.parent");
                                        if (m31490d(parent, sentryOptions)) {
                                            return false;
                                        }
                                    }
                                    cls = view.getClass();
                                    setM32525l = sentryOptions.getExperimental().m32916a().m32525l();
                                    Intrinsics3.m34266f(setM32525l, "options.experimental.ses…nReplay.unmaskViewClasses");
                                    if (m31488b(cls, setM32525l)) {
                                        return false;
                                    }
                                    Class<?> cls2 = view.getClass();
                                    Set<String> setM32518e = sentryOptions.getExperimental().m32916a().m32518e();
                                    Intrinsics3.m34266f(setM32518e, "options.experimental.sessionReplay.maskViewClasses");
                                    return m31488b(cls2, setM32518e);
                                }
                            }
                        } else if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "mask")) {
                            if (!m31489c(view, sentryOptions)) {
                                parent = view.getParent();
                                Intrinsics3.m34266f(parent, "this.parent");
                                if (m31490d(parent, sentryOptions)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            setM32525l = sentryOptions.getExperimental().m32916a().m32525l();
                            Intrinsics3.m34266f(setM32525l, "options.experimental.ses…nReplay.unmaskViewClasses");
                            if (m31488b(cls, setM32525l)) {
                                return false;
                            }
                            Class<?> cls3 = view.getClass();
                            Set<String> setM32518e2 = sentryOptions.getExperimental().m32916a().m32518e();
                            Intrinsics3.m34266f(setM32518e2, "options.experimental.sessionReplay.maskViewClasses");
                            return m31488b(cls3, setM32518e2);
                        }
                        return true;
                    }
                }
            } else if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "unmask")) {
                tag = view.getTag();
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics3.m34266f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (lowerCase != null) {
                        if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "mask")) {
                            if (!m31489c(view, sentryOptions)) {
                                parent = view.getParent();
                                Intrinsics3.m34266f(parent, "this.parent");
                                if (m31490d(parent, sentryOptions)) {
                                    return false;
                                }
                            }
                            cls = view.getClass();
                            setM32525l = sentryOptions.getExperimental().m32916a().m32525l();
                            Intrinsics3.m34266f(setM32525l, "options.experimental.ses…nReplay.unmaskViewClasses");
                            if (m31488b(cls, setM32525l)) {
                                return false;
                            }
                            Class<?> cls4 = view.getClass();
                            Set<String> setM32518e3 = sentryOptions.getExperimental().m32916a().m32518e();
                            Intrinsics3.m34266f(setM32518e3, "options.experimental.sessionReplay.maskViewClasses");
                            return m31488b(cls4, setM32518e3);
                        }
                    } else if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "mask")) {
                        if (!m31489c(view, sentryOptions)) {
                            parent = view.getParent();
                            Intrinsics3.m34266f(parent, "this.parent");
                            if (m31490d(parent, sentryOptions)) {
                                return false;
                            }
                        }
                        cls = view.getClass();
                        setM32525l = sentryOptions.getExperimental().m32916a().m32525l();
                        Intrinsics3.m34266f(setM32525l, "options.experimental.ses…nReplay.unmaskViewClasses");
                        if (m31488b(cls, setM32525l)) {
                            return false;
                        }
                        Class<?> cls5 = view.getClass();
                        Set<String> setM32518e4 = sentryOptions.getExperimental().m32916a().m32518e();
                        Intrinsics3.m34266f(setM32518e4, "options.experimental.sessionReplay.maskViewClasses");
                        return m31488b(cls5, setM32518e4);
                    }
                } else if (!Intrinsics3.m34262b(view.getTag(C8821e.f34938a), "mask")) {
                    if (!m31489c(view, sentryOptions)) {
                        parent = view.getParent();
                        Intrinsics3.m34266f(parent, "this.parent");
                        if (m31490d(parent, sentryOptions)) {
                            return false;
                        }
                    }
                    cls = view.getClass();
                    setM32525l = sentryOptions.getExperimental().m32916a().m32525l();
                    Intrinsics3.m34266f(setM32525l, "options.experimental.ses…nReplay.unmaskViewClasses");
                    if (m31488b(cls, setM32525l)) {
                        return false;
                    }
                    Class<?> cls6 = view.getClass();
                    Set<String> setM32518e5 = sentryOptions.getExperimental().m32916a().m32518e();
                    Intrinsics3.m34266f(setM32518e5, "options.experimental.sessionReplay.maskViewClasses");
                    return m31488b(cls6, setM32518e5);
                }
                return true;
            }
            return false;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$b */
    /* JADX INFO: compiled from: ViewHierarchyNode.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b$b;", "Lio/sentry/android/replay/viewhierarchy/b;", "", "x", "y", "", "width", "height", "elevation", "distance", "parent", "", "shouldMask", "isImportantForContentCapture", "isVisible", "Landroid/graphics/Rect;", "visibleRect", "<init>", "(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b extends ViewHierarchyNode {
        public b(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z9, z10, z11, rect, null);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$c */
    /* JADX INFO: compiled from: ViewHierarchyNode.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b$c;", "Lio/sentry/android/replay/viewhierarchy/b;", "", "x", "y", "", "width", "height", "elevation", "distance", "parent", "", "shouldMask", "isImportantForContentCapture", "isVisible", "Landroid/graphics/Rect;", "visibleRect", "<init>", "(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class c extends ViewHierarchyNode {
        public c(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect) {
            super(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z9, z10, z11, rect, null);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$d */
    /* JADX INFO: compiled from: ViewHierarchyNode.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#¨\u0006&"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b$d;", "Lio/sentry/android/replay/viewhierarchy/b;", "Lio/sentry/android/replay/util/o;", "layout", "", "dominantColor", "paddingLeft", "paddingTop", "", "x", "y", "width", "height", "elevation", "distance", "parent", "", "shouldMask", "isImportantForContentCapture", "isVisible", "Landroid/graphics/Rect;", "visibleRect", "<init>", "(Lio/sentry/android/replay/util/o;Ljava/lang/Integer;IIFFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V", "o", "Lio/sentry/android/replay/util/o;", "j", "()Lio/sentry/android/replay/util/o;", "p", "Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "q", "I", "k", "()I", "r", "l", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class d extends ViewHierarchyNode {

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final TextLayout layout;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final Integer dominantColor;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final int paddingLeft;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final int paddingTop;

        public /* synthetic */ d(TextLayout textLayout, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? null : textLayout, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? 0 : i10, (i15 & 8) != 0 ? 0 : i11, f10, f11, i12, i13, f12, i14, (i15 & 1024) != 0 ? null : viewHierarchyNode, (i15 & 2048) != 0 ? false : z9, (i15 & 4096) != 0 ? false : z10, (i15 & 8192) != 0 ? false : z11, (i15 & 16384) != 0 ? null : rect);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Integer getDominantColor() {
            return this.dominantColor;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final TextLayout getLayout() {
            return this.layout;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getPaddingLeft() {
            return this.paddingLeft;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getPaddingTop() {
            return this.paddingTop;
        }

        public d(TextLayout textLayout, Integer num, int i10, int i11, float f10, float f11, int i12, int i13, float f12, int i14, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect) {
            super(f10, f11, i12, i13, f12, i14, viewHierarchyNode, z9, z10, z11, rect, null);
            this.layout = textLayout;
            this.dominantColor = num;
            this.paddingLeft = i10;
            this.paddingTop = i11;
        }
    }

    public /* synthetic */ ViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, f12, i12, viewHierarchyNode, z9, z10, z11, rect);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getShouldMask() {
        return this.shouldMask;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Rect getVisibleRect() {
        return this.visibleRect;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: f */
    public final void m31484f(List<? extends ViewHierarchyNode> list) {
        this.children = list;
    }

    /* JADX INFO: renamed from: g */
    public final void m31485g(boolean isImportant) {
        for (ViewHierarchyNode viewHierarchyNode = this.parent; viewHierarchyNode != null; viewHierarchyNode = viewHierarchyNode.parent) {
            viewHierarchyNode.isImportantForContentCapture = isImportant;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m31486h(Function1<? super ViewHierarchyNode, Boolean> callback) {
        List<? extends ViewHierarchyNode> list;
        Intrinsics3.m34267g(callback, "callback");
        if (!callback.invoke(this).booleanValue() || (list = this.children) == null) {
            return;
        }
        Intrinsics3.m34264d(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ViewHierarchyNode) it.next()).m31486h(callback);
        }
    }

    public ViewHierarchyNode(float f10, float f11, int i10, int i11, float f12, int i12, ViewHierarchyNode viewHierarchyNode, boolean z9, boolean z10, boolean z11, Rect rect) {
        this.x = f10;
        this.y = f11;
        this.width = i10;
        this.height = i11;
        this.elevation = f12;
        this.distance = i12;
        this.parent = viewHierarchyNode;
        this.shouldMask = z9;
        this.isImportantForContentCapture = z10;
        this.isVisible = z11;
        this.visibleRect = rect;
    }
}
