package androidx.fragment.app;

/** DefaultSpecialEffectsController.kt */
final class DefaultSpecialEffectsController$TransitionInfo extends androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo {
    private final boolean isOverlapAllowed;
    private final Object sharedElementTransition;
    private final Object transition;

    public DefaultSpecialEffectsController$TransitionInfo(androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.core.os.CancellationSignal signal, boolean flag, boolean flag2) {
        super(operation, signal);
        kotlin.jvm.internal.p.g((Object) operation, "operation");
        kotlin.jvm.internal.p.g((Object) signal, "signal");
        androidx.fragment.app.SpecialEffectsController$Operation$State state = operation.getFinalState();
        androidx.fragment.app.SpecialEffectsController$Operation$State state2 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
        if (state != state2) {
            androidx.fragment.app.Fragment fragment = operation.getFragment();
            if (!flag) {
                Object object = fragment.getExitTransition();
                this.transition = object;
                androidx.fragment.app.SpecialEffectsController$Operation$State state3 = operation.getFinalState();
                if (state3 != state2) {
                    this.isOverlapAllowed = true;
                    if (!flag2) {
                        this.sharedElementTransition = null;
                        return;
                    }
                    if (!flag) {
                        androidx.fragment.app.Fragment fragment2 = operation.getFragment();
                        Object object2 = fragment2.getSharedElementEnterTransition();
                        this.sharedElementTransition = object2;
                        return;
                    }
                    androidx.fragment.app.Fragment fragment3 = operation.getFragment();
                    Object object3 = fragment3.getSharedElementReturnTransition();
                    this.sharedElementTransition = object3;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment4 = operation.getFragment();
                    boolean flag3 = fragment4.getAllowEnterTransitionOverlap();
                    this.isOverlapAllowed = flag3;
                    if (!flag2) {
                        this.sharedElementTransition = null;
                        return;
                    }
                    if (!flag) {
                        androidx.fragment.app.Fragment fragment5 = operation.getFragment();
                        Object object4 = fragment5.getSharedElementEnterTransition();
                        this.sharedElementTransition = object4;
                        return;
                    }
                    androidx.fragment.app.Fragment fragment6 = operation.getFragment();
                    Object object5 = fragment6.getSharedElementReturnTransition();
                    this.sharedElementTransition = object5;
                    return;
                }
                androidx.fragment.app.Fragment fragment7 = operation.getFragment();
                boolean flag4 = fragment7.getAllowReturnTransitionOverlap();
                this.isOverlapAllowed = flag4;
                if (!flag2) {
                    this.sharedElementTransition = null;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment8 = operation.getFragment();
                    Object object6 = fragment8.getSharedElementEnterTransition();
                    this.sharedElementTransition = object6;
                    return;
                }
                androidx.fragment.app.Fragment fragment9 = operation.getFragment();
                Object object7 = fragment9.getSharedElementReturnTransition();
                this.sharedElementTransition = object7;
                return;
            }
            Object object8 = fragment.getReturnTransition();
            this.transition = object8;
            androidx.fragment.app.SpecialEffectsController$Operation$State state4 = operation.getFinalState();
            if (state4 != state2) {
                this.isOverlapAllowed = true;
                if (!flag2) {
                    this.sharedElementTransition = null;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment10 = operation.getFragment();
                    Object object9 = fragment10.getSharedElementEnterTransition();
                    this.sharedElementTransition = object9;
                    return;
                }
                androidx.fragment.app.Fragment fragment11 = operation.getFragment();
                Object object10 = fragment11.getSharedElementReturnTransition();
                this.sharedElementTransition = object10;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment12 = operation.getFragment();
                boolean flag5 = fragment12.getAllowEnterTransitionOverlap();
                this.isOverlapAllowed = flag5;
                if (!flag2) {
                    this.sharedElementTransition = null;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment13 = operation.getFragment();
                    Object object11 = fragment13.getSharedElementEnterTransition();
                    this.sharedElementTransition = object11;
                    return;
                }
                androidx.fragment.app.Fragment fragment14 = operation.getFragment();
                Object object12 = fragment14.getSharedElementReturnTransition();
                this.sharedElementTransition = object12;
                return;
            }
            androidx.fragment.app.Fragment fragment15 = operation.getFragment();
            boolean flag6 = fragment15.getAllowReturnTransitionOverlap();
            this.isOverlapAllowed = flag6;
            if (!flag2) {
                this.sharedElementTransition = null;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment16 = operation.getFragment();
                Object object13 = fragment16.getSharedElementEnterTransition();
                this.sharedElementTransition = object13;
                return;
            }
            androidx.fragment.app.Fragment fragment17 = operation.getFragment();
            Object object14 = fragment17.getSharedElementReturnTransition();
            this.sharedElementTransition = object14;
            return;
        }
        androidx.fragment.app.Fragment fragment18 = operation.getFragment();
        if (!flag) {
            Object object15 = fragment18.getEnterTransition();
            this.transition = object15;
            androidx.fragment.app.SpecialEffectsController$Operation$State state5 = operation.getFinalState();
            if (state5 != state2) {
                this.isOverlapAllowed = true;
                if (!flag2) {
                    this.sharedElementTransition = null;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment19 = operation.getFragment();
                    Object object16 = fragment19.getSharedElementEnterTransition();
                    this.sharedElementTransition = object16;
                    return;
                }
                androidx.fragment.app.Fragment fragment20 = operation.getFragment();
                Object object17 = fragment20.getSharedElementReturnTransition();
                this.sharedElementTransition = object17;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment21 = operation.getFragment();
                boolean flag7 = fragment21.getAllowEnterTransitionOverlap();
                this.isOverlapAllowed = flag7;
                if (!flag2) {
                    this.sharedElementTransition = null;
                    return;
                }
                if (!flag) {
                    androidx.fragment.app.Fragment fragment22 = operation.getFragment();
                    Object object18 = fragment22.getSharedElementEnterTransition();
                    this.sharedElementTransition = object18;
                    return;
                }
                androidx.fragment.app.Fragment fragment23 = operation.getFragment();
                Object object19 = fragment23.getSharedElementReturnTransition();
                this.sharedElementTransition = object19;
                return;
            }
            androidx.fragment.app.Fragment fragment24 = operation.getFragment();
            boolean flag8 = fragment24.getAllowReturnTransitionOverlap();
            this.isOverlapAllowed = flag8;
            if (!flag2) {
                this.sharedElementTransition = null;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment25 = operation.getFragment();
                Object object20 = fragment25.getSharedElementEnterTransition();
                this.sharedElementTransition = object20;
                return;
            }
            androidx.fragment.app.Fragment fragment26 = operation.getFragment();
            Object object21 = fragment26.getSharedElementReturnTransition();
            this.sharedElementTransition = object21;
            return;
        }
        Object object22 = fragment18.getReenterTransition();
        this.transition = object22;
        androidx.fragment.app.SpecialEffectsController$Operation$State state6 = operation.getFinalState();
        if (state6 != state2) {
            this.isOverlapAllowed = true;
            if (!flag2) {
                this.sharedElementTransition = null;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment27 = operation.getFragment();
                Object object23 = fragment27.getSharedElementEnterTransition();
                this.sharedElementTransition = object23;
                return;
            }
            androidx.fragment.app.Fragment fragment28 = operation.getFragment();
            Object object24 = fragment28.getSharedElementReturnTransition();
            this.sharedElementTransition = object24;
            return;
        }
        if (!flag) {
            androidx.fragment.app.Fragment fragment29 = operation.getFragment();
            boolean flag9 = fragment29.getAllowEnterTransitionOverlap();
            this.isOverlapAllowed = flag9;
            if (!flag2) {
                this.sharedElementTransition = null;
                return;
            }
            if (!flag) {
                androidx.fragment.app.Fragment fragment30 = operation.getFragment();
                Object object25 = fragment30.getSharedElementEnterTransition();
                this.sharedElementTransition = object25;
                return;
            }
            androidx.fragment.app.Fragment fragment31 = operation.getFragment();
            Object object26 = fragment31.getSharedElementReturnTransition();
            this.sharedElementTransition = object26;
            return;
        }
        androidx.fragment.app.Fragment fragment32 = operation.getFragment();
        boolean flag10 = fragment32.getAllowReturnTransitionOverlap();
        this.isOverlapAllowed = flag10;
        if (!flag2) {
            this.sharedElementTransition = null;
            return;
        }
        if (!flag) {
            androidx.fragment.app.Fragment fragment33 = operation.getFragment();
            Object object27 = fragment33.getSharedElementEnterTransition();
            this.sharedElementTransition = object27;
            return;
        }
        androidx.fragment.app.Fragment fragment34 = operation.getFragment();
        Object object28 = fragment34.getSharedElementReturnTransition();
        this.sharedElementTransition = object28;
    }

    private final androidx.fragment.app.FragmentTransitionImpl getHandlingImpl(Object object) {
        if (object != null) {
            androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl = androidx.fragment.app.FragmentTransition.PLATFORM_IMPL;
            if (fragmentTransitionImpl == null) {
                androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl2 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL;
                if (fragmentTransitionImpl2 == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Transition ");
                    stringBuilder.append(object);
                    stringBuilder.append(" for fragment ");
                    androidx.fragment.app.SpecialEffectsController$Operation operation = this.getOperation();
                    androidx.fragment.app.Fragment fragment = operation.getFragment();
                    stringBuilder.append((Object) fragment);
                    stringBuilder.append(" is not a valid framework Transition or AndroidX Transition");
                    String text = stringBuilder.toString();
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                    throw illegalArgumentException;
                }
                boolean flag = fragmentTransitionImpl2.canHandle(object);
                if (!flag) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Transition ");
                    stringBuilder2.append(object);
                    stringBuilder2.append(" for fragment ");
                    androidx.fragment.app.SpecialEffectsController$Operation operation2 = this.getOperation();
                    androidx.fragment.app.Fragment fragment2 = operation2.getFragment();
                    stringBuilder2.append((Object) fragment2);
                    stringBuilder2.append(" is not a valid framework Transition or AndroidX Transition");
                    String text2 = stringBuilder2.toString();
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                    throw illegalArgumentException2;
                }
                return fragmentTransitionImpl2;
            }
            boolean flag2 = fragmentTransitionImpl.canHandle(object);
            if (!flag2) {
                androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl3 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL;
                if (fragmentTransitionImpl3 == null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Transition ");
                    stringBuilder3.append(object);
                    stringBuilder3.append(" for fragment ");
                    androidx.fragment.app.SpecialEffectsController$Operation operation3 = this.getOperation();
                    androidx.fragment.app.Fragment fragment3 = operation3.getFragment();
                    stringBuilder3.append((Object) fragment3);
                    stringBuilder3.append(" is not a valid framework Transition or AndroidX Transition");
                    String text3 = stringBuilder3.toString();
                    IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
                    throw illegalArgumentException3;
                }
                boolean flag3 = fragmentTransitionImpl3.canHandle(object);
                if (!flag3) {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Transition ");
                    stringBuilder4.append(object);
                    stringBuilder4.append(" for fragment ");
                    androidx.fragment.app.SpecialEffectsController$Operation operation4 = this.getOperation();
                    androidx.fragment.app.Fragment fragment4 = operation4.getFragment();
                    stringBuilder4.append((Object) fragment4);
                    stringBuilder4.append(" is not a valid framework Transition or AndroidX Transition");
                    String text4 = stringBuilder4.toString();
                    IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
                    throw illegalArgumentException4;
                }
                return fragmentTransitionImpl3;
            }
            return fragmentTransitionImpl;
        }
        return null;
    }

    public final androidx.fragment.app.FragmentTransitionImpl getHandlingImpl() {
        Object object = this.transition;
        androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl = this.getHandlingImpl(object);
        Object object2 = this.sharedElementTransition;
        androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl2 = this.getHandlingImpl(object2);
        if (fragmentTransitionImpl == null) {
            if (fragmentTransitionImpl != null) {
                return fragmentTransitionImpl;
            }
            return fragmentTransitionImpl2;
        }
        if (fragmentTransitionImpl2 == null) {
            if (fragmentTransitionImpl != null) {
                return fragmentTransitionImpl;
            }
            return fragmentTransitionImpl2;
        }
        if (fragmentTransitionImpl != fragmentTransitionImpl2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            androidx.fragment.app.SpecialEffectsController$Operation operation = this.getOperation();
            androidx.fragment.app.Fragment fragment = operation.getFragment();
            stringBuilder.append((Object) fragment);
            stringBuilder.append(" returned Transition ");
            Object object3 = this.transition;
            stringBuilder.append(object3);
            stringBuilder.append(" which uses a different Transition  type than its shared element transition ");
            Object object4 = this.sharedElementTransition;
            stringBuilder.append(object4);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (fragmentTransitionImpl != null) {
            return fragmentTransitionImpl;
        }
        return fragmentTransitionImpl2;
    }

    public final Object getSharedElementTransition() {
        return this.sharedElementTransition;
    }

    public final Object getTransition() {
        return this.transition;
    }

    public final boolean hasSharedElementTransition() {
        Object object = this.sharedElementTransition;
        if (object == null) {
            return false;
        }
        return true;
    }

    public final boolean isOverlapAllowed() {
        return this.isOverlapAllowed;
    }
}
