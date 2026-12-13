.class public final LJ/e;
.super Ljava/lang/Object;
.source "HttpCertificateAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ/e$a;,
        LJ/e$b;,
        LJ/e$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0012\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008!\u0018\u0000 \u000b2\u00020\u0001:\u0002`bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\r\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008%\u0010$J\u0017\u0010(\u001a\u00020\'2\u0006\u0010&\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008(\u0010)J!\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008-\u0010.J3\u00104\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"2\u0006\u00102\u001a\u0002012\u0008\u00103\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001f\u00107\u001a\u00020\'2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010:\u001a\u00020\u00082\u0006\u00109\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u0001012\u0006\u0010<\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008C\u0010DJM\u0010K\u001a\u00020\u00082\u0006\u0010E\u001a\u00020\"2\u0006\u0010G\u001a\u00020F2\u0008\u0010+\u001a\u0004\u0018\u00010\u00162\u000c\u0010I\u001a\u0008\u0012\u0004\u0012\u00020\"0H2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\"0H2\u0006\u0010\u0019\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0016H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u0016H\u0002\u00a2\u0006\u0004\u0008O\u0010NJ?\u0010T\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\"2\u0008\u0010P\u001a\u0004\u0018\u00010\"2\u0006\u0010Q\u001a\u00020\"2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00080RH\u0002\u00a2\u0006\u0004\u0008T\u0010UJ%\u0010X\u001a\u00020\'2\u0006\u0010+\u001a\u00020\u00162\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00020\u00080VH\u0002\u00a2\u0006\u0004\u0008X\u0010YJ\u001f\u0010\\\u001a\u00020\u00082\u0006\u0010Z\u001a\u00020\"2\u0006\u0010[\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008\\\u0010]J\u0017\u0010_\u001a\u00020\u00082\u0006\u0010^\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008_\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u001a\u0010f\u001a\u0008\u0012\u0004\u0012\u00020?0\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u001a\u0010g\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010eR\u001a\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010eR\u0013\u0010j\u001a\u0004\u0018\u00010?8F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010AR\u0013\u0010l\u001a\u0004\u0018\u00010\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010NR\u0013\u0010n\u001a\u0004\u0018\u00010\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010NR(\u0010s\u001a\u0004\u0018\u00010\"2\u0008\u0010o\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010q\"\u0004\u0008r\u0010;R(\u0010v\u001a\u0004\u0018\u00010\"2\u0008\u0010o\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010q\"\u0004\u0008u\u0010;\u00a8\u0006w"
    }
    d2 = {
        "LJ/e;",
        "",
        "LE1/B;",
        "storage",
        "LD1/a;",
        "configurations",
        "<init>",
        "(LE1/B;LD1/a;)V",
        "Le7/E;",
        "F",
        "()V",
        "f",
        "e",
        "LJ/q;",
        "certificateType",
        "LJ/g;",
        "C",
        "(LJ/q;)LJ/g;",
        "LJ/f;",
        "h",
        "()LJ/f;",
        "Lj3/a;",
        "LJ/a;",
        "m",
        "(LJ/q;)Lj3/a;",
        "certType",
        "G",
        "(LJ/q;)V",
        "LI5/b$b;",
        "rootType",
        "D",
        "(LI5/b$b;LJ/q;)LJ/g;",
        "i",
        "(LI5/b$b;)LJ/f;",
        "",
        "x",
        "(LI5/b$b;)Ljava/lang/String;",
        "w",
        "dirPath",
        "",
        "y",
        "(Ljava/lang/String;)Z",
        "systemStorePath",
        "certKeyPair",
        "Ljava/io/File;",
        "j",
        "(Ljava/lang/String;LJ/a;)Ljava/io/File;",
        "storePath",
        "hashHex",
        "",
        "rootDer",
        "rootPem",
        "l",
        "(Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;)Ljava/io/File;",
        "readOnly",
        "A",
        "(LI5/b$b;Z)Z",
        "certificatePath",
        "E",
        "(Ljava/lang/String;)V",
        "bytes",
        "z",
        "([B)[B",
        "LJ/b;",
        "p",
        "()LJ/b;",
        "LJ/c;",
        "k",
        "()LJ/c;",
        "alias",
        "Ljava/security/cert/X509Certificate;",
        "x509Certificate",
        "LC5/b;",
        "systemAliasOptionalHolder",
        "userAliasOptionalHolder",
        "d",
        "(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V",
        "u",
        "()LJ/a;",
        "t",
        "keyPair",
        "rootCaName",
        "Lkotlin/Function1;",
        "saveCertKeyPair",
        "s",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a;",
        "Lkotlin/Function0;",
        "clearCertKeyPair",
        "J",
        "(LJ/a;Lt7/a;)Z",
        "src",
        "dest",
        "g",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "targetCertFileName",
        "B",
        "a",
        "LE1/B;",
        "b",
        "LD1/a;",
        "c",
        "Lj3/a;",
        "certificateInfoBox",
        "personalCertKeyPairBox",
        "intermediateCertKeyPairBox",
        "o",
        "certificateInfo",
        "v",
        "personalCertKeyPair",
        "q",
        "intermediateCertKeyPair",
        "value",
        "n",
        "()Ljava/lang/String;",
        "H",
        "certKeyPairInPem",
        "r",
        "I",
        "intermediateCertKeyPairInPem",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LJ/e$b;

.field public static final g:LC3/n;


# instance fields
.field public final a:LE1/B;

.field public final b:LD1/a;

.field public final c:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "LJ/b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "LJ/a;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "LJ/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ/e$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ/e;->f:LJ/e$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LJ/e;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LJ/e;->g:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LE1/B;LD1/a;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "storage"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "configurations"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, LJ/e;->a:LE1/B;

    .line 21
    .line 22
    iput-object v2, v0, LJ/e;->b:LD1/a;

    .line 23
    .line 24
    new-instance v1, Lj3/a;

    .line 25
    .line 26
    new-instance v5, Lj3/b$a;

    .line 27
    .line 28
    const-wide/16 v2, 0x1388

    .line 29
    .line 30
    invoke-direct {v5, v2, v3}, Lj3/b$a;-><init>(J)V

    .line 31
    .line 32
    .line 33
    new-instance v8, LJ/e$d;

    .line 34
    .line 35
    invoke-direct {v8, v0}, LJ/e$d;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v9, 0x4

    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    move-object v4, v1

    .line 43
    invoke-direct/range {v4 .. v10}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 44
    .line 45
    .line 46
    iput-object v1, v0, LJ/e;->c:Lj3/a;

    .line 47
    .line 48
    new-instance v1, Lj3/a;

    .line 49
    .line 50
    sget-object v3, Lj3/b$b;->b:Lj3/b$b;

    .line 51
    .line 52
    new-instance v15, LJ/e$j;

    .line 53
    .line 54
    invoke-direct {v15, v0}, LJ/e$j;-><init>(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/16 v16, 0x6

    .line 58
    .line 59
    const/16 v17, 0x0

    .line 60
    .line 61
    const/4 v13, 0x0

    .line 62
    const/4 v14, 0x0

    .line 63
    move-object v11, v1

    .line 64
    move-object v12, v3

    .line 65
    invoke-direct/range {v11 .. v17}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 66
    .line 67
    .line 68
    iput-object v1, v0, LJ/e;->d:Lj3/a;

    .line 69
    .line 70
    new-instance v1, Lj3/a;

    .line 71
    .line 72
    new-instance v6, LJ/e$i;

    .line 73
    .line 74
    invoke-direct {v6, v0}, LJ/e$i;-><init>(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const/4 v7, 0x6

    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v5, 0x0

    .line 81
    move-object v2, v1

    .line 82
    invoke-direct/range {v2 .. v8}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 83
    .line 84
    .line 85
    iput-object v1, v0, LJ/e;->e:Lj3/a;

    .line 86
    .line 87
    return-void
.end method

.method public static final synthetic a(LJ/e;)LJ/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ/e;->p()LJ/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LJ/e;)LJ/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ/e;->t()LJ/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LJ/e;)LJ/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ/e;->u()LJ/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final A(LI5/b$b;Z)Z
    .locals 13

    .line 1
    const-string v0, "Mount directory "

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LJ/e;->w(LI5/b$b;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :try_start_0
    sget-object v1, LJ/e;->g:LC3/n;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v3, ", readonly "

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    const-string v2, "ro,remount"

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const-string v2, "rw,remount"

    .line 43
    .line 44
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "mount -o "

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, " "

    .line 58
    .line 59
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v3, LI5/c;->a:LI5/c;

    .line 70
    .line 71
    invoke-virtual {v3, v2}, LI5/c;->b(Ljava/lang/String;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v5, "\n"

    .line 76
    .line 77
    const/16 v11, 0x3e

    .line 78
    .line 79
    const/4 v12, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v8, 0x0

    .line 83
    const/4 v9, 0x0

    .line 84
    const/4 v10, 0x0

    .line 85
    move-object v4, v2

    .line 86
    invoke-static/range {v4 .. v12}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    new-instance v4, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v0, " result: "

    .line 102
    .line 103
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-interface {v1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    goto :goto_2

    .line 121
    :goto_1
    sget-object v1, LJ/e;->g:LC3/n;

    .line 122
    .line 123
    new-instance v2, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v3, "Error mount directory "

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p1, ", readOnly "

    .line 137
    .line 138
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-interface {v1, p1, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    const/4 p1, 0x0

    .line 152
    :goto_2
    return p1
.end method

.method public final B(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "/data/misc/user/0/cacerts-removed"

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, LJ/e;->g:LC3/n;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "Remove certificate "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, " from black list"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, LJ/e;->E(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public final C(LJ/q;)LJ/g;
    .locals 3

    .line 1
    const-string v0, "certificateType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LJ/e;->g:LC3/n;

    .line 7
    .line 8
    const-string v1, "Request \'remove certificate\' received"

    .line 9
    .line 10
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v1, LI5/c;->a:LI5/c;

    .line 14
    .line 15
    invoke-virtual {v1}, LI5/c;->f()LI5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LI5/b$a;->a:LI5/b$a;

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const-string p1, "Can\'t remove certificate, device is not rooted"

    .line 28
    .line 29
    invoke-interface {v0, p1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, LJ/g$c;->b:LJ/g$c;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of v0, v1, LI5/b$c;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    check-cast v1, LI5/b$c;

    .line 40
    .line 41
    invoke-virtual {v1}, LI5/b$c;->a()LI5/b$b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0, p1}, LJ/e;->D(LI5/b$b;LJ/q;)LJ/g;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :goto_0
    return-object p1

    .line 50
    :cond_1
    new-instance p1, Le7/l;

    .line 51
    .line 52
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public final D(LI5/b$b;LJ/q;)LJ/g;
    .locals 5

    .line 1
    invoke-virtual {p0, p2}, LJ/e;->m(LJ/q;)Lj3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LJ/a;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p1, LJ/g$a;->b:LJ/g$a;

    .line 14
    .line 15
    sget-object v0, LJ/e;->g:LC3/n;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Certificate "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p2, " missing in cache"

    .line 35
    .line 36
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {v0, p2}, LC3/n;->error(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_0
    invoke-virtual {p0, p1}, LJ/e;->x(LI5/b$b;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0, v1, v0}, LJ/e;->j(Ljava/lang/String;LJ/a;)Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    new-instance p1, LJ/g$b;

    .line 58
    .line 59
    invoke-direct {p1, v1}, LJ/g$b;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object v0, LJ/e;->g:LC3/n;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    new-instance v2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v3, "Can\'t find a certificate "

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p2, " in the system storage with path: "

    .line 82
    .line 83
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-interface {v0, p2}, LC3/n;->warn(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-object p1

    .line 97
    :cond_1
    sget-object v1, LJ/e;->g:LC3/n;

    .line 98
    .line 99
    new-instance v2, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string v3, "The certificate file path: "

    .line 105
    .line 106
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    invoke-virtual {p0, p1, v2}, LJ/e;->A(LI5/b$b;Z)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-nez v2, :cond_2

    .line 125
    .line 126
    const-string p1, "Cannot mount system directory on read-write mode"

    .line 127
    .line 128
    invoke-interface {v1, p1}, LC3/n;->error(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    sget-object p1, LJ/g$e;->b:LJ/g$e;

    .line 132
    .line 133
    return-object p1

    .line 134
    :cond_2
    const/4 v1, 0x1

    .line 135
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v2, "getAbsolutePath(...)"

    .line 140
    .line 141
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v0}, LJ/e;->E(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, p2}, LJ/e;->G(LJ/q;)V

    .line 148
    .line 149
    .line 150
    sget-object p2, LJ/g$f;->b:LJ/g$f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 151
    .line 152
    :goto_0
    invoke-virtual {p0, p1, v1}, LJ/e;->A(LI5/b$b;Z)Z

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :catchall_0
    move-exception p2

    .line 157
    goto :goto_2

    .line 158
    :catch_0
    move-exception v0

    .line 159
    :try_start_1
    sget-object v2, LJ/e;->g:LC3/n;

    .line 160
    .line 161
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    new-instance v3, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v4, "Error occurred while removing "

    .line 171
    .line 172
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string p2, " certificate:\n"

    .line 179
    .line 180
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-interface {v2, p2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 188
    .line 189
    .line 190
    new-instance p2, LJ/g$d;

    .line 191
    .line 192
    invoke-direct {p2, v0}, LJ/g$d;-><init>(Ljava/lang/Exception;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :goto_1
    return-object p2

    .line 197
    :goto_2
    invoke-virtual {p0, p1, v1}, LJ/e;->A(LI5/b$b;Z)Z

    .line 198
    .line 199
    .line 200
    throw p2
.end method

.method public final E(Ljava/lang/String;)V
    .locals 13

    .line 1
    sget-object v0, LJ/e;->g:LC3/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Remove certificate "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "rm "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v1, LI5/c;->a:LI5/c;

    .line 41
    .line 42
    filled-new-array {p1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-wide/16 v2, 0x2

    .line 47
    .line 48
    invoke-virtual {v1, p1, v2, v3}, LI5/c;->c([Ljava/lang/String;J)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/16 v11, 0x3e

    .line 53
    .line 54
    const/4 v12, 0x0

    .line 55
    const-string v5, "\n"

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    const/4 v9, 0x0

    .line 61
    const/4 v10, 0x0

    .line 62
    invoke-static/range {v4 .. v12}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v2, "Remove certificate result: "

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final F()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->c:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final G(LJ/q;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LJ/e;->m(LJ/q;)Lj3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 6
    .line 7
    .line 8
    sget-object v0, LJ/e$c;->a:[I

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    aget p1, v0, p1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p0, LJ/e;->a:LE1/B;

    .line 25
    .line 26
    invoke-interface {p1, v1}, LE1/B;->R3(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, LJ/e;->a:LE1/B;

    .line 31
    .line 32
    invoke-interface {p1, v1}, LE1/B;->H3(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->H3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->R3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(LJ/a;Lt7/a;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ/a;",
            "Lt7/a<",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LJ/a;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LJ/a;->c()[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Lcom/adguard/corelibs/proxy/ProxyUtils;->validateCertKeyPair([B[B)Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;->OK:Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_1
    return p1
.end method

.method public final d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/security/cert/X509Certificate;",
            "LJ/a;",
            "LC5/b<",
            "Ljava/lang/String;",
            ">;",
            "LC5/b<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    invoke-virtual {p3}, LJ/a;->a()[B

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p3, v1

    .line 14
    :goto_0
    invoke-static {p3, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    sget-object p1, LJ/e;->g:LC3/n;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p2}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance p3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string p4, "The encoded forms doesn\'t equals for "

    .line 36
    .line 37
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p4, " certificate "

    .line 44
    .line 45
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    sget-object p2, LJ/e;->g:LC3/n;

    .line 60
    .line 61
    new-instance p3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "The AdGuard "

    .line 67
    .line 68
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, " certificate is stored by alias: "

    .line 75
    .line 76
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    invoke-interface {p2, p3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/4 p3, 0x0

    .line 90
    const/4 v0, 0x2

    .line 91
    const-string v2, "system"

    .line 92
    .line 93
    invoke-static {p1, v2, p3, v0, v1}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    const-string v0, "The "

    .line 98
    .line 99
    if-eqz p3, :cond_3

    .line 100
    .line 101
    invoke-virtual {p4}, LC5/b;->a()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    if-eqz p3, :cond_2

    .line 106
    .line 107
    new-instance p3, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string p5, " certificate has already been stored in system certificates"

    .line 119
    .line 120
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-interface {p2, p3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_2
    invoke-virtual {p4, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    invoke-virtual {p5}, LC5/b;->a()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p3

    .line 138
    if-eqz p3, :cond_4

    .line 139
    .line 140
    new-instance p3, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string p4, " certificate has already been stored in user certificates"

    .line 152
    .line 153
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    invoke-interface {p2, p3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_4
    invoke-virtual {p5, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :goto_1
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/e;->e:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/e;->c:Lj3/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, LE1/B;->R3(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/e;->d:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/e;->c:Lj3/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lj3/a;->g()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, LE1/B;->H3(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, LJ/e;->g:LC3/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Copy certificate "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, " to "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lkotlin/jvm/internal/L;->a:Lkotlin/jvm/internal/L;

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "cp -f %s %s"

    .line 43
    .line 44
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v0, "format(...)"

    .line 49
    .line 50
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-static {p2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const-string v2, "chmod 644 %s"

    .line 63
    .line 64
    invoke-static {v2, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    sget-object p2, LI5/c;->a:LI5/c;

    .line 76
    .line 77
    const-wide/16 v2, 0x2

    .line 78
    .line 79
    invoke-virtual {p2, p1, v2, v3}, LI5/c;->c([Ljava/lang/String;J)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    xor-int/2addr p2, v1

    .line 88
    if-nez p2, :cond_0

    .line 89
    .line 90
    return-void

    .line 91
    :cond_0
    new-instance p2, Ljava/lang/Exception;

    .line 92
    .line 93
    new-instance v0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v1, "Error while copy a certificate: \n"

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p2
.end method

.method public final h()LJ/f;
    .locals 5

    .line 1
    sget-object v0, LJ/e;->g:LC3/n;

    .line 2
    .line 3
    const-string v1, "Copying certificate to the system store"

    .line 4
    .line 5
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, LI5/c;->a:LI5/c;

    .line 9
    .line 10
    invoke-virtual {v1}, LI5/c;->f()LI5/b;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    instance-of v2, v1, LI5/b$a;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    sget-object v1, LJ/f$c;->b:LJ/f$c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v2, v1, LI5/b$c;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    check-cast v1, LI5/b$c;

    .line 26
    .line 27
    invoke-virtual {v1}, LI5/b$c;->a()LI5/b$b;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0, v1}, LJ/e;->i(LI5/b$b;)LJ/f;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-virtual {v1}, LJ/f;->a()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v4, "Copy CA to system store result: "

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_1
    new-instance v0, Le7/l;

    .line 61
    .line 62
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 63
    .line 64
    .line 65
    throw v0
.end method

.method public final i(LI5/b$b;)LJ/f;
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ/e;->v()LJ/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LJ/f$a;->b:LJ/f$a;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    const-string v1, "/data/misc/user/0/cacerts-added"

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0}, LJ/e;->j(Ljava/lang/String;LJ/a;)Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    sget-object p1, LJ/f$b;->b:LJ/f$b;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    sget-object v1, LJ/e;->g:LC3/n;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v4, "The certificate file path: "

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {p0, p1, v2}, LJ/e;->A(LI5/b$b;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_2

    .line 53
    .line 54
    sget-object p1, LJ/f$f;->b:LJ/f$f;

    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-string v3, "getName(...)"

    .line 62
    .line 63
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/4 v6, 0x4

    .line 67
    const/4 v7, 0x0

    .line 68
    const-string v3, "\\.[0-9a-z]{1,2}$"

    .line 69
    .line 70
    const-string v4, ".0"

    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-static/range {v2 .. v7}, LN8/o;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p0, p1}, LJ/e;->x(LI5/b$b;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    sget-object v4, Ljava/io/File;->separator:Ljava/lang/String;

    .line 82
    .line 83
    new-instance v5, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    const/4 v4, 0x1

    .line 102
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v5, "getAbsolutePath(...)"

    .line 107
    .line 108
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0, v3}, LJ/e;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v2}, LJ/e;->B(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    sget-object v0, LJ/f$e;->b:LJ/f$e;

    .line 118
    .line 119
    const-string v2, "The certificate has been copied"

    .line 120
    .line 121
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, p1, v4}, LJ/e;->A(LI5/b$b;Z)Z

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    :try_start_1
    sget-object v1, LJ/e;->g:LC3/n;

    .line 130
    .line 131
    const-string v2, "Error while copying certificate to the system store"

    .line 132
    .line 133
    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    new-instance v1, LJ/f$d;

    .line 137
    .line 138
    invoke-direct {v1, v0}, LJ/f$d;-><init>(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1, v4}, LJ/e;->A(LI5/b$b;Z)Z

    .line 142
    .line 143
    .line 144
    move-object v0, v1

    .line 145
    :goto_0
    return-object v0

    .line 146
    :catchall_1
    move-exception v0

    .line 147
    invoke-virtual {p0, p1, v4}, LJ/e;->A(LI5/b$b;Z)Z

    .line 148
    .line 149
    .line 150
    throw v0
.end method

.method public final j(Ljava/lang/String;LJ/a;)Ljava/io/File;
    .locals 7

    .line 1
    invoke-virtual {p2}, LJ/a;->b()[[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToPEM([[B)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x6

    .line 13
    const/4 v6, 0x0

    .line 14
    const-string v2, "-----BEGIN PRIVATE KEY-----"

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v1, v0

    .line 19
    invoke-static/range {v1 .. v6}, LN8/o;->c0(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    if-lez v1, :cond_0

    .line 26
    .line 27
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "substring(...)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object v0, v3

    .line 41
    :goto_0
    invoke-virtual {p2}, LJ/a;->b()[[B

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToKeyStoreEntry([[B)Ljava/security/KeyStore$PrivateKeyEntry;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Ljava/security/KeyStore$PrivateKeyEntry;->getCertificate()Ljava/security/cert/Certificate;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    instance-of v4, v1, Ljava/security/cert/X509Certificate;

    .line 54
    .line 55
    if-eqz v4, :cond_1

    .line 56
    .line 57
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object v1, v3

    .line 61
    :goto_1
    if-nez v1, :cond_2

    .line 62
    .line 63
    sget-object p1, LJ/e;->g:LC3/n;

    .line 64
    .line 65
    const-string p2, "Can\'t cast to X509Certificate"

    .line 66
    .line 67
    invoke-interface {p1, p2}, LC3/n;->info(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object v3

    .line 71
    :cond_2
    invoke-virtual {v1}, Ljava/security/cert/X509Certificate;->getIssuerX500Principal()Ljavax/security/auth/x500/X500Principal;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Ljavax/security/auth/x500/X500Principal;->getEncoded()[B

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const-string v4, "getEncoded(...)"

    .line 80
    .line 81
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, LJ/e;->z([B)[B

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-nez v1, :cond_3

    .line 89
    .line 90
    sget-object p1, LJ/e;->g:LC3/n;

    .line 91
    .line 92
    const-string p2, "Can\'t get md5 from certificate"

    .line 93
    .line 94
    invoke-interface {p1, p2}, LC3/n;->error(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-object v3

    .line 98
    :cond_3
    sget-object v4, Lkotlin/jvm/internal/L;->a:Lkotlin/jvm/internal/L;

    .line 99
    .line 100
    const/4 v4, 0x3

    .line 101
    aget-byte v4, v1, v4

    .line 102
    .line 103
    int-to-byte v4, v4

    .line 104
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const/4 v5, 0x2

    .line 109
    aget-byte v5, v1, v5

    .line 110
    .line 111
    int-to-byte v5, v5

    .line 112
    invoke-static {v5}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    const/4 v6, 0x1

    .line 117
    aget-byte v6, v1, v6

    .line 118
    .line 119
    int-to-byte v6, v6

    .line 120
    invoke-static {v6}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    aget-byte v1, v1, v2

    .line 125
    .line 126
    int-to-byte v1, v1

    .line 127
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    filled-new-array {v4, v5, v6, v1}, [Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    const/4 v2, 0x4

    .line 136
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "%02x%02x%02x%02x"

    .line 141
    .line 142
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    const-string v2, "format(...)"

    .line 147
    .line 148
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :try_start_0
    invoke-virtual {p2}, LJ/a;->a()[B

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-virtual {p0, p1, v1, p2, v0}, LJ/e;->l(Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;)Ljava/io/File;

    .line 156
    .line 157
    .line 158
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    goto :goto_2

    .line 160
    :catchall_0
    move-exception p1

    .line 161
    sget-object p2, LJ/e;->g:LC3/n;

    .line 162
    .line 163
    const-string v0, "Failed to get certificate file"

    .line 164
    .line 165
    invoke-interface {p2, v0, p1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 166
    .line 167
    .line 168
    :goto_2
    return-object v3
.end method

.method public final k()LJ/c;
    .locals 19

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    sget-object v0, LJ/e;->g:LC3/n;

    .line 4
    .line 5
    const-string v1, "Request \'find a CA certificate in the Key store\' received"

    .line 6
    .line 7
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v8, LJ/e;->d:Lj3/a;

    .line 11
    .line 12
    invoke-virtual {v1}, Lj3/a;->b()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    move-object v9, v1

    .line 17
    check-cast v9, LJ/a;

    .line 18
    .line 19
    iget-object v1, v8, LJ/e;->e:Lj3/a;

    .line 20
    .line 21
    invoke-virtual {v1}, Lj3/a;->b()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v10, v1

    .line 26
    check-cast v10, LJ/a;

    .line 27
    .line 28
    :try_start_0
    const-string v1, "AndroidCAStore"

    .line 29
    .line 30
    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 31
    .line 32
    .line 33
    move-result-object v11

    .line 34
    const/4 v12, 0x0

    .line 35
    invoke-virtual {v11, v12}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v11}, Ljava/security/KeyStore;->aliases()Ljava/util/Enumeration;

    .line 39
    .line 40
    .line 41
    move-result-object v13

    .line 42
    const-string v1, "aliases(...)"

    .line 43
    .line 44
    invoke-static {v13, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v11}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string v1, "Let\'s find system and user certificates"

    .line 51
    .line 52
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, LC5/b;

    .line 56
    .line 57
    const/4 v14, 0x1

    .line 58
    invoke-direct {v0, v12, v14, v12}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 59
    .line 60
    .line 61
    new-instance v15, LC5/b;

    .line 62
    .line 63
    invoke-direct {v15, v12, v14, v12}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 64
    .line 65
    .line 66
    new-instance v7, LC5/b;

    .line 67
    .line 68
    invoke-direct {v7, v12, v14, v12}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 69
    .line 70
    .line 71
    new-instance v6, LC5/b;

    .line 72
    .line 73
    invoke-direct {v6, v12, v14, v12}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-interface {v13}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_0

    .line 81
    .line 82
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_1

    .line 87
    .line 88
    invoke-virtual {v15}, LC5/b;->a()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_1

    .line 93
    .line 94
    invoke-virtual {v7}, LC5/b;->a()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_1

    .line 99
    .line 100
    invoke-virtual {v6}, LC5/b;->a()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-nez v1, :cond_0

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_0
    move-object/from16 v17, v6

    .line 108
    .line 109
    move-object/from16 v18, v7

    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :catchall_0
    move-exception v0

    .line 114
    goto/16 :goto_5

    .line 115
    .line 116
    :cond_1
    :goto_1
    invoke-interface {v13}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    move-object v2, v1

    .line 121
    check-cast v2, Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v11, v2}, Ljava/security/KeyStore;->getCertificate(Ljava/lang/String;)Ljava/security/cert/Certificate;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    instance-of v3, v1, Ljava/security/cert/X509Certificate;

    .line 128
    .line 129
    if-eqz v3, :cond_2

    .line 130
    .line 131
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 132
    .line 133
    move-object v3, v1

    .line 134
    goto :goto_2

    .line 135
    :cond_2
    move-object v3, v12

    .line 136
    :goto_2
    if-nez v3, :cond_3

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v1}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v4, v8, LJ/e;->b:LD1/a;

    .line 151
    .line 152
    invoke-interface {v4}, LD1/a;->f()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v1, v4, v14}, LN8/o;->N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_5

    .line 161
    .line 162
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const-string v16, "personal"

    .line 166
    .line 167
    move-object/from16 v1, p0

    .line 168
    .line 169
    move-object v4, v9

    .line 170
    move-object v5, v15

    .line 171
    move-object/from16 v17, v6

    .line 172
    .line 173
    move-object v6, v0

    .line 174
    move-object/from16 v18, v7

    .line 175
    .line 176
    move-object/from16 v7, v16

    .line 177
    .line 178
    invoke-virtual/range {v1 .. v7}, LJ/e;->d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_4
    :goto_3
    move-object/from16 v6, v17

    .line 182
    .line 183
    move-object/from16 v7, v18

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_5
    move-object/from16 v17, v6

    .line 187
    .line 188
    move-object/from16 v18, v7

    .line 189
    .line 190
    iget-object v4, v8, LJ/e;->b:LD1/a;

    .line 191
    .line 192
    invoke-interface {v4}, LD1/a;->k()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-static {v1, v4, v14}, LN8/o;->N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_4

    .line 201
    .line 202
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    const-string v7, "intermediate"

    .line 206
    .line 207
    move-object/from16 v1, p0

    .line 208
    .line 209
    move-object v4, v10

    .line 210
    move-object/from16 v5, v17

    .line 211
    .line 212
    move-object/from16 v6, v18

    .line 213
    .line 214
    invoke-virtual/range {v1 .. v7}, LJ/e;->d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_3

    .line 218
    :goto_4
    new-instance v1, LJ/e$a;

    .line 219
    .line 220
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual/range {v18 .. v18}, LC5/b;->a()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v15}, LC5/b;->a()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    check-cast v3, Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual/range {v17 .. v17}, LC5/b;->a()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    check-cast v4, Ljava/lang/String;

    .line 243
    .line 244
    invoke-direct {v1, v0, v2, v3, v4}, LJ/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, LJ/e$a;->a()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v1}, LJ/e$a;->b()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v1}, LJ/e$a;->c()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v1}, LJ/e$a;->d()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget-object v4, LJ/e;->g:LC3/n;

    .line 264
    .line 265
    new-instance v5, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 268
    .line 269
    .line 270
    const-string v6, "Found certificate aliases: personalUser=["

    .line 271
    .line 272
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v6, "] intermediateUser=["

    .line 279
    .line 280
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v6, "] personalSystem=["

    .line 287
    .line 288
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    const-string v6, "] intermediateSystem=["

    .line 295
    .line 296
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v6, "]"

    .line 303
    .line 304
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-interface {v4, v5}, LC3/n;->info(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    if-eqz v3, :cond_6

    .line 315
    .line 316
    if-eqz v0, :cond_6

    .line 317
    .line 318
    if-eqz v1, :cond_6

    .line 319
    .line 320
    if-eqz v2, :cond_6

    .line 321
    .line 322
    sget-object v0, LJ/c;->PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage:LJ/c;

    .line 323
    .line 324
    return-object v0

    .line 325
    :cond_6
    if-eqz v3, :cond_7

    .line 326
    .line 327
    if-eqz v1, :cond_7

    .line 328
    .line 329
    if-eqz v2, :cond_7

    .line 330
    .line 331
    sget-object v0, LJ/c;->PersonalInSystemStorageIntermediateInSystemAndUserStorage:LJ/c;

    .line 332
    .line 333
    return-object v0

    .line 334
    :cond_7
    if-eqz v0, :cond_8

    .line 335
    .line 336
    if-eqz v1, :cond_8

    .line 337
    .line 338
    if-eqz v2, :cond_8

    .line 339
    .line 340
    sget-object v0, LJ/c;->PersonalInUserStorageIntermediateInSystemAndUserStorage:LJ/c;

    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_8
    if-eqz v3, :cond_9

    .line 344
    .line 345
    if-eqz v0, :cond_9

    .line 346
    .line 347
    if-eqz v1, :cond_9

    .line 348
    .line 349
    sget-object v0, LJ/c;->PersonalInSystemAndUserStorageIntermediateInSystemStorage:LJ/c;

    .line 350
    .line 351
    return-object v0

    .line 352
    :cond_9
    if-eqz v3, :cond_a

    .line 353
    .line 354
    if-eqz v0, :cond_a

    .line 355
    .line 356
    if-eqz v2, :cond_a

    .line 357
    .line 358
    sget-object v0, LJ/c;->PersonalInSystemAndUserStorageIntermediateInUserStorage:LJ/c;

    .line 359
    .line 360
    return-object v0

    .line 361
    :cond_a
    if-eqz v1, :cond_b

    .line 362
    .line 363
    if-eqz v2, :cond_b

    .line 364
    .line 365
    sget-object v0, LJ/c;->PersonalNotInstalledIntermediateInSystemAndUserStorage:LJ/c;

    .line 366
    .line 367
    return-object v0

    .line 368
    :cond_b
    if-eqz v3, :cond_c

    .line 369
    .line 370
    if-eqz v1, :cond_c

    .line 371
    .line 372
    sget-object v0, LJ/c;->PersonalInSystemStorageIntermediateInSystemStorage:LJ/c;

    .line 373
    .line 374
    return-object v0

    .line 375
    :cond_c
    if-eqz v0, :cond_d

    .line 376
    .line 377
    if-eqz v1, :cond_d

    .line 378
    .line 379
    sget-object v0, LJ/c;->PersonalInUserStorageIntermediateInSystemStorage:LJ/c;

    .line 380
    .line 381
    return-object v0

    .line 382
    :cond_d
    if-eqz v3, :cond_e

    .line 383
    .line 384
    if-eqz v2, :cond_e

    .line 385
    .line 386
    sget-object v0, LJ/c;->PersonalInSystemStorageIntermediateInUserStorage:LJ/c;

    .line 387
    .line 388
    return-object v0

    .line 389
    :cond_e
    if-eqz v0, :cond_f

    .line 390
    .line 391
    if-eqz v2, :cond_f

    .line 392
    .line 393
    sget-object v0, LJ/c;->PersonalInUserStorageIntermediateInUserStorage:LJ/c;

    .line 394
    .line 395
    return-object v0

    .line 396
    :cond_f
    if-eqz v3, :cond_10

    .line 397
    .line 398
    if-eqz v0, :cond_10

    .line 399
    .line 400
    sget-object v0, LJ/c;->PersonalInSystemAndUserStorageIntermediateNotInstalled:LJ/c;

    .line 401
    .line 402
    return-object v0

    .line 403
    :cond_10
    if-eqz v1, :cond_11

    .line 404
    .line 405
    sget-object v0, LJ/c;->PersonalNotInstalledIntermediateInSystemStorage:LJ/c;

    .line 406
    .line 407
    return-object v0

    .line 408
    :cond_11
    if-eqz v2, :cond_12

    .line 409
    .line 410
    sget-object v0, LJ/c;->PersonalNotInstalledIntermediateInUserStorage:LJ/c;

    .line 411
    .line 412
    return-object v0

    .line 413
    :cond_12
    if-eqz v3, :cond_13

    .line 414
    .line 415
    sget-object v0, LJ/c;->PersonalInSystemStorageIntermediateNotInstalled:LJ/c;

    .line 416
    .line 417
    return-object v0

    .line 418
    :cond_13
    if-eqz v0, :cond_14

    .line 419
    .line 420
    sget-object v0, LJ/c;->PersonalInUserStorageIntermediateNotInstalled:LJ/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 421
    .line 422
    return-object v0

    .line 423
    :goto_5
    sget-object v1, LJ/e;->g:LC3/n;

    .line 424
    .line 425
    const-string v2, "The error occurred while finding a certificate store type"

    .line 426
    .line 427
    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 428
    .line 429
    .line 430
    :cond_14
    sget-object v0, LJ/c;->PersonalNotInstalledIntermediateNotInstalled:LJ/c;

    .line 431
    .line 432
    return-object v0
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;)Ljava/io/File;
    .locals 9

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x2

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    array-length v4, p1

    .line 21
    move v5, v2

    .line 22
    :goto_0
    if-ge v5, v4, :cond_2

    .line 23
    .line 24
    aget-object v6, p1, v5

    .line 25
    .line 26
    invoke-virtual {v6}, Ljava/io/File;->isFile()Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    const-string v8, "getName(...)"

    .line 37
    .line 38
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v7, p2, v2, v0, v1}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_0

    .line 46
    .line 47
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    :cond_2
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_5

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Ljava/io/File;

    .line 72
    .line 73
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p2}, Lq7/i;->b(Ljava/io/File;)[B

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {p3, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    return-object p2

    .line 87
    :cond_4
    sget-object v3, LN8/d;->b:Ljava/nio/charset/Charset;

    .line 88
    .line 89
    invoke-static {p2, v3}, Lq7/i;->e(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz p4, :cond_3

    .line 94
    .line 95
    invoke-static {v3, p4, v2, v0, v1}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_3

    .line 100
    .line 101
    return-object p2

    .line 102
    :cond_5
    return-object v1
.end method

.method public final m(LJ/q;)Lj3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ/q;",
            ")",
            "Lj3/a<",
            "LJ/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LJ/e$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LJ/e;->e:Lj3/a;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    iget-object p1, p0, LJ/e;->d:Lj3/a;

    .line 25
    .line 26
    :goto_0
    return-object p1
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->M3()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final o()LJ/b;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->c:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final p()LJ/b;
    .locals 10

    .line 1
    invoke-virtual {p0}, LJ/e;->k()LJ/c;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    sget-object v0, LJ/c;->PersonalNotInstalledIntermediateNotInstalled:LJ/c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    iget-object v0, p0, LJ/e;->d:Lj3/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v4, v0

    .line 18
    check-cast v4, LJ/a;

    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_1
    iget-object v0, p0, LJ/e;->e:Lj3/a;

    .line 24
    .line 25
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v6, v0

    .line 30
    check-cast v6, LJ/a;

    .line 31
    .line 32
    if-nez v6, :cond_2

    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_2
    new-instance v0, LJ/e$e;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LJ/e$e;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4, v0}, LJ/e;->J(LJ/a;Lt7/a;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_a

    .line 45
    .line 46
    new-instance v0, LJ/e$f;

    .line 47
    .line 48
    invoke-direct {v0, p0}, LJ/e$f;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v6, v0}, LJ/e;->J(LJ/a;Lt7/a;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_3
    invoke-virtual {v4}, LJ/a;->b()[[B

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToKeyStoreEntry([[B)Ljava/security/KeyStore$PrivateKeyEntry;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/security/KeyStore$PrivateKeyEntry;->getCertificate()Ljava/security/cert/Certificate;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    move-object v0, v2

    .line 74
    :goto_0
    instance-of v3, v0, Ljava/security/cert/X509Certificate;

    .line 75
    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    check-cast v0, Ljava/security/cert/X509Certificate;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_5
    move-object v0, v2

    .line 82
    :goto_1
    if-nez v0, :cond_6

    .line 83
    .line 84
    return-object v2

    .line 85
    :cond_6
    invoke-virtual {v6}, LJ/a;->b()[[B

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToKeyStoreEntry([[B)Ljava/security/KeyStore$PrivateKeyEntry;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_7

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/security/KeyStore$PrivateKeyEntry;->getCertificate()Ljava/security/cert/Certificate;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    goto :goto_2

    .line 100
    :cond_7
    move-object v3, v2

    .line 101
    :goto_2
    instance-of v5, v3, Ljava/security/cert/X509Certificate;

    .line 102
    .line 103
    if-eqz v5, :cond_8

    .line 104
    .line 105
    check-cast v3, Ljava/security/cert/X509Certificate;

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_8
    move-object v3, v2

    .line 109
    :goto_3
    if-nez v3, :cond_9

    .line 110
    .line 111
    return-object v2

    .line 112
    :cond_9
    new-instance v8, LJ/b;

    .line 113
    .line 114
    iget-object v2, p0, LJ/e;->b:LD1/a;

    .line 115
    .line 116
    invoke-interface {v2}, LD1/a;->f()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iget-object v5, p0, LJ/e;->b:LD1/a;

    .line 121
    .line 122
    invoke-interface {v5}, LD1/a;->k()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getNotAfter()Ljava/util/Date;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getNotAfter()Ljava/util/Date;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    move-object v0, v8

    .line 135
    move-object v3, v5

    .line 136
    move-object v5, v7

    .line 137
    move-object v7, v9

    .line 138
    invoke-direct/range {v0 .. v7}, LJ/b;-><init>(LJ/c;Ljava/lang/String;Ljava/lang/String;LJ/a;Ljava/util/Date;LJ/a;Ljava/util/Date;)V

    .line 139
    .line 140
    .line 141
    return-object v8

    .line 142
    :cond_a
    :goto_4
    return-object v2
.end method

.method public final q()LJ/a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->e:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->a:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->E3()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)",
            "LJ/a;"
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, LJ/e;->g:LC3/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Let\'s get a "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, " CertKey pair from PEM"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    const-string v1, "The "

    .line 29
    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v3, " CertKey pair is found in Storage, let\'s reuse it"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v0, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p2}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairFromPEM(Ljava/lang/String;)[[B

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-eqz p2, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, " CertKey pair not found in Storage, let\'s generate it and use to extract date from PEM"

    .line 74
    .line 75
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-interface {v0, p2}, LC3/n;->info(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p3}, Lcom/adguard/corelibs/proxy/ProxyUtils;->generateCACertKeyPair(Ljava/lang/String;)[[B

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-static {p2}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToPEM([[B)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    const-string v0, "certKeyPairToPEM(...)"

    .line 94
    .line 95
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p4, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    :goto_0
    new-instance p3, LJ/a;

    .line 102
    .line 103
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p3, p2}, LJ/a;-><init>([[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    .line 109
    return-object p3

    .line 110
    :catchall_0
    sget-object p2, LJ/e;->g:LC3/n;

    .line 111
    .line 112
    new-instance p3, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string p4, "The error occurred while generate "

    .line 118
    .line 119
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string p1, " CA certificate and private key"

    .line 126
    .line 127
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-interface {p2, p1}, LC3/n;->error(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const/4 p1, 0x0

    .line 138
    return-object p1
.end method

.method public final t()LJ/a;
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ/e;->r()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ/e;->b:LD1/a;

    .line 6
    .line 7
    invoke-interface {v1}, LD1/a;->k()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LJ/e$g;

    .line 12
    .line 13
    invoke-direct {v2, p0}, LJ/e$g;-><init>(LJ/e;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "intermediate"

    .line 17
    .line 18
    invoke-virtual {p0, v3, v0, v1, v2}, LJ/e;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final u()LJ/a;
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ/e;->n()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ/e;->b:LD1/a;

    .line 6
    .line 7
    invoke-interface {v1}, LD1/a;->f()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LJ/e$h;

    .line 12
    .line 13
    invoke-direct {v2, p0}, LJ/e$h;-><init>(LJ/e;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "personal"

    .line 17
    .line 18
    invoke-virtual {p0, v3, v0, v1, v2}, LJ/e;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final v()LJ/a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/e;->d:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final w(LI5/b$b;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LI5/b$b$a$b;->a:LI5/b$b$a$b;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const-string p1, "/sbin/.magisk/mirror/system_root"

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LJ/e;->y(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const-string p1, "/sbin/.magisk/mirror/system"

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LJ/e;->y(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const-string p1, "/dev/cQnUR/.magisk/block/system_root"

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    sget-object v0, LI5/b$b$a$a;->a:LI5/b$b$a$a;

    .line 31
    .line 32
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sget-object v0, LI5/b$b$b;->a:LI5/b$b$b;

    .line 40
    .line 41
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    :goto_0
    const-string p1, "/system"

    .line 48
    .line 49
    :goto_1
    return-object p1

    .line 50
    :cond_4
    new-instance p1, Le7/l;

    .line 51
    .line 52
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public final x(LI5/b$b;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LJ/e;->w(LI5/b$b;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "/sbin/.magisk/mirror/system_root"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p1, "/system"

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, "/etc/security/cacerts"

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final y(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 3
    .line 4
    const-string v2, "/proc/mounts"

    .line 5
    .line 6
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v2, LN8/d;->b:Ljava/nio/charset/Charset;

    .line 10
    .line 11
    invoke-static {v1, v2}, Lq7/i;->e(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x2

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static {v1, p1, v0, v2, v3}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    :catch_0
    return v0
.end method

.method public final z([B)[B
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "MD5"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p1

    .line 13
    sget-object v0, LJ/e;->g:LC3/n;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "Error occurred while getting md5: "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {v0, p1}, LC3/n;->error(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    :goto_0
    return-object p1
.end method
