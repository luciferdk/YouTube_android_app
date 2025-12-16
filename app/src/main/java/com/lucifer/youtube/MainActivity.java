package com.lucifer.youtube;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        int[] playerIds = {
                R.id.youtube_player_view,
                R.id.youtube_player_1view,
                R.id.youtube_player_2view,
                R.id.youtube_player_3view,
                R.id.youtube_player_4view,
                R.id.youtube_player_5view
        };

        String[] videoIds = {
                "QkdkLdMBuL0",
                "Q2yut6m6dwM",
                "E0KpeH4WGWE",
                "A96fe9rDxSo",
                "9bZkp7q19f0",
                "0KW3Ef1mU-g"
        };

        for (int i = 0; i < playerIds.length; i++) {
            YouTubePlayerView playerView = findViewById(playerIds[i]);

            // lifecycle binding is REQUIRED
            getLifecycle().addObserver(playerView);

            final String videoId = videoIds[i];

            playerView.addYouTubePlayerListener(
                    new AbstractYouTubePlayerListener() {
                        @Override
                        public void onReady(YouTubePlayer youTubePlayer) {
                            youTubePlayer.cueVideo(videoId, 0f);
                        }
                    }
            );
        }
    }
}
