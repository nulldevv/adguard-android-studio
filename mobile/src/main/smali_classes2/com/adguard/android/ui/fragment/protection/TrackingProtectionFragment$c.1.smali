.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;
.super LN4/q;
.source "TrackingProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/q<",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001Bm\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\u0008\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\t\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00080\u0007\"\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u000c\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0015\u001a\u0004\u0008\u001c\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001d\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;",
        "LN4/q;",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;",
        "",
        "title",
        "summary",
        "note",
        "",
        "",
        "parameters",
        "",
        "checked",
        "navRes",
        "LX4/a;",
        "colorStrategy",
        "Lkotlin/Function1;",
        "Le7/E;",
        "onCheckedChanged",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZILX4/a;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "k",
        "()I",
        "h",
        "Z",
        "i",
        "()Z",
        "getNavRes",
        "j",
        "LX4/a;",
        "()LX4/a;",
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

.field public final h:Z

.field public final i:I

.field public final j:LX4/a;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZILX4/a;Lkotlin/jvm/functions/Function1;)V
    .locals 19
    .param p1    # Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p6    # Z
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/Integer;",
            "[",
            "Ljava/lang/Object;",
            "ZI",
            "LX4/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move/from16 v7, p2

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    move-object/from16 v5, p8

    .line 8
    .line 9
    const-string v0, "parameters"

    .line 10
    .line 11
    move-object/from16 v1, p5

    .line 12
    .line 13
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "colorStrategy"

    .line 17
    .line 18
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onCheckedChanged"

    .line 22
    .line 23
    move-object/from16 v2, p9

    .line 24
    .line 25
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    move-object/from16 v0, p1

    .line 29
    .line 30
    iput-object v0, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->k:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 31
    .line 32
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$a;

    .line 33
    .line 34
    move-object v9, v3

    .line 35
    move/from16 v10, p2

    .line 36
    .line 37
    move/from16 v11, p3

    .line 38
    .line 39
    move-object/from16 v12, p4

    .line 40
    .line 41
    move/from16 v13, p6

    .line 42
    .line 43
    move-object/from16 v14, p9

    .line 44
    .line 45
    move-object/from16 v15, p8

    .line 46
    .line 47
    move-object/from16 v16, p5

    .line 48
    .line 49
    move-object/from16 v17, p1

    .line 50
    .line 51
    move/from16 v18, p7

    .line 52
    .line 53
    invoke-direct/range {v9 .. v18}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$a;-><init>(IILjava/lang/Integer;ZLkotlin/jvm/functions/Function1;LX4/a;[Ljava/lang/Object;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;I)V

    .line 54
    .line 55
    .line 56
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$b;

    .line 57
    .line 58
    invoke-direct {v4, v7}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$b;-><init>(I)V

    .line 59
    .line 60
    .line 61
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$c;

    .line 62
    .line 63
    invoke-direct {v9, v6, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c$c;-><init>(ZLX4/a;)V

    .line 64
    .line 65
    .line 66
    const/16 v10, 0x12

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v2, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    move-object/from16 v0, p0

    .line 72
    .line 73
    move-object v1, v3

    .line 74
    move-object v3, v4

    .line 75
    move-object v4, v9

    .line 76
    move-object v9, v5

    .line 77
    move v5, v12

    .line 78
    move v12, v6

    .line 79
    move v6, v10

    .line 80
    move v10, v7

    .line 81
    move-object v7, v11

    .line 82
    invoke-direct/range {v0 .. v7}, LN4/q;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 83
    .line 84
    .line 85
    iput v10, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->g:I

    .line 86
    .line 87
    iput-boolean v12, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->h:Z

    .line 88
    .line 89
    move/from16 v0, p7

    .line 90
    .line 91
    iput v0, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->i:I

    .line 92
    .line 93
    iput-object v9, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->j:LX4/a;

    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->j:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;->g:I

    .line 2
    .line 3
    return v0
.end method
