package com.example.mymusicplayer;

import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;



import com.bumptech.glide.Glide;



import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;



import java.io.IOException;
import java.util.ArrayList;
//STEP-1
public class MusicAdapter extends RecyclerView.Adapter<MusicAdapter.ViewHolder> {
    private Context context;
    private static ArrayList<MusicFiles> mFiles;

    // (Creating constractor) STEP-3
    MusicAdapter(Context context, ArrayList<MusicFiles> mFiles) {
            this.context = context;
            this.mFiles = mFiles;

    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.music_items,parent,false);
        return new ViewHolder(view);
    }


    // STEP - 6


    // STEP - 6
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final int p = position;
            holder.file_name.setText(mFiles.get(position).getTitle());



        byte[] image = getAlbumArt(mFiles.get(position).getPath());

        if (image != null) {
            Glide.with(context).asBitmap()
                    .load(image)
                    .into(holder.file_image);

        }
        else {
            Glide.with(context).load(R.drawable.baseline_music).into(holder.file_image);
        }
        //Log.d("AlbumArt", "Image size: " + image.length);
        //Log.d("PathDebug", "File path: " + mFiles.get(position).getPath());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(context, PlayerActivity.class);
                i.putExtra("position",p);
                context.startActivity(i);
            }
        });


    }




    //STEP-4
    @Override
    public int getItemCount() {
        return mFiles.size();
    }


    // STEP-2
    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView file_name;
        ImageView file_image;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            //STEP-5
            file_image = itemView.findViewById(R.id.music_img);
            file_name = itemView.findViewById(R.id.music_txt);
        }
    }

    private byte[] getAlbumArt(String filePath) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            // Directly set data source using file path (no Uri parsing)
            retriever.setDataSource(filePath);
            byte[] art = retriever.getEmbeddedPicture();
            return art;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                retriever.release();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}