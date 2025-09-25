package com.example.mymusicplayer;

import static com.example.mymusicplayer.AlbumDetailsAdapter.albumFiles;
import static com.example.mymusicplayer.MainActivity.musicFiles;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.os.Handler;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;
import java.util.ArrayList;

public class PlayerActivity extends AppCompatActivity implements MediaPlayer.OnCompletionListener {

    static Uri uri;
    TextView song_name,
            artist_name,
            duration_played,
            duration_total;
    ImageView cover_art,
            next_btn,
            prev_btn,
            back_btn,
            shuffle_btn,
            repeat_btn;
    FloatingActionButton playPause;
    SeekBar seekBar;



    Intent i;
    private Thread playThread, prevThread, nextThread;

    private Handler handler = new Handler();
    static MediaPlayer mediaPlayer;
    int position = -1;
    static ArrayList<MusicFiles> mf = new ArrayList<>();


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        initViews();


        // getIntentMethod();


        getIntentMethod();
        song_name.setText(mf.get(position).getTitle());
        artist_name.setText(mf.get(position).getArtist());
        mediaPlayer.setOnCompletionListener(this);
        //}

        //getIntentMethod();


        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "back is non-functional", Toast.LENGTH_SHORT).show();
            }
        });

        shuffle_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "shuffle is non-functional", Toast.LENGTH_SHORT).show();
            }
        });

        repeat_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "repeat is non-functional", Toast.LENGTH_SHORT).show();
            }
        });


        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (mediaPlayer != null && fromUser) {
                    mediaPlayer.seekTo(progress * 1000);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        PlayerActivity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (mediaPlayer != null) {
                    int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                    seekBar.setProgress(mCurrentPos);
                    duration_played.setText(formattedTime(mCurrentPos));

                }
                handler.postDelayed(this, 1000);
            }
        });


/*
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                i =new Intent(getApplicationContext(), MainActivity.class);

                startActivity(i);
                finish();
            }
        });

 */

    }


    private String formattedTime(int mCurrentPos) {
        String totalout = "";
        String totalNew = "";
        String seconds = String.valueOf(mCurrentPos % 60);
        String minutes = String.valueOf((mCurrentPos / 60));
        totalout = minutes + ":" + seconds;
        totalNew = minutes + ":" + "0" + seconds;
        if (seconds.length() == 1) {
            return totalNew;
        } else {
            return totalout;
        }

    }


    private void getIntentMethod() {
        position = getIntent().getIntExtra("position", -1);
        String sender = getIntent().getStringExtra("sender");
        if (sender != null && sender.equals("albumDetail")) {
            mf = albumFiles;

        } else {
            mf = musicFiles;
        }
        //Log.d("IntentDebug", "Position: " + position);

        uri = Uri.parse(mf.get(position).getPath());
        if (mf != null) {
            playPause.setImageResource(R.drawable.pause);

            //Log.e("--------MediaPlayer---------------------", "=================Failed to create MediaPlayer with URI: =======================" + uri);
        }
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            mediaPlayer.start();

        } else {
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            mediaPlayer.start();
        }


        seekBar.setMax(mediaPlayer.getDuration() / 1000);
        metaData(uri);

    }


// CHATGPT METHOD

/*
    private void getIntentMethod() {
        position = getIntent().getIntExtra("position", -1);
        Log.d("IntentDebug", "Received position: " + position);

        mf = musicFiles; // Assuming musicFiles is already initialized statically or passed

        // Check if musicFiles or position is invalid
        if (mf == null || position < 0 || position >= mf.size()) {
            Log.e("PlayerError", "Invalid music file list or position.");
            Toast.makeText(this, "Error loading music file", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get file path and check existence
        String filePath = mf.get(position).getPath();
        Log.d("MediaPath", "Trying to load file: " + filePath);

        File file = new File(filePath);
        if (!file.exists()) {
            Log.e("FileError", "File not found at: " + filePath);
            Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
            return;
        }

        uri = Uri.fromFile(file);
        Log.d("MediaPath", "Using URI: " + uri.toString());

        // Stop and release existing player if running
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
            }

            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);

            if (mediaPlayer != null) {
                mediaPlayer.start();
                playPause.setImageResource(R.drawable.pause); // Update UI button
                Log.d("MediaPlayer", "Playback started");
            } else {
                Log.e("MediaPlayerError", "MediaPlayer creation failed");
                Toast.makeText(this, "Could not play the selected file", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Log.e("MediaPlayerException", "Error initializing MediaPlayer", e);
            Toast.makeText(this, "Playback failed", Toast.LENGTH_SHORT).show();
        }
    }




 */


    // Play-Pause, Next & Prev songs movement


    @Override
    protected void onResume() {
        playThreadBtn();
        prevThreadBtn();
        nextThreadBtn();
        super.onResume();
    }

    private void nextThreadBtn() {
        nextThread = new Thread() {
            public void run() {
                super.run();
                next_btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        nextBtnClicked();
                    }
                });
            }
        };
        nextThread.start();

    }

    private void nextBtnClicked() {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            position = ((position + 1) % mf.size());
            uri = Uri.parse(mf.get(position).getPath());
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            metaData(uri);
            song_name.setText(mf.get(position).getTitle());
            artist_name.setText(mf.get(position).getArtist());

            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });
            mediaPlayer.setOnCompletionListener(this);
            playPause.setBackgroundResource(R.drawable.pause);
            mediaPlayer.start();
        } else {
            mediaPlayer.stop();
            mediaPlayer.release();
            position = ((position + 1) % mf.size());
            uri = Uri.parse(mf.get(position).getPath());
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            metaData(uri);
            song_name.setText(mf.get(position).getTitle());
            artist_name.setText(mf.get(position).getArtist());

            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });
            mediaPlayer.setOnCompletionListener(this);
            playPause.setBackgroundResource(R.drawable.play);
        }
    }

    private void prevThreadBtn() {
        prevThread = new Thread() {
            public void run() {
                super.run();
                prev_btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        prevBtnClicked();
                    }
                });
            }
        };
        prevThread.start();
    }

    private void prevBtnClicked() {

        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            position = ((position - 1) > 0 ? ((position - 1) % mf.size()) : (position - 1));
            uri = Uri.parse(mf.get(position).getPath());
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            metaData(uri);
            song_name.setText(mf.get(position).getTitle());
            artist_name.setText(mf.get(position).getArtist());

            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });
            mediaPlayer.setOnCompletionListener(this);
            playPause.setBackgroundResource(R.drawable.pause);
            mediaPlayer.start();
        } else {
            mediaPlayer.stop();
            mediaPlayer.release();
            position = ((position - 1) % mf.size());
            uri = Uri.parse(mf.get(position).getPath());
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            metaData(uri);
            song_name.setText(mf.get(position).getTitle());
            artist_name.setText(mf.get(position).getArtist());

            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });
            mediaPlayer.setOnCompletionListener(this);
            playPause.setBackgroundResource(R.drawable.play);
        }

    }

    private void playThreadBtn() {
        playThread = new Thread() {
            public void run() {
                super.run();
                playPause.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        playPauseBtnClicked();
                    }
                });
            }
        };
        playThread.start();
    }

    private void playPauseBtnClicked() {
        if (mediaPlayer.isPlaying()) {
            playPause.setImageResource(R.drawable.play);
            mediaPlayer.pause();
            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });
        } else {
            playPause.setImageResource(R.drawable.pause);
            mediaPlayer.start();
            seekBar.setMax(mediaPlayer.getDuration() / 1000);

            PlayerActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null) {
                        int mCurrentPos = mediaPlayer.getCurrentPosition() / 1000;
                        seekBar.setProgress(mCurrentPos);
                    }
                    handler.postDelayed(this, 1000);
                }
            });

        }
    }

// Completion

    private void initViews() {
        song_name = findViewById(R.id.song_name);
        artist_name = findViewById(R.id.artist_name);
        duration_played = findViewById(R.id.durationPlayed);
        duration_total = findViewById(R.id.durationTotal);
        cover_art = findViewById(R.id.cover_art);
        next_btn = findViewById(R.id.id_next);
        prev_btn = findViewById(R.id.id_prev);
        back_btn = findViewById(R.id.back_btn);
        shuffle_btn = findViewById(R.id.id_shuffle);
        repeat_btn = findViewById(R.id.id_repeat);
        playPause = findViewById(R.id.play_pause);
        seekBar = findViewById(R.id.seekbar);


    }


    private void metaData(Uri uri) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        retriever.setDataSource(uri.toString());
        int durationTotal = Integer.parseInt(mf.get(position).getDuration()) / 1000;
        duration_total.setText(formattedTime(durationTotal));
        byte[] art = retriever.getEmbeddedPicture();
        if (art != null) {
            Glide.with(this).asBitmap().load(art).into(cover_art);
            //Palette.swatch ---> to change the background color according to the song fetched from bitmap
        } else {
            Glide.with(this).asBitmap().load(R.drawable.baseline_music).into(cover_art);
        }
    }


    // Add song playing repeatedly
    @Override
    public void onCompletion(MediaPlayer mp) {
        nextBtnClicked();
        if (mediaPlayer != null) {
            mediaPlayer = MediaPlayer.create(getApplicationContext(), uri);
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(this);
        }
    }


}