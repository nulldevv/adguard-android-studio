.class public final Lm5/b;
.super Ljava/lang/Object;
.source "Bezier.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001aO\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0001\u0010\r\u001a\u00020\u00032\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a+\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\n\u001aO\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0001\u0010\r\u001a\u00020\u00032\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "Lm5/e;",
        "previousPoint",
        "currentPoint",
        "",
        "c",
        "(Lm5/e;Lm5/e;)F",
        "endPoint",
        "dX",
        "radiusVectorLength",
        "d",
        "(Lm5/e;FF)Lm5/e;",
        "",
        "growth",
        "dY",
        "nextSlopeRatio",
        "currentSlopeRatio",
        "e",
        "(ZLm5/e;FFLjava/lang/Float;FF)Lm5/e;",
        "startPoint",
        "a",
        "prevSlopeRatio",
        "b",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lm5/e;FF)Lm5/e;
    .locals 3
    .param p1    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param

    .line 1
    const-string v0, "startPoint"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lm5/e;

    .line 7
    .line 8
    invoke-virtual {p0}, Lm5/a;->a()Ljava/lang/Number;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x2

    .line 17
    int-to-float v2, v2

    .line 18
    div-float/2addr p1, v2

    .line 19
    invoke-static {p2, p1}, Lz7/l;->e(FF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    add-float/2addr v1, p1

    .line 24
    invoke-virtual {p0}, Lm5/a;->b()Ljava/lang/Number;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-direct {v0, v1, p0}, Lm5/e;-><init>(FF)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public static final b(ZLm5/e;FFLjava/lang/Float;FF)Lm5/e;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param

    .line 1
    const-string v0, "startPoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p4, p5

    .line 14
    :goto_0
    add-float/2addr p4, p5

    .line 15
    const/4 p5, 0x2

    .line 16
    int-to-float v0, p5

    .line 17
    div-float/2addr p4, v0

    .line 18
    float-to-double v0, p4

    .line 19
    int-to-double p4, p5

    .line 20
    invoke-static {v0, v1, p4, p5}, Ljava/lang/Math;->pow(DD)D

    .line 21
    .line 22
    .line 23
    move-result-wide p4

    .line 24
    double-to-float p4, p4

    .line 25
    const/4 p5, 0x1

    .line 26
    int-to-float p5, p5

    .line 27
    add-float/2addr p4, p5

    .line 28
    float-to-double v2, p4

    .line 29
    const/4 p4, -0x1

    .line 30
    int-to-double v4, p4

    .line 31
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    double-to-float p4, v2

    .line 36
    float-to-double v2, p4

    .line 37
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    double-to-float p4, v2

    .line 42
    const/4 v2, -0x2

    .line 43
    int-to-double v2, v2

    .line 44
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    double-to-float v0, v0

    .line 49
    add-float/2addr v0, p5

    .line 50
    float-to-double v0, v0

    .line 51
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    double-to-float p5, v0

    .line 56
    float-to-double v0, p5

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    double-to-float p5, v0

    .line 62
    invoke-virtual {p1}, Lm5/a;->a()Ljava/lang/Number;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    mul-float/2addr p4, p6

    .line 71
    invoke-static {p4, p2}, Lz7/l;->e(FF)F

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    add-float/2addr v0, p2

    .line 76
    if-eqz p0, :cond_1

    .line 77
    .line 78
    invoke-virtual {p1}, Lm5/a;->b()Ljava/lang/Number;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    mul-float/2addr p6, p5

    .line 87
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p6, p1}, Lz7/l;->e(FF)F

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    sub-float/2addr p0, p1

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    invoke-virtual {p1}, Lm5/a;->b()Ljava/lang/Number;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    mul-float/2addr p6, p5

    .line 106
    invoke-static {p6, p3}, Lz7/l;->e(FF)F

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    add-float/2addr p0, p1

    .line 111
    :goto_1
    new-instance p1, Lm5/e;

    .line 112
    .line 113
    invoke-direct {p1, v0, p0}, Lm5/e;-><init>(FF)V

    .line 114
    .line 115
    .line 116
    return-object p1
.end method

.method public static final c(Lm5/e;Lm5/e;)F
    .locals 5

    .line 1
    const-string v0, "previousPoint"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currentPoint"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lm5/a;->a()Ljava/lang/Number;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Lm5/a;->a()Ljava/lang/Number;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sub-float/2addr v0, v1

    .line 28
    float-to-double v0, v0

    .line 29
    const/4 v2, 0x2

    .line 30
    int-to-double v3, v2

    .line 31
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    double-to-float v0, v0

    .line 36
    invoke-virtual {p1}, Lm5/a;->b()Ljava/lang/Number;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {p0}, Lm5/a;->b()Ljava/lang/Number;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    sub-float/2addr p1, p0

    .line 53
    float-to-double p0, p1

    .line 54
    invoke-static {p0, p1, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    double-to-float p0, p0

    .line 59
    add-float/2addr v0, p0

    .line 60
    float-to-double p0, v0

    .line 61
    invoke-static {p0, p1}, Ljava/lang/Math;->sqrt(D)D

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    double-to-float p0, p0

    .line 66
    int-to-float p1, v2

    .line 67
    div-float/2addr p0, p1

    .line 68
    return p0
.end method

.method public static final d(Lm5/e;FF)Lm5/e;
    .locals 3
    .param p1    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param

    .line 1
    const-string v0, "endPoint"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lm5/e;

    .line 7
    .line 8
    invoke-virtual {p0}, Lm5/a;->a()Ljava/lang/Number;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x2

    .line 17
    int-to-float v2, v2

    .line 18
    div-float/2addr p1, v2

    .line 19
    invoke-static {p2, p1}, Lz7/l;->e(FF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sub-float/2addr v1, p1

    .line 24
    invoke-virtual {p0}, Lm5/a;->b()Ljava/lang/Number;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-direct {v0, v1, p0}, Lm5/e;-><init>(FF)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public static final e(ZLm5/e;FFLjava/lang/Float;FF)Lm5/e;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
        .end annotation
    .end param

    .line 1
    const-string v0, "endPoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p4, p5

    .line 14
    :goto_0
    add-float/2addr p4, p5

    .line 15
    const/4 p5, 0x2

    .line 16
    int-to-float v0, p5

    .line 17
    div-float/2addr p4, v0

    .line 18
    float-to-double v0, p4

    .line 19
    int-to-double p4, p5

    .line 20
    invoke-static {v0, v1, p4, p5}, Ljava/lang/Math;->pow(DD)D

    .line 21
    .line 22
    .line 23
    move-result-wide p4

    .line 24
    double-to-float p4, p4

    .line 25
    const/4 p5, 0x1

    .line 26
    int-to-float p5, p5

    .line 27
    add-float/2addr p4, p5

    .line 28
    float-to-double v2, p4

    .line 29
    const/4 p4, -0x1

    .line 30
    int-to-double v4, p4

    .line 31
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    double-to-float p4, v2

    .line 36
    float-to-double v2, p4

    .line 37
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    double-to-float p4, v2

    .line 42
    const/4 v2, -0x2

    .line 43
    int-to-double v2, v2

    .line 44
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    double-to-float v0, v0

    .line 49
    add-float/2addr v0, p5

    .line 50
    float-to-double v0, v0

    .line 51
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    double-to-float p5, v0

    .line 56
    float-to-double v0, p5

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    double-to-float p5, v0

    .line 62
    invoke-virtual {p1}, Lm5/a;->a()Ljava/lang/Number;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    mul-float/2addr p4, p6

    .line 71
    invoke-static {p4, p2}, Lz7/l;->e(FF)F

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    sub-float/2addr v0, p2

    .line 76
    if-eqz p0, :cond_1

    .line 77
    .line 78
    invoke-virtual {p1}, Lm5/a;->b()Ljava/lang/Number;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    mul-float/2addr p6, p5

    .line 87
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p6, p1}, Lz7/l;->e(FF)F

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    add-float/2addr p0, p1

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    invoke-virtual {p1}, Lm5/a;->b()Ljava/lang/Number;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    mul-float/2addr p6, p5

    .line 106
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-static {p6, p1}, Lz7/l;->e(FF)F

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    sub-float/2addr p0, p1

    .line 115
    :goto_1
    new-instance p1, Lm5/e;

    .line 116
    .line 117
    invoke-direct {p1, v0, p0}, Lm5/e;-><init>(FF)V

    .line 118
    .line 119
    .line 120
    return-object p1
.end method
