package G;

import c4.b;
import com.adguard.filter.NativeFilterRule;
import com.adguard.filter.NativeFilterRule.RuleType;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lc4/b;", "ruleView", "Le7/E;", "a", "(Lc4/b;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$A$a extends r implements Function1 {
    public final NativeFilterRule e;

    public h$i$A$a(NativeFilterRule nativeFilterRule) {
        super(1);
        this.e = nativeFilterRule;
    }

    public final void a(b ruleView) {
        String text;
        label15: {
            p.g(ruleView, "ruleView");
            RuleType ruleType = this.e.type;
            if (ruleType != null) {
                String text2 = ruleType.name();
                text = text2;
                if (text2 != null) {
                    break label15;
                }
            }

            text = "INVALID_RULE";
        }

        ruleView.e("type", text);
        ruleView.j("filterListId", this.e.filterListId);
        ruleView.o("isWhitelist", this.e.isWhitelist);
        String text3 = this.e.ruleText;
        text = text3;
        if (text3 == null) {
            text = "";
        }

        ruleView.e("ruleText", text);
        ruleView.o("isPopup", this.e.isPopup);
        ruleView.o("isReplace", this.e.isReplace);
        ruleView.o("isUrlTransform", this.e.isUrlTransform);
        ruleView.o("isElemhide", this.e.isElemhide);
        ruleView.o("isContent", this.e.isContent);
        ruleView.o("isGenericHide", this.e.isGenericHide);
        ruleView.o("isGenericBlock", this.e.isGenericBlock);
        ruleView.o("isUrlBlock", this.e.isUrlBlock);
        ruleView.o("isJsInject", this.e.isJsInject);
        ruleView.o("isConnectionRule", this.e.isConnectionRule);
        ruleView.o("isStealth", this.e.isStealth);
        ruleView.o("isCookie", this.e.isCookie);
        ruleView.o("isRedirect", this.e.isRedirect);
        ruleView.o("isRemoveParam", this.e.isRemoveParam);
        ruleView.o("isSpecificHide", this.e.isSpecificHide);
        ruleView.o("isRemoveHeader", this.e.isRemoveHeader);
        ruleView.o("isHls", this.e.isHls);
        ruleView.o("isJsonprune", this.e.isJsonprune);
        ruleView.o("isPermissions", this.e.isPermissions);
        ruleView.o("isCsp", this.e.isCsp);
        ruleView.o("isReferrerPolicy", this.e.isReferrerPolicy);
        ruleView.o("isExtension", this.e.isExtension);
        ruleView.o("isXmlprune", this.e.isXmlprune);
    }

    public Object invoke(Object value) {
        this.a((b)value);
        return E.a;
    }
}
