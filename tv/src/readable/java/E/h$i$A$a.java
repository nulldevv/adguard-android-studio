package E;

import com.adguard.filter.NativeFilterRule;
import com.adguard.filter.NativeFilterRule.RuleType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m6.E;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lf3/b;", "ruleView", "Lm6/E;", "a", "(Lf3/b;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class h$i$A$a extends r implements Function1 {
    public final NativeFilterRule e;

    public h$i$A$a(NativeFilterRule nativeFilterRule) {
        super(1);
        this.e = nativeFilterRule;
    }

    public final void a(f3.b ruleView) {
        String text;
        label15: {
            p.f(ruleView, "ruleView");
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

        ruleView.b("type", text);
        ruleView.g("filterListId", this.e.filterListId);
        ruleView.l("isWhitelist", this.e.isWhitelist);
        String text3 = this.e.ruleText;
        text = text3;
        if (text3 == null) {
            text = "";
        }

        ruleView.b("ruleText", text);
        ruleView.l("isPopup", this.e.isPopup);
        ruleView.l("isReplace", this.e.isReplace);
        ruleView.l("isUrlTransform", this.e.isUrlTransform);
        ruleView.l("isElemhide", this.e.isElemhide);
        ruleView.l("isContent", this.e.isContent);
        ruleView.l("isGenericHide", this.e.isGenericHide);
        ruleView.l("isGenericBlock", this.e.isGenericBlock);
        ruleView.l("isUrlBlock", this.e.isUrlBlock);
        ruleView.l("isJsInject", this.e.isJsInject);
        ruleView.l("isConnectionRule", this.e.isConnectionRule);
        ruleView.l("isStealth", this.e.isStealth);
        ruleView.l("isCookie", this.e.isCookie);
        ruleView.l("isRedirect", this.e.isRedirect);
        ruleView.l("isRemoveParam", this.e.isRemoveParam);
        ruleView.l("isSpecificHide", this.e.isSpecificHide);
        ruleView.l("isRemoveHeader", this.e.isRemoveHeader);
        ruleView.l("isHls", this.e.isHls);
        ruleView.l("isJsonprune", this.e.isJsonprune);
        ruleView.l("isPermissions", this.e.isPermissions);
        ruleView.l("isCsp", this.e.isCsp);
        ruleView.l("isReferrerPolicy", this.e.isReferrerPolicy);
        ruleView.l("isExtension", this.e.isExtension);
        ruleView.l("isXmlprune", this.e.isXmlprune);
    }

    public Object invoke(Object value) {
        this.a((f3.b)value);
        return E.a;
    }
}
