package androidx.window.embedding;

/** SplitPairFilter.kt */
public final class SplitPairFilter {
    private final android.content.ComponentName primaryActivityName;
    private final String secondaryActivityIntentAction;
    private final android.content.ComponentName secondaryActivityName;

    public SplitPairFilter(android.content.ComponentName componentName, android.content.ComponentName componentName2, String text) {
        kotlin.jvm.internal.p.g((Object) componentName, "primaryActivityName");
        kotlin.jvm.internal.p.g((Object) componentName2, "secondaryActivityName");
        this.primaryActivityName = componentName;
        this.secondaryActivityName = componentName2;
        this.secondaryActivityIntentAction = text;
        String text2 = componentName.getPackageName();
        kotlin.jvm.internal.p.f((Object) text2, "primaryActivityName.packageName");
        String text3 = componentName.getClassName();
        kotlin.jvm.internal.p.f((Object) text3, "primaryActivityName.className");
        String text4 = componentName2.getPackageName();
        kotlin.jvm.internal.p.f((Object) text4, "secondaryActivityName.packageName");
        String text5 = componentName2.getClassName();
        kotlin.jvm.internal.p.f((Object) text5, "secondaryActivityName.className");
        int value = ((CharSequence) text2).length();
        if (value == 0) {
            String text6 = "Package name must not be empty".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text6);
            throw illegalArgumentException;
        }
        int value2 = ((CharSequence) text4).length();
        if (value2 == 0) {
            String text7 = "Package name must not be empty".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text7);
            throw illegalArgumentException2;
        }
        int value3 = ((CharSequence) text3).length();
        if (value3 == 0) {
            String text8 = "Activity class name must not be empty.".toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text8);
            throw illegalArgumentException3;
        }
        int value4 = ((CharSequence) text5).length();
        if (value4 == 0) {
            String text9 = "Activity class name must not be empty.".toString();
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text9);
            throw illegalArgumentException4;
        }
        boolean flag = N8.o.P((CharSequence) text2, (CharSequence) "*", false, 2, (Object) null);
        if (!flag) {
            boolean flag2 = N8.o.P((CharSequence) text3, (CharSequence) "*", false, 2, (Object) null);
            if (!flag2) {
                boolean flag3 = N8.o.P((CharSequence) text4, (CharSequence) "*", false, 2, (Object) null);
                if (!flag3) {
                    boolean flag4 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
                    if (!flag4) {
                        return;
                    }
                    int value5 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
                    int value6 = text5.length();
                    int value7 = (value6 + -1);
                    if (value5 != value7) {
                        String text10 = "Wildcard in class name is only allowed at the end.".toString();
                        IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text10);
                        throw illegalArgumentException5;
                    }
                    return;
                }
                int value8 = N8.o.c0((CharSequence) text4, "*", 0, false, 6, (Object) null);
                int value9 = text4.length();
                int value10 = (value9 + -1);
                if (value8 != value10) {
                    String text11 = "Wildcard in package name is only allowed at the end.".toString();
                    IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text11);
                    throw illegalArgumentException6;
                }
                boolean flag5 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
                if (!flag5) {
                    return;
                }
                int value11 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
                int value12 = text5.length();
                int value13 = (value12 + -1);
                if (value11 != value13) {
                    String text12 = "Wildcard in class name is only allowed at the end.".toString();
                    IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text12);
                    throw illegalArgumentException7;
                }
                return;
            }
            int value14 = N8.o.c0((CharSequence) text3, "*", 0, false, 6, (Object) null);
            int value15 = text3.length();
            int value16 = (value15 + -1);
            if (value14 != value16) {
                String text13 = "Wildcard in class name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text13);
                throw illegalArgumentException8;
            }
            boolean flag6 = N8.o.P((CharSequence) text4, (CharSequence) "*", false, 2, (Object) null);
            if (!flag6) {
                boolean flag7 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
                if (!flag7) {
                    return;
                }
                int value17 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
                int value18 = text5.length();
                int value19 = (value18 + -1);
                if (value17 != value19) {
                    String text14 = "Wildcard in class name is only allowed at the end.".toString();
                    IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException(text14);
                    throw illegalArgumentException9;
                }
                return;
            }
            int value20 = N8.o.c0((CharSequence) text4, "*", 0, false, 6, (Object) null);
            int value21 = text4.length();
            int value22 = (value21 + -1);
            if (value20 != value22) {
                String text15 = "Wildcard in package name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException(text15);
                throw illegalArgumentException10;
            }
            boolean flag8 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
            if (!flag8) {
                return;
            }
            int value23 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
            int value24 = text5.length();
            int value25 = (value24 + -1);
            if (value23 != value25) {
                String text16 = "Wildcard in class name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException11 = new IllegalArgumentException(text16);
                throw illegalArgumentException11;
            }
            return;
        }
        int value26 = N8.o.c0((CharSequence) text2, "*", 0, false, 6, (Object) null);
        int value27 = text2.length();
        int value28 = (value27 + -1);
        if (value26 != value28) {
            String text17 = "Wildcard in package name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException12 = new IllegalArgumentException(text17);
            throw illegalArgumentException12;
        }
        boolean flag9 = N8.o.P((CharSequence) text3, (CharSequence) "*", false, 2, (Object) null);
        if (!flag9) {
            boolean flag10 = N8.o.P((CharSequence) text4, (CharSequence) "*", false, 2, (Object) null);
            if (!flag10) {
                boolean flag11 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
                if (!flag11) {
                    return;
                }
                int value29 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
                int value30 = text5.length();
                int value31 = (value30 + -1);
                if (value29 != value31) {
                    String text18 = "Wildcard in class name is only allowed at the end.".toString();
                    IllegalArgumentException illegalArgumentException13 = new IllegalArgumentException(text18);
                    throw illegalArgumentException13;
                }
                return;
            }
            int value32 = N8.o.c0((CharSequence) text4, "*", 0, false, 6, (Object) null);
            int value33 = text4.length();
            int value34 = (value33 + -1);
            if (value32 != value34) {
                String text19 = "Wildcard in package name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException14 = new IllegalArgumentException(text19);
                throw illegalArgumentException14;
            }
            boolean flag12 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
            if (!flag12) {
                return;
            }
            int value35 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
            int value36 = text5.length();
            int value37 = (value36 + -1);
            if (value35 != value37) {
                String text20 = "Wildcard in class name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException15 = new IllegalArgumentException(text20);
                throw illegalArgumentException15;
            }
            return;
        }
        int value38 = N8.o.c0((CharSequence) text3, "*", 0, false, 6, (Object) null);
        int value39 = text3.length();
        int value40 = (value39 + -1);
        if (value38 != value40) {
            String text21 = "Wildcard in class name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException16 = new IllegalArgumentException(text21);
            throw illegalArgumentException16;
        }
        boolean flag13 = N8.o.P((CharSequence) text4, (CharSequence) "*", false, 2, (Object) null);
        if (!flag13) {
            boolean flag14 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
            if (!flag14) {
                return;
            }
            int value41 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
            int value42 = text5.length();
            int value43 = (value42 + -1);
            if (value41 != value43) {
                String text22 = "Wildcard in class name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException17 = new IllegalArgumentException(text22);
                throw illegalArgumentException17;
            }
            return;
        }
        int value44 = N8.o.c0((CharSequence) text4, "*", 0, false, 6, (Object) null);
        int value45 = text4.length();
        int value46 = (value45 + -1);
        if (value44 != value46) {
            String text23 = "Wildcard in package name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException18 = new IllegalArgumentException(text23);
            throw illegalArgumentException18;
        }
        boolean flag15 = N8.o.P((CharSequence) text5, (CharSequence) "*", false, 2, (Object) null);
        if (!flag15) {
            return;
        }
        int value47 = N8.o.c0((CharSequence) text5, "*", 0, false, 6, (Object) null);
        int value48 = text5.length();
        int value49 = (value48 + -1);
        if (value47 != value49) {
            String text24 = "Wildcard in class name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException19 = new IllegalArgumentException(text24);
            throw illegalArgumentException19;
        }
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.window.embedding.SplitPairFilter;
            if (flag) {
                android.content.ComponentName componentName = this.primaryActivityName;
                androidx.window.embedding.SplitPairFilter splitPairFilter = (androidx.window.embedding.SplitPairFilter) object;
                android.content.ComponentName componentName2 = splitPairFilter.primaryActivityName;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) componentName, (Object) componentName2);
                if (flag2) {
                    android.content.ComponentName componentName3 = this.secondaryActivityName;
                    android.content.ComponentName componentName4 = splitPairFilter.secondaryActivityName;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) componentName3, (Object) componentName4);
                    if (flag3) {
                        String text = this.secondaryActivityIntentAction;
                        String text2 = splitPairFilter.secondaryActivityIntentAction;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final android.content.ComponentName getPrimaryActivityName() {
        return this.primaryActivityName;
    }

    public final String getSecondaryActivityIntentAction() {
        return this.secondaryActivityIntentAction;
    }

    public final android.content.ComponentName getSecondaryActivityName() {
        return this.secondaryActivityName;
    }

    public int hashCode() {
        android.content.ComponentName componentName = this.primaryActivityName;
        int value = componentName.hashCode();
        int value2 = (value * 31);
        android.content.ComponentName componentName2 = this.secondaryActivityName;
        int value3 = componentName2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.secondaryActivityIntentAction;
        if (text != null) {
            int value6 = text.hashCode();
            return (value5 + value6);
        }
        return (value5 + 0);
    }

    public final boolean matchesActivityIntentPair(android.app.Activity primaryActivity, android.content.Intent secondaryActivityIntent) {
        kotlin.jvm.internal.p.g((Object) primaryActivity, "primaryActivity");
        kotlin.jvm.internal.p.g((Object) secondaryActivityIntent, "secondaryActivityIntent");
        android.content.ComponentName componentName = primaryActivity.getComponentName();
        androidx.window.embedding.MatcherUtils matcherUtils = androidx.window.embedding.MatcherUtils.INSTANCE;
        android.content.ComponentName componentName2 = this.primaryActivityName;
        boolean flag = matcherUtils.areComponentsMatching$window_release(componentName, componentName2);
        if (flag) {
            android.content.ComponentName componentName3 = secondaryActivityIntent.getComponent();
            android.content.ComponentName componentName4 = this.secondaryActivityName;
            boolean flag2 = matcherUtils.areComponentsMatching$window_release(componentName3, componentName4);
            if (flag2) {
                String text = this.secondaryActivityIntentAction;
                if (text == null) {
                    return true;
                }
                String text2 = secondaryActivityIntent.getAction();
                boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (!flag3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean matchesActivityPair(android.app.Activity primaryActivity, android.app.Activity secondaryActivity) {
        kotlin.jvm.internal.p.g((Object) primaryActivity, "primaryActivity");
        kotlin.jvm.internal.p.g((Object) secondaryActivity, "secondaryActivity");
        androidx.window.embedding.MatcherUtils matcherUtils = androidx.window.embedding.MatcherUtils.INSTANCE;
        android.content.ComponentName componentName = primaryActivity.getComponentName();
        android.content.ComponentName componentName2 = this.primaryActivityName;
        boolean flag = matcherUtils.areComponentsMatching$window_release(componentName, componentName2);
        if (!flag) {
            android.content.Intent intent = secondaryActivity.getIntent();
            if (intent == null) {
                return false;
            }
            if (0 == 0) {
                return false;
            }
            android.content.Intent intent2 = secondaryActivity.getIntent();
            kotlin.jvm.internal.p.f((Object) intent2, "secondaryActivity.intent");
            boolean flag2 = this.matchesActivityIntentPair(primaryActivity, intent2);
            if (!flag2) {
                return false;
            }
            return true;
        }
        android.content.ComponentName componentName3 = secondaryActivity.getComponentName();
        android.content.ComponentName componentName4 = this.secondaryActivityName;
        boolean flag3 = matcherUtils.areComponentsMatching$window_release(componentName3, componentName4);
        if (!flag3) {
            android.content.Intent intent3 = secondaryActivity.getIntent();
            if (intent3 == null) {
                return false;
            }
            if (0 == 0) {
                return false;
            }
            android.content.Intent intent4 = secondaryActivity.getIntent();
            kotlin.jvm.internal.p.f((Object) intent4, "secondaryActivity.intent");
            boolean flag4 = this.matchesActivityIntentPair(primaryActivity, intent4);
            if (!flag4) {
                return false;
            }
            return true;
        }
        android.content.Intent intent5 = secondaryActivity.getIntent();
        if (intent5 == null) {
            return true;
        }
        if (1 == 0) {
            return false;
        }
        android.content.Intent intent6 = secondaryActivity.getIntent();
        kotlin.jvm.internal.p.f((Object) intent6, "secondaryActivity.intent");
        boolean flag5 = this.matchesActivityIntentPair(primaryActivity, intent6);
        if (!flag5) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SplitPairFilter{primaryActivityName=");
        android.content.ComponentName componentName = this.primaryActivityName;
        stringBuilder.append((Object) componentName);
        stringBuilder.append(", secondaryActivityName=");
        android.content.ComponentName componentName2 = this.secondaryActivityName;
        stringBuilder.append((Object) componentName2);
        stringBuilder.append(", secondaryActivityAction=");
        String text = this.secondaryActivityIntentAction;
        stringBuilder.append((Object) text);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
