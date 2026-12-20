package com.cloudinject.feature;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.d;
import android.view.View;
import com.cloudinject.feature.a;
import com.icq.wd.R;

/* loaded from: classes6.dex */
public class MainActivity extends d {
    public static final String d = "MainActivity";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent();
            intent.setClass(MainActivity.this, Main2Activity.class);
            MainActivity.this.startActivity(intent);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object i = null;
        setContentView(a.i.activity_main);
        findViewById(R.dimen.exo_small_icon_width).setOnClickListener(new a());
    }
}
