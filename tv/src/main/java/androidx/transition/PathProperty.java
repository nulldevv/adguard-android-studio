package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

class PathProperty extends Property {
    private float mCurrentFraction;
    private final float mPathLength;
    private final PathMeasure mPathMeasure;
    private final PointF mPointF;
    private final float[] mPosition = new float[2];
    private final Property mProperty;

    public PathProperty(Property mProperty, Path path) {
        super(Float.class, mProperty.getName());
        this.mPointF = new PointF();
        this.mProperty = mProperty;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.mPathMeasure = pathMeasure;
        this.mPathLength = pathMeasure.getLength();
    }

    public Float get(Object value) {
        return this.mCurrentFraction;
    }

    public void set(Object value, Float mCurrentFraction) {
        this.mCurrentFraction = mCurrentFraction;
        this.mPathMeasure.getPosTan(this.mPathLength * mCurrentFraction, this.mPosition, null);
        PointF mPointF = this.mPointF;
        float[] mPosition = this.mPosition;
        mPointF.x = mPosition[0];
        mPointF.y = mPosition[1];
        this.mProperty.set(value, mPointF);
    }

    public void set(Object value, Object value2) {
        this.set(value, (Float)value2);
    }
}
