.class public final Lu2/g;
.super Ljava/lang/Object;
.source "RelatedToAnnoyanceFiltersConsentExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u001as\u0010\u0012\u001a\u00020\u000e*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u000e\u0008\u0002\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lu2/f;",
        "LC5/c;",
        "Landroid/app/Activity;",
        "activityHolder",
        "",
        "Lp1/d;",
        "annoyanceFilters",
        "",
        "filterPolicyLink",
        "Lp0/a;",
        "localizationManager",
        "Landroid/view/View;",
        "sourceView",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onDeclined",
        "onDismiss",
        "onEnabledButtonTapped",
        "e",
        "(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V",
        "filterWithMeta",
        "d",
        "(Lp0/a;Lp1/d;)Ljava/lang/String;",
        "c",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final synthetic a(Lp0/a;Lp1/d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu2/g;->c(Lp0/a;Lp1/d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lp0/a;Lp1/d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu2/g;->d(Lp0/a;Lp1/d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Lp0/a;Lp1/d;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lp1/d;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0, v0}, Lp0/a;->P0(I)Lq1/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lq1/a;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Lp1/d;->a()Lp1/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lp1/a;->a()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    return-object p0
.end method

.method public static final d(Lp0/a;Lp1/d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lt2/a;->d(Lp0/a;Lp1/d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final e(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu2/f;",
            "LC5/c<",
            "Landroid/app/Activity;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;",
            "Ljava/lang/String;",
            "Lp0/a;",
            "Landroid/view/View;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "activityHolder"

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "annoyanceFilters"

    .line 14
    .line 15
    move-object v2, p2

    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "filterPolicyLink"

    .line 20
    .line 21
    move-object v3, p3

    .line 22
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "localizationManager"

    .line 26
    .line 27
    move-object v4, p4

    .line 28
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "sourceView"

    .line 32
    .line 33
    move-object/from16 v9, p5

    .line 34
    .line 35
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "onDeclined"

    .line 39
    .line 40
    move-object/from16 v7, p6

    .line 41
    .line 42
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "onDismiss"

    .line 46
    .line 47
    move-object/from16 v8, p7

    .line 48
    .line 49
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v0, "onEnabledButtonTapped"

    .line 53
    .line 54
    move-object/from16 v6, p8

    .line 55
    .line 56
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, LC5/c;->a()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/app/Activity;

    .line 64
    .line 65
    if-nez v0, :cond_0

    .line 66
    .line 67
    return-void

    .line 68
    :cond_0
    new-instance v5, Lkotlin/jvm/internal/D;

    .line 69
    .line 70
    invoke-direct {v5}, Lkotlin/jvm/internal/D;-><init>()V

    .line 71
    .line 72
    .line 73
    new-instance v10, Lu2/g$c;

    .line 74
    .line 75
    move-object v1, v10

    .line 76
    move-object v2, p2

    .line 77
    move-object v3, p3

    .line 78
    move-object v4, p4

    .line 79
    move-object/from16 v6, p8

    .line 80
    .line 81
    move-object/from16 v7, p6

    .line 82
    .line 83
    move-object/from16 v8, p7

    .line 84
    .line 85
    invoke-direct/range {v1 .. v8}, Lu2/g$c;-><init>(Ljava/util/List;Ljava/lang/String;Lp0/a;Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Lt7/a;)V

    .line 86
    .line 87
    .line 88
    const/4 v6, 0x4

    .line 89
    const/4 v7, 0x0

    .line 90
    const-string v2, "annoyance_filters_consent"

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    move-object v1, v0

    .line 94
    move-object/from16 v4, p5

    .line 95
    .line 96
    move-object v5, v10

    .line 97
    invoke-static/range {v1 .. v7}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public static synthetic f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V
    .locals 10

    .line 1
    and-int/lit8 v0, p9, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lu2/g$a;->e:Lu2/g$a;

    .line 6
    .line 7
    move-object v7, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object/from16 v7, p6

    .line 10
    .line 11
    :goto_0
    and-int/lit8 v0, p9, 0x40

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lu2/g$b;->e:Lu2/g$b;

    .line 16
    .line 17
    move-object v8, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object/from16 v8, p7

    .line 20
    .line 21
    :goto_1
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    move-object v3, p2

    .line 24
    move-object v4, p3

    .line 25
    move-object v5, p4

    .line 26
    move-object v6, p5

    .line 27
    move-object/from16 v9, p8

    .line 28
    .line 29
    invoke-static/range {v1 .. v9}, Lu2/g;->e(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
