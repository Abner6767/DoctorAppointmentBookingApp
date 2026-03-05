package com.example.slotify;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class ChatAdapter extends BaseAdapter {

    Activity context;

    String[] chats;
    String[] lastMessages;
    int[] images;

    LayoutInflater inflater;

    public ChatAdapter(Activity context, String[] chats, String[] lastMessages, int[] images) {

        this.context = context;
        this.chats = chats;
        this.lastMessages = lastMessages;
        this.images = images;

        inflater = context.getLayoutInflater();
    }

    @Override
    public int getCount() {
        return chats.length;
    }

    @Override
    public Object getItem(int position) {
        return chats[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {

        if (view == null) {
            view = inflater.inflate(R.layout.chat_list, parent, false);
        }

        ImageView image = view.findViewById(R.id.chatImage);
        TextView name = view.findViewById(R.id.chatName);
        TextView message = view.findViewById(R.id.chatLastMessage);

        image.setImageResource(images[position]);
        name.setText(chats[position]);
        message.setText(lastMessages[position]);

        return view;
    }
}