.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;
.super LN4/S;
.source "RequestDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
        "",
        "messageId",
        "uid",
        "",
        "globalRule",
        "LH/w;",
        "firewallBlockingStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V",
        "g",
        "I",
        "h",
        "i",
        "Z",
        "j",
        "LH/w;",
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

.field public final i:Z

.field public final j:LH/w;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V
    .locals 10
    .param p1    # Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIZ",
            "LH/w;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "firewallBlockingStrategy"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;->k:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 7
    .line 8
    sget v2, Le/g;->i4:I

    .line 9
    .line 10
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;

    .line 11
    .line 12
    move-object v3, v0

    .line 13
    move v4, p2

    .line 14
    move v5, p4

    .line 15
    move-object v6, p1

    .line 16
    move-object v7, p5

    .line 17
    move v8, p3

    .line 18
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;-><init>(IZLcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V

    .line 19
    .line 20
    .line 21
    const/16 v8, 0x3c

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;->g:I

    .line 33
    .line 34
    iput p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;->h:I

    .line 35
    .line 36
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;->i:Z

    .line 37
    .line 38
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;->j:LH/w;

    .line 39
    .line 40
    return-void
.end method
