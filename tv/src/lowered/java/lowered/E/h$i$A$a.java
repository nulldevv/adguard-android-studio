package lowered.E;

/** E.h$i$A$a */
public final class h$i$A$a {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object e;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E.h$i$A$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lf3/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    o0 = ((api.com.adguard.filter.NativeFilterRule) o0).type;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "INVALID_RULE";
                case 3:
                    o1 = "type";
                    ((api.f3.b) arg1).b(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "filterListId";
                    ((api.f3.b) arg1).g(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isWhitelist;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isWhitelist";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    o0 = ((api.com.adguard.filter.NativeFilterRule) o0).ruleText;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = "";
                case 5:
                    o1 = "ruleText";
                    ((api.f3.b) arg1).b(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isPopup;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isPopup";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isReplace;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isReplace";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isUrlTransform;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isUrlTransform";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isElemhide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isElemhide";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isContent;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isContent";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isGenericHide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isGenericHide";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isGenericBlock;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isGenericBlock";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isUrlBlock;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isUrlBlock";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isJsInject;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isJsInject";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isConnectionRule;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isConnectionRule";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isStealth;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isStealth";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isCookie;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isCookie";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRedirect;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRedirect";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRemoveParam;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRemoveParam";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isSpecificHide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isSpecificHide";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRemoveHeader;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRemoveHeader";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isHls;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isHls";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isJsonprune;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isJsonprune";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isPermissions;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isPermissions";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isCsp;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isCsp";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isReferrerPolicy;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isReferrerPolicy";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isExtension;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isExtension";
                    ((api.f3.b) arg1).l(o1, o0);
                    o0 = ((api.E.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isXmlprune;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isXmlprune";
                    ((api.f3.b) arg1).l(o1, o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.b.class);
        ((api.E.h$i$A$a) self).a(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
