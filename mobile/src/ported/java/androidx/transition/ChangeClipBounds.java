package androidx.transition;

/** ChangeClipBounds.java */
public class ChangeClipBounds extends androidx.transition.Transition {
    private static final String PROPNAME_BOUNDS = "android:clipBounds:bounds";
    private static final String PROPNAME_CLIP = "android:clipBounds:clip";
    private static final String[] sTransitionProperties;

    static {
        String[] array = new String[] {"android:clipBounds:clip"};
        sTransitionProperties = array;
    }

    public ChangeClipBounds() {
        super();
    }

    public ChangeClipBounds(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void captureValues(androidx.transition.TransitionValues transitionValues) {
        android.view.View view = transitionValues.view;
        int value = view.getVisibility();
        if (value != 8) {
            android.graphics.Rect rect = androidx.core.view.ViewCompat.getClipBounds(view);
            java.util.Map map = transitionValues.values;
            map.put((Object) "android:clipBounds:clip", (Object) rect);
            if (rect != null) {
                return;
            }
            int value2 = view.getWidth();
            int value3 = view.getHeight();
            android.graphics.Rect rect2 = new android.graphics.Rect(0, 0, value2, value3);
            java.util.Map map2 = transitionValues.values;
            map2.put((Object) "android:clipBounds:bounds", (Object) rect2);
            return;
        }
    }

    public void captureEndValues(androidx.transition.TransitionValues transitionValues) {
        this.captureValues(transitionValues);
    }

    public void captureStartValues(androidx.transition.TransitionValues transitionValues) {
        this.captureValues(transitionValues);
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup viewGroup, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        if (transitionValues2 == null) {
            return null;
        }
        java.util.Map map = transitionValues.values;
        boolean flag = map.containsKey((Object) "android:clipBounds:clip");
        if (!flag) {
            return null;
        }
        java.util.Map map2 = transitionValues2.values;
        boolean flag2 = map2.containsKey((Object) "android:clipBounds:clip");
        if (flag2) {
            java.util.Map map3 = transitionValues.values;
            Object object = map3.get((Object) "android:clipBounds:clip");
            android.graphics.Rect rect = (android.graphics.Rect) object;
            java.util.Map map4 = transitionValues2.values;
            Object object2 = map4.get((Object) "android:clipBounds:clip");
            android.graphics.Rect rect2 = (android.graphics.Rect) object2;
            if (rect2 != null) {
                if (rect != null) {
                    if (rect != null) {
                        if (rect2 != null) {
                            boolean flag3 = rect.equals((Object) rect2);
                            if (!flag3) {
                                android.view.View view = transitionValues2.view;
                                androidx.core.view.ViewCompat.setClipBounds(view, rect);
                                android.graphics.Rect rect3 = new android.graphics.Rect();
                                androidx.transition.RectEvaluator rectEvaluator = new androidx.transition.RectEvaluator(rect3);
                                android.view.View view2 = transitionValues2.view;
                                android.util.Property property = androidx.transition.ViewUtils.CLIP_BOUNDS;
                                android.graphics.Rect[] array = new android.graphics.Rect[] {rect, rect2};
                                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofObject((Object) view2, property, (android.animation.TypeEvaluator) rectEvaluator, (Object[]) array);
                                if (0 == 0) {
                                    return objectAnimator;
                                }
                                android.view.View view3 = transitionValues2.view;
                                androidx.transition.ChangeClipBounds$1 item = new androidx.transition.ChangeClipBounds$1(this, view3);
                                ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item);
                                return objectAnimator;
                            }
                            return null;
                        }
                        java.util.Map map5 = transitionValues2.values;
                        Object object3 = map5.get((Object) "android:clipBounds:bounds");
                        android.graphics.Rect rect4 = (android.graphics.Rect) object3;
                        boolean flag4 = rect.equals((Object) rect4);
                        if (!flag4) {
                            android.view.View view4 = transitionValues2.view;
                            androidx.core.view.ViewCompat.setClipBounds(view4, rect);
                            android.graphics.Rect rect5 = new android.graphics.Rect();
                            androidx.transition.RectEvaluator rectEvaluator2 = new androidx.transition.RectEvaluator(rect5);
                            android.view.View view5 = transitionValues2.view;
                            android.util.Property property2 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                            android.graphics.Rect[] array2 = new android.graphics.Rect[] {rect, rect4};
                            android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofObject((Object) view5, property2, (android.animation.TypeEvaluator) rectEvaluator2, (Object[]) array2);
                            if (0 == 0) {
                                return objectAnimator2;
                            }
                            android.view.View view6 = transitionValues2.view;
                            androidx.transition.ChangeClipBounds$1 item2 = new androidx.transition.ChangeClipBounds$1(this, view6);
                            ((android.animation.Animator) objectAnimator2).addListener((android.animation.Animator.AnimatorListener) item2);
                            return objectAnimator2;
                        }
                        return null;
                    }
                    java.util.Map map6 = transitionValues.values;
                    Object object4 = map6.get((Object) "android:clipBounds:bounds");
                    android.graphics.Rect rect6 = (android.graphics.Rect) object4;
                    boolean flag5 = rect6.equals((Object) rect2);
                    if (!flag5) {
                        android.view.View view7 = transitionValues2.view;
                        androidx.core.view.ViewCompat.setClipBounds(view7, rect6);
                        android.graphics.Rect rect7 = new android.graphics.Rect();
                        androidx.transition.RectEvaluator rectEvaluator3 = new androidx.transition.RectEvaluator(rect7);
                        android.view.View view8 = transitionValues2.view;
                        android.util.Property property3 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                        android.graphics.Rect[] array3 = new android.graphics.Rect[] {rect6, rect2};
                        android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofObject((Object) view8, property3, (android.animation.TypeEvaluator) rectEvaluator3, (Object[]) array3);
                        if (0 == 0) {
                            return objectAnimator3;
                        }
                        android.view.View view9 = transitionValues2.view;
                        androidx.transition.ChangeClipBounds$1 item3 = new androidx.transition.ChangeClipBounds$1(this, view9);
                        ((android.animation.Animator) objectAnimator3).addListener((android.animation.Animator.AnimatorListener) item3);
                        return objectAnimator3;
                    }
                    return null;
                }
                if (rect2 != null) {
                    if (rect != null) {
                        if (rect2 != null) {
                            boolean flag6 = rect.equals((Object) rect2);
                            if (!flag6) {
                                android.view.View view10 = transitionValues2.view;
                                androidx.core.view.ViewCompat.setClipBounds(view10, rect);
                                android.graphics.Rect rect8 = new android.graphics.Rect();
                                androidx.transition.RectEvaluator rectEvaluator4 = new androidx.transition.RectEvaluator(rect8);
                                android.view.View view11 = transitionValues2.view;
                                android.util.Property property4 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                                android.graphics.Rect[] array4 = new android.graphics.Rect[] {rect, rect2};
                                android.animation.ObjectAnimator objectAnimator4 = android.animation.ObjectAnimator.ofObject((Object) view11, property4, (android.animation.TypeEvaluator) rectEvaluator4, (Object[]) array4);
                                if (0 == 0) {
                                    return objectAnimator4;
                                }
                                android.view.View view12 = transitionValues2.view;
                                androidx.transition.ChangeClipBounds$1 item4 = new androidx.transition.ChangeClipBounds$1(this, view12);
                                ((android.animation.Animator) objectAnimator4).addListener((android.animation.Animator.AnimatorListener) item4);
                                return objectAnimator4;
                            }
                            return null;
                        }
                        java.util.Map map7 = transitionValues2.values;
                        Object object5 = map7.get((Object) "android:clipBounds:bounds");
                        android.graphics.Rect rect9 = (android.graphics.Rect) object5;
                        boolean flag7 = rect.equals((Object) rect9);
                        if (!flag7) {
                            android.view.View view13 = transitionValues2.view;
                            androidx.core.view.ViewCompat.setClipBounds(view13, rect);
                            android.graphics.Rect rect10 = new android.graphics.Rect();
                            androidx.transition.RectEvaluator rectEvaluator5 = new androidx.transition.RectEvaluator(rect10);
                            android.view.View view14 = transitionValues2.view;
                            android.util.Property property5 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                            android.graphics.Rect[] array5 = new android.graphics.Rect[] {rect, rect9};
                            android.animation.ObjectAnimator objectAnimator5 = android.animation.ObjectAnimator.ofObject((Object) view14, property5, (android.animation.TypeEvaluator) rectEvaluator5, (Object[]) array5);
                            if (0 == 0) {
                                return objectAnimator5;
                            }
                            android.view.View view15 = transitionValues2.view;
                            androidx.transition.ChangeClipBounds$1 item5 = new androidx.transition.ChangeClipBounds$1(this, view15);
                            ((android.animation.Animator) objectAnimator5).addListener((android.animation.Animator.AnimatorListener) item5);
                            return objectAnimator5;
                        }
                        return null;
                    }
                    java.util.Map map8 = transitionValues.values;
                    Object object6 = map8.get((Object) "android:clipBounds:bounds");
                    android.graphics.Rect rect11 = (android.graphics.Rect) object6;
                    boolean flag8 = rect11.equals((Object) rect2);
                    if (!flag8) {
                        android.view.View view16 = transitionValues2.view;
                        androidx.core.view.ViewCompat.setClipBounds(view16, rect11);
                        android.graphics.Rect rect12 = new android.graphics.Rect();
                        androidx.transition.RectEvaluator rectEvaluator6 = new androidx.transition.RectEvaluator(rect12);
                        android.view.View view17 = transitionValues2.view;
                        android.util.Property property6 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                        android.graphics.Rect[] array6 = new android.graphics.Rect[] {rect11, rect2};
                        android.animation.ObjectAnimator objectAnimator6 = android.animation.ObjectAnimator.ofObject((Object) view17, property6, (android.animation.TypeEvaluator) rectEvaluator6, (Object[]) array6);
                        if (0 == 0) {
                            return objectAnimator6;
                        }
                        android.view.View view18 = transitionValues2.view;
                        androidx.transition.ChangeClipBounds$1 item6 = new androidx.transition.ChangeClipBounds$1(this, view18);
                        ((android.animation.Animator) objectAnimator6).addListener((android.animation.Animator.AnimatorListener) item6);
                        return objectAnimator6;
                    }
                    return null;
                }
                return null;
            }
            if (rect != null) {
                if (rect != null) {
                    if (rect2 != null) {
                        boolean flag9 = rect.equals((Object) rect2);
                        if (!flag9) {
                            android.view.View view19 = transitionValues2.view;
                            androidx.core.view.ViewCompat.setClipBounds(view19, rect);
                            android.graphics.Rect rect13 = new android.graphics.Rect();
                            androidx.transition.RectEvaluator rectEvaluator7 = new androidx.transition.RectEvaluator(rect13);
                            android.view.View view20 = transitionValues2.view;
                            android.util.Property property7 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                            android.graphics.Rect[] array7 = new android.graphics.Rect[] {rect, rect2};
                            android.animation.ObjectAnimator objectAnimator7 = android.animation.ObjectAnimator.ofObject((Object) view20, property7, (android.animation.TypeEvaluator) rectEvaluator7, (Object[]) array7);
                            if (1 == 0) {
                                return objectAnimator7;
                            }
                            android.view.View view21 = transitionValues2.view;
                            androidx.transition.ChangeClipBounds$1 item7 = new androidx.transition.ChangeClipBounds$1(this, view21);
                            ((android.animation.Animator) objectAnimator7).addListener((android.animation.Animator.AnimatorListener) item7);
                            return objectAnimator7;
                        }
                        return null;
                    }
                    java.util.Map map9 = transitionValues2.values;
                    Object object7 = map9.get((Object) "android:clipBounds:bounds");
                    android.graphics.Rect rect14 = (android.graphics.Rect) object7;
                    boolean flag10 = rect.equals((Object) rect14);
                    if (!flag10) {
                        android.view.View view22 = transitionValues2.view;
                        androidx.core.view.ViewCompat.setClipBounds(view22, rect);
                        android.graphics.Rect rect15 = new android.graphics.Rect();
                        androidx.transition.RectEvaluator rectEvaluator8 = new androidx.transition.RectEvaluator(rect15);
                        android.view.View view23 = transitionValues2.view;
                        android.util.Property property8 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                        android.graphics.Rect[] array8 = new android.graphics.Rect[] {rect, rect14};
                        android.animation.ObjectAnimator objectAnimator8 = android.animation.ObjectAnimator.ofObject((Object) view23, property8, (android.animation.TypeEvaluator) rectEvaluator8, (Object[]) array8);
                        if (1 == 0) {
                            return objectAnimator8;
                        }
                        android.view.View view24 = transitionValues2.view;
                        androidx.transition.ChangeClipBounds$1 item8 = new androidx.transition.ChangeClipBounds$1(this, view24);
                        ((android.animation.Animator) objectAnimator8).addListener((android.animation.Animator.AnimatorListener) item8);
                        return objectAnimator8;
                    }
                    return null;
                }
                java.util.Map map10 = transitionValues.values;
                Object object8 = map10.get((Object) "android:clipBounds:bounds");
                android.graphics.Rect rect16 = (android.graphics.Rect) object8;
                boolean flag11 = rect16.equals((Object) rect2);
                if (!flag11) {
                    android.view.View view25 = transitionValues2.view;
                    androidx.core.view.ViewCompat.setClipBounds(view25, rect16);
                    android.graphics.Rect rect17 = new android.graphics.Rect();
                    androidx.transition.RectEvaluator rectEvaluator9 = new androidx.transition.RectEvaluator(rect17);
                    android.view.View view26 = transitionValues2.view;
                    android.util.Property property9 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                    android.graphics.Rect[] array9 = new android.graphics.Rect[] {rect16, rect2};
                    android.animation.ObjectAnimator objectAnimator9 = android.animation.ObjectAnimator.ofObject((Object) view26, property9, (android.animation.TypeEvaluator) rectEvaluator9, (Object[]) array9);
                    if (1 == 0) {
                        return objectAnimator9;
                    }
                    android.view.View view27 = transitionValues2.view;
                    androidx.transition.ChangeClipBounds$1 item9 = new androidx.transition.ChangeClipBounds$1(this, view27);
                    ((android.animation.Animator) objectAnimator9).addListener((android.animation.Animator.AnimatorListener) item9);
                    return objectAnimator9;
                }
                return null;
            }
            if (rect2 != null) {
                if (rect != null) {
                    if (rect2 != null) {
                        boolean flag12 = rect.equals((Object) rect2);
                        if (!flag12) {
                            android.view.View view28 = transitionValues2.view;
                            androidx.core.view.ViewCompat.setClipBounds(view28, rect);
                            android.graphics.Rect rect18 = new android.graphics.Rect();
                            androidx.transition.RectEvaluator rectEvaluator10 = new androidx.transition.RectEvaluator(rect18);
                            android.view.View view29 = transitionValues2.view;
                            android.util.Property property10 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                            android.graphics.Rect[] array10 = new android.graphics.Rect[] {rect, rect2};
                            android.animation.ObjectAnimator objectAnimator10 = android.animation.ObjectAnimator.ofObject((Object) view29, property10, (android.animation.TypeEvaluator) rectEvaluator10, (Object[]) array10);
                            if (1 == 0) {
                                return objectAnimator10;
                            }
                            android.view.View view30 = transitionValues2.view;
                            androidx.transition.ChangeClipBounds$1 item10 = new androidx.transition.ChangeClipBounds$1(this, view30);
                            ((android.animation.Animator) objectAnimator10).addListener((android.animation.Animator.AnimatorListener) item10);
                            return objectAnimator10;
                        }
                        return null;
                    }
                    java.util.Map map11 = transitionValues2.values;
                    Object object9 = map11.get((Object) "android:clipBounds:bounds");
                    android.graphics.Rect rect19 = (android.graphics.Rect) object9;
                    boolean flag13 = rect.equals((Object) rect19);
                    if (!flag13) {
                        android.view.View view31 = transitionValues2.view;
                        androidx.core.view.ViewCompat.setClipBounds(view31, rect);
                        android.graphics.Rect rect20 = new android.graphics.Rect();
                        androidx.transition.RectEvaluator rectEvaluator11 = new androidx.transition.RectEvaluator(rect20);
                        android.view.View view32 = transitionValues2.view;
                        android.util.Property property11 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                        android.graphics.Rect[] array11 = new android.graphics.Rect[] {rect, rect19};
                        android.animation.ObjectAnimator objectAnimator11 = android.animation.ObjectAnimator.ofObject((Object) view32, property11, (android.animation.TypeEvaluator) rectEvaluator11, (Object[]) array11);
                        if (1 == 0) {
                            return objectAnimator11;
                        }
                        android.view.View view33 = transitionValues2.view;
                        androidx.transition.ChangeClipBounds$1 item11 = new androidx.transition.ChangeClipBounds$1(this, view33);
                        ((android.animation.Animator) objectAnimator11).addListener((android.animation.Animator.AnimatorListener) item11);
                        return objectAnimator11;
                    }
                    return null;
                }
                java.util.Map map12 = transitionValues.values;
                Object object10 = map12.get((Object) "android:clipBounds:bounds");
                android.graphics.Rect rect21 = (android.graphics.Rect) object10;
                boolean flag14 = rect21.equals((Object) rect2);
                if (!flag14) {
                    android.view.View view34 = transitionValues2.view;
                    androidx.core.view.ViewCompat.setClipBounds(view34, rect21);
                    android.graphics.Rect rect22 = new android.graphics.Rect();
                    androidx.transition.RectEvaluator rectEvaluator12 = new androidx.transition.RectEvaluator(rect22);
                    android.view.View view35 = transitionValues2.view;
                    android.util.Property property12 = androidx.transition.ViewUtils.CLIP_BOUNDS;
                    android.graphics.Rect[] array12 = new android.graphics.Rect[] {rect21, rect2};
                    android.animation.ObjectAnimator objectAnimator12 = android.animation.ObjectAnimator.ofObject((Object) view35, property12, (android.animation.TypeEvaluator) rectEvaluator12, (Object[]) array12);
                    if (1 == 0) {
                        return objectAnimator12;
                    }
                    android.view.View view36 = transitionValues2.view;
                    androidx.transition.ChangeClipBounds$1 item12 = new androidx.transition.ChangeClipBounds$1(this, view36);
                    ((android.animation.Animator) objectAnimator12).addListener((android.animation.Animator.AnimatorListener) item12);
                    return objectAnimator12;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public String[] getTransitionProperties() {
        return androidx.transition.ChangeClipBounds.sTransitionProperties;
    }
}
