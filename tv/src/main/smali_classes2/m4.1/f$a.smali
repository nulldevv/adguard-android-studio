.class public final Lm4/f$a;
.super Ljava/lang/Object;
.source "TvSwitchWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0001\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\n\u001a\u00020\u00082\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lm4/f$a;",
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
        "Lcom/google/android/material/materialswitch/MaterialSwitch;",
        "findViewById",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "Lm4/f;",
        "a",
        "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lm4/f;",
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
    invoke-direct {p0}, Lm4/f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lm4/f;
    .locals 23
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
            "+",
            "Lcom/google/android/material/materialswitch/MaterialSwitch;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lm4/f;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "findViewById"

    .line 9
    .line 10
    move-object/from16 v15, p5

    .line 11
    .line 12
    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "getParentEnabled"

    .line 16
    .line 17
    move-object/from16 v14, p6

    .line 18
    .line 19
    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v9, Lkotlin/jvm/internal/E;

    .line 23
    .line 24
    invoke-direct {v9}, Lkotlin/jvm/internal/E;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v11, Lkotlin/jvm/internal/E;

    .line 28
    .line 29
    invoke-direct {v11}, Lkotlin/jvm/internal/E;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v10, Lkotlin/jvm/internal/E;

    .line 33
    .line 34
    invoke-direct {v10}, Lkotlin/jvm/internal/E;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Lkotlin/jvm/internal/E;

    .line 38
    .line 39
    invoke-direct {v12}, Lkotlin/jvm/internal/E;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v13, Lkotlin/jvm/internal/E;

    .line 43
    .line 44
    invoke-direct {v13}, Lkotlin/jvm/internal/E;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    iput v0, v13, Lkotlin/jvm/internal/E;->e:I

    .line 49
    .line 50
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 51
    .line 52
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 53
    .line 54
    .line 55
    sget-object v3, Ll2/i;->W5:[I

    .line 56
    .line 57
    const-string v8, "TvEndSwitch"

    .line 58
    .line 59
    invoke-static {v3, v8}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance v6, Lm4/f$a$a;

    .line 63
    .line 64
    move-object/from16 v16, v6

    .line 65
    .line 66
    move-object/from16 v17, v9

    .line 67
    .line 68
    move-object/from16 v18, v10

    .line 69
    .line 70
    move-object/from16 v19, v11

    .line 71
    .line 72
    move-object/from16 v20, v12

    .line 73
    .line 74
    move-object/from16 v21, v13

    .line 75
    .line 76
    move-object/from16 v22, v0

    .line 77
    .line 78
    invoke-direct/range {v16 .. v22}, Lm4/f$a$a;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/F;)V

    .line 79
    .line 80
    .line 81
    move-object/from16 v1, p1

    .line 82
    .line 83
    move-object/from16 v2, p2

    .line 84
    .line 85
    move/from16 v4, p3

    .line 86
    .line 87
    move/from16 v5, p4

    .line 88
    .line 89
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    sget-object v3, Ll2/i;->W5:[I

    .line 93
    .line 94
    invoke-static {v3, v8}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v6, Lm4/f$a$b;

    .line 98
    .line 99
    move-object v8, v6

    .line 100
    move-object v14, v0

    .line 101
    move-object/from16 v16, p6

    .line 102
    .line 103
    invoke-direct/range {v8 .. v16}, Lm4/f$a$b;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/F;Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 104
    .line 105
    .line 106
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lm4/f;

    .line 111
    .line 112
    return-object v0
.end method
