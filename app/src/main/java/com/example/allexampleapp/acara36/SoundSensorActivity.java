package com.example.allexampleapp.acara36;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.allexampleapp.R;

import java.io.File;
import java.io.IOException;

public class SoundSensorActivity extends AppCompatActivity {
    private static final int REQUEST_RECORD_AUDIO = 200;

    private MediaRecorder mediaRecorder;
    private TextView txtSoundLevel;
    private Button btnToggleRecord;
    private boolean isRecording = false;

    private Handler handler = new Handler();
    private Runnable updateSoundLevelTask;
    private File outputFile; // file dummy untuk rekaman

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara36_activity_sound_sensor);

        txtSoundLevel = findViewById(R.id.txtSoundLevel);
        btnToggleRecord = findViewById(R.id.btnToggleRecord);

        outputFile = new File(getExternalFilesDir(null), "test_record.3gp");

        btnToggleRecord.setOnClickListener(v -> {
            if (isRecording) {
                stopRecording();
                btnToggleRecord.setText("Klik!");
            } else {
                checkPermissionAndStart();
            }
        });
    }
    private void checkPermissionAndStart() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_RECORD_AUDIO);
        } else {
            startRecording();
            btnToggleRecord.setText("Pause!");
        }
    }
    private void startRecording() {
        mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
        mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
        mediaRecorder.setOutputFile(outputFile.getAbsolutePath());

        try {
            mediaRecorder.prepare();
            mediaRecorder.start();
            isRecording = true;

            // Update level suara tiap 500ms
            updateSoundLevelTask = new Runnable() {
                @Override
                public void run() {
                    if (mediaRecorder != null) {
                        int amplitude = mediaRecorder.getMaxAmplitude();
                        txtSoundLevel.setText("Sound Level: " + amplitude);
                        handler.postDelayed(this, 500);
                    }
                }
            };
            handler.post(updateSoundLevelTask);

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Gagal akses mic", Toast.LENGTH_SHORT).show();
        }
    }
    private void stopRecording() {
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (Exception ignored) {
            }
            mediaRecorder.release();
            mediaRecorder = null;
        }
        if (updateSoundLevelTask != null) {
            handler.removeCallbacks(updateSoundLevelTask);
        }
        isRecording = false;
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (isRecording) {
            stopRecording();
        }
    }
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_RECORD_AUDIO && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startRecording();
            btnToggleRecord.setText("Stop Recording");
        } else {
            Toast.makeText(this, "Izin mikrofon ditolak", Toast.LENGTH_SHORT).show();
        }
    }
}
