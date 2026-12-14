package androidx.fragment;

/** Resource symbols retained for callers of this library. */
public final class R {
    private R() {}

    public static final class anim {
        private anim() {}

        public static int fragment_fast_out_extra_slow_in = com.adguard.android.R.anim.fragment_fast_out_extra_slow_in;
    }

    public static final class animator {
        private animator() {}

        public static int fragment_close_enter = com.adguard.android.R.animator.fragment_close_enter;
        public static int fragment_close_exit = com.adguard.android.R.animator.fragment_close_exit;
        public static int fragment_fade_enter = com.adguard.android.R.animator.fragment_fade_enter;
        public static int fragment_fade_exit = com.adguard.android.R.animator.fragment_fade_exit;
        public static int fragment_open_enter = com.adguard.android.R.animator.fragment_open_enter;
        public static int fragment_open_exit = com.adguard.android.R.animator.fragment_open_exit;
    }

    public static final class id {
        private id() {}

        public static int fragment_container_view_tag = com.adguard.android.R.id.fragment_container_view_tag;
        public static int special_effects_controller_view_tag = com.adguard.android.R.id.special_effects_controller_view_tag;
        public static int visible_removing_fragment_view_tag = com.adguard.android.R.id.visible_removing_fragment_view_tag;
    }

    public static final class styleable {
        private styleable() {}

        public static int[] Fragment = {
            android.R.attr.name,
            android.R.attr.id,
            android.R.attr.tag,
        };
        public static int[] FragmentContainerView = {
            android.R.attr.name,
            android.R.attr.tag,
        };
        public static int FragmentContainerView_android_name = 0;
        public static int FragmentContainerView_android_tag = 1;
        public static int Fragment_android_id = 1;
        public static int Fragment_android_name = 0;
        public static int Fragment_android_tag = 2;
    }
}
