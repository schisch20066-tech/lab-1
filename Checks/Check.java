package com.example.helpertest;
import android.app.*;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import android.view.View;
import android.util.Log;
import com.example.myhelper.R;
public class Check extends Instrumentation {
    Activity a;
    EditText name;
    TextView result;
    View greet,clear;
    void check(boolean ok,String label) {
        if (!ok) throw new AssertionError(label);
        Log.i("LabCheck","PASS "+label+" / "+name.getText()+" / "+result.getText());
    }
    public void onCreate(Bundle b) {super.onCreate(b);start();}
    public void onStart(){
        Intent intent=getTargetContext().getPackageManager().getLaunchIntentForPackage("com.example.myhelper");
        a=startActivitySync(intent);
        waitForIdleSync();
        runOnMainSync(()->{
            name=a.findViewById(R.id.nameInput);
            result=a.findViewById(R.id.resultText);
            greet=a.findViewById(R.id.greetButton);
            clear=a.findViewById(R.id.clearButton);
            check(name.length()==0 && result.length()==0,"start");
        });
        android.os.SystemClock.sleep(4500);
        runOnMainSync(()->{
            name.setText("Алексей");
            greet.performClick();
            check(result.getText().toString().equals("Привет, Алексей! Рад видеть тебя в приложении."),"greeting");
        });
        android.os.SystemClock.sleep(4500);
        runOnMainSync(()->check(greet.performLongClick() && result.getText().toString().startsWith("Привет, Алексей!") && name.getText().toString().equals("Алексей"), "hold"));
        android.os.SystemClock.sleep(5000);
        runOnMainSync(()->{
            clear.performClick();
            check(name.length()==0 && result.length()==0 && name.hasFocus(),"clear");
            greet.performClick();
            check(result.length()==0,"empty");
        });
        android.os.SystemClock.sleep(4000);
        runOnMainSync(()->{
            name.setText("   ");
            greet.performClick();
            check(result.length()==0,"spaces");
        });
        android.os.SystemClock.sleep(4000);
        runOnMainSync(()->{
            for(int i=0;i<10;i++){name.setText("Анна");greet.performClick();clear.performClick();}
            check(result.length()==0,"repeat");
            name.setText("  Ричард  ");
            greet.performClick();
            check(result.getText().toString().equals("Привет, Ричард! Рад видеть тебя в приложении."),"trim");
        });
        android.os.SystemClock.sleep(2000);
        runOnMainSync(()->check(greet.performLongClick(), "hold after 14"));
        android.os.SystemClock.sleep(5000);
        finish(Activity.RESULT_OK,new Bundle());
    }
}
