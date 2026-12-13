.class public final Ll8/f$a;
.super Ljava/lang/Object;
.source "DescriptorRenderer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Ll8/f;)Z
    .locals 0

    .line 1
    invoke-interface {p0}, Ll8/f;->o()Ll8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ll8/a;->getIncludeAnnotationArguments()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static b(Ll8/f;)Z
    .locals 0

    .line 1
    invoke-interface {p0}, Ll8/f;->o()Ll8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ll8/a;->getIncludeEmptyAnnotationArguments()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
