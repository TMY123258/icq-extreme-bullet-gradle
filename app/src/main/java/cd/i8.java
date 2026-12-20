package cd;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes6.dex */
public class i8 extends z2 {
    public String h;
    public Context i;
    public WebView j;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            return false;
        }
    }

    public class b extends WebChromeClient {

        public class a extends WebViewClient {
            public a() {
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                ro.d(i8.this.i, str);
                return true;
            }
        }

        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.getSettings().setJavaScriptEnabled(true);
            webView2.setWebViewClient(new a());
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            i8.this.j.stopLoading();
            i8.this.j.destroy();
            i8.this.j = null;
        }
    }

    public i8(Context context, String str) {
        super(context);
        this.i = context;
        this.h = str;
        o();
    }

    @Override // cd.z2
    public void f(String str) {
    }

    public void o() {
        WebView webView = new WebView(this.i);
        this.j = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        this.j.setWebViewClient(new a());
        this.j.setWebChromeClient(new b());
        setOnDismissListener(new c());
        this.j.loadData(this.h, "text/html", "UTF-8");
        setView(this.j);
    }
}
