package lowered.androidx.media;

/** androidx.media.AudioAttributesImplApi26$Builder */
public final class AudioAttributesImplApi26$Builder {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.media.AudioAttributesImplApi21$Builder) self).$init();
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.AudioAttributesImplApi21$Builder) self).$init(arg1);
        return;
    }

    /** build()Landroidx/media/AudioAttributesImpl; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.media.AudioAttributesImplApi26.$allocate();
        o1 = ((api.androidx.media.AudioAttributesImplApi21$Builder) self).mFwkBuilder;
        o1 = ((api.android.media.AudioAttributes$Builder) o1).build();
        ((api.androidx.media.AudioAttributesImplApi26) o0).$init(o1);
        return o0;
    }

    /** setUsage(I)Landroidx/media/AudioAttributesImpl$Builder; */
    public static Object setUsage(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.media.AudioAttributesImplApi26$Builder) self).setUsage(arg1);
        return oA1;
    }

    /** setUsage(I)Landroidx/media/AudioAttributesImplApi21$Builder; */
    public static Object setUsage$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.media.AudioAttributesImplApi26$Builder) self).setUsage(arg1);
        return oA1;
    }

    /** setUsage(I)Landroidx/media/AudioAttributesImplApi26$Builder; */
    public static Object setUsage$3(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.AudioAttributesImplApi21$Builder) self).mFwkBuilder;
        ((api.android.media.AudioAttributes$Builder) o0).setUsage(arg1);
        return self;
    }
}
