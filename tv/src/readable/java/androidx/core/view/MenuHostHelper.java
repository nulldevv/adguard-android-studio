package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.core.view.MenuHostHelper$LifecycleContainer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class MenuHostHelper {
    private final CopyOnWriteArrayList mMenuProviders = new CopyOnWriteArrayList();
    private final Runnable mOnInvalidateMenuCallback;
    private final Map mProviderToLifecycleContainers = new HashMap();

    public MenuHostHelper(Runnable mOnInvalidateMenuCallback) {
        this.mOnInvalidateMenuCallback = mOnInvalidateMenuCallback;
    }

    public static void a(MenuHostHelper menuHostHelper, Lifecycle$State state, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$Event event) {
        menuHostHelper.lambda$addMenuProvider$1(state, menuProvider, lifecycleOwner, event);
    }

    public static void b(MenuHostHelper menuHostHelper, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$Event event) {
        menuHostHelper.lambda$addMenuProvider$0(menuProvider, lifecycleOwner, event);
    }

    private void lambda$addMenuProvider$0(MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$Event event) {
        if (event == Lifecycle$Event.ON_DESTROY) {
            this.removeMenuProvider(menuProvider);
        }
    }

    private void lambda$addMenuProvider$1(Lifecycle$State state, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$Event event) {
        if (event == Lifecycle$Event.upTo(state)) {
            this.addMenuProvider(menuProvider);
        } else if (event == Lifecycle$Event.ON_DESTROY) {
            this.removeMenuProvider(menuProvider);
        } else if (event == Lifecycle$Event.downFrom(state)) {
            this.mMenuProviders.remove(menuProvider);
            this.mOnInvalidateMenuCallback.run();
        }
    }

    public void addMenuProvider(MenuProvider menuProvider) {
        this.mMenuProviders.add(menuProvider);
        this.mOnInvalidateMenuCallback.run();
    }

    public void addMenuProvider(MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        this.addMenuProvider(menuProvider);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        MenuHostHelper$LifecycleContainer lifecycleContainer = (MenuHostHelper$LifecycleContainer)this.mProviderToLifecycleContainers.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.clearObservers();
        }

        v value = new v(this, menuProvider);
        this.mProviderToLifecycleContainers.put(menuProvider, new MenuHostHelper$LifecycleContainer(lifecycle, value));
    }

    public void addMenuProvider(MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        MenuHostHelper$LifecycleContainer lifecycleContainer = (MenuHostHelper$LifecycleContainer)this.mProviderToLifecycleContainers.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.clearObservers();
        }

        u value = new u(this, state, menuProvider);
        this.mProviderToLifecycleContainers.put(menuProvider, new MenuHostHelper$LifecycleContainer(lifecycle, value));
    }

    public void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        Iterator iterator = this.mMenuProviders.iterator();

        while (iterator.hasNext()) {
            ((MenuProvider)iterator.next()).onCreateMenu(menu, menuInflater);
        }
    }

    public void onMenuClosed(Menu menu) {
        Iterator iterator = this.mMenuProviders.iterator();

        while (iterator.hasNext()) {
            ((MenuProvider)iterator.next()).onMenuClosed(menu);
        }
    }

    public boolean onMenuItemSelected(MenuItem menuItem) {
        Iterator iterator = this.mMenuProviders.iterator();

        while (iterator.hasNext()) {
            if (((MenuProvider)iterator.next()).onMenuItemSelected(menuItem)) {
                return true;
            }
        }

        return false;
    }

    public void onPrepareMenu(Menu menu) {
        Iterator iterator = this.mMenuProviders.iterator();

        while (iterator.hasNext()) {
            ((MenuProvider)iterator.next()).onPrepareMenu(menu);
        }
    }

    public void removeMenuProvider(MenuProvider menuProvider) {
        this.mMenuProviders.remove(menuProvider);
        MenuHostHelper$LifecycleContainer lifecycleContainer = (MenuHostHelper$LifecycleContainer)this.mProviderToLifecycleContainers.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.clearObservers();
        }

        this.mOnInvalidateMenuCallback.run();
    }
}
