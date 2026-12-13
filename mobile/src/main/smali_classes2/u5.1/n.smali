.class public Lu5/n;
.super Lu5/d;
.source "MiddleAnimationImageWrapper.kt"

# interfaces
.implements Lp5/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu5/n$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0016\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B=\u0008\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u00122\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00122\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00122\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00120\u000bH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010%\u001a\u00020\u00122\u0008\u0010$\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\'\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0017\u00a8\u0006+"
    }
    d2 = {
        "Lu5/n;",
        "Lu5/d;",
        "Lp5/i;",
        "Landroid/content/res/TypedArray;",
        "attrs",
        "Landroid/content/Context;",
        "context",
        "Lkotlin/Function1;",
        "",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "findViewById",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "<init>",
        "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V",
        "drawableId",
        "startAnimation",
        "Le7/E;",
        "f",
        "(IZ)V",
        "visibility",
        "Q",
        "(I)V",
        "K",
        "Landroid/graphics/drawable/Drawable;",
        "iconBackground",
        "L",
        "(Landroid/graphics/drawable/Drawable;)V",
        "enabled",
        "N",
        "(Ljava/lang/Boolean;)V",
        "listener",
        "M",
        "(Lt7/a;)V",
        "",
        "text",
        "P",
        "(Ljava/lang/String;)V",
        "resId",
        "O",
        "x",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final x:Lu5/n$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu5/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu5/n$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu5/n;->x:Lu5/n$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/TypedArray;",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p1

    .line 2
    .line 3
    const-string v0, "attrs"

    .line 4
    .line 5
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "context"

    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "findViewById"

    .line 16
    .line 17
    move-object/from16 v13, p3

    .line 18
    .line 19
    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "getParentEnabled"

    .line 23
    .line 24
    move-object/from16 v14, p4

    .line 25
    .line 26
    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget v8, Li3/f;->F:I

    .line 30
    .line 31
    sget v0, Li3/j;->D3:I

    .line 32
    .line 33
    invoke-virtual {v7, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    sget v0, Li3/j;->x3:I

    .line 38
    .line 39
    invoke-static {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->d(Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    sget v0, Li3/j;->w3:I

    .line 44
    .line 45
    invoke-static {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->d(Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    sget v1, Li3/j;->C3:I

    .line 50
    .line 51
    const/16 v5, 0xc

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    move-object/from16 v0, p1

    .line 57
    .line 58
    invoke-static/range {v0 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    float-to-int v6, v0

    .line 63
    sget v0, Li3/j;->E3:I

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {v7, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    sget v2, Li3/j;->A3:I

    .line 71
    .line 72
    invoke-virtual {v7, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    sget v2, Li3/j;->z3:I

    .line 77
    .line 78
    invoke-virtual {v7, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 79
    .line 80
    .line 81
    move-result v15

    .line 82
    sget v2, Li3/j;->B3:I

    .line 83
    .line 84
    invoke-virtual {v7, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 85
    .line 86
    .line 87
    move-result v16

    .line 88
    sget v2, Li3/j;->y3:I

    .line 89
    .line 90
    invoke-virtual {v7, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 91
    .line 92
    .line 93
    move-result v17

    .line 94
    sget v2, Li3/j;->v3:I

    .line 95
    .line 96
    invoke-virtual {v7, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 97
    .line 98
    .line 99
    move-result v18

    .line 100
    move-object/from16 v1, p0

    .line 101
    .line 102
    move v2, v8

    .line 103
    move-object v3, v9

    .line 104
    move-object v4, v10

    .line 105
    move-object v5, v11

    .line 106
    move v7, v0

    .line 107
    move v8, v12

    .line 108
    move v9, v15

    .line 109
    move/from16 v10, v16

    .line 110
    .line 111
    move/from16 v11, v17

    .line 112
    .line 113
    move/from16 v12, v18

    .line 114
    .line 115
    invoke-direct/range {v1 .. v14}, Lu5/d;-><init>(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method


# virtual methods
.method public K(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->t(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public L(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->u(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public M(Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lu5/d;->B(Lt7/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public N(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->D(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public O(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->H(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public P(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->I(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Q(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu5/d;->G(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu5/d;->x(IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
