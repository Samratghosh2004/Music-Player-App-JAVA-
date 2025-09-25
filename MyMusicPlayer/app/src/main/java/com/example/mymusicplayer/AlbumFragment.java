package com.example.mymusicplayer;

import static com.example.mymusicplayer.MainActivity.albums;
import static com.example.mymusicplayer.MainActivity.musicFiles;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class AlbumFragment extends Fragment {



    public AlbumFragment() {
        // Required empty public constructor
    }
    RecyclerView rv;
    AlbumAdapter albumAdapter;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_album, container, false);
        rv = view.findViewById(R.id.recyler_view);
        rv.setHasFixedSize(true);
        if(!(albums.size() < 1))
        {
            albumAdapter = new AlbumAdapter(getContext(),albums);
            rv.setAdapter(albumAdapter);
            rv.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }
        return view;
    }
}