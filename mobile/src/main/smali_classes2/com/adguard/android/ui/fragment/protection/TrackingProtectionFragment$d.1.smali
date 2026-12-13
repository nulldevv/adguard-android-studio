.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;
.super LN4/x;
.source "TrackingProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/x<",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;",
        "LN4/x;",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;",
        "",
        "title",
        "summary",
        "",
        "checked",
        "LX4/a;",
        "colorStrategy",
        "Lkotlin/Function1;",
        "Le7/E;",
        "onCheckedChanged",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "k",
        "()I",
        "h",
        "Z",
        "i",
        "()Z",
        "LX4/a;",
        "j",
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

.field public final i:LX4/a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIZ",
            "LX4/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onCheckedChanged"

    .line 7
    .line 8
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 12
    .line 13
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$a;

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    move v2, p2

    .line 17
    move v3, p3

    .line 18
    move v4, p4

    .line 19
    move-object v5, p6

    .line 20
    move-object v6, p5

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$a;-><init>(IIZLkotlin/jvm/functions/Function1;LX4/a;)V

    .line 22
    .line 23
    .line 24
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$b;

    .line 25
    .line 26
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$b;-><init>(I)V

    .line 27
    .line 28
    .line 29
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$c;

    .line 30
    .line 31
    invoke-direct {v5, p4, p5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d$c;-><init>(ZLX4/a;)V

    .line 32
    .line 33
    .line 34
    const/16 v7, 0x12

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    move-object v1, p0

    .line 40
    move-object v2, p1

    .line 41
    invoke-direct/range {v1 .. v8}, LN4/x;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 42
    .line 43
    .line 44
    iput p2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->g:I

    .line 45
    .line 46
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->h:Z

    .line 47
    .line 48
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->i:LX4/a;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->i:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;->g:I

    .line 2
    .line 3
    return v0
.end method
