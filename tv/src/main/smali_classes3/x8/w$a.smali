.class public Lx8/w$a;
.super Ljava/lang/Object;
.source "EDNSOption.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx8/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static a:Lx8/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lx8/Y;

    .line 2
    .line 3
    const-string v1, "EDNS Option Codes"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v0, v1, v2}, Lx8/Y;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 10
    .line 11
    const v1, 0xffff

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lx8/Y;->g(I)V

    .line 15
    .line 16
    .line 17
    sget-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 18
    .line 19
    const-string v1, "CODE"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lx8/Y;->i(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Lx8/Y;->h(Z)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    const-string v2, "NSID"

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Lx8/Y;->a(ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 39
    .line 40
    const/16 v1, 0x8

    .line 41
    .line 42
    const-string v2, "CLIENT_SUBNET"

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Lx8/Y;->a(ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lx8/w$a;->a:Lx8/Y;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lx8/Y;->e(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
