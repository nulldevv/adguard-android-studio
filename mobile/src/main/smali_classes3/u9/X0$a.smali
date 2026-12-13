.class public Lu9/X0$a;
.super Lu9/Y;
.source "Type.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu9/X0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public i:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "Type"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {p0, v0, v1}, Lu9/Y;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    const-string v0, "TYPE"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lu9/Y;->i(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lu9/X0$a;->i:Ljava/util/HashMap;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public d(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lu9/X0;->a(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k(ILjava/lang/String;Lu9/v0;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lu9/Y;->a(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lu9/X0$a;->i:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-static {p1}, Lu9/Y;->j(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public l(I)Lu9/v0;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lu9/X0$a;->d(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lu9/X0$a;->i:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-static {p1}, Lu9/Y;->j(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lu9/v0;

    .line 15
    .line 16
    return-object p1
.end method
