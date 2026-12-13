.class public final Lm4/c;
.super Ljava/lang/Object;
.source "Extensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001ai\u0010\u000c\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0003\u0010\t\u001a\u00020\u00012\u0008\u0008\u0003\u0010\n\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroid/view/View;",
        "",
        "verticalGravity",
        "marginStartId",
        "marginEndId",
        "marginTopId",
        "marginBottomId",
        "paddingStartId",
        "paddingTopId",
        "paddingEndId",
        "paddingBottomId",
        "Lm6/E;",
        "a",
        "(Landroid/view/View;IIIIIIIII)V",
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
.method public static final a(Landroid/view/View;IIIIIIIII)V
    .locals 15
    .param p2    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p8    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p9    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    move-object v14, p0

    .line 6
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v12, 0xff

    .line 19
    .line 20
    const/4 v13, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    const/high16 v11, 0x3f800000    # 1.0f

    .line 30
    .line 31
    move-object v2, p0

    .line 32
    invoke-static/range {v2 .. v13}, LT3/a;->b(Landroid/view/View;IIIIIIIIFILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/16 v12, 0xff

    .line 37
    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v10, 0x0

    .line 47
    const/high16 v11, 0x3f000000    # 0.5f

    .line 48
    .line 49
    move-object v2, p0

    .line 50
    invoke-static/range {v2 .. v13}, LT3/a;->b(Landroid/view/View;IIIIIIIIFILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/16 v12, 0xff

    .line 55
    .line 56
    const/4 v13, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    move-object v2, p0

    .line 67
    invoke-static/range {v2 .. v13}, LT3/a;->b(Landroid/view/View;IIIIIIIIFILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    move-object v2, p0

    .line 71
    move/from16 v3, p2

    .line 72
    .line 73
    move/from16 v4, p4

    .line 74
    .line 75
    move/from16 v5, p3

    .line 76
    .line 77
    move/from16 v6, p5

    .line 78
    .line 79
    move/from16 v7, p6

    .line 80
    .line 81
    move/from16 v8, p7

    .line 82
    .line 83
    move/from16 v9, p8

    .line 84
    .line 85
    move/from16 v10, p9

    .line 86
    .line 87
    invoke-static/range {v2 .. v10}, LT3/a;->d(Landroid/view/View;IIIIIIII)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public static synthetic b(Landroid/view/View;IIIIIIIIIILjava/lang/Object;)V
    .locals 9

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    move v1, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, p2

    .line 11
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    move v3, v2

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v3, p3

    .line 18
    :goto_1
    and-int/lit8 v4, v0, 0x8

    .line 19
    .line 20
    if-eqz v4, :cond_2

    .line 21
    .line 22
    move v4, v2

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    move v4, p4

    .line 25
    :goto_2
    and-int/lit8 v5, v0, 0x10

    .line 26
    .line 27
    if-eqz v5, :cond_3

    .line 28
    .line 29
    move v5, v2

    .line 30
    goto :goto_3

    .line 31
    :cond_3
    move v5, p5

    .line 32
    :goto_3
    and-int/lit8 v6, v0, 0x20

    .line 33
    .line 34
    if-eqz v6, :cond_4

    .line 35
    .line 36
    move v6, v2

    .line 37
    goto :goto_4

    .line 38
    :cond_4
    move v6, p6

    .line 39
    :goto_4
    and-int/lit8 v7, v0, 0x40

    .line 40
    .line 41
    if-eqz v7, :cond_5

    .line 42
    .line 43
    move v7, v2

    .line 44
    goto :goto_5

    .line 45
    :cond_5
    move/from16 v7, p7

    .line 46
    .line 47
    :goto_5
    and-int/lit16 v8, v0, 0x80

    .line 48
    .line 49
    if-eqz v8, :cond_6

    .line 50
    .line 51
    move v8, v2

    .line 52
    goto :goto_6

    .line 53
    :cond_6
    move/from16 v8, p8

    .line 54
    .line 55
    :goto_6
    and-int/lit16 v0, v0, 0x100

    .line 56
    .line 57
    if-eqz v0, :cond_7

    .line 58
    .line 59
    goto :goto_7

    .line 60
    :cond_7
    move/from16 v2, p9

    .line 61
    .line 62
    :goto_7
    move-object p2, p0

    .line 63
    move p3, p1

    .line 64
    move p4, v1

    .line 65
    move p5, v3

    .line 66
    move p6, v4

    .line 67
    move/from16 p7, v5

    .line 68
    .line 69
    move/from16 p8, v6

    .line 70
    .line 71
    move/from16 p9, v7

    .line 72
    .line 73
    move/from16 p10, v8

    .line 74
    .line 75
    move/from16 p11, v2

    .line 76
    .line 77
    invoke-static/range {p2 .. p11}, Lm4/c;->a(Landroid/view/View;IIIIIIIII)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
