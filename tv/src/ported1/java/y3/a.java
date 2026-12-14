package y3;

/** ResizeFadeInTranslation.kt */
public final class a extends android.transition.Transition {
    public static final y3.a$a n;
    public final int e;
    public final B6.a i;
    public long j;
    public long k;
    public long l;
    public int m;

    static {
        y3.a$a item = new y3.a$a((kotlin.jvm.internal.h) null);
        n = item;
    }

    public a(int value, B6.a item) {
        super();
        this.e = value;
        this.i = item;
        this.j = 500L;
        this.k = 300L;
        this.l = 500L;
    }

    public static final B6.a a(y3.a item) {
        return item.i;
    }

    public final void b(android.transition.TransitionValues values) {
        if (values == null) {
            return;
        }
        android.view.View view = values.view;
        if (view != null) {
            int value = view.getHeight();
            if (value != 0) {
                java.util.Map map = values.values;
                kotlin.jvm.internal.p.e((Object) map, "values");
                int value2 = view.getLeft();
                int value3 = view.getTop();
                int value4 = view.getRight();
                int value5 = view.getBottom();
                android.graphics.Rect rect = new android.graphics.Rect(value2, value3, value4, value5);
                map.put((Object) "adguard:resizeFadeInTransition:bounds", (Object) rect);
                return;
            }
            int value6 = view.getWidth();
            if (value6 == 0) {
                return;
            }
            java.util.Map map2 = values.values;
            kotlin.jvm.internal.p.e((Object) map2, "values");
            int value7 = view.getLeft();
            int value8 = view.getTop();
            int value9 = view.getRight();
            int value10 = view.getBottom();
            android.graphics.Rect rect2 = new android.graphics.Rect(value7, value8, value9, value10);
            map2.put((Object) "adguard:resizeFadeInTransition:bounds", (Object) rect2);
            return;
        }
    }

    public final android.animation.Animator c(android.transition.TransitionValues transitionValues, android.transition.TransitionValues transitionValues2) {
        long value = this.l;
        int value2 = Long.compare(value, 0L);
        if (value2 != 0) {
            android.view.View view = transitionValues2.view;
            kotlin.jvm.internal.p.e((Object) view, "view");
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "adguard:resizeFadeInTransition:bounds");
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type android.graphics.Rect");
            android.graphics.Rect rect = (android.graphics.Rect) object;
            java.util.Map map2 = transitionValues2.values;
            Object object2 = map2.get((Object) "adguard:resizeFadeInTransition:bounds");
            kotlin.jvm.internal.p.d(object2, "null cannot be cast to non-null type android.graphics.Rect");
            android.graphics.Rect rect2 = (android.graphics.Rect) object2;
            int value3 = rect.top;
            int value4 = rect2.top;
            view.setTop(value3);
            int[] array = new int[] {value3, value4};
            android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofInt((Object) view, "top", array);
            long value5 = this.j;
            android.animation.ObjectAnimator objectAnimator2 = objectAnimator.setDuration(value5);
            return objectAnimator2;
        }
        return null;
    }

    public void captureEndValues(android.transition.TransitionValues transitionValues) {
        int value = this.m;
        if (value == 0) {
            this.b(transitionValues);
            return;
        }
        if (transitionValues == null) {
            this.b(transitionValues);
            return;
        }
        android.view.View view = transitionValues.view;
        if (view == null) {
            this.b(transitionValues);
            return;
        }
        int value2 = view.getId();
        int value3 = this.e;
        if (value2 != value3) {
            this.b(transitionValues);
            return;
        }
        android.view.View view2 = transitionValues.view;
        int value4 = view2.getHeight();
        int value5 = this.m;
        if (value4 != value5) {
            this.b(transitionValues);
            return;
        }
        this.l = 0L;
        this.b(transitionValues);
    }

    public void captureStartValues(android.transition.TransitionValues transitionValues) {
        if (transitionValues == null) {
            this.b(transitionValues);
            return;
        }
        android.view.View view = transitionValues.view;
        if (view == null) {
            this.b(transitionValues);
            return;
        }
        int value = view.getId();
        int value2 = this.e;
        if (value != value2) {
            this.b(transitionValues);
            return;
        }
        android.view.View view2 = transitionValues.view;
        int value3 = view2.getHeight();
        this.m = value3;
        this.b(transitionValues);
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup sceneRoot, android.transition.TransitionValues view, android.transition.TransitionValues transitionValues) {
        kotlin.jvm.internal.p.f((Object) sceneRoot, "sceneRoot");
        if (view == null) {
            if (transitionValues == null) {
                if (0 == 0) {
                    if (0 == 0) {
                        return null;
                    }
                    y3.a$b item = new y3.a$b(this);
                    this.addListener((android.transition.Transition.TransitionListener) item);
                    return null;
                }
                android.view.View view2 = transitionValues.view;
                kotlin.jvm.internal.p.e((Object) view2, "view");
                view2.setAlpha(0.0f);
                float[] array = new float[2];
                array[0] = 0.0f;
                array[1] = 1.0f;
                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofFloat((Object) view2, "alpha", array);
                long value = this.k;
                android.animation.ObjectAnimator objectAnimator2 = objectAnimator.setDuration(value);
                long value2 = this.l;
                ((android.animation.Animator) objectAnimator2).setStartDelay(value2);
                if (objectAnimator2 == null) {
                    return null;
                }
                y3.a$b item2 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item2);
                return objectAnimator2;
            }
            android.view.View view3 = transitionValues.view;
            if (view3 == null) {
                if (0 == 0) {
                    return null;
                }
                y3.a$b item3 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item3);
                return null;
            }
            android.view.View view4 = transitionValues.view;
            kotlin.jvm.internal.p.e((Object) view4, "view");
            view4.setAlpha(0.0f);
            float[] array2 = new float[2];
            array2[0] = 0.0f;
            array2[1] = 1.0f;
            android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofFloat((Object) view4, "alpha", array2);
            long value3 = this.k;
            android.animation.ObjectAnimator objectAnimator4 = objectAnimator3.setDuration(value3);
            long value4 = this.l;
            ((android.animation.Animator) objectAnimator4).setStartDelay(value4);
            if (objectAnimator4 == null) {
                return null;
            }
            y3.a$b item4 = new y3.a$b(this);
            this.addListener((android.transition.Transition.TransitionListener) item4);
            return objectAnimator4;
        }
        if (transitionValues == null) {
            if (transitionValues == null) {
                if (0 == 0) {
                    if (0 == 0) {
                        return null;
                    }
                    y3.a$b item5 = new y3.a$b(this);
                    this.addListener((android.transition.Transition.TransitionListener) item5);
                    return null;
                }
                android.view.View view5 = transitionValues.view;
                kotlin.jvm.internal.p.e((Object) view5, "view");
                view5.setAlpha(0.0f);
                float[] array3 = new float[2];
                array3[0] = 0.0f;
                array3[1] = 1.0f;
                android.animation.ObjectAnimator objectAnimator5 = android.animation.ObjectAnimator.ofFloat((Object) view5, "alpha", array3);
                long value5 = this.k;
                android.animation.ObjectAnimator objectAnimator6 = objectAnimator5.setDuration(value5);
                long value6 = this.l;
                ((android.animation.Animator) objectAnimator6).setStartDelay(value6);
                if (objectAnimator6 == null) {
                    return null;
                }
                y3.a$b item6 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item6);
                return objectAnimator6;
            }
            android.view.View view6 = transitionValues.view;
            if (view6 == null) {
                if (0 == 0) {
                    return null;
                }
                y3.a$b item7 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item7);
                return null;
            }
            android.view.View view7 = transitionValues.view;
            kotlin.jvm.internal.p.e((Object) view7, "view");
            view7.setAlpha(0.0f);
            float[] array4 = new float[2];
            array4[0] = 0.0f;
            array4[1] = 1.0f;
            android.animation.ObjectAnimator objectAnimator7 = android.animation.ObjectAnimator.ofFloat((Object) view7, "alpha", array4);
            long value7 = this.k;
            android.animation.ObjectAnimator objectAnimator8 = objectAnimator7.setDuration(value7);
            long value8 = this.l;
            ((android.animation.Animator) objectAnimator8).setStartDelay(value8);
            if (objectAnimator8 == null) {
                return null;
            }
            y3.a$b item8 = new y3.a$b(this);
            this.addListener((android.transition.Transition.TransitionListener) item8);
            return objectAnimator8;
        }
        android.view.View view8 = view.view;
        int value9 = view8.getId();
        int value10 = this.e;
        if (value9 != value10) {
            if (transitionValues == null) {
                if (0 == 0) {
                    if (0 == 0) {
                        return null;
                    }
                    y3.a$b item9 = new y3.a$b(this);
                    this.addListener((android.transition.Transition.TransitionListener) item9);
                    return null;
                }
                android.view.View view9 = transitionValues.view;
                kotlin.jvm.internal.p.e((Object) view9, "view");
                view9.setAlpha(0.0f);
                float[] array5 = new float[2];
                array5[0] = 0.0f;
                array5[1] = 1.0f;
                android.animation.ObjectAnimator objectAnimator9 = android.animation.ObjectAnimator.ofFloat((Object) view9, "alpha", array5);
                long value11 = this.k;
                android.animation.ObjectAnimator objectAnimator10 = objectAnimator9.setDuration(value11);
                long value12 = this.l;
                ((android.animation.Animator) objectAnimator10).setStartDelay(value12);
                if (objectAnimator10 == null) {
                    return null;
                }
                y3.a$b item10 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item10);
                return objectAnimator10;
            }
            android.view.View view10 = transitionValues.view;
            if (view10 == null) {
                if (0 == 0) {
                    return null;
                }
                y3.a$b item11 = new y3.a$b(this);
                this.addListener((android.transition.Transition.TransitionListener) item11);
                return null;
            }
            android.view.View view11 = transitionValues.view;
            kotlin.jvm.internal.p.e((Object) view11, "view");
            view11.setAlpha(0.0f);
            float[] array6 = new float[2];
            array6[0] = 0.0f;
            array6[1] = 1.0f;
            android.animation.ObjectAnimator objectAnimator11 = android.animation.ObjectAnimator.ofFloat((Object) view11, "alpha", array6);
            long value13 = this.k;
            android.animation.ObjectAnimator objectAnimator12 = objectAnimator11.setDuration(value13);
            long value14 = this.l;
            ((android.animation.Animator) objectAnimator12).setStartDelay(value14);
            if (objectAnimator12 == null) {
                return null;
            }
            y3.a$b item12 = new y3.a$b(this);
            this.addListener((android.transition.Transition.TransitionListener) item12);
            return objectAnimator12;
        }
        android.animation.Animator animator = this.c(view, transitionValues);
        return animator;
    }

    public final void d(long value) {
        this.j = value;
        this.l = value;
    }
}
