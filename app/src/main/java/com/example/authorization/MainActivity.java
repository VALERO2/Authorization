package com.example.authorization;

import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private float start_x = 0;
    private float end_x = 0;

    private boolean isRegistration = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        switch (event.getAction()) {

            case MotionEvent.ACTION_DOWN:
                start_x = event.getX();
                break;

            case MotionEvent.ACTION_UP:
                end_x = event.getX();

                if (start_x != 0 && end_x != 0) {

                    if (Math.abs(start_x - end_x) > 100) {

                        if (start_x > end_x && !isRegistration) {

                            isRegistration = true;
                            setContentView(R.layout.regin);

                        } else if (start_x < end_x && isRegistration) {

                            isRegistration = false;
                            setContentView(R.layout.activity_main);

                        }
                    }
                }

                start_x = 0;
                end_x = 0;
                break;
        }

        return true;
    }
}
