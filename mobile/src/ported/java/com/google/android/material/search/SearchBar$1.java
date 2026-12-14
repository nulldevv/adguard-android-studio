package com.google.android.material.search;

/** SearchBar.java */
class SearchBar$1 implements android.view.View.OnAttachStateChangeListener {
    final com.google.android.material.search.SearchBar this$0;

    public SearchBar$1(com.google.android.material.search.SearchBar searchBar) {
        this.this$0 = searchBar;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        com.google.android.material.search.SearchBar searchBar = this.this$0;
        android.view.accessibility.AccessibilityManager accessibilityManager = com.google.android.material.search.SearchBar.access$000(searchBar);
        com.google.android.material.search.SearchBar searchBar2 = this.this$0;
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = com.google.android.material.search.SearchBar.access$100(searchBar2);
        androidx.core.view.accessibility.AccessibilityManagerCompat.addTouchExplorationStateChangeListener(accessibilityManager, touchExplorationStateChangeListener);
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        com.google.android.material.search.SearchBar searchBar = this.this$0;
        android.view.accessibility.AccessibilityManager accessibilityManager = com.google.android.material.search.SearchBar.access$000(searchBar);
        com.google.android.material.search.SearchBar searchBar2 = this.this$0;
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = com.google.android.material.search.SearchBar.access$100(searchBar2);
        androidx.core.view.accessibility.AccessibilityManagerCompat.removeTouchExplorationStateChangeListener(accessibilityManager, touchExplorationStateChangeListener);
    }
}
