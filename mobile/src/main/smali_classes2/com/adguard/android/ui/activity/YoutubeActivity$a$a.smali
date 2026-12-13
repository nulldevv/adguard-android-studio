.class public final Lcom/adguard/android/ui/activity/YoutubeActivity$a$a;
.super Lkotlin/jvm/internal/r;
.source "YoutubeActivity.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/YoutubeActivity$a;->a()Lg3/d$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/YoutubeActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$a$a;->e:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity$a$a;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$a$a;->e:Lcom/adguard/android/ui/activity/YoutubeActivity;

    invoke-static {v0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->d0(Lcom/adguard/android/ui/activity/YoutubeActivity;)LF5/f;

    move-result-object v0

    invoke-virtual {v0}, LF5/f;->a()LF5/e;

    move-result-object v0

    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
