.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;
.super LN4/C;
.source "RequestDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/C<",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0013\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0013\u001a\u0004\u0008\u001b\u0010\u0015\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;",
        "LN4/C;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
        "Landroid/graphics/drawable/Drawable;",
        "appIcon",
        "",
        "appName",
        "",
        "timestamp",
        "",
        "uid",
        "packageName",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILjava/lang/String;)V",
        "g",
        "Landroid/graphics/drawable/Drawable;",
        "getAppIcon",
        "()Landroid/graphics/drawable/Drawable;",
        "h",
        "Ljava/lang/String;",
        "getAppName",
        "()Ljava/lang/String;",
        "i",
        "J",
        "getTimestamp",
        "()J",
        "j",
        "getPackageName",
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
.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:Ljava/lang/String;

.field public final i:J

.field public final j:Ljava/lang/String;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILjava/lang/String;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Ljava/lang/String;",
            "JI",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move-object/from16 v10, p3

    .line 3
    .line 4
    move-object/from16 v11, p7

    .line 5
    .line 6
    const-string v0, "appName"

    .line 7
    .line 8
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "packageName"

    .line 12
    .line 13
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    move-object v6, p1

    .line 17
    iput-object v6, v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;->k:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 18
    .line 19
    sget v8, Le/g;->g4:I

    .line 20
    .line 21
    new-instance v12, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l$a;

    .line 22
    .line 23
    move-object v0, v12

    .line 24
    move-object/from16 v1, p2

    .line 25
    .line 26
    move-object/from16 v2, p3

    .line 27
    .line 28
    move-wide/from16 v3, p4

    .line 29
    .line 30
    move/from16 v5, p6

    .line 31
    .line 32
    move-object/from16 v7, p7

    .line 33
    .line 34
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l$a;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/16 v7, 0x3c

    .line 38
    .line 39
    const/4 v13, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    move-object v0, p0

    .line 45
    move v1, v8

    .line 46
    move-object v2, v12

    .line 47
    move-object v8, v13

    .line 48
    invoke-direct/range {v0 .. v8}, LN4/C;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 49
    .line 50
    .line 51
    move-object/from16 v0, p2

    .line 52
    .line 53
    iput-object v0, v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;->g:Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    iput-object v10, v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;->h:Ljava/lang/String;

    .line 56
    .line 57
    move-wide/from16 v0, p4

    .line 58
    .line 59
    iput-wide v0, v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;->i:J

    .line 60
    .line 61
    iput-object v11, v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;->j:Ljava/lang/String;

    .line 62
    .line 63
    return-void
.end method
