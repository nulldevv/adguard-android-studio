package com.google.android.material.color.utilities;

import com.google.android.material.color.utilities.CorePalette;

public class Scheme {
    private int background;
    private int error;
    private int errorContainer;
    private int inverseOnSurface;
    private int inversePrimary;
    private int inverseSurface;
    private int onBackground;
    private int onError;
    private int onErrorContainer;
    private int onPrimary;
    private int onPrimaryContainer;
    private int onSecondary;
    private int onSecondaryContainer;
    private int onSurface;
    private int onSurfaceVariant;
    private int onTertiary;
    private int onTertiaryContainer;
    private int outline;
    private int outlineVariant;
    private int primary;
    private int primaryContainer;
    private int scrim;
    private int secondary;
    private int secondaryContainer;
    private int shadow;
    private int surface;
    private int surfaceVariant;
    private int tertiary;
    private int tertiaryContainer;

    public Scheme() {
    }

    public Scheme(int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15, int n16, int n17, int n18, int n19, int n20, int n21, int n22, int n23, int n24, int n25, int n26, int n27, int n28, int n29, int n30, int n31) {
        this.primary = n3;
        this.onPrimary = n4;
        this.primaryContainer = n5;
        this.onPrimaryContainer = n6;
        this.secondary = n7;
        this.onSecondary = n8;
        this.secondaryContainer = n9;
        this.onSecondaryContainer = n10;
        this.tertiary = n11;
        this.onTertiary = n12;
        this.tertiaryContainer = n13;
        this.onTertiaryContainer = n14;
        this.error = n15;
        this.onError = n16;
        this.errorContainer = n17;
        this.onErrorContainer = n18;
        this.background = n19;
        this.onBackground = n20;
        this.surface = n21;
        this.onSurface = n22;
        this.surfaceVariant = n23;
        this.onSurfaceVariant = n24;
        this.outline = n25;
        this.outlineVariant = n26;
        this.shadow = n27;
        this.scrim = n28;
        this.inverseSurface = n29;
        this.inverseOnSurface = n30;
        this.inversePrimary = n31;
    }

    public static Scheme dark(int n3) {
        return Scheme.darkFromCorePalette(CorePalette.of((int)n3));
    }

    public static Scheme darkContent(int n3) {
        return Scheme.darkFromCorePalette(CorePalette.contentOf((int)n3));
    }

    private static Scheme darkFromCorePalette(CorePalette corePalette) {
        return new Scheme().withPrimary(corePalette.a1.tone(80)).withOnPrimary(corePalette.a1.tone(20)).withPrimaryContainer(corePalette.a1.tone(30)).withOnPrimaryContainer(corePalette.a1.tone(90)).withSecondary(corePalette.a2.tone(80)).withOnSecondary(corePalette.a2.tone(20)).withSecondaryContainer(corePalette.a2.tone(30)).withOnSecondaryContainer(corePalette.a2.tone(90)).withTertiary(corePalette.a3.tone(80)).withOnTertiary(corePalette.a3.tone(20)).withTertiaryContainer(corePalette.a3.tone(30)).withOnTertiaryContainer(corePalette.a3.tone(90)).withError(corePalette.error.tone(80)).withOnError(corePalette.error.tone(20)).withErrorContainer(corePalette.error.tone(30)).withOnErrorContainer(corePalette.error.tone(80)).withBackground(corePalette.n1.tone(10)).withOnBackground(corePalette.n1.tone(90)).withSurface(corePalette.n1.tone(10)).withOnSurface(corePalette.n1.tone(90)).withSurfaceVariant(corePalette.n2.tone(30)).withOnSurfaceVariant(corePalette.n2.tone(80)).withOutline(corePalette.n2.tone(60)).withOutlineVariant(corePalette.n2.tone(30)).withShadow(corePalette.n1.tone(0)).withScrim(corePalette.n1.tone(0)).withInverseSurface(corePalette.n1.tone(90)).withInverseOnSurface(corePalette.n1.tone(20)).withInversePrimary(corePalette.a1.tone(40));
    }

    public static Scheme light(int n3) {
        return Scheme.lightFromCorePalette(CorePalette.of((int)n3));
    }

    public static Scheme lightContent(int n3) {
        return Scheme.lightFromCorePalette(CorePalette.contentOf((int)n3));
    }

    private static Scheme lightFromCorePalette(CorePalette corePalette) {
        return new Scheme().withPrimary(corePalette.a1.tone(40)).withOnPrimary(corePalette.a1.tone(100)).withPrimaryContainer(corePalette.a1.tone(90)).withOnPrimaryContainer(corePalette.a1.tone(10)).withSecondary(corePalette.a2.tone(40)).withOnSecondary(corePalette.a2.tone(100)).withSecondaryContainer(corePalette.a2.tone(90)).withOnSecondaryContainer(corePalette.a2.tone(10)).withTertiary(corePalette.a3.tone(40)).withOnTertiary(corePalette.a3.tone(100)).withTertiaryContainer(corePalette.a3.tone(90)).withOnTertiaryContainer(corePalette.a3.tone(10)).withError(corePalette.error.tone(40)).withOnError(corePalette.error.tone(100)).withErrorContainer(corePalette.error.tone(90)).withOnErrorContainer(corePalette.error.tone(10)).withBackground(corePalette.n1.tone(99)).withOnBackground(corePalette.n1.tone(10)).withSurface(corePalette.n1.tone(99)).withOnSurface(corePalette.n1.tone(10)).withSurfaceVariant(corePalette.n2.tone(90)).withOnSurfaceVariant(corePalette.n2.tone(30)).withOutline(corePalette.n2.tone(50)).withOutlineVariant(corePalette.n2.tone(80)).withShadow(corePalette.n1.tone(0)).withScrim(corePalette.n1.tone(0)).withInverseSurface(corePalette.n1.tone(20)).withInverseOnSurface(corePalette.n1.tone(95)).withInversePrimary(corePalette.a1.tone(80));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Scheme)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        object = (Scheme)object;
        if (this.primary != ((Scheme)object).primary) {
            return false;
        }
        if (this.onPrimary != ((Scheme)object).onPrimary) {
            return false;
        }
        if (this.primaryContainer != ((Scheme)object).primaryContainer) {
            return false;
        }
        if (this.onPrimaryContainer != ((Scheme)object).onPrimaryContainer) {
            return false;
        }
        if (this.secondary != ((Scheme)object).secondary) {
            return false;
        }
        if (this.onSecondary != ((Scheme)object).onSecondary) {
            return false;
        }
        if (this.secondaryContainer != ((Scheme)object).secondaryContainer) {
            return false;
        }
        if (this.onSecondaryContainer != ((Scheme)object).onSecondaryContainer) {
            return false;
        }
        if (this.tertiary != ((Scheme)object).tertiary) {
            return false;
        }
        if (this.onTertiary != ((Scheme)object).onTertiary) {
            return false;
        }
        if (this.tertiaryContainer != ((Scheme)object).tertiaryContainer) {
            return false;
        }
        if (this.onTertiaryContainer != ((Scheme)object).onTertiaryContainer) {
            return false;
        }
        if (this.error != ((Scheme)object).error) {
            return false;
        }
        if (this.onError != ((Scheme)object).onError) {
            return false;
        }
        if (this.errorContainer != ((Scheme)object).errorContainer) {
            return false;
        }
        if (this.onErrorContainer != ((Scheme)object).onErrorContainer) {
            return false;
        }
        if (this.background != ((Scheme)object).background) {
            return false;
        }
        if (this.onBackground != ((Scheme)object).onBackground) {
            return false;
        }
        if (this.surface != ((Scheme)object).surface) {
            return false;
        }
        if (this.onSurface != ((Scheme)object).onSurface) {
            return false;
        }
        if (this.surfaceVariant != ((Scheme)object).surfaceVariant) {
            return false;
        }
        if (this.onSurfaceVariant != ((Scheme)object).onSurfaceVariant) {
            return false;
        }
        if (this.outline != ((Scheme)object).outline) {
            return false;
        }
        if (this.outlineVariant != ((Scheme)object).outlineVariant) {
            return false;
        }
        if (this.shadow != ((Scheme)object).shadow) {
            return false;
        }
        if (this.scrim != ((Scheme)object).scrim) {
            return false;
        }
        if (this.inverseSurface != ((Scheme)object).inverseSurface) {
            return false;
        }
        if (this.inverseOnSurface != ((Scheme)object).inverseOnSurface) {
            return false;
        }
        return this.inversePrimary == ((Scheme)object).inversePrimary;
    }

    public int getBackground() {
        return this.background;
    }

    public int getError() {
        return this.error;
    }

    public int getErrorContainer() {
        return this.errorContainer;
    }

    public int getInverseOnSurface() {
        return this.inverseOnSurface;
    }

    public int getInversePrimary() {
        return this.inversePrimary;
    }

    public int getInverseSurface() {
        return this.inverseSurface;
    }

    public int getOnBackground() {
        return this.onBackground;
    }

    public int getOnError() {
        return this.onError;
    }

    public int getOnErrorContainer() {
        return this.onErrorContainer;
    }

    public int getOnPrimary() {
        return this.onPrimary;
    }

    public int getOnPrimaryContainer() {
        return this.onPrimaryContainer;
    }

    public int getOnSecondary() {
        return this.onSecondary;
    }

    public int getOnSecondaryContainer() {
        return this.onSecondaryContainer;
    }

    public int getOnSurface() {
        return this.onSurface;
    }

    public int getOnSurfaceVariant() {
        return this.onSurfaceVariant;
    }

    public int getOnTertiary() {
        return this.onTertiary;
    }

    public int getOnTertiaryContainer() {
        return this.onTertiaryContainer;
    }

    public int getOutline() {
        return this.outline;
    }

    public int getOutlineVariant() {
        return this.outlineVariant;
    }

    public int getPrimary() {
        return this.primary;
    }

    public int getPrimaryContainer() {
        return this.primaryContainer;
    }

    public int getScrim() {
        return this.scrim;
    }

    public int getSecondary() {
        return this.secondary;
    }

    public int getSecondaryContainer() {
        return this.secondaryContainer;
    }

    public int getShadow() {
        return this.shadow;
    }

    public int getSurface() {
        return this.surface;
    }

    public int getSurfaceVariant() {
        return this.surfaceVariant;
    }

    public int getTertiary() {
        return this.tertiary;
    }

    public int getTertiaryContainer() {
        return this.tertiaryContainer;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((super.hashCode() * 31 + this.primary) * 31 + this.onPrimary) * 31 + this.primaryContainer) * 31 + this.onPrimaryContainer) * 31 + this.secondary) * 31 + this.onSecondary) * 31 + this.secondaryContainer) * 31 + this.onSecondaryContainer) * 31 + this.tertiary) * 31 + this.onTertiary) * 31 + this.tertiaryContainer) * 31 + this.onTertiaryContainer) * 31 + this.error) * 31 + this.onError) * 31 + this.errorContainer) * 31 + this.onErrorContainer) * 31 + this.background) * 31 + this.onBackground) * 31 + this.surface) * 31 + this.onSurface) * 31 + this.surfaceVariant) * 31 + this.onSurfaceVariant) * 31 + this.outline) * 31 + this.outlineVariant) * 31 + this.shadow) * 31 + this.scrim) * 31 + this.inverseSurface) * 31 + this.inverseOnSurface) * 31 + this.inversePrimary;
    }

    public void setBackground(int n3) {
        this.background = n3;
    }

    public void setError(int n3) {
        this.error = n3;
    }

    public void setErrorContainer(int n3) {
        this.errorContainer = n3;
    }

    public void setInverseOnSurface(int n3) {
        this.inverseOnSurface = n3;
    }

    public void setInversePrimary(int n3) {
        this.inversePrimary = n3;
    }

    public void setInverseSurface(int n3) {
        this.inverseSurface = n3;
    }

    public void setOnBackground(int n3) {
        this.onBackground = n3;
    }

    public void setOnError(int n3) {
        this.onError = n3;
    }

    public void setOnErrorContainer(int n3) {
        this.onErrorContainer = n3;
    }

    public void setOnPrimary(int n3) {
        this.onPrimary = n3;
    }

    public void setOnPrimaryContainer(int n3) {
        this.onPrimaryContainer = n3;
    }

    public void setOnSecondary(int n3) {
        this.onSecondary = n3;
    }

    public void setOnSecondaryContainer(int n3) {
        this.onSecondaryContainer = n3;
    }

    public void setOnSurface(int n3) {
        this.onSurface = n3;
    }

    public void setOnSurfaceVariant(int n3) {
        this.onSurfaceVariant = n3;
    }

    public void setOnTertiary(int n3) {
        this.onTertiary = n3;
    }

    public void setOnTertiaryContainer(int n3) {
        this.onTertiaryContainer = n3;
    }

    public void setOutline(int n3) {
        this.outline = n3;
    }

    public void setOutlineVariant(int n3) {
        this.outlineVariant = n3;
    }

    public void setPrimary(int n3) {
        this.primary = n3;
    }

    public void setPrimaryContainer(int n3) {
        this.primaryContainer = n3;
    }

    public void setScrim(int n3) {
        this.scrim = n3;
    }

    public void setSecondary(int n3) {
        this.secondary = n3;
    }

    public void setSecondaryContainer(int n3) {
        this.secondaryContainer = n3;
    }

    public void setShadow(int n3) {
        this.shadow = n3;
    }

    public void setSurface(int n3) {
        this.surface = n3;
    }

    public void setSurfaceVariant(int n3) {
        this.surfaceVariant = n3;
    }

    public void setTertiary(int n3) {
        this.tertiary = n3;
    }

    public void setTertiaryContainer(int n3) {
        this.tertiaryContainer = n3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scheme{primary=");
        stringBuilder.append(this.primary);
        stringBuilder.append(", onPrimary=");
        stringBuilder.append(this.onPrimary);
        stringBuilder.append(", primaryContainer=");
        stringBuilder.append(this.primaryContainer);
        stringBuilder.append(", onPrimaryContainer=");
        stringBuilder.append(this.onPrimaryContainer);
        stringBuilder.append(", secondary=");
        stringBuilder.append(this.secondary);
        stringBuilder.append(", onSecondary=");
        stringBuilder.append(this.onSecondary);
        stringBuilder.append(", secondaryContainer=");
        stringBuilder.append(this.secondaryContainer);
        stringBuilder.append(", onSecondaryContainer=");
        stringBuilder.append(this.onSecondaryContainer);
        stringBuilder.append(", tertiary=");
        stringBuilder.append(this.tertiary);
        stringBuilder.append(", onTertiary=");
        stringBuilder.append(this.onTertiary);
        stringBuilder.append(", tertiaryContainer=");
        stringBuilder.append(this.tertiaryContainer);
        stringBuilder.append(", onTertiaryContainer=");
        stringBuilder.append(this.onTertiaryContainer);
        stringBuilder.append(", error=");
        stringBuilder.append(this.error);
        stringBuilder.append(", onError=");
        stringBuilder.append(this.onError);
        stringBuilder.append(", errorContainer=");
        stringBuilder.append(this.errorContainer);
        stringBuilder.append(", onErrorContainer=");
        stringBuilder.append(this.onErrorContainer);
        stringBuilder.append(", background=");
        stringBuilder.append(this.background);
        stringBuilder.append(", onBackground=");
        stringBuilder.append(this.onBackground);
        stringBuilder.append(", surface=");
        stringBuilder.append(this.surface);
        stringBuilder.append(", onSurface=");
        stringBuilder.append(this.onSurface);
        stringBuilder.append(", surfaceVariant=");
        stringBuilder.append(this.surfaceVariant);
        stringBuilder.append(", onSurfaceVariant=");
        stringBuilder.append(this.onSurfaceVariant);
        stringBuilder.append(", outline=");
        stringBuilder.append(this.outline);
        stringBuilder.append(", outlineVariant=");
        stringBuilder.append(this.outlineVariant);
        stringBuilder.append(", shadow=");
        stringBuilder.append(this.shadow);
        stringBuilder.append(", scrim=");
        stringBuilder.append(this.scrim);
        stringBuilder.append(", inverseSurface=");
        stringBuilder.append(this.inverseSurface);
        stringBuilder.append(", inverseOnSurface=");
        stringBuilder.append(this.inverseOnSurface);
        stringBuilder.append(", inversePrimary=");
        stringBuilder.append(this.inversePrimary);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public Scheme withBackground(int n3) {
        this.background = n3;
        return this;
    }

    public Scheme withError(int n3) {
        this.error = n3;
        return this;
    }

    public Scheme withErrorContainer(int n3) {
        this.errorContainer = n3;
        return this;
    }

    public Scheme withInverseOnSurface(int n3) {
        this.inverseOnSurface = n3;
        return this;
    }

    public Scheme withInversePrimary(int n3) {
        this.inversePrimary = n3;
        return this;
    }

    public Scheme withInverseSurface(int n3) {
        this.inverseSurface = n3;
        return this;
    }

    public Scheme withOnBackground(int n3) {
        this.onBackground = n3;
        return this;
    }

    public Scheme withOnError(int n3) {
        this.onError = n3;
        return this;
    }

    public Scheme withOnErrorContainer(int n3) {
        this.onErrorContainer = n3;
        return this;
    }

    public Scheme withOnPrimary(int n3) {
        this.onPrimary = n3;
        return this;
    }

    public Scheme withOnPrimaryContainer(int n3) {
        this.onPrimaryContainer = n3;
        return this;
    }

    public Scheme withOnSecondary(int n3) {
        this.onSecondary = n3;
        return this;
    }

    public Scheme withOnSecondaryContainer(int n3) {
        this.onSecondaryContainer = n3;
        return this;
    }

    public Scheme withOnSurface(int n3) {
        this.onSurface = n3;
        return this;
    }

    public Scheme withOnSurfaceVariant(int n3) {
        this.onSurfaceVariant = n3;
        return this;
    }

    public Scheme withOnTertiary(int n3) {
        this.onTertiary = n3;
        return this;
    }

    public Scheme withOnTertiaryContainer(int n3) {
        this.onTertiaryContainer = n3;
        return this;
    }

    public Scheme withOutline(int n3) {
        this.outline = n3;
        return this;
    }

    public Scheme withOutlineVariant(int n3) {
        this.outlineVariant = n3;
        return this;
    }

    public Scheme withPrimary(int n3) {
        this.primary = n3;
        return this;
    }

    public Scheme withPrimaryContainer(int n3) {
        this.primaryContainer = n3;
        return this;
    }

    public Scheme withScrim(int n3) {
        this.scrim = n3;
        return this;
    }

    public Scheme withSecondary(int n3) {
        this.secondary = n3;
        return this;
    }

    public Scheme withSecondaryContainer(int n3) {
        this.secondaryContainer = n3;
        return this;
    }

    public Scheme withShadow(int n3) {
        this.shadow = n3;
        return this;
    }

    public Scheme withSurface(int n3) {
        this.surface = n3;
        return this;
    }

    public Scheme withSurfaceVariant(int n3) {
        this.surfaceVariant = n3;
        return this;
    }

    public Scheme withTertiary(int n3) {
        this.tertiary = n3;
        return this;
    }

    public Scheme withTertiaryContainer(int n3) {
        this.tertiaryContainer = n3;
        return this;
    }
}
