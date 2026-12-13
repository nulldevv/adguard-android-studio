.class public final Lcom/adguard/android/ui/fragment/HomeFragment$g;
.super LN4/S;
.source "HomeFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/HomeFragment$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000fR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/HomeFragment$g;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/HomeFragment;",
        "",
        "size",
        "summaryRes",
        "drawableRes",
        "Lcom/adguard/android/model/Card;",
        "card",
        "Lkotlin/Function1;",
        "Le7/E;",
        "openStories",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "h",
        "i",
        "j",
        "Lcom/adguard/android/model/Card;",
        "k",
        "Lkotlin/jvm/functions/Function1;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:Lcom/adguard/android/model/Card;

.field public final k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/adguard/android/model/Card;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Lcom/adguard/android/model/Card;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/android/model/Card;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move/from16 v10, p3

    .line 3
    .line 4
    move-object/from16 v11, p5

    .line 5
    .line 6
    move-object/from16 v12, p6

    .line 7
    .line 8
    const-string v0, "card"

    .line 9
    .line 10
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "openStories"

    .line 14
    .line 15
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object/from16 v1, p1

    .line 19
    .line 20
    iput-object v1, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->l:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 21
    .line 22
    sget v7, Le/g;->T2:I

    .line 23
    .line 24
    new-instance v8, Lcom/adguard/android/ui/fragment/HomeFragment$g$a;

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move/from16 v2, p3

    .line 28
    .line 29
    move/from16 v3, p4

    .line 30
    .line 31
    move/from16 v4, p2

    .line 32
    .line 33
    move-object/from16 v5, p5

    .line 34
    .line 35
    move-object/from16 v6, p6

    .line 36
    .line 37
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/HomeFragment$g$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    new-instance v4, Lcom/adguard/android/ui/fragment/HomeFragment$g$b;

    .line 41
    .line 42
    invoke-direct {v4, v11}, Lcom/adguard/android/ui/fragment/HomeFragment$g$b;-><init>(Lcom/adguard/android/model/Card;)V

    .line 43
    .line 44
    .line 45
    new-instance v5, Lcom/adguard/android/ui/fragment/HomeFragment$g$c;

    .line 46
    .line 47
    invoke-direct {v5, v10}, Lcom/adguard/android/ui/fragment/HomeFragment$g$c;-><init>(I)V

    .line 48
    .line 49
    .line 50
    const/16 v13, 0x24

    .line 51
    .line 52
    const/4 v14, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    move-object v0, p0

    .line 56
    move v1, v7

    .line 57
    move-object v2, v8

    .line 58
    move v7, v13

    .line 59
    move-object v8, v14

    .line 60
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 61
    .line 62
    .line 63
    move/from16 v0, p2

    .line 64
    .line 65
    iput v0, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->g:I

    .line 66
    .line 67
    iput v10, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->h:I

    .line 68
    .line 69
    move/from16 v0, p4

    .line 70
    .line 71
    iput v0, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->i:I

    .line 72
    .line 73
    iput-object v11, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->j:Lcom/adguard/android/model/Card;

    .line 74
    .line 75
    iput-object v12, v9, Lcom/adguard/android/ui/fragment/HomeFragment$g;->k:Lkotlin/jvm/functions/Function1;

    .line 76
    .line 77
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/HomeFragment$g;)Lcom/adguard/android/model/Card;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$g;->j:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/HomeFragment$g;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$g;->h:I

    .line 2
    .line 3
    return p0
.end method
