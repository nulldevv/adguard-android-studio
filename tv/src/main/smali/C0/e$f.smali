.class public final LC0/e$f;
.super Ljava/lang/Object;
.source "OutboundProxyManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC0/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "LC0/e$f;",
        "",
        "<init>",
        "(LC0/e;)V",
        "Lm6/E;",
        "b",
        "()V",
        "e",
        "c",
        "d",
        "",
        "a",
        "Ljava/lang/String;",
        "EXTRA_KEY_SERVER",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final synthetic b:LC0/e;


# direct methods
.method public constructor <init>(LC0/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC0/e$f;->b:LC0/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p1, "server"

    .line 7
    .line 8
    iput-object p1, p0, LC0/e$f;->a:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public static final synthetic a(LC0/e$f;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e$f;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LC0/e$f;->e()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LC0/e$f;->c()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LC0/e$f;->d()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, LC0/e$f;->b:LC0/e;

    .line 2
    .line 3
    invoke-static {v0}, LC0/e;->S1(LC0/e;)Lk/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LC0/e$f$a;

    .line 8
    .line 9
    iget-object v2, p0, LC0/e$f;->b:LC0/e;

    .line 10
    .line 11
    invoke-direct {v1, p0, v2}, LC0/e$f$a;-><init>(LC0/e$f;LC0/e;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "proxy_default"

    .line 15
    .line 16
    invoke-interface {v0, v2, v1}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LC0/e$f;->b:LC0/e;

    .line 2
    .line 3
    invoke-static {v0}, LC0/e;->S1(LC0/e;)Lk/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LC0/e$f$b;

    .line 8
    .line 9
    iget-object v2, p0, LC0/e$f;->b:LC0/e;

    .line 10
    .line 11
    invoke-direct {v1, p0, v2}, LC0/e$f$b;-><init>(LC0/e$f;LC0/e;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "proxy_remove"

    .line 15
    .line 16
    invoke-interface {v0, v2, v1}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, LC0/e$f;->b:LC0/e;

    .line 2
    .line 3
    invoke-static {v0}, LC0/e;->S1(LC0/e;)Lk/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LC0/e$f$c;

    .line 8
    .line 9
    iget-object v2, p0, LC0/e$f;->b:LC0/e;

    .line 10
    .line 11
    invoke-direct {v1, v2}, LC0/e$f$c;-><init>(LC0/e;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "proxy_state"

    .line 15
    .line 16
    invoke-interface {v0, v2, v1}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
