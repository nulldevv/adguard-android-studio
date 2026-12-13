.class public final La1/b$d;
.super Lkotlin/jvm/internal/r;
.source "SettingsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La1/b;-><init>(LE1/x;LD1/a;Lx/a;LF5/f;LE3/a;Lx5/c;LX3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "La1/b$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "La1/b$a;",
        "a",
        "()La1/b$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD1/a;


# direct methods
.method public constructor <init>(LD1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, La1/b$d;->e:LD1/a;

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
.method public final a()La1/b$a;
    .locals 2

    .line 1
    new-instance v0, La1/b$a;

    .line 2
    .line 3
    iget-object v1, p0, La1/b$d;->e:LD1/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La1/b$a;-><init>(LD1/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, La1/b$d;->a()La1/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
