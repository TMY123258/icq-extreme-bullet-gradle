package cd;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes6.dex */
public final class ga {
    public final c a;

    public static final class b implements c {

        @dd
        public final Uri a;

        @dd
        public final ClipDescription b;

        @ge
        public final Uri c;

        public b(@dd Uri uri, @dd ClipDescription clipDescription, @ge Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // cd.ga.c
        @dd
        public ClipDescription a() {
            return this.b;
        }

        @Override // cd.ga.c
        @ge
        public Object b() {
            return null;
        }

        @Override // cd.ga.c
        @dd
        public Uri c() {
            return this.a;
        }

        @Override // cd.ga.c
        public void d() {
        }

        @Override // cd.ga.c
        public void e() {
        }

        @Override // cd.ga.c
        @ge
        public Uri f() {
            return this.c;
        }
    }

    public interface c {
        @dd
        ClipDescription a();

        @ge
        Object b();

        @dd
        Uri c();

        void d();

        void e();

        @ge
        Uri f();
    }

    public ga(@dd Uri uri, @dd ClipDescription clipDescription, @ge Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    @ge
    public static ga g(@ge Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new ga(new a(obj));
        }
        return null;
    }

    @dd
    public Uri a() {
        return this.a.c();
    }

    @dd
    public ClipDescription b() {
        return this.a.a();
    }

    @ge
    public Uri c() {
        return this.a.f();
    }

    public void d() {
        this.a.e();
    }

    public void e() {
        this.a.d();
    }

    @ge
    public Object f() {
        return this.a.b();
    }

    @bj(25)
    public static final class a implements c {

        @dd
        public final InputContentInfo a;

        public a(@dd Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // cd.ga.c
        @dd
        public ClipDescription a() {
            ClipDescription description;
            description = this.a.getDescription();
            return description;
        }

        @Override // cd.ga.c
        @ge
        public Object b() {
            return this.a;
        }

        @Override // cd.ga.c
        @dd
        public Uri c() {
            Uri contentUri;
            contentUri = this.a.getContentUri();
            return contentUri;
        }

        @Override // cd.ga.c
        public void d() {
            this.a.requestPermission();
        }

        @Override // cd.ga.c
        public void e() {
            this.a.releasePermission();
        }

        @Override // cd.ga.c
        @ge
        public Uri f() {
            Uri linkUri;
            linkUri = this.a.getLinkUri();
            return linkUri;
        }

        public a(@dd Uri uri, @dd ClipDescription clipDescription, @ge Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public ga(@dd c cVar) {
        this.a = cVar;
    }
}
