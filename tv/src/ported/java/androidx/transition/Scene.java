package androidx.transition;

/** Scene.java */
public class Scene {
    private android.content.Context mContext;
    private Runnable mEnterAction;
    private Runnable mExitAction;
    private android.view.View mLayout;
    private int mLayoutId;
    private android.view.ViewGroup mSceneRoot;

    public Scene(android.view.ViewGroup viewGroup) {
        this.mLayoutId = -1;
        this.mSceneRoot = viewGroup;
    }

    private Scene(android.view.ViewGroup viewGroup, int value, android.content.Context context) {
        this.mContext = context;
        this.mSceneRoot = viewGroup;
        this.mLayoutId = value;
    }

    public Scene(android.view.ViewGroup viewGroup, android.view.View view) {
        this.mLayoutId = -1;
        this.mSceneRoot = viewGroup;
        this.mLayout = view;
    }

    public static androidx.transition.Scene getCurrentScene(android.view.ViewGroup viewGroup) {
        int value = androidx.transition.R.id.transition_current_scene;
        Object object = ((android.view.View) viewGroup).getTag(value);
        return (androidx.transition.Scene) object;
    }

    public static androidx.transition.Scene getSceneForLayout(android.view.ViewGroup viewGroup, int value, android.content.Context context) {
        int value2 = androidx.transition.R.id.transition_scene_layoutid_cache;
        Object object = ((android.view.View) viewGroup).getTag(value2);
        android.util.SparseArray sparseArray = (android.util.SparseArray) object;
        if (sparseArray != null) {
            Object object2 = sparseArray.get(value);
            androidx.transition.Scene scene = (androidx.transition.Scene) object2;
            if (scene == null) {
                androidx.transition.Scene scene2 = new androidx.transition.Scene(viewGroup, value, context);
                sparseArray.put(value, (Object) scene2);
                return scene2;
            }
            return scene;
        }
        android.util.SparseArray sparseArray2 = new android.util.SparseArray();
        int value3 = androidx.transition.R.id.transition_scene_layoutid_cache;
        ((android.view.View) viewGroup).setTag(value3, (Object) sparseArray2);
        Object object3 = sparseArray2.get(value);
        androidx.transition.Scene scene3 = (androidx.transition.Scene) object3;
        if (scene3 == null) {
            androidx.transition.Scene scene4 = new androidx.transition.Scene(viewGroup, value, context);
            sparseArray2.put(value, (Object) scene4);
            return scene4;
        }
        return scene3;
    }

    public static void setCurrentScene(android.view.ViewGroup viewGroup, androidx.transition.Scene scene) {
        int value = androidx.transition.R.id.transition_current_scene;
        ((android.view.View) viewGroup).setTag(value, (Object) scene);
    }

    public void enter() {
        int value = this.mLayoutId;
        if (value > 0) {
            android.view.ViewGroup viewGroup = this.getSceneRoot();
            viewGroup.removeAllViews();
            int value2 = this.mLayoutId;
            if (value2 <= 0) {
                android.view.ViewGroup viewGroup2 = this.mSceneRoot;
                android.view.View view = this.mLayout;
                viewGroup2.addView(view);
                Runnable runnable = this.mEnterAction;
                if (runnable == null) {
                    android.view.ViewGroup viewGroup3 = this.mSceneRoot;
                    androidx.transition.Scene.setCurrentScene(viewGroup3, this);
                    return;
                }
                runnable.run();
                android.view.ViewGroup viewGroup4 = this.mSceneRoot;
                androidx.transition.Scene.setCurrentScene(viewGroup4, this);
                return;
            }
            android.content.Context context = this.mContext;
            android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
            int value3 = this.mLayoutId;
            android.view.ViewGroup viewGroup5 = this.mSceneRoot;
            layoutInflater.inflate(value3, viewGroup5);
            Runnable runnable2 = this.mEnterAction;
            if (runnable2 == null) {
                android.view.ViewGroup viewGroup6 = this.mSceneRoot;
                androidx.transition.Scene.setCurrentScene(viewGroup6, this);
                return;
            }
            runnable2.run();
            android.view.ViewGroup viewGroup7 = this.mSceneRoot;
            androidx.transition.Scene.setCurrentScene(viewGroup7, this);
            return;
        }
        android.view.View view2 = this.mLayout;
        if (view2 == null) {
            Runnable runnable3 = this.mEnterAction;
            if (runnable3 == null) {
                android.view.ViewGroup viewGroup8 = this.mSceneRoot;
                androidx.transition.Scene.setCurrentScene(viewGroup8, this);
                return;
            }
            runnable3.run();
            android.view.ViewGroup viewGroup9 = this.mSceneRoot;
            androidx.transition.Scene.setCurrentScene(viewGroup9, this);
            return;
        }
        android.view.ViewGroup viewGroup10 = this.getSceneRoot();
        viewGroup10.removeAllViews();
        int value4 = this.mLayoutId;
        if (value4 <= 0) {
            android.view.ViewGroup viewGroup11 = this.mSceneRoot;
            android.view.View view3 = this.mLayout;
            viewGroup11.addView(view3);
            Runnable runnable4 = this.mEnterAction;
            if (runnable4 == null) {
                android.view.ViewGroup viewGroup12 = this.mSceneRoot;
                androidx.transition.Scene.setCurrentScene(viewGroup12, this);
                return;
            }
            runnable4.run();
            android.view.ViewGroup viewGroup13 = this.mSceneRoot;
            androidx.transition.Scene.setCurrentScene(viewGroup13, this);
            return;
        }
        android.content.Context context2 = this.mContext;
        android.view.LayoutInflater layoutInflater2 = android.view.LayoutInflater.from(context2);
        int value5 = this.mLayoutId;
        android.view.ViewGroup viewGroup14 = this.mSceneRoot;
        layoutInflater2.inflate(value5, viewGroup14);
        Runnable runnable5 = this.mEnterAction;
        if (runnable5 == null) {
            android.view.ViewGroup viewGroup15 = this.mSceneRoot;
            androidx.transition.Scene.setCurrentScene(viewGroup15, this);
            return;
        }
        runnable5.run();
        android.view.ViewGroup viewGroup16 = this.mSceneRoot;
        androidx.transition.Scene.setCurrentScene(viewGroup16, this);
    }

    public void exit() {
        android.view.ViewGroup viewGroup = this.mSceneRoot;
        androidx.transition.Scene scene = androidx.transition.Scene.getCurrentScene(viewGroup);
        if (scene != this) {
            return;
        }
        Runnable runnable = this.mExitAction;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public android.view.ViewGroup getSceneRoot() {
        return this.mSceneRoot;
    }

    public boolean isCreatedFromLayoutResource() {
        int value = this.mLayoutId;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public void setEnterAction(Runnable runnable) {
        this.mEnterAction = runnable;
    }

    public void setExitAction(Runnable runnable) {
        this.mExitAction = runnable;
    }
}
