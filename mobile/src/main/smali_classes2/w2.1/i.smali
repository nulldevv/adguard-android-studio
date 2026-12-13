.class public final Lw2/i;
.super Ljava/lang/Object;
.source "RelatedToLicenseExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001ak\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a/\u0010\u0017\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\r\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lw2/d;",
        "Landroid/app/Activity;",
        "activity",
        "",
        "licenseUrl",
        "adBlockerUrl",
        "activateLicenseUrl",
        "LM5/a;",
        "telemetry",
        "Lz/e;",
        "refPage",
        "Landroid/view/View;",
        "sourceView",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onOpenBrowser",
        "Lkotlin/Function1;",
        "LN0/f;",
        "onActivateLicense",
        "a",
        "(Lw2/d;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM5/a;Lz/e;Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V",
        "LN0/c;",
        "onCheckLicenseState",
        "b",
        "(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V",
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
.method public static final a(Lw2/d;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM5/a;Lz/e;Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw2/d;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LM5/a;",
            "Lz/e;",
            "Landroid/view/View;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LN0/f;",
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
    const-string v0, "activity"

    .line 8
    .line 9
    move-object v10, p1

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "licenseUrl"

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "adBlockerUrl"

    .line 20
    .line 21
    move-object v9, p3

    .line 22
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "activateLicenseUrl"

    .line 26
    .line 27
    move-object/from16 v6, p4

    .line 28
    .line 29
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "telemetry"

    .line 33
    .line 34
    move-object/from16 v2, p5

    .line 35
    .line 36
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v0, "refPage"

    .line 40
    .line 41
    move-object/from16 v3, p6

    .line 42
    .line 43
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "sourceView"

    .line 47
    .line 48
    move-object/from16 v11, p7

    .line 49
    .line 50
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "onOpenBrowser"

    .line 54
    .line 55
    move-object/from16 v4, p8

    .line 56
    .line 57
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v0, "onActivateLicense"

    .line 61
    .line 62
    move-object/from16 v8, p9

    .line 63
    .line 64
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v0, Lw2/i$a;

    .line 68
    .line 69
    move-object v1, v0

    .line 70
    move-object v5, p1

    .line 71
    invoke-direct/range {v1 .. v9}, Lw2/i$a;-><init>(LM5/a;Lz/e;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v1, 0x4

    .line 75
    const/4 v2, 0x0

    .line 76
    const-string v3, "Already purchased dialog"

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    move-object p0, p1

    .line 80
    move-object p1, v3

    .line 81
    move-object p2, v4

    .line 82
    move-object/from16 p3, p7

    .line 83
    .line 84
    move-object/from16 p4, v0

    .line 85
    .line 86
    move/from16 p5, v1

    .line 87
    .line 88
    move-object/from16 p6, v2

    .line 89
    .line 90
    invoke-static/range {p0 .. p6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static final b(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw2/d;",
            "Landroid/app/Activity;",
            "Lz/e;",
            "Lt7/a<",
            "+",
            "LN0/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "activity"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "refPage"

    .line 12
    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "onCheckLicenseState"

    .line 17
    .line 18
    invoke-static {p3, p0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lw2/i$b;

    .line 22
    .line 23
    invoke-direct {v4, p3, p1, p2}, Lw2/i$b;-><init>(Lt7/a;Landroid/app/Activity;Lz/e;)V

    .line 24
    .line 25
    .line 26
    const/4 v5, 0x4

    .line 27
    const/4 v6, 0x0

    .line 28
    const-string v1, "Check license dialog"

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v0, p1

    .line 33
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 34
    .line 35
    .line 36
    return-void
.end method
