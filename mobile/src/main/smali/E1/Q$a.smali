.class public final LE1/Q$a;
.super Lkotlin/jvm/internal/r;
.source "ProtectionSettingsStorageImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE1/Q;-><init>(Lo4/b;LX3/c;Ll4/c;)V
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
.field public final synthetic e:LE1/Q;


# direct methods
.method public constructor <init>(LE1/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE1/Q$a;->e:LE1/Q;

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
    invoke-virtual {p0}, LE1/Q$a;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 2

    .line 2
    iget-object v0, p0, LE1/Q$a;->e:LE1/Q;

    invoke-static {v0}, LE1/Q;->a(LE1/Q;)Ll4/c;

    move-result-object v0

    invoke-interface {v0}, Ll4/c;->s()Ll4/e;

    move-result-object v0

    const-string v1, "certs"

    invoke-interface {v0, v1}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    move-result-object v0

    invoke-interface {v0}, Ll4/e;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
