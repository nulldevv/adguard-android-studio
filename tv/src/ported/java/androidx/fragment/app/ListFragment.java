package androidx.fragment.app;

/** ListFragment.java */
public class ListFragment extends androidx.fragment.app.Fragment {
    static final int INTERNAL_EMPTY_ID = 0xff0001;
    static final int INTERNAL_LIST_CONTAINER_ID = 0xff0003;
    static final int INTERNAL_PROGRESS_CONTAINER_ID = 0xff0002;
    android.widget.ListAdapter mAdapter;
    CharSequence mEmptyText;
    android.view.View mEmptyView;
    private final android.os.Handler mHandler;
    android.widget.ListView mList;
    android.view.View mListContainer;
    boolean mListShown;
    private final android.widget.AdapterView.OnItemClickListener mOnClickListener;
    android.view.View mProgressContainer;
    private final Runnable mRequestFocus;
    android.widget.TextView mStandardEmptyView;

    public ListFragment() {
        super();
        android.os.Handler handler = new android.os.Handler();
        this.mHandler = handler;
        androidx.fragment.app.ListFragment$1 item = new androidx.fragment.app.ListFragment$1(this);
        this.mRequestFocus = item;
        androidx.fragment.app.ListFragment$2 item2 = new androidx.fragment.app.ListFragment$2(this);
        this.mOnClickListener = item2;
    }

    private void ensureList() {
        android.widget.ListView listView = this.mList;
        if (listView == null) {
            android.view.View view = this.getView();
            if (view == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Content view not yet created");
                throw illegalStateException;
            }
            boolean flag = view instanceof android.widget.ListView;
            if (!flag) {
                android.view.View view2 = view.findViewById(0xff0001);
                android.widget.TextView textView = (android.widget.TextView) view2;
                this.mStandardEmptyView = textView;
                if (textView != null) {
                    ((android.view.View) textView).setVisibility(8);
                    android.view.View view3 = view.findViewById(0xff0002);
                    this.mProgressContainer = view3;
                    android.view.View view4 = view.findViewById(0xff0003);
                    this.mListContainer = view4;
                    android.view.View view5 = view.findViewById(0x102000a);
                    boolean flag2 = view5 instanceof android.widget.ListView;
                    if (flag2) {
                        android.widget.ListView listView2 = (android.widget.ListView) view5;
                        this.mList = listView2;
                        android.view.View view6 = this.mEmptyView;
                        if (view6 == null) {
                            CharSequence charSequence = this.mEmptyText;
                            if (charSequence == null) {
                                this.mListShown = true;
                                android.widget.ListView listView3 = this.mList;
                                android.widget.AdapterView.OnItemClickListener onItemClickListener = this.mOnClickListener;
                                ((android.widget.AdapterView) listView3).setOnItemClickListener(onItemClickListener);
                                android.widget.ListAdapter listAdapter = this.mAdapter;
                                if (listAdapter == null) {
                                    android.view.View view7 = this.mProgressContainer;
                                    if (view7 == null) {
                                        android.os.Handler handler = this.mHandler;
                                        Runnable runnable = this.mRequestFocus;
                                        handler.post(runnable);
                                        return;
                                    }
                                    this.setListShown(false, false);
                                    android.os.Handler handler2 = this.mHandler;
                                    Runnable runnable2 = this.mRequestFocus;
                                    handler2.post(runnable2);
                                    return;
                                }
                                this.mAdapter = null;
                                this.setListAdapter(listAdapter);
                                android.os.Handler handler3 = this.mHandler;
                                Runnable runnable3 = this.mRequestFocus;
                                handler3.post(runnable3);
                                return;
                            }
                            android.widget.TextView textView2 = this.mStandardEmptyView;
                            textView2.setText(charSequence);
                            android.widget.ListView listView4 = this.mList;
                            android.widget.TextView textView3 = this.mStandardEmptyView;
                            ((android.widget.AdapterView) listView4).setEmptyView((android.view.View) textView3);
                            this.mListShown = true;
                            android.widget.ListView listView5 = this.mList;
                            android.widget.AdapterView.OnItemClickListener onItemClickListener2 = this.mOnClickListener;
                            ((android.widget.AdapterView) listView5).setOnItemClickListener(onItemClickListener2);
                            android.widget.ListAdapter listAdapter2 = this.mAdapter;
                            if (listAdapter2 == null) {
                                android.view.View view8 = this.mProgressContainer;
                                if (view8 == null) {
                                    android.os.Handler handler4 = this.mHandler;
                                    Runnable runnable4 = this.mRequestFocus;
                                    handler4.post(runnable4);
                                    return;
                                }
                                this.setListShown(false, false);
                                android.os.Handler handler5 = this.mHandler;
                                Runnable runnable5 = this.mRequestFocus;
                                handler5.post(runnable5);
                                return;
                            }
                            this.mAdapter = null;
                            this.setListAdapter(listAdapter2);
                            android.os.Handler handler6 = this.mHandler;
                            Runnable runnable6 = this.mRequestFocus;
                            handler6.post(runnable6);
                            return;
                        }
                        ((android.widget.AdapterView) listView2).setEmptyView(view6);
                        this.mListShown = true;
                        android.widget.ListView listView6 = this.mList;
                        android.widget.AdapterView.OnItemClickListener onItemClickListener3 = this.mOnClickListener;
                        ((android.widget.AdapterView) listView6).setOnItemClickListener(onItemClickListener3);
                        android.widget.ListAdapter listAdapter3 = this.mAdapter;
                        if (listAdapter3 == null) {
                            android.view.View view9 = this.mProgressContainer;
                            if (view9 == null) {
                                android.os.Handler handler7 = this.mHandler;
                                Runnable runnable7 = this.mRequestFocus;
                                handler7.post(runnable7);
                                return;
                            }
                            this.setListShown(false, false);
                            android.os.Handler handler8 = this.mHandler;
                            Runnable runnable8 = this.mRequestFocus;
                            handler8.post(runnable8);
                            return;
                        }
                        this.mAdapter = null;
                        this.setListAdapter(listAdapter3);
                        android.os.Handler handler9 = this.mHandler;
                        Runnable runnable9 = this.mRequestFocus;
                        handler9.post(runnable9);
                        return;
                    }
                    if (view5 != null) {
                        RuntimeException runtimeException = new RuntimeException("Content has view with id attribute \'android.R.id.list\' that is not a ListView class");
                        throw runtimeException;
                    }
                    RuntimeException runtimeException2 = new RuntimeException("Your content must have a ListView whose id attribute is \'android.R.id.list\'");
                    throw runtimeException2;
                }
                android.view.View view10 = view.findViewById(0x1020004);
                this.mEmptyView = view10;
                android.view.View view11 = view.findViewById(0xff0002);
                this.mProgressContainer = view11;
                android.view.View view12 = view.findViewById(0xff0003);
                this.mListContainer = view12;
                android.view.View view13 = view.findViewById(0x102000a);
                boolean flag3 = view13 instanceof android.widget.ListView;
                if (flag3) {
                    android.widget.ListView listView7 = (android.widget.ListView) view13;
                    this.mList = listView7;
                    android.view.View view14 = this.mEmptyView;
                    if (view14 == null) {
                        CharSequence charSequence2 = this.mEmptyText;
                        if (charSequence2 == null) {
                            this.mListShown = true;
                            android.widget.ListView listView8 = this.mList;
                            android.widget.AdapterView.OnItemClickListener onItemClickListener4 = this.mOnClickListener;
                            ((android.widget.AdapterView) listView8).setOnItemClickListener(onItemClickListener4);
                            android.widget.ListAdapter listAdapter4 = this.mAdapter;
                            if (listAdapter4 == null) {
                                android.view.View view15 = this.mProgressContainer;
                                if (view15 == null) {
                                    android.os.Handler handler10 = this.mHandler;
                                    Runnable runnable10 = this.mRequestFocus;
                                    handler10.post(runnable10);
                                    return;
                                }
                                this.setListShown(false, false);
                                android.os.Handler handler11 = this.mHandler;
                                Runnable runnable11 = this.mRequestFocus;
                                handler11.post(runnable11);
                                return;
                            }
                            this.mAdapter = null;
                            this.setListAdapter(listAdapter4);
                            android.os.Handler handler12 = this.mHandler;
                            Runnable runnable12 = this.mRequestFocus;
                            handler12.post(runnable12);
                            return;
                        }
                        android.widget.TextView textView4 = this.mStandardEmptyView;
                        textView4.setText(charSequence2);
                        android.widget.ListView listView9 = this.mList;
                        android.widget.TextView textView5 = this.mStandardEmptyView;
                        ((android.widget.AdapterView) listView9).setEmptyView((android.view.View) textView5);
                        this.mListShown = true;
                        android.widget.ListView listView10 = this.mList;
                        android.widget.AdapterView.OnItemClickListener onItemClickListener5 = this.mOnClickListener;
                        ((android.widget.AdapterView) listView10).setOnItemClickListener(onItemClickListener5);
                        android.widget.ListAdapter listAdapter5 = this.mAdapter;
                        if (listAdapter5 == null) {
                            android.view.View view16 = this.mProgressContainer;
                            if (view16 == null) {
                                android.os.Handler handler13 = this.mHandler;
                                Runnable runnable13 = this.mRequestFocus;
                                handler13.post(runnable13);
                                return;
                            }
                            this.setListShown(false, false);
                            android.os.Handler handler14 = this.mHandler;
                            Runnable runnable14 = this.mRequestFocus;
                            handler14.post(runnable14);
                            return;
                        }
                        this.mAdapter = null;
                        this.setListAdapter(listAdapter5);
                        android.os.Handler handler15 = this.mHandler;
                        Runnable runnable15 = this.mRequestFocus;
                        handler15.post(runnable15);
                        return;
                    }
                    ((android.widget.AdapterView) listView7).setEmptyView(view14);
                    this.mListShown = true;
                    android.widget.ListView listView11 = this.mList;
                    android.widget.AdapterView.OnItemClickListener onItemClickListener6 = this.mOnClickListener;
                    ((android.widget.AdapterView) listView11).setOnItemClickListener(onItemClickListener6);
                    android.widget.ListAdapter listAdapter6 = this.mAdapter;
                    if (listAdapter6 == null) {
                        android.view.View view17 = this.mProgressContainer;
                        if (view17 == null) {
                            android.os.Handler handler16 = this.mHandler;
                            Runnable runnable16 = this.mRequestFocus;
                            handler16.post(runnable16);
                            return;
                        }
                        this.setListShown(false, false);
                        android.os.Handler handler17 = this.mHandler;
                        Runnable runnable17 = this.mRequestFocus;
                        handler17.post(runnable17);
                        return;
                    }
                    this.mAdapter = null;
                    this.setListAdapter(listAdapter6);
                    android.os.Handler handler18 = this.mHandler;
                    Runnable runnable18 = this.mRequestFocus;
                    handler18.post(runnable18);
                    return;
                }
                if (view13 != null) {
                    RuntimeException runtimeException3 = new RuntimeException("Content has view with id attribute \'android.R.id.list\' that is not a ListView class");
                    throw runtimeException3;
                }
                RuntimeException runtimeException4 = new RuntimeException("Your content must have a ListView whose id attribute is \'android.R.id.list\'");
                throw runtimeException4;
            }
            android.widget.ListView listView12 = (android.widget.ListView) view;
            this.mList = listView12;
            this.mListShown = true;
            android.widget.ListView listView13 = this.mList;
            android.widget.AdapterView.OnItemClickListener onItemClickListener7 = this.mOnClickListener;
            ((android.widget.AdapterView) listView13).setOnItemClickListener(onItemClickListener7);
            android.widget.ListAdapter listAdapter7 = this.mAdapter;
            if (listAdapter7 == null) {
                android.view.View view18 = this.mProgressContainer;
                if (view18 == null) {
                    android.os.Handler handler19 = this.mHandler;
                    Runnable runnable19 = this.mRequestFocus;
                    handler19.post(runnable19);
                    return;
                }
                this.setListShown(false, false);
                android.os.Handler handler20 = this.mHandler;
                Runnable runnable20 = this.mRequestFocus;
                handler20.post(runnable20);
                return;
            }
            this.mAdapter = null;
            this.setListAdapter(listAdapter7);
            android.os.Handler handler21 = this.mHandler;
            Runnable runnable21 = this.mRequestFocus;
            handler21.post(runnable21);
            return;
        }
    }

    private void setListShown(boolean flag, boolean flag2) {
        this.ensureList();
        android.view.View view = this.mProgressContainer;
        if (view == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Can\'t be used with a custom content view");
            throw illegalStateException;
        }
        boolean flag3 = this.mListShown;
        if (flag3 != flag) {
            this.mListShown = flag;
            if (!flag) {
                if (!flag2) {
                    view.clearAnimation();
                    android.view.View view2 = this.mListContainer;
                    view2.clearAnimation();
                    android.view.View view3 = this.mProgressContainer;
                    view3.setVisibility(0);
                    android.view.View view4 = this.mListContainer;
                    view4.setVisibility(8);
                    return;
                }
                android.content.Context context = this.getContext();
                android.view.animation.Animation animation = android.view.animation.AnimationUtils.loadAnimation(context, 0x10a0000);
                view.startAnimation(animation);
                android.view.View view5 = this.mListContainer;
                android.content.Context context2 = this.getContext();
                android.view.animation.Animation animation2 = android.view.animation.AnimationUtils.loadAnimation(context2, 0x10a0001);
                view5.startAnimation(animation2);
                android.view.View view6 = this.mProgressContainer;
                view6.setVisibility(0);
                android.view.View view7 = this.mListContainer;
                view7.setVisibility(8);
                return;
            }
            if (!flag2) {
                view.clearAnimation();
                android.view.View view8 = this.mListContainer;
                view8.clearAnimation();
                android.view.View view9 = this.mProgressContainer;
                view9.setVisibility(8);
                android.view.View view10 = this.mListContainer;
                view10.setVisibility(0);
                return;
            }
            android.content.Context context3 = this.getContext();
            android.view.animation.Animation animation3 = android.view.animation.AnimationUtils.loadAnimation(context3, 0x10a0001);
            view.startAnimation(animation3);
            android.view.View view11 = this.mListContainer;
            android.content.Context context4 = this.getContext();
            android.view.animation.Animation animation4 = android.view.animation.AnimationUtils.loadAnimation(context4, 0x10a0000);
            view11.startAnimation(animation4);
            android.view.View view12 = this.mProgressContainer;
            view12.setVisibility(8);
            android.view.View view13 = this.mListContainer;
            view13.setVisibility(0);
            return;
        }
    }

    public android.widget.ListAdapter getListAdapter() {
        return this.mAdapter;
    }

    public android.widget.ListView getListView() {
        this.ensureList();
        return this.mList;
    }

    public long getSelectedItemId() {
        this.ensureList();
        android.widget.ListView listView = this.mList;
        return ((android.widget.AdapterView) listView).getSelectedItemId();
    }

    public int getSelectedItemPosition() {
        this.ensureList();
        android.widget.ListView listView = this.mList;
        return ((android.widget.AdapterView) listView).getSelectedItemPosition();
    }

    public android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.content.Context context = this.requireContext();
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context);
        ((android.view.View) linearLayout).setId(0xff0002);
        linearLayout.setOrientation(1);
        ((android.view.View) linearLayout).setVisibility(8);
        linearLayout.setGravity(17);
        android.widget.ProgressBar progressBar = new android.widget.ProgressBar(context, (android.util.AttributeSet) null, 0x101007a);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-2, -2);
        ((android.view.ViewGroup) linearLayout).addView((android.view.View) progressBar, (android.view.ViewGroup.LayoutParams) layoutParams);
        android.widget.FrameLayout.LayoutParams layoutParams2 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        ((android.view.ViewGroup) frameLayout).addView((android.view.View) linearLayout, (android.view.ViewGroup.LayoutParams) layoutParams2);
        android.widget.FrameLayout frameLayout2 = new android.widget.FrameLayout(context);
        ((android.view.View) frameLayout2).setId(0xff0003);
        android.widget.TextView textView = new android.widget.TextView(context);
        ((android.view.View) textView).setId(0xff0001);
        textView.setGravity(17);
        android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        ((android.view.ViewGroup) frameLayout2).addView((android.view.View) textView, (android.view.ViewGroup.LayoutParams) layoutParams3);
        android.widget.ListView listView = new android.widget.ListView(context);
        ((android.view.View) listView).setId(0x102000a);
        ((android.widget.AbsListView) listView).setDrawSelectorOnTop(false);
        android.widget.FrameLayout.LayoutParams layoutParams4 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        ((android.view.ViewGroup) frameLayout2).addView((android.view.View) listView, (android.view.ViewGroup.LayoutParams) layoutParams4);
        android.widget.FrameLayout.LayoutParams layoutParams5 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        ((android.view.ViewGroup) frameLayout).addView((android.view.View) frameLayout2, (android.view.ViewGroup.LayoutParams) layoutParams5);
        android.widget.FrameLayout.LayoutParams layoutParams6 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        ((android.view.View) frameLayout).setLayoutParams((android.view.ViewGroup.LayoutParams) layoutParams6);
        return frameLayout;
    }

    public void onDestroyView() {
        android.os.Handler handler = this.mHandler;
        Runnable runnable = this.mRequestFocus;
        handler.removeCallbacks(runnable);
        this.mList = null;
        this.mListShown = false;
        this.mListContainer = null;
        this.mProgressContainer = null;
        this.mEmptyView = null;
        this.mStandardEmptyView = null;
        super.onDestroyView();
    }

    public void onListItemClick(android.widget.ListView listView, android.view.View view, int value, long value2) {

    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ensureList();
    }

    public final android.widget.ListAdapter requireListAdapter() {
        android.widget.ListAdapter listAdapter = this.getListAdapter();
        if (listAdapter == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ListFragment ");
            stringBuilder.append((Object) this);
            stringBuilder.append(" does not have a ListAdapter.");
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return listAdapter;
    }

    public void setEmptyText(CharSequence charSequence) {
        this.ensureList();
        android.widget.TextView textView = this.mStandardEmptyView;
        if (textView == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Can\'t be used with a custom content view");
            throw illegalStateException;
        }
        textView.setText(charSequence);
        CharSequence charSequence2 = this.mEmptyText;
        if (charSequence2 != null) {
            this.mEmptyText = charSequence;
            return;
        }
        android.widget.ListView listView = this.mList;
        android.widget.TextView textView2 = this.mStandardEmptyView;
        ((android.widget.AdapterView) listView).setEmptyView((android.view.View) textView2);
        this.mEmptyText = charSequence;
    }

    public void setListAdapter(android.widget.ListAdapter listAdapter) {
        android.widget.ListAdapter listAdapter2 = this.mAdapter;
        if (listAdapter2 == null) {
            this.mAdapter = listAdapter;
            android.widget.ListView listView = this.mList;
            if (listView == null) {
                return;
            }
            listView.setAdapter(listAdapter);
            boolean flag = this.mListShown;
            if (flag) {
                return;
            }
            if (0 != 0) {
                return;
            }
            android.view.View view = this.requireView();
            android.os.IBinder iBinder = view.getWindowToken();
            if (iBinder == null) {
                this.setListShown(true, false);
                return;
            }
            this.setListShown(true, true);
            return;
        }
        this.mAdapter = listAdapter;
        android.widget.ListView listView2 = this.mList;
        if (listView2 == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        boolean flag2 = this.mListShown;
        if (flag2) {
            return;
        }
        if (1 != 0) {
            return;
        }
        android.view.View view2 = this.requireView();
        android.os.IBinder iBinder2 = view2.getWindowToken();
        if (iBinder2 == null) {
            this.setListShown(true, false);
            return;
        }
        this.setListShown(true, true);
    }

    public void setListShown(boolean flag) {
        this.setListShown(flag, true);
    }

    public void setListShownNoAnimation(boolean flag) {
        this.setListShown(flag, false);
    }

    public void setSelection(int value) {
        this.ensureList();
        android.widget.ListView listView = this.mList;
        listView.setSelection(value);
    }
}
