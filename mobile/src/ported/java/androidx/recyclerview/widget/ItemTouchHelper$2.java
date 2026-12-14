package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$2 implements androidx.recyclerview.widget.RecyclerView$OnItemTouchListener {
    final androidx.recyclerview.widget.ItemTouchHelper this$0;

    public ItemTouchHelper$2(androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper) {
        this.this$0 = itemTouchHelper;
    }

    public boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent) {
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
        androidx.core.view.GestureDetectorCompat gestureDetectorCompat = itemTouchHelper.mGestureDetector;
        gestureDetectorCompat.onTouchEvent(motionEvent);
        int value = motionEvent.getActionMasked();
        if (value != 0) {
            if (value == 3) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper2 = this.this$0;
                itemTouchHelper2.mActivePointerId = -1;
                itemTouchHelper2.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper3 = this.this$0;
                android.view.VelocityTracker velocityTracker = itemTouchHelper3.mVelocityTracker;
                if (velocityTracker == null) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper4 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = itemTouchHelper4.mSelected;
                    if (viewHolder == null) {
                        return false;
                    }
                    return true;
                }
                velocityTracker.addMovement(motionEvent);
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper5 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = itemTouchHelper5.mSelected;
                if (viewHolder2 == null) {
                    return false;
                }
                return true;
            }
            if (value != 1) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper6 = this.this$0;
                int value2 = itemTouchHelper6.mActivePointerId;
                if (value2 == -1) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper7 = this.this$0;
                    android.view.VelocityTracker velocityTracker2 = itemTouchHelper7.mVelocityTracker;
                    if (velocityTracker2 == null) {
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper8 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder3 = itemTouchHelper8.mSelected;
                        if (viewHolder3 == null) {
                            return false;
                        }
                        return true;
                    }
                    velocityTracker2.addMovement(motionEvent);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper9 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder4 = itemTouchHelper9.mSelected;
                    if (viewHolder4 == null) {
                        return false;
                    }
                    return true;
                }
                int value3 = motionEvent.findPointerIndex(value2);
                if (value3 < 0) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper10 = this.this$0;
                    android.view.VelocityTracker velocityTracker3 = itemTouchHelper10.mVelocityTracker;
                    if (velocityTracker3 == null) {
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper11 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder5 = itemTouchHelper11.mSelected;
                        if (viewHolder5 == null) {
                            return false;
                        }
                        return true;
                    }
                    velocityTracker3.addMovement(motionEvent);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper12 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder6 = itemTouchHelper12.mSelected;
                    if (viewHolder6 == null) {
                        return false;
                    }
                    return true;
                }
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper13 = this.this$0;
                itemTouchHelper13.checkSelectForSwipe(value, motionEvent, value3);
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper14 = this.this$0;
                android.view.VelocityTracker velocityTracker4 = itemTouchHelper14.mVelocityTracker;
                if (velocityTracker4 == null) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper15 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder7 = itemTouchHelper15.mSelected;
                    if (viewHolder7 == null) {
                        return false;
                    }
                    return true;
                }
                velocityTracker4.addMovement(motionEvent);
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper16 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder8 = itemTouchHelper16.mSelected;
                if (viewHolder8 == null) {
                    return false;
                }
                return true;
            }
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper17 = this.this$0;
            itemTouchHelper17.mActivePointerId = -1;
            itemTouchHelper17.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper18 = this.this$0;
            android.view.VelocityTracker velocityTracker5 = itemTouchHelper18.mVelocityTracker;
            if (velocityTracker5 == null) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper19 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder9 = itemTouchHelper19.mSelected;
                if (viewHolder9 == null) {
                    return false;
                }
                return true;
            }
            velocityTracker5.addMovement(motionEvent);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper20 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder10 = itemTouchHelper20.mSelected;
            if (viewHolder10 == null) {
                return false;
            }
            return true;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper21 = this.this$0;
        int value4 = motionEvent.getPointerId(0);
        itemTouchHelper21.mActivePointerId = value4;
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper22 = this.this$0;
        float value5 = motionEvent.getX();
        itemTouchHelper22.mInitialTouchX = value5;
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper23 = this.this$0;
        float value6 = motionEvent.getY();
        itemTouchHelper23.mInitialTouchY = value6;
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper24 = this.this$0;
        itemTouchHelper24.obtainVelocityTracker();
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper25 = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder11 = itemTouchHelper25.mSelected;
        if (viewHolder11 != null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper26 = this.this$0;
            android.view.VelocityTracker velocityTracker6 = itemTouchHelper26.mVelocityTracker;
            if (velocityTracker6 == null) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper27 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder12 = itemTouchHelper27.mSelected;
                if (viewHolder12 == null) {
                    return false;
                }
                return true;
            }
            velocityTracker6.addMovement(motionEvent);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper28 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder13 = itemTouchHelper28.mSelected;
            if (viewHolder13 == null) {
                return false;
            }
            return true;
        }
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation = itemTouchHelper25.findAnimation(motionEvent);
        if (recoverAnimation == null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper29 = this.this$0;
            android.view.VelocityTracker velocityTracker7 = itemTouchHelper29.mVelocityTracker;
            if (velocityTracker7 == null) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper30 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder14 = itemTouchHelper30.mSelected;
                if (viewHolder14 == null) {
                    return false;
                }
                return true;
            }
            velocityTracker7.addMovement(motionEvent);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper31 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder15 = itemTouchHelper31.mSelected;
            if (viewHolder15 == null) {
                return false;
            }
            return true;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper32 = this.this$0;
        float value7 = itemTouchHelper32.mInitialTouchX;
        float value8 = recoverAnimation.mX;
        float value9 = (value7 - value8);
        itemTouchHelper32.mInitialTouchX = value9;
        float value10 = itemTouchHelper32.mInitialTouchY;
        float value11 = recoverAnimation.mY;
        float value12 = (value10 - value11);
        itemTouchHelper32.mInitialTouchY = value12;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder16 = recoverAnimation.mViewHolder;
        itemTouchHelper32.endRecoverAnimation(viewHolder16, true);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper33 = this.this$0;
        java.util.List list = itemTouchHelper33.mPendingCleanup;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder17 = recoverAnimation.mViewHolder;
        android.view.View view = viewHolder17.itemView;
        boolean flag = list.remove((Object) view);
        if (!flag) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper34 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder18 = recoverAnimation.mViewHolder;
            int value13 = recoverAnimation.mActionState;
            itemTouchHelper34.select(viewHolder18, value13);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper35 = this.this$0;
            int value14 = itemTouchHelper35.mSelectedFlags;
            itemTouchHelper35.updateDxDy(motionEvent, value14, 0);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper36 = this.this$0;
            android.view.VelocityTracker velocityTracker8 = itemTouchHelper36.mVelocityTracker;
            if (velocityTracker8 == null) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper37 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder19 = itemTouchHelper37.mSelected;
                if (viewHolder19 == null) {
                    return false;
                }
                return true;
            }
            velocityTracker8.addMovement(motionEvent);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper38 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder20 = itemTouchHelper38.mSelected;
            if (viewHolder20 == null) {
                return false;
            }
            return true;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper39 = this.this$0;
        androidx.recyclerview.widget.ItemTouchHelper$Callback callback = itemTouchHelper39.mCallback;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = itemTouchHelper39.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder21 = recoverAnimation.mViewHolder;
        callback.clearView(recyclerView2, viewHolder21);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper40 = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder22 = recoverAnimation.mViewHolder;
        int value15 = recoverAnimation.mActionState;
        itemTouchHelper40.select(viewHolder22, value15);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper41 = this.this$0;
        int value16 = itemTouchHelper41.mSelectedFlags;
        itemTouchHelper41.updateDxDy(motionEvent, value16, 0);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper42 = this.this$0;
        android.view.VelocityTracker velocityTracker9 = itemTouchHelper42.mVelocityTracker;
        if (velocityTracker9 == null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper43 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder23 = itemTouchHelper43.mSelected;
            if (viewHolder23 == null) {
                return false;
            }
            return true;
        }
        velocityTracker9.addMovement(motionEvent);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper44 = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder24 = itemTouchHelper44.mSelected;
        if (viewHolder24 == null) {
            return false;
        }
        return true;
    }

    public void onRequestDisallowInterceptTouchEvent(boolean flag) {
        if (flag) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
            itemTouchHelper.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
            return;
        }
    }

    public void onTouchEvent(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent) {
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
        androidx.core.view.GestureDetectorCompat gestureDetectorCompat = itemTouchHelper.mGestureDetector;
        gestureDetectorCompat.onTouchEvent(motionEvent);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper2 = this.this$0;
        android.view.VelocityTracker velocityTracker = itemTouchHelper2.mVelocityTracker;
        if (velocityTracker == null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper3 = this.this$0;
            int value = itemTouchHelper3.mActivePointerId;
            if (value != -1) {
                int value2 = motionEvent.getActionMasked();
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper4 = this.this$0;
                int value3 = itemTouchHelper4.mActivePointerId;
                int value4 = motionEvent.findPointerIndex(value3);
                if (value4 < 0) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper5 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = itemTouchHelper5.mSelected;
                    if (viewHolder != null) {
                        if (value2 == 1) {
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper6 = this.this$0;
                            itemTouchHelper6.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper7 = this.this$0;
                            itemTouchHelper7.mActivePointerId = -1;
                            return;
                        }
                        if (value2 == 2) {
                            if (value4 < 0) {
                                return;
                            }
                            int value5 = itemTouchHelper5.mSelectedFlags;
                            itemTouchHelper5.updateDxDy(motionEvent, value5, value4);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper8 = this.this$0;
                            itemTouchHelper8.moveIfNecessary(viewHolder);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper9 = this.this$0;
                            androidx.recyclerview.widget.RecyclerView recyclerView2 = itemTouchHelper9.mRecyclerView;
                            Runnable runnable = itemTouchHelper9.mScrollRunnable;
                            ((android.view.View) recyclerView2).removeCallbacks(runnable);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper10 = this.this$0;
                            Runnable runnable2 = itemTouchHelper10.mScrollRunnable;
                            runnable2.run();
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper11 = this.this$0;
                            androidx.recyclerview.widget.RecyclerView recyclerView3 = itemTouchHelper11.mRecyclerView;
                            ((android.view.View) recyclerView3).invalidate();
                            return;
                        }
                        if (value2 == 3) {
                            android.view.VelocityTracker velocityTracker2 = itemTouchHelper5.mVelocityTracker;
                            if (velocityTracker2 == null) {
                                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper12 = this.this$0;
                                itemTouchHelper12.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper13 = this.this$0;
                                itemTouchHelper13.mActivePointerId = -1;
                                return;
                            }
                            velocityTracker2.clear();
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper14 = this.this$0;
                            itemTouchHelper14.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper15 = this.this$0;
                            itemTouchHelper15.mActivePointerId = -1;
                            return;
                        }
                        if (value2 == 6) {
                            int value6 = motionEvent.getActionIndex();
                            int value7 = motionEvent.getPointerId(value6);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper16 = this.this$0;
                            int value8 = itemTouchHelper16.mActivePointerId;
                            if (value7 != value8) {
                                return;
                            }
                            if (value6 != 0) {
                                int value9 = motionEvent.getPointerId(0);
                                itemTouchHelper16.mActivePointerId = value9;
                                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper17 = this.this$0;
                                int value10 = itemTouchHelper17.mSelectedFlags;
                                itemTouchHelper17.updateDxDy(motionEvent, value10, value6);
                                return;
                            }
                            int value11 = motionEvent.getPointerId(1);
                            itemTouchHelper16.mActivePointerId = value11;
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper18 = this.this$0;
                            int value12 = itemTouchHelper18.mSelectedFlags;
                            itemTouchHelper18.updateDxDy(motionEvent, value12, value6);
                            return;
                        }
                        return;
                    }
                    return;
                }
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper19 = this.this$0;
                itemTouchHelper19.checkSelectForSwipe(value2, motionEvent, value4);
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper20 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = itemTouchHelper20.mSelected;
                if (viewHolder2 != null) {
                    if (value2 == 1) {
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper21 = this.this$0;
                        itemTouchHelper21.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper22 = this.this$0;
                        itemTouchHelper22.mActivePointerId = -1;
                        return;
                    }
                    if (value2 == 2) {
                        if (value4 < 0) {
                            return;
                        }
                        int value13 = itemTouchHelper20.mSelectedFlags;
                        itemTouchHelper20.updateDxDy(motionEvent, value13, value4);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper23 = this.this$0;
                        itemTouchHelper23.moveIfNecessary(viewHolder2);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper24 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView recyclerView4 = itemTouchHelper24.mRecyclerView;
                        Runnable runnable3 = itemTouchHelper24.mScrollRunnable;
                        ((android.view.View) recyclerView4).removeCallbacks(runnable3);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper25 = this.this$0;
                        Runnable runnable4 = itemTouchHelper25.mScrollRunnable;
                        runnable4.run();
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper26 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView recyclerView5 = itemTouchHelper26.mRecyclerView;
                        ((android.view.View) recyclerView5).invalidate();
                        return;
                    }
                    if (value2 == 3) {
                        android.view.VelocityTracker velocityTracker3 = itemTouchHelper20.mVelocityTracker;
                        if (velocityTracker3 == null) {
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper27 = this.this$0;
                            itemTouchHelper27.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper28 = this.this$0;
                            itemTouchHelper28.mActivePointerId = -1;
                            return;
                        }
                        velocityTracker3.clear();
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper29 = this.this$0;
                        itemTouchHelper29.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper30 = this.this$0;
                        itemTouchHelper30.mActivePointerId = -1;
                        return;
                    }
                    if (value2 == 6) {
                        int value14 = motionEvent.getActionIndex();
                        int value15 = motionEvent.getPointerId(value14);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper31 = this.this$0;
                        int value16 = itemTouchHelper31.mActivePointerId;
                        if (value15 != value16) {
                            return;
                        }
                        if (value14 != 0) {
                            int value17 = motionEvent.getPointerId(0);
                            itemTouchHelper31.mActivePointerId = value17;
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper32 = this.this$0;
                            int value18 = itemTouchHelper32.mSelectedFlags;
                            itemTouchHelper32.updateDxDy(motionEvent, value18, value14);
                            return;
                        }
                        int value19 = motionEvent.getPointerId(1);
                        itemTouchHelper31.mActivePointerId = value19;
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper33 = this.this$0;
                        int value20 = itemTouchHelper33.mSelectedFlags;
                        itemTouchHelper33.updateDxDy(motionEvent, value20, value14);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        velocityTracker.addMovement(motionEvent);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper34 = this.this$0;
        int value21 = itemTouchHelper34.mActivePointerId;
        if (value21 != -1) {
            int value22 = motionEvent.getActionMasked();
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper35 = this.this$0;
            int value23 = itemTouchHelper35.mActivePointerId;
            int value24 = motionEvent.findPointerIndex(value23);
            if (value24 < 0) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper36 = this.this$0;
                androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder3 = itemTouchHelper36.mSelected;
                if (viewHolder3 != null) {
                    if (value22 == 1) {
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper37 = this.this$0;
                        itemTouchHelper37.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper38 = this.this$0;
                        itemTouchHelper38.mActivePointerId = -1;
                        return;
                    }
                    if (value22 == 2) {
                        if (value24 < 0) {
                            return;
                        }
                        int value25 = itemTouchHelper36.mSelectedFlags;
                        itemTouchHelper36.updateDxDy(motionEvent, value25, value24);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper39 = this.this$0;
                        itemTouchHelper39.moveIfNecessary(viewHolder3);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper40 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView recyclerView6 = itemTouchHelper40.mRecyclerView;
                        Runnable runnable5 = itemTouchHelper40.mScrollRunnable;
                        ((android.view.View) recyclerView6).removeCallbacks(runnable5);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper41 = this.this$0;
                        Runnable runnable6 = itemTouchHelper41.mScrollRunnable;
                        runnable6.run();
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper42 = this.this$0;
                        androidx.recyclerview.widget.RecyclerView recyclerView7 = itemTouchHelper42.mRecyclerView;
                        ((android.view.View) recyclerView7).invalidate();
                        return;
                    }
                    if (value22 == 3) {
                        android.view.VelocityTracker velocityTracker4 = itemTouchHelper36.mVelocityTracker;
                        if (velocityTracker4 == null) {
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper43 = this.this$0;
                            itemTouchHelper43.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper44 = this.this$0;
                            itemTouchHelper44.mActivePointerId = -1;
                            return;
                        }
                        velocityTracker4.clear();
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper45 = this.this$0;
                        itemTouchHelper45.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper46 = this.this$0;
                        itemTouchHelper46.mActivePointerId = -1;
                        return;
                    }
                    if (value22 == 6) {
                        int value26 = motionEvent.getActionIndex();
                        int value27 = motionEvent.getPointerId(value26);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper47 = this.this$0;
                        int value28 = itemTouchHelper47.mActivePointerId;
                        if (value27 != value28) {
                            return;
                        }
                        if (value26 != 0) {
                            int value29 = motionEvent.getPointerId(0);
                            itemTouchHelper47.mActivePointerId = value29;
                            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper48 = this.this$0;
                            int value30 = itemTouchHelper48.mSelectedFlags;
                            itemTouchHelper48.updateDxDy(motionEvent, value30, value26);
                            return;
                        }
                        int value31 = motionEvent.getPointerId(1);
                        itemTouchHelper47.mActivePointerId = value31;
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper49 = this.this$0;
                        int value32 = itemTouchHelper49.mSelectedFlags;
                        itemTouchHelper49.updateDxDy(motionEvent, value32, value26);
                        return;
                    }
                    return;
                }
                return;
            }
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper50 = this.this$0;
            itemTouchHelper50.checkSelectForSwipe(value22, motionEvent, value24);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper51 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder4 = itemTouchHelper51.mSelected;
            if (viewHolder4 != null) {
                if (value22 == 1) {
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper52 = this.this$0;
                    itemTouchHelper52.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper53 = this.this$0;
                    itemTouchHelper53.mActivePointerId = -1;
                    return;
                }
                if (value22 == 2) {
                    if (value24 < 0) {
                        return;
                    }
                    int value33 = itemTouchHelper51.mSelectedFlags;
                    itemTouchHelper51.updateDxDy(motionEvent, value33, value24);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper54 = this.this$0;
                    itemTouchHelper54.moveIfNecessary(viewHolder4);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper55 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView recyclerView8 = itemTouchHelper55.mRecyclerView;
                    Runnable runnable7 = itemTouchHelper55.mScrollRunnable;
                    ((android.view.View) recyclerView8).removeCallbacks(runnable7);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper56 = this.this$0;
                    Runnable runnable8 = itemTouchHelper56.mScrollRunnable;
                    runnable8.run();
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper57 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView recyclerView9 = itemTouchHelper57.mRecyclerView;
                    ((android.view.View) recyclerView9).invalidate();
                    return;
                }
                if (value22 == 3) {
                    android.view.VelocityTracker velocityTracker5 = itemTouchHelper51.mVelocityTracker;
                    if (velocityTracker5 == null) {
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper58 = this.this$0;
                        itemTouchHelper58.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper59 = this.this$0;
                        itemTouchHelper59.mActivePointerId = -1;
                        return;
                    }
                    velocityTracker5.clear();
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper60 = this.this$0;
                    itemTouchHelper60.select((androidx.recyclerview.widget.RecyclerView$ViewHolder) null, 0);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper61 = this.this$0;
                    itemTouchHelper61.mActivePointerId = -1;
                    return;
                }
                if (value22 == 6) {
                    int value34 = motionEvent.getActionIndex();
                    int value35 = motionEvent.getPointerId(value34);
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper62 = this.this$0;
                    int value36 = itemTouchHelper62.mActivePointerId;
                    if (value35 != value36) {
                        return;
                    }
                    if (value34 != 0) {
                        int value37 = motionEvent.getPointerId(0);
                        itemTouchHelper62.mActivePointerId = value37;
                        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper63 = this.this$0;
                        int value38 = itemTouchHelper63.mSelectedFlags;
                        itemTouchHelper63.updateDxDy(motionEvent, value38, value34);
                        return;
                    }
                    int value39 = motionEvent.getPointerId(1);
                    itemTouchHelper62.mActivePointerId = value39;
                    androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper64 = this.this$0;
                    int value40 = itemTouchHelper64.mSelectedFlags;
                    itemTouchHelper64.updateDxDy(motionEvent, value40, value34);
                    return;
                }
                return;
            }
            return;
        }
    }
}
