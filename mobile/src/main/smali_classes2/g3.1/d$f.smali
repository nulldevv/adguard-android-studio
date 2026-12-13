.class public final Lg3/d$f;
.super Ljava/lang/Object;
.source "BaseYoutubeActivity.kt"

# interfaces
.implements Lv6/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg3/d;->U()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "g3/d$f",
        "Lv6/c;",
        "Lu6/e;",
        "youTubePlayer",
        "Le7/E;",
        "a",
        "(Lu6/e;)V",
        "adguard_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lg3/d;


# direct methods
.method public constructor <init>(Lg3/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg3/d$f;->a:Lg3/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lu6/e;)V
    .locals 2

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg3/d$f;->a:Lg3/d;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lg3/d;->I(Lg3/d;Lu6/e;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lg3/d$f;->a:Lg3/d;

    .line 12
    .line 13
    invoke-virtual {v0}, Lg3/d;->P()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lg3/d$f;->a:Lg3/d;

    .line 20
    .line 21
    invoke-static {v1}, Lg3/d;->u(Lg3/d;)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {p1, v0, v1}, Lu6/e;->h(Ljava/lang/String;F)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
