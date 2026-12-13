.class public final Lu5/i$a;
.super Ljava/lang/Object;
.source "EndDivImageWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu5/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jo\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0001\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\n\u001a\u00020\u00082\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lu5/i$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "set",
        "",
        "defStyleAttr",
        "defStyleRes",
        "Lkotlin/Function1;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "findAnimationViewById",
        "Landroid/view/View;",
        "findViewById",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "Lu5/i;",
        "a",
        "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lu5/i;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lu5/i$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lu5/i;
    .locals 12
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/util/AttributeSet;",
            "II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lu5/i;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    move-object v8, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "findAnimationViewById"

    .line 8
    .line 9
    move-object/from16 v7, p5

    .line 10
    .line 11
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "findViewById"

    .line 15
    .line 16
    move-object/from16 v9, p6

    .line 17
    .line 18
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "getParentEnabled"

    .line 22
    .line 23
    move-object/from16 v10, p7

    .line 24
    .line 25
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 29
    .line 30
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 31
    .line 32
    .line 33
    sget-object v3, Li3/j;->k2:[I

    .line 34
    .line 35
    const-string v1, "EndWrapper"

    .line 36
    .line 37
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lu5/i$a$a;

    .line 41
    .line 42
    invoke-direct {v6, v0}, Lu5/i$a$a;-><init>(Lkotlin/jvm/internal/G;)V

    .line 43
    .line 44
    .line 45
    move-object v1, p1

    .line 46
    move-object v2, p2

    .line 47
    move v4, p3

    .line 48
    move/from16 v5, p4

    .line 49
    .line 50
    invoke-static/range {v1 .. v6}, Ly3/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    sget-object v1, Lu5/g;->x:Lu5/g$a;

    .line 54
    .line 55
    move-object v2, p1

    .line 56
    move-object v3, p2

    .line 57
    move-object/from16 v6, p5

    .line 58
    .line 59
    move-object/from16 v7, p7

    .line 60
    .line 61
    invoke-virtual/range {v1 .. v7}, Lu5/g$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/g;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-object v7, Li3/j;->b1:[I

    .line 66
    .line 67
    const-string v1, "EndDivLine"

    .line 68
    .line 69
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v11, Lu5/i$a$b;

    .line 73
    .line 74
    move-object v1, v11

    .line 75
    move-object v3, p1

    .line 76
    move-object v4, v0

    .line 77
    move-object/from16 v5, p6

    .line 78
    .line 79
    move-object/from16 v6, p7

    .line 80
    .line 81
    invoke-direct/range {v1 .. v6}, Lu5/i$a$b;-><init>(Lu5/g;Landroid/content/Context;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 82
    .line 83
    .line 84
    move-object v1, p1

    .line 85
    move-object v2, p2

    .line 86
    move-object v3, v7

    .line 87
    move v4, p3

    .line 88
    move/from16 v5, p4

    .line 89
    .line 90
    move-object v6, v11

    .line 91
    invoke-static/range {v1 .. v6}, Ly3/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lu5/i;

    .line 96
    .line 97
    return-object v0
.end method
