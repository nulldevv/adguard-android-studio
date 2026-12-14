package androidx.appcompat.view.menu;

/** MenuDialogHelper.java */
class MenuDialogHelper implements android.content.DialogInterface.OnKeyListener, android.content.DialogInterface.OnClickListener, android.content.DialogInterface.OnDismissListener, androidx.appcompat.view.menu.MenuPresenter$Callback {
    private androidx.appcompat.app.AlertDialog mDialog;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;
    androidx.appcompat.view.menu.ListMenuPresenter mPresenter;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;

    public MenuDialogHelper(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        this.mMenu = menuBuilder;
    }

    public void dismiss() {
        androidx.appcompat.app.AlertDialog alertDialog = this.mDialog;
        if (alertDialog == null) {
            return;
        }
        ((androidx.appcompat.app.AppCompatDialog) alertDialog).dismiss();
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter = this.mPresenter;
        android.widget.ListAdapter listAdapter = listMenuPresenter.getAdapter();
        Object object = ((android.widget.Adapter) listAdapter).getItem(value);
        androidx.appcompat.view.menu.MenuItemImpl menuItemImpl = (androidx.appcompat.view.menu.MenuItemImpl) object;
        menuBuilder.performItemAction((android.view.MenuItem) menuItemImpl, 0);
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        if (flag) {
            this.dismiss();
            androidx.appcompat.view.menu.MenuPresenter$Callback callback = this.mPresenterCallback;
            if (callback == null) {
                return;
            }
            callback.onCloseMenu(menuBuilder, flag);
            return;
        }
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.mMenu;
        if (menuBuilder != menuBuilder2) {
            androidx.appcompat.view.menu.MenuPresenter$Callback callback2 = this.mPresenterCallback;
            if (callback2 == null) {
                return;
            }
            callback2.onCloseMenu(menuBuilder, flag);
            return;
        }
        this.dismiss();
        androidx.appcompat.view.menu.MenuPresenter$Callback callback3 = this.mPresenterCallback;
        if (callback3 == null) {
            return;
        }
        callback3.onCloseMenu(menuBuilder, flag);
    }

    public void onDismiss(android.content.DialogInterface dialogInterface) {
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter = this.mPresenter;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        listMenuPresenter.onCloseMenu(menuBuilder, true);
    }

    public boolean onKey(android.content.DialogInterface dialogInterface, int value, android.view.KeyEvent keyEvent) {
        if (value == 82) {
            int value2 = keyEvent.getAction();
            if (value2 != 0) {
                int value3 = keyEvent.getAction();
                if (value3 != 1) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
                    return menuBuilder.performShortcut(value, keyEvent, 0);
                }
                boolean flag = keyEvent.isCanceled();
                if (flag) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.mMenu;
                    return menuBuilder2.performShortcut(value, keyEvent, 0);
                }
                androidx.appcompat.app.AlertDialog alertDialog = this.mDialog;
                android.view.Window window = ((android.app.Dialog) alertDialog).getWindow();
                if (window == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder3 = this.mMenu;
                    return menuBuilder3.performShortcut(value, keyEvent, 0);
                }
                android.view.View view = window.getDecorView();
                if (view == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder4 = this.mMenu;
                    return menuBuilder4.performShortcut(value, keyEvent, 0);
                }
                android.view.KeyEvent.DispatcherState dispatcherState = view.getKeyDispatcherState();
                if (dispatcherState == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder5 = this.mMenu;
                    return menuBuilder5.performShortcut(value, keyEvent, 0);
                }
                boolean flag2 = dispatcherState.isTracking(keyEvent);
                if (!flag2) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder6 = this.mMenu;
                    return menuBuilder6.performShortcut(value, keyEvent, 0);
                }
                androidx.appcompat.view.menu.MenuBuilder menuBuilder7 = this.mMenu;
                menuBuilder7.close(true);
                dialogInterface.dismiss();
                return true;
            }
            int value4 = keyEvent.getRepeatCount();
            if (value4 != 0) {
                int value5 = keyEvent.getAction();
                if (value5 != 1) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder8 = this.mMenu;
                    return menuBuilder8.performShortcut(value, keyEvent, 0);
                }
                boolean flag3 = keyEvent.isCanceled();
                if (flag3) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder9 = this.mMenu;
                    return menuBuilder9.performShortcut(value, keyEvent, 0);
                }
                androidx.appcompat.app.AlertDialog alertDialog2 = this.mDialog;
                android.view.Window window2 = ((android.app.Dialog) alertDialog2).getWindow();
                if (window2 == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder10 = this.mMenu;
                    return menuBuilder10.performShortcut(value, keyEvent, 0);
                }
                android.view.View view2 = window2.getDecorView();
                if (view2 == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder11 = this.mMenu;
                    return menuBuilder11.performShortcut(value, keyEvent, 0);
                }
                android.view.KeyEvent.DispatcherState dispatcherState2 = view2.getKeyDispatcherState();
                if (dispatcherState2 == null) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder12 = this.mMenu;
                    return menuBuilder12.performShortcut(value, keyEvent, 0);
                }
                boolean flag4 = dispatcherState2.isTracking(keyEvent);
                if (!flag4) {
                    androidx.appcompat.view.menu.MenuBuilder menuBuilder13 = this.mMenu;
                    return menuBuilder13.performShortcut(value, keyEvent, 0);
                }
                androidx.appcompat.view.menu.MenuBuilder menuBuilder14 = this.mMenu;
                menuBuilder14.close(true);
                dialogInterface.dismiss();
                return true;
            }
            androidx.appcompat.app.AlertDialog alertDialog3 = this.mDialog;
            android.view.Window window3 = ((android.app.Dialog) alertDialog3).getWindow();
            if (window3 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder15 = this.mMenu;
                return menuBuilder15.performShortcut(value, keyEvent, 0);
            }
            android.view.View view3 = window3.getDecorView();
            if (view3 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder16 = this.mMenu;
                return menuBuilder16.performShortcut(value, keyEvent, 0);
            }
            android.view.KeyEvent.DispatcherState dispatcherState3 = view3.getKeyDispatcherState();
            if (dispatcherState3 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder17 = this.mMenu;
                return menuBuilder17.performShortcut(value, keyEvent, 0);
            }
            dispatcherState3.startTracking(keyEvent, (Object) this);
            return true;
        }
        if (value != 4) {
            androidx.appcompat.view.menu.MenuBuilder menuBuilder18 = this.mMenu;
            return menuBuilder18.performShortcut(value, keyEvent, 0);
        }
        int value6 = keyEvent.getAction();
        if (value6 != 0) {
            int value7 = keyEvent.getAction();
            if (value7 != 1) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder19 = this.mMenu;
                return menuBuilder19.performShortcut(value, keyEvent, 0);
            }
            boolean flag5 = keyEvent.isCanceled();
            if (flag5) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder20 = this.mMenu;
                return menuBuilder20.performShortcut(value, keyEvent, 0);
            }
            androidx.appcompat.app.AlertDialog alertDialog4 = this.mDialog;
            android.view.Window window4 = ((android.app.Dialog) alertDialog4).getWindow();
            if (window4 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder21 = this.mMenu;
                return menuBuilder21.performShortcut(value, keyEvent, 0);
            }
            android.view.View view4 = window4.getDecorView();
            if (view4 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder22 = this.mMenu;
                return menuBuilder22.performShortcut(value, keyEvent, 0);
            }
            android.view.KeyEvent.DispatcherState dispatcherState4 = view4.getKeyDispatcherState();
            if (dispatcherState4 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder23 = this.mMenu;
                return menuBuilder23.performShortcut(value, keyEvent, 0);
            }
            boolean flag6 = dispatcherState4.isTracking(keyEvent);
            if (!flag6) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder24 = this.mMenu;
                return menuBuilder24.performShortcut(value, keyEvent, 0);
            }
            androidx.appcompat.view.menu.MenuBuilder menuBuilder25 = this.mMenu;
            menuBuilder25.close(true);
            dialogInterface.dismiss();
            return true;
        }
        int value8 = keyEvent.getRepeatCount();
        if (value8 != 0) {
            int value9 = keyEvent.getAction();
            if (value9 != 1) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder26 = this.mMenu;
                return menuBuilder26.performShortcut(value, keyEvent, 0);
            }
            boolean flag7 = keyEvent.isCanceled();
            if (flag7) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder27 = this.mMenu;
                return menuBuilder27.performShortcut(value, keyEvent, 0);
            }
            androidx.appcompat.app.AlertDialog alertDialog5 = this.mDialog;
            android.view.Window window5 = ((android.app.Dialog) alertDialog5).getWindow();
            if (window5 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder28 = this.mMenu;
                return menuBuilder28.performShortcut(value, keyEvent, 0);
            }
            android.view.View view5 = window5.getDecorView();
            if (view5 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder29 = this.mMenu;
                return menuBuilder29.performShortcut(value, keyEvent, 0);
            }
            android.view.KeyEvent.DispatcherState dispatcherState5 = view5.getKeyDispatcherState();
            if (dispatcherState5 == null) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder30 = this.mMenu;
                return menuBuilder30.performShortcut(value, keyEvent, 0);
            }
            boolean flag8 = dispatcherState5.isTracking(keyEvent);
            if (!flag8) {
                androidx.appcompat.view.menu.MenuBuilder menuBuilder31 = this.mMenu;
                return menuBuilder31.performShortcut(value, keyEvent, 0);
            }
            androidx.appcompat.view.menu.MenuBuilder menuBuilder32 = this.mMenu;
            menuBuilder32.close(true);
            dialogInterface.dismiss();
            return true;
        }
        androidx.appcompat.app.AlertDialog alertDialog6 = this.mDialog;
        android.view.Window window6 = ((android.app.Dialog) alertDialog6).getWindow();
        if (window6 == null) {
            androidx.appcompat.view.menu.MenuBuilder menuBuilder33 = this.mMenu;
            return menuBuilder33.performShortcut(value, keyEvent, 0);
        }
        android.view.View view6 = window6.getDecorView();
        if (view6 == null) {
            androidx.appcompat.view.menu.MenuBuilder menuBuilder34 = this.mMenu;
            return menuBuilder34.performShortcut(value, keyEvent, 0);
        }
        android.view.KeyEvent.DispatcherState dispatcherState6 = view6.getKeyDispatcherState();
        if (dispatcherState6 == null) {
            androidx.appcompat.view.menu.MenuBuilder menuBuilder35 = this.mMenu;
            return menuBuilder35.performShortcut(value, keyEvent, 0);
        }
        dispatcherState6.startTracking(keyEvent, (Object) this);
        return true;
    }

    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.view.menu.MenuPresenter$Callback callback = this.mPresenterCallback;
        if (callback == null) {
            return false;
        }
        return callback.onOpenSubMenu(menuBuilder);
    }

    public void setPresenterCallback(androidx.appcompat.view.menu.MenuPresenter$Callback callback) {
        this.mPresenterCallback = callback;
    }

    public void show(android.os.IBinder iBinder) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        android.content.Context context = menuBuilder.getContext();
        androidx.appcompat.app.AlertDialog$Builder builder = new androidx.appcompat.app.AlertDialog$Builder(context);
        android.content.Context context2 = builder.getContext();
        int value = androidx.appcompat.R.layout.abc_list_menu_item_layout;
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter = new androidx.appcompat.view.menu.ListMenuPresenter(context2, value);
        this.mPresenter = listMenuPresenter;
        listMenuPresenter.setCallback((androidx.appcompat.view.menu.MenuPresenter$Callback) this);
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = this.mMenu;
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter2 = this.mPresenter;
        menuBuilder2.addMenuPresenter((androidx.appcompat.view.menu.MenuPresenter) listMenuPresenter2);
        androidx.appcompat.view.menu.ListMenuPresenter listMenuPresenter3 = this.mPresenter;
        android.widget.ListAdapter listAdapter = listMenuPresenter3.getAdapter();
        builder.setAdapter(listAdapter, (android.content.DialogInterface.OnClickListener) this);
        android.view.View view = menuBuilder.getHeaderView();
        if (view == null) {
            android.graphics.drawable.Drawable drawable = menuBuilder.getHeaderIcon();
            androidx.appcompat.app.AlertDialog$Builder builder2 = builder.setIcon(drawable);
            CharSequence charSequence = menuBuilder.getHeaderTitle();
            builder2.setTitle(charSequence);
            builder.setOnKeyListener((android.content.DialogInterface.OnKeyListener) this);
            androidx.appcompat.app.AlertDialog alertDialog = builder.create();
            this.mDialog = alertDialog;
            ((android.app.Dialog) alertDialog).setOnDismissListener((android.content.DialogInterface.OnDismissListener) this);
            androidx.appcompat.app.AlertDialog alertDialog2 = this.mDialog;
            android.view.Window window = ((android.app.Dialog) alertDialog2).getWindow();
            android.view.WindowManager.LayoutParams layoutParams = window.getAttributes();
            layoutParams.type = 1003;
            if (iBinder == null) {
                int value2 = layoutParams.flags;
                int value3 = (value2 | 0x20000);
                layoutParams.flags = value3;
                androidx.appcompat.app.AlertDialog alertDialog3 = this.mDialog;
                ((android.app.Dialog) alertDialog3).show();
                return;
            }
            layoutParams.token = iBinder;
            int value4 = layoutParams.flags;
            int value5 = (value4 | 0x20000);
            layoutParams.flags = value5;
            androidx.appcompat.app.AlertDialog alertDialog4 = this.mDialog;
            ((android.app.Dialog) alertDialog4).show();
            return;
        }
        builder.setCustomTitle(view);
        builder.setOnKeyListener((android.content.DialogInterface.OnKeyListener) this);
        androidx.appcompat.app.AlertDialog alertDialog5 = builder.create();
        this.mDialog = alertDialog5;
        ((android.app.Dialog) alertDialog5).setOnDismissListener((android.content.DialogInterface.OnDismissListener) this);
        androidx.appcompat.app.AlertDialog alertDialog6 = this.mDialog;
        android.view.Window window2 = ((android.app.Dialog) alertDialog6).getWindow();
        android.view.WindowManager.LayoutParams layoutParams2 = window2.getAttributes();
        layoutParams2.type = 1003;
        if (iBinder == null) {
            int value6 = layoutParams2.flags;
            int value7 = (value6 | 0x20000);
            layoutParams2.flags = value7;
            androidx.appcompat.app.AlertDialog alertDialog7 = this.mDialog;
            ((android.app.Dialog) alertDialog7).show();
            return;
        }
        layoutParams2.token = iBinder;
        int value8 = layoutParams2.flags;
        int value9 = (value8 | 0x20000);
        layoutParams2.flags = value9;
        androidx.appcompat.app.AlertDialog alertDialog8 = this.mDialog;
        ((android.app.Dialog) alertDialog8).show();
    }
}
