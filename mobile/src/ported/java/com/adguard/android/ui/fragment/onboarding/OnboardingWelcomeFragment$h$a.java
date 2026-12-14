package com.adguard.android.ui.fragment.onboarding;
import y4.b;
import e7.E;
import e.l;
import e.f;
import U1.w;
import D4.s;
import D4.i;

/** OnboardingWelcomeFragment.kt */
public final class OnboardingWelcomeFragment$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment e;

    public OnboardingWelcomeFragment$h$a(com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment) {
        super(1);
        this.e = onboardingWelcomeFragment;
    }

    public static void a(com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment, android.view.View view, b item) {
        com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h$a.c(onboardingWelcomeFragment, view, item);
    }

    private static final void c(com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment, android.view.View view, b item) {
        kotlin.jvm.internal.p.g((Object) onboardingWelcomeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        int value = f.t9;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        android.content.Context context = ((android.view.View) textView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value2 = l.Jg;
        com.adguard.android.ui.viewmodel.onboarding.a item2 = com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(onboardingWelcomeFragment);
        String text = item2.u();
        Object[] array = new Object[] {text};
        if (value2 != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text2 = context.getString(value2, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            if (spanned == null) {
                textView.setText((CharSequence) null);
                android.text.method.MovementMethod movementMethod = android.text.method.LinkMovementMethod.getInstance();
                textView.setMovementMethod(movementMethod);
                return;
            }
            android.text.SpannableString spannableString = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) spanned);
            textView.setText((CharSequence) spannableString);
            android.text.method.MovementMethod movementMethod2 = android.text.method.LinkMovementMethod.getInstance();
            textView.setMovementMethod(movementMethod2);
            return;
        }
        if (0 == 0) {
            textView.setText((CharSequence) null);
            android.text.method.MovementMethod movementMethod3 = android.text.method.LinkMovementMethod.getInstance();
            textView.setMovementMethod(movementMethod3);
            return;
        }
        android.text.SpannableString spannableString2 = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) null);
        textView.setText((CharSequence) spannableString2);
        android.text.method.MovementMethod movementMethod4 = android.text.method.LinkMovementMethod.getInstance();
        textView.setMovementMethod(movementMethod4);
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment = this.e;
        w item2 = new w(onboardingWelcomeFragment);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
