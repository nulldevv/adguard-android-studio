.class public final Lq6/k;
.super Ljava/lang/Object;
.source "EngineFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq6/k$b;,
        Lq6/k$d;,
        Lq6/k$c;,
        Lq6/k$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T_WRAPPER::",
        "Lq6/l<",
        "TJcePrimitiveT;>;JcePrimitiveT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final b:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$a;",
            "Ljavax/crypto/Cipher;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$e;",
            "Ljavax/crypto/Mac;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$g;",
            "Ljava/security/Signature;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$f;",
            "Ljava/security/MessageDigest;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$b;",
            "Ljavax/crypto/KeyAgreement;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$d;",
            "Ljava/security/KeyPairGenerator;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Lq6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k<",
            "Lq6/l$c;",
            "Ljava/security/KeyFactory;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lq6/k$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq6/k$e<",
            "TJcePrimitiveT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq6/k;

    .line 2
    .line 3
    new-instance v1, Lq6/l$a;

    .line 4
    .line 5
    invoke-direct {v1}, Lq6/l$a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lq6/k;->b:Lq6/k;

    .line 12
    .line 13
    new-instance v0, Lq6/k;

    .line 14
    .line 15
    new-instance v1, Lq6/l$e;

    .line 16
    .line 17
    invoke-direct {v1}, Lq6/l$e;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lq6/k;->c:Lq6/k;

    .line 24
    .line 25
    new-instance v0, Lq6/k;

    .line 26
    .line 27
    new-instance v1, Lq6/l$g;

    .line 28
    .line 29
    invoke-direct {v1}, Lq6/l$g;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lq6/k;->d:Lq6/k;

    .line 36
    .line 37
    new-instance v0, Lq6/k;

    .line 38
    .line 39
    new-instance v1, Lq6/l$f;

    .line 40
    .line 41
    invoke-direct {v1}, Lq6/l$f;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lq6/k;->e:Lq6/k;

    .line 48
    .line 49
    new-instance v0, Lq6/k;

    .line 50
    .line 51
    new-instance v1, Lq6/l$b;

    .line 52
    .line 53
    invoke-direct {v1}, Lq6/l$b;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lq6/k;->f:Lq6/k;

    .line 60
    .line 61
    new-instance v0, Lq6/k;

    .line 62
    .line 63
    new-instance v1, Lq6/l$d;

    .line 64
    .line 65
    invoke-direct {v1}, Lq6/l$d;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lq6/k;->g:Lq6/k;

    .line 72
    .line 73
    new-instance v0, Lq6/k;

    .line 74
    .line 75
    new-instance v1, Lq6/l$c;

    .line 76
    .line 77
    invoke-direct {v1}, Lq6/l$c;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-direct {v0, v1}, Lq6/k;-><init>(Lq6/l;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lq6/k;->h:Lq6/k;

    .line 84
    .line 85
    return-void
.end method

.method public constructor <init>(Lq6/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT_WRAPPER;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lg6/b;->c()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lq6/k$d;

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Lq6/k$d;-><init>(Lq6/l;Lq6/k$a;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lq6/k;->a:Lq6/k$e;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lq6/y;->b()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lq6/k$b;

    .line 26
    .line 27
    invoke-direct {v0, p1, v1}, Lq6/k$b;-><init>(Lq6/l;Lq6/k$a;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lq6/k;->a:Lq6/k$e;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance v0, Lq6/k$c;

    .line 34
    .line 35
    invoke-direct {v0, p1, v1}, Lq6/k$c;-><init>(Lq6/l;Lq6/k$a;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lq6/k;->a:Lq6/k$e;

    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public static varargs b([Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/security/Provider;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    aget-object v3, p0, v2

    .line 11
    .line 12
    invoke-static {v3}, Ljava/security/Security;->getProvider(Ljava/lang/String;)Ljava/security/Provider;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TJcePrimitiveT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lq6/k;->a:Lq6/k$e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lq6/k$e;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
