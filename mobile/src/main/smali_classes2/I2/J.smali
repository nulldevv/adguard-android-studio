.class public final LI2/J;
.super LM5/a;
.source "HttpsSaveCaViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "LI2/J;",
        "LM5/a;",
        "LJ/i;",
        "httpsFilteringManager",
        "LD1/h;",
        "links",
        "Lj1/c;",
        "uiSettingsManager",
        "LJ3/t;",
        "eventsManager",
        "<init>",
        "(LJ/i;LD1/h;Lj1/c;LJ3/t;)V",
        "Landroid/net/Uri;",
        "uri",
        "LJ/q;",
        "certType",
        "Le7/E;",
        "c",
        "(Landroid/net/Uri;LJ/q;)V",
        "",
        "d",
        "(LJ/q;)Ljava/lang/String;",
        "e",
        "()Ljava/lang/String;",
        "f",
        "()V",
        "b",
        "LJ/i;",
        "LD1/h;",
        "Lj1/c;",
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
.field public final b:LJ/i;

.field public final c:LD1/h;

.field public final d:Lj1/c;


# direct methods
.method public constructor <init>(LJ/i;LD1/h;Lj1/c;LJ3/t;)V
    .locals 1

    .line 1
    const-string v0, "httpsFilteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "links"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "uiSettingsManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "eventsManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p4}, LM5/a;-><init>(LJ3/t;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LI2/J;->b:LJ/i;

    .line 25
    .line 26
    iput-object p2, p0, LI2/J;->c:LD1/h;

    .line 27
    .line 28
    iput-object p3, p0, LI2/J;->d:Lj1/c;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final c(Landroid/net/Uri;LJ/q;)V
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "certType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LI2/J;->b:LJ/i;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, LJ/i;->E8(Landroid/net/Uri;LJ/q;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final d(LJ/q;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "certType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/J;->b:LJ/i;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LJ/i;->K5(LJ/q;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/J;->c:LD1/h;

    .line 2
    .line 3
    invoke-interface {v0}, LD1/h;->e0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, LI2/J;->d:Lj1/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lj1/c;->z1()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    invoke-static {v1, v2}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Lj1/c;->H0(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
