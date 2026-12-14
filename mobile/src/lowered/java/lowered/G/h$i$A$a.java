package lowered.G;

/** G.h$i$A$a */
public final class h$i$A$a {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object e;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G.h$i$A$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lc4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    o0 = ((api.com.adguard.filter.NativeFilterRule) o0).type;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "INVALID_RULE";
                case 3:
                    o1 = "type";
                    ((api.c4.b) arg1).e(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).filterListId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "filterListId";
                    ((api.c4.b) arg1).j(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isWhitelist;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isWhitelist";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    o0 = ((api.com.adguard.filter.NativeFilterRule) o0).ruleText;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = "";
                case 5:
                    o1 = "ruleText";
                    ((api.c4.b) arg1).e(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isPopup;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isPopup";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isReplace;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isReplace";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isUrlTransform;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isUrlTransform";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isElemhide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isElemhide";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isContent;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isContent";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isGenericHide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isGenericHide";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isGenericBlock;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isGenericBlock";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isUrlBlock;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isUrlBlock";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isJsInject;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isJsInject";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isConnectionRule;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isConnectionRule";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isStealth;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isStealth";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isCookie;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isCookie";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRedirect;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRedirect";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRemoveParam;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRemoveParam";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isSpecificHide;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isSpecificHide";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isRemoveHeader;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isRemoveHeader";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isHls;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isHls";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isJsonprune;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isJsonprune";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isPermissions;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isPermissions";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isCsp;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isCsp";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isReferrerPolicy;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isReferrerPolicy";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isExtension;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isExtension";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = ((api.G.h$i$A$a) self).e;
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isXmlprune;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "isXmlprune";
                    ((api.c4.b) arg1).o(o1, o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.b.class);
        ((api.G.h$i$A$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
