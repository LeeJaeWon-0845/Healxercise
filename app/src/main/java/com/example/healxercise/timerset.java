package com.example.healxercise;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;

public class timerset extends Dialog {

    private int timeTick = 0;
    int minute = 0;
    int second = 0;

    private TextView time;
    private CountDownTimer timer;
    ImageButton start;
    ImageButton stop;
    private SeekBar seekBar;
    private MediaPlayer mediaPlayer;

    public timerset(Context context) {
        super(context);
    }



    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.timerset);

        WindowManager windowManager = (WindowManager) getContext().getSystemService(Context.WINDOW_SERVICE);
        Display display = windowManager.getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);


        WindowManager.LayoutParams params = getWindow().getAttributes();
        params.width = (int)((size.x) * 0.9);
        params.height = (int)((size.y)*0.3);
        getWindow().setAttributes(params);


        time = (TextView) findViewById(R.id.time);
        seekBar = (SeekBar) findViewById(R.id.seekbar);
        start = (ImageButton) findViewById(R.id.start);
        stop = (ImageButton) findViewById(R.id.stop);
        TextView close = (TextView) findViewById(R.id.close);
        mediaPlayer = MediaPlayer.create(getContext(), R.raw.sound);

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                timeTick = progress;
                updateTimeText(timeTick);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                timeTick = seekBar.getProgress();
                updateTimeText(timeTick);
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                timeTick = seekBar.getProgress();
                updateTimeText(timeTick);
            }
        });

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startTimer();
                start.setVisibility(View.GONE);
                stop.setVisibility(View.VISIBLE);
            }
        });

        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopTimer();
                start.setVisibility(View.VISIBLE);
                stop.setVisibility(View.GONE);
            }
        });
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }
    private void startTimer() {
        minute = timeTick / 60;
        second = timeTick % 60;

        timer = new CountDownTimer(timeTick * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                if (timeTick > 0) {
                    timeTick--;
                    updateTimeText(timeTick);
                    seekBar.setProgress(timeTick);
                }
            }

            @Override
            public void onFinish() {
                updateTimeText(0);
                seekBar.setProgress(0);
                start.setVisibility(View.VISIBLE);
                stop.setVisibility(View.GONE);
                playSound();
            }
        };

        timer.start();
    }

    private void playSound() {
        mediaPlayer.start(); // 소리 재생
    }

    private void stopTimer() {
        if (timer != null) {
            timer.cancel();
        }
    }

    private void updateTimeText(int timeTick) {
        time.setText(String.format("%02d : %02d", timeTick / 60, timeTick % 60));
    }

    public void dismiss() {
        super.dismiss();
        if (timer != null) {
            timer.cancel();
        }
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}
