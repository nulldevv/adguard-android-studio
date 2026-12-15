package androidx.fragment.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.core.app.ActivityCompat;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.Lifecycle$State;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/** FragmentActivity.java */
class FragmentActivity$HostCallbacks
    extends FragmentHostCallback
    implements OnConfigurationChangedProvider,
    OnTrimMemoryProvider,
    OnMultiWindowModeChangedProvider,
    OnPictureInPictureModeChangedProvider,
    ViewModelStoreOwner,
    OnBackPressedDispatcherOwner,
    ActivityResultRegistryOwner,
    SavedStateRegistryOwner,
    FragmentOnAttachListener,
    MenuHost {
    final FragmentActivity this$0;

    public FragmentActivity$HostCallbacks(FragmentActivity this$0) {
        super(this$0);
        this.this$0 = this$0;
    }

    public void addMenuProvider(MenuProvider menuProvider) {
        this.this$0.addMenuProvider(menuProvider);
    }

    public void addMenuProvider(MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        this.this$0.addMenuProvider(menuProvider, lifecycleOwner);
    }

    public void addMenuProvider(MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle$State state) {
        this.this$0.addMenuProvider(menuProvider, lifecycleOwner, state);
    }

    public void addOnConfigurationChangedListener(Consumer consumer) {
        this.this$0.addOnConfigurationChangedListener(consumer);
    }

    public void addOnMultiWindowModeChangedListener(Consumer consumer) {
        this.this$0.addOnMultiWindowModeChangedListener(consumer);
    }

    public void addOnPictureInPictureModeChangedListener(Consumer consumer) {
        this.this$0.addOnPictureInPictureModeChangedListener(consumer);
    }

    public void addOnTrimMemoryListener(Consumer consumer) {
        this.this$0.addOnTrimMemoryListener(consumer);
    }

    public ActivityResultRegistry getActivityResultRegistry() {
        return this.this$0.getActivityResultRegistry();
    }

    public Lifecycle getLifecycle() {
        return this.this$0.mFragmentLifecycleRegistry;
    }

    public OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.this$0.getOnBackPressedDispatcher();
    }

    public SavedStateRegistry getSavedStateRegistry() {
        return this.this$0.getSavedStateRegistry();
    }

    public ViewModelStore getViewModelStore() {
        return this.this$0.getViewModelStore();
    }

    public void invalidateMenu() {
        this.this$0.invalidateMenu();
    }

    public void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
        this.this$0.onAttachFragment(fragment);
    }

    public void onDump(String text, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strings) {
        this.this$0.dump(text, fileDescriptor, printWriter, strings);
    }

    public View onFindViewById(int number) {
        return this.this$0.findViewById(number);
    }

    public FragmentActivity onGetHost() {
        return this.this$0;
    }

    public LayoutInflater onGetLayoutInflater() {
        return this.this$0.getLayoutInflater().cloneInContext(this.this$0);
    }

    public int onGetWindowAnimations() {
        Window window = this.this$0.getWindow();
        int attributes;
        if (window == null) {
            attributes = 0;
        } else {
            attributes = window.getAttributes().windowAnimations;
        }

        return attributes;
    }

    public boolean onHasView() {
        Window window = this.this$0.getWindow();
        boolean flag = window != null && window.peekDecorView() != null;

        return flag;
    }

    public boolean onHasWindowAnimations() {
        boolean flag = this.this$0.getWindow() != null;

        return flag;
    }

    public boolean onShouldSaveFragmentState(Fragment fragment) {
        return this.this$0.isFinishing() ^ true;
    }

    public boolean onShouldShowRequestPermissionRationale(String text) {
        return ActivityCompat.shouldShowRequestPermissionRationale(this.this$0, text);
    }

    public void onSupportInvalidateOptionsMenu() {
        this.invalidateMenu();
    }

    public void removeMenuProvider(MenuProvider menuProvider) {
        this.this$0.removeMenuProvider(menuProvider);
    }

    public void removeOnConfigurationChangedListener(Consumer consumer) {
        this.this$0.removeOnConfigurationChangedListener(consumer);
    }

    public void removeOnMultiWindowModeChangedListener(Consumer consumer) {
        this.this$0.removeOnMultiWindowModeChangedListener(consumer);
    }

    public void removeOnPictureInPictureModeChangedListener(Consumer consumer) {
        this.this$0.removeOnPictureInPictureModeChangedListener(consumer);
    }

    public void removeOnTrimMemoryListener(Consumer consumer) {
        this.this$0.removeOnTrimMemoryListener(consumer);
    }
}
