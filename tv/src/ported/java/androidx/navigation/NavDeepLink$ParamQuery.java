package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$ParamQuery {
    private final java.util.List arguments;
    private String paramRegex;

    public NavDeepLink$ParamQuery() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.arguments = arrayList;
    }

    public final void addArgumentName(String name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        java.util.List list = this.arguments;
        list.add((Object) name);
    }

    public final String getArgumentName(int value) {
        java.util.List list = this.arguments;
        Object object = list.get(value);
        return (String) object;
    }

    public final java.util.List getArguments() {
        return this.arguments;
    }

    public final String getParamRegex() {
        return this.paramRegex;
    }

    public final void setParamRegex(String text) {
        this.paramRegex = text;
    }

    public final int size() {
        java.util.List list = this.arguments;
        return list.size();
    }
}
