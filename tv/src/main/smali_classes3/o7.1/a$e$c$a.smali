.class public final Lo7/a$e$c$a;
.super Ls7/b;
.source "JvmProtoBuf.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo7/a$e$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls7/b<",
        "Lo7/a$e$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls7/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls7/e;Ls7/g;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lo7/a$e$c$a;->m(Ls7/e;Ls7/g;)Lo7/a$e$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(Ls7/e;Ls7/g;)Lo7/a$e$c;
    .locals 2

    .line 1
    new-instance v0, Lo7/a$e$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lo7/a$e$c;-><init>(Ls7/e;Ls7/g;Lo7/a$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
