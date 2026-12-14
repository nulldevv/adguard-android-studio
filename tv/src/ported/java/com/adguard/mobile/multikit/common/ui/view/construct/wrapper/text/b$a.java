package com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text;

/** MiddleTextBlockWrapper.kt */
public final class b$a extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity.Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity a(int value) {
        Object object = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity.Companion companion = (com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity.Companion) object;
        t4.e item = t4.e$a.ofOrNull$default((t4.e$a) companion, value, (String) null, 2, (Object) null);
        return (com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity) item;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.TextBlockGravity textBlockGravity = this.a(value);
        return textBlockGravity;
    }
}
