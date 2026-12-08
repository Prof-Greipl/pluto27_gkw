package de.hawlandshut.pluto27_gkw;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;

import de.hawlandshut.pluto27_gkw.model.Post;

public class CustomAdapter extends RecyclerView.Adapter {
    public HashSet<String> viewholders = new HashSet<String>();
    public static ArrayList<Post> mPostList;
    public int holderCount = 0;
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

         View view = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.post_view, parent, false);

          return new CustomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Post post = mPostList.get(position);
        String holderHash = System.identityHashCode( holder )+"";
        if (viewholders.contains( holderHash )) {
            // Wir haben diese Vieholder schonmal gesehen, we wird rcycled
            Log.d("xxx onBindViewHolder", "reusing holderhash " + holderHash);
        } else {
            viewholders.add( holderHash );
            Log.d("xxx onBindViewHolder", "new holderhash " + holderHash + " size =" + viewholders.size() );
        }
        ((CustomViewHolder) holder).mLine1.setText(post.title + " (" + post.createdAt +")");
        ((CustomViewHolder) holder).mLine2.setText(post.body);
    }

    @Override
    public int getItemCount() {
        return mPostList.size();
    }
}
