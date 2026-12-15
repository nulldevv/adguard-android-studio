package com.google.android.material.internal;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import com.google.android.material.R.layout;
import com.google.android.material.internal.NavigationMenuPresenter$ViewHolder;

/** NavigationMenuPresenter.java */
class NavigationMenuPresenter$NormalViewHolder extends NavigationMenuPresenter$ViewHolder {
    public NavigationMenuPresenter$NormalViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup, OnClickListener onClickListener) {
        super(layoutInflater.inflate(layout.design_navigation_item, viewGroup, false));
        super.itemView.setOnClickListener(onClickListener);
    }
}
