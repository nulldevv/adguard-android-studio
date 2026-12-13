.class public final Lk6/i;
.super Lk6/p;
.source "HmacKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk6/i$b;
    }
.end annotation


# instance fields
.field public final a:Lk6/l;

.field public final b:Lr6/b;

.field public final c:Lr6/a;

.field public final d:Ljava/lang/Integer;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;)V
    .locals 0
    .param p4    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lk6/p;-><init>()V

    .line 3
    iput-object p1, p0, Lk6/i;->a:Lk6/l;

    .line 4
    iput-object p2, p0, Lk6/i;->b:Lr6/b;

    .line 5
    iput-object p3, p0, Lk6/i;->c:Lr6/a;

    .line 6
    iput-object p4, p0, Lk6/i;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;Lk6/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lk6/i;-><init>(Lk6/l;Lr6/b;Lr6/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static c()Lk6/i$b;
    .locals 2

    .line 1
    new-instance v0, Lk6/i$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lk6/i$b;-><init>(Lk6/i$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Lr6/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lk6/i;->c:Lr6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b()Lk6/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk6/i;->d()Lk6/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lk6/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lk6/i;->a:Lk6/l;

    .line 2
    .line 3
    return-object v0
.end method
