.class public final Lg3/d$c;
.super Lv6/a;
.source "BaseYoutubeActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lg3/d$c;",
        "Lv6/a;",
        "<init>",
        "(Lg3/d;)V",
        "Lu6/e;",
        "youTubePlayer",
        "Lu6/c;",
        "error",
        "Le7/E;",
        "e",
        "(Lu6/e;Lu6/c;)V",
        "Lu6/d;",
        "state",
        "j",
        "(Lu6/e;Lu6/d;)V",
        "",
        "second",
        "k",
        "(Lu6/e;F)V",
        "duration",
        "g",
        "",
        "videoId",
        "h",
        "(Lu6/e;Ljava/lang/String;)V",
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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lv6/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e(Lu6/e;Lu6/c;)V
    .locals 3

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "error"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lg3/d;->O()LC3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 16
    .line 17
    invoke-virtual {v0}, Lg3/d;->P()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Error playing video "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ": "

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1, p2}, LC3/a;->warn(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 50
    .line 51
    invoke-virtual {p1}, Lg3/d;->a0()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public g(Lu6/e;F)V
    .locals 1

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lv6/a;->g(Lu6/e;F)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 10
    .line 11
    invoke-static {p1, p2}, Lg3/d;->H(Lg3/d;F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public h(Lu6/e;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "videoId"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lg3/d;->O()LC3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "Opened recommended video: "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, LC3/a;->info(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lg3/h;->a:Lg3/h;

    .line 36
    .line 37
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 38
    .line 39
    invoke-virtual {v0}, Lg3/d;->N()Lg3/d$d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lg3/d$d;->b()Lt7/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/String;

    .line 52
    .line 53
    iget-object v1, p0, Lg3/d$c;->a:Lg3/d;

    .line 54
    .line 55
    invoke-virtual {p1, p2, v0, v1}, Lg3/h;->e(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public j(Lu6/e;Lu6/d;)V
    .locals 7

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lu6/d;->PAUSED:Lu6/d;

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 16
    .line 17
    invoke-static {v0}, Lg3/d;->t(Lg3/d;)Lu6/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lu6/d;->PLAYING:Lu6/d;

    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroidx/lifecycle/Lifecycle;->getCurrentState()Landroidx/lifecycle/Lifecycle$State;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Landroidx/lifecycle/Lifecycle$State;->STARTED:Landroidx/lifecycle/Lifecycle$State;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroidx/lifecycle/Lifecycle$State;->isAtLeast(Landroidx/lifecycle/Lifecycle$State;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    invoke-interface {p1}, Lu6/e;->c()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 48
    .line 49
    invoke-static {p1, p2}, Lg3/d;->E(Lg3/d;Lu6/d;)V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lu6/d;->ENDED:Lu6/d;

    .line 53
    .line 54
    if-ne p2, p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 57
    .line 58
    invoke-virtual {p1}, Lg3/d;->M()V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 63
    .line 64
    invoke-static {v0}, Lg3/d;->C(Lg3/d;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 69
    .line 70
    invoke-static {p1}, Lg3/d;->z(Lg3/d;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 75
    .line 76
    invoke-static {p1}, Lg3/d;->B(Lg3/d;)Landroid/graphics/Bitmap;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    sget-object p1, Lu6/d;->PLAYING:Lu6/d;

    .line 81
    .line 82
    if-ne p2, p1, :cond_2

    .line 83
    .line 84
    const/4 p1, 0x1

    .line 85
    :goto_0
    move v4, p1

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    const/4 p1, 0x0

    .line 88
    goto :goto_0

    .line 89
    :goto_1
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 90
    .line 91
    invoke-static {p1}, Lg3/d;->u(Lg3/d;)F

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 96
    .line 97
    invoke-static {p1}, Lg3/d;->A(Lg3/d;)F

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-virtual/range {v0 .. v6}, Lg3/d;->b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V

    .line 102
    .line 103
    .line 104
    :goto_2
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 105
    .line 106
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatActivity;->invalidateOptionsMenu()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public k(Lu6/e;F)V
    .locals 7

    .line 1
    const-string v0, "youTubePlayer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lv6/a;->k(Lu6/e;F)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 10
    .line 11
    invoke-static {p1, p2}, Lg3/d;->F(Lg3/d;F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 15
    .line 16
    invoke-static {p1}, Lg3/d;->t(Lg3/d;)Lu6/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Lu6/d;->PLAYING:Lu6/d;

    .line 21
    .line 22
    if-eq p1, p2, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lg3/d$c;->a:Lg3/d;

    .line 26
    .line 27
    invoke-static {v0}, Lg3/d;->C(Lg3/d;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 32
    .line 33
    invoke-static {p1}, Lg3/d;->z(Lg3/d;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 38
    .line 39
    invoke-static {p1}, Lg3/d;->B(Lg3/d;)Landroid/graphics/Bitmap;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 44
    .line 45
    invoke-static {p1}, Lg3/d;->u(Lg3/d;)F

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    iget-object p1, p0, Lg3/d$c;->a:Lg3/d;

    .line 50
    .line 51
    invoke-static {p1}, Lg3/d;->A(Lg3/d;)F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    const/4 v4, 0x1

    .line 56
    invoke-virtual/range {v0 .. v6}, Lg3/d;->b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
