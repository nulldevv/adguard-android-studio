.class public final Lg5/i;
.super Lg5/p;
.source "HmacKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg5/i$b;
    }
.end annotation


# instance fields
.field public final a:Lg5/l;

.field public final b:Ln5/b;

.field public final c:Ln5/a;

.field public final d:Ljava/lang/Integer;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg5/l;Ln5/b;Ln5/a;Ljava/lang/Integer;)V
    .locals 0
    .param p4    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lg5/p;-><init>()V

    .line 3
    iput-object p1, p0, Lg5/i;->a:Lg5/l;

    .line 4
    iput-object p2, p0, Lg5/i;->b:Ln5/b;

    .line 5
    iput-object p3, p0, Lg5/i;->c:Ln5/a;

    .line 6
    iput-object p4, p0, Lg5/i;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Lg5/l;Ln5/b;Ln5/a;Ljava/lang/Integer;Lg5/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lg5/i;-><init>(Lg5/l;Ln5/b;Ln5/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static c()Lg5/i$b;
    .locals 2

    .line 1
    new-instance v0, Lg5/i$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lg5/i$b;-><init>(Lg5/i$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Ln5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lg5/i;->c:Ln5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b()Lg5/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg5/i;->d()Lg5/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lg5/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lg5/i;->a:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method
