.class public final Lc6/t;
.super Lc6/b;
.source "AesGcmSivKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/t$b;
    }
.end annotation


# instance fields
.field public final a:Lc6/v;

.field public final b:Lr6/b;

.field public final c:Lr6/a;

.field public final d:Ljava/lang/Integer;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc6/v;Lr6/b;Lr6/a;Ljava/lang/Integer;)V
    .locals 0
    .param p4    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lc6/b;-><init>()V

    .line 3
    iput-object p1, p0, Lc6/t;->a:Lc6/v;

    .line 4
    iput-object p2, p0, Lc6/t;->b:Lr6/b;

    .line 5
    iput-object p3, p0, Lc6/t;->c:Lr6/a;

    .line 6
    iput-object p4, p0, Lc6/t;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Lc6/v;Lr6/b;Lr6/a;Ljava/lang/Integer;Lc6/t$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lc6/t;-><init>(Lc6/v;Lr6/b;Lr6/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static a()Lc6/t$b;
    .locals 2

    .line 1
    new-instance v0, Lc6/t$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lc6/t$b;-><init>(Lc6/t$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
